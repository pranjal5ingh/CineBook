package com.BookMyShow.BookMyShow.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MovieDto {

    private Long movieId;
    private String movieName;
    private String movieDescription;
    private String language;
    private String genre;
    private Integer durationMins;
    private String releaseDate;
    private String director;
    private String posterUrl;

}
