package com.microservice.hotelservice.Hotelservice.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class HotelDto {

    private String hotelId;
    private String name;
    private String location;
    private String about;
}
