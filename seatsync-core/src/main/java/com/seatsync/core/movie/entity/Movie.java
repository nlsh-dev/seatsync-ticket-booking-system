package com.seatsync.core.movie.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "movies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Movie {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id  ;

    @NotBlank
    @Column(nullable = false , length = 200 )
    private String title ;

    @Column (nullable = false , length = 500, columnDefinition = "TEXT")
    private String description;

    @NotBlank
    @Column(nullable = false , length = 100 )
    private String language;

    @NotBlank
    @Column ( nullable = false  , length = 500 )
    private String genre;

    @Column(nullable = false)
    private Integer  duration ;

    @Column(columnDefinition = "TEXT")
    private String posturl ;

}
