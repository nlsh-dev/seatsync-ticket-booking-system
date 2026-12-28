package com.seatsync.core.client;

import com.seatsync.core.show.entity.Show;
import com.seatsync.core.show.entity.PublicationStatus;
import com.seatsync.core.show.repository.ShowRepository;
import com.seatsync.core.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

@Service
@RequiredArgsConstructor
public class InventoryPublisher {

    private final BookingServiceClient bookingServiceClient;
    private final ShowRepository showRepository;
    private final TransactionTemplate transactionTemplate;

    public void publish(Long showId) {

        // 1. Read the saved inventory
        String payload = transactionTemplate.execute(status -> {

            Show show = showRepository.findLockedById(showId)
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Show not found with id: " + showId));

            if (show.getPublicationStatus() == PublicationStatus.READY) {
                return null;
            }

            if (show.getInventoryPayload() == null) {
                throw new IllegalStateException(
                        "Inventory snapshot is missing");
            }

            return show.getInventoryPayload();
        });

        // Already published
        if (payload == null) {
            return;
        }

        // 2. Send inventory outside the database transaction
        bookingServiceClient.publishInventory(showId, payload);

        // 3. Mark READY after Booking acknowledges success
        transactionTemplate.executeWithoutResult(status -> {

            Show show = showRepository.findLockedById(showId)
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Show not found with id: " + showId));

            show.setPublicationStatus(PublicationStatus.READY);

            showRepository.save(show);
        });
    }
}