package com.BookMyShow.BookMyShow.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ScreenDto {

    private Long screenId;
    private String name;
    private Integer totalSeats;
    private TheaterDto theater;

}
