package com.microservice.hotelservice.Hotelservice.services;

import java.util.List;

import com.microservice.hotelservice.Hotelservice.dtos.HotelDto;

public interface IHotel {

    HotelDto create(HotelDto hotel);
    List<HotelDto> getHotels();
    HotelDto getHotel(String hotelId);
    HotelDto updateHotel(String hotelId, HotelDto hotel);
    void deleteHotel(String hotelId);

}
