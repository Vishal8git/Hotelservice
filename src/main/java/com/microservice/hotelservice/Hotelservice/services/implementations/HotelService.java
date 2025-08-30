package com.microservice.hotelservice.Hotelservice.services.implementations;

import java.util.List;
import java.util.UUID;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.microservice.hotelservice.Hotelservice.dtos.HotelDto;
import com.microservice.hotelservice.Hotelservice.entities.Hotel;
import com.microservice.hotelservice.Hotelservice.exceptions.ResourceNotFoundException;
import com.microservice.hotelservice.Hotelservice.repositories.HotelRepository;
import com.microservice.hotelservice.Hotelservice.services.IHotel;

@Service
public class HotelService implements IHotel {

    @Autowired
    private HotelRepository hotelRepository;
    @Autowired
    private ModelMapper modelMapper;

    @Override
    public HotelDto create(HotelDto hotel) {
        var hotelId = UUID.randomUUID().toString();
        var entity = this.modelMapper.map(hotel, Hotel.class);
        entity.setHotelId(hotelId);
        return this.modelMapper.map(this.hotelRepository.save(entity), HotelDto.class);
    }

    @Override
    public List<HotelDto> getHotels() {
        var hotels = this.hotelRepository.findAll();
        return hotels.stream().map(p -> this.modelMapper.map(p, HotelDto.class)).toList();
        
    }

    @Override
    public HotelDto getHotel(String hotelId) {
        var hotel = this.hotelRepository.findById(hotelId)
        .orElseThrow(() -> new ResourceNotFoundException("Hotel", "hotelId", hotelId));
        return this.modelMapper.map(hotel, HotelDto.class);


    }

    @Override
    public HotelDto updateHotel(String hotelId, HotelDto hotel) {
        var entity = this.hotelRepository.findById(hotelId)
        .orElseThrow(() -> new ResourceNotFoundException("Hotel", hotelId, hotelId));
        entity.setAbout(hotel.getAbout());
        entity.setLocation(hotel.getLocation());
        entity.setName(hotel.getName());
        var updatedHotel = this.hotelRepository.save(entity);
        return this.modelMapper.map(updatedHotel, HotelDto.class);
        
    }

    @Override
    public void deleteHotel(String hotelId) {
        var entity = this.hotelRepository.findById(hotelId)
        .orElseThrow(() -> new ResourceNotFoundException("Hotel", hotelId, hotelId));
        this.hotelRepository.delete(entity);
        
    }

}
