package com.seatsync.core.client;

import com.seatsync.core.client.dto.InventoryRequest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.time.Duration;

@Component
public class BookingServiceClient {

    private final RestClient bookingRestClient;

    public BookingServiceClient(
            @Value("${seatsync.booking.base-url}") String baseUrl,
            @Value("${seatsync.internal.token}") String internalToken) {

        SimpleClientHttpRequestFactory factory =
                new SimpleClientHttpRequestFactory();

        factory.setConnectTimeout(Duration.ofSeconds(3));
        factory.setReadTimeout(Duration.ofSeconds(5));

        this.bookingRestClient = RestClient.builder()
                .baseUrl(baseUrl)
                .defaultHeader("X-Internal-Token", internalToken)
                .requestFactory(factory)
                .build();
    }

    // PUBLISH SHOW INVENTORY
    public void publishInventory(Long showId, String payload) {

        bookingRestClient.put()
                .uri("/internal/shows/{showId}/inventory", showId)
                .contentType(MediaType.APPLICATION_JSON)
                .body(payload)
                .retrieve()
                .toBodilessEntity();
    }
}