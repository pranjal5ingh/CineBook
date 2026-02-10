package com.BookMyShow.BookMyShow.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SeatDto {

    private Long id;
    private String seatNo;
    private String seatType;
    private Double basePrice;

}
