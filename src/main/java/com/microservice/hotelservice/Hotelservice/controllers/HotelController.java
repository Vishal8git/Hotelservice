package com.microservice.hotelservice.Hotelservice.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.microservice.hotelservice.Hotelservice.dtos.HotelDto;
import com.microservice.hotelservice.Hotelservice.services.implementations.HotelService;

@RestController
@RequestMapping("api/hotels")
public class HotelController {

    @Autowired
    private HotelService hotelService;

    @PostMapping()
    public ResponseEntity<HotelDto> createUser(@RequestBody HotelDto hotel){
        var createdHotel = this.hotelService.create(hotel);
        return new ResponseEntity<>(createdHotel, HttpStatus.CREATED);
    }

    @GetMapping()
    public ResponseEntity<List<HotelDto>> getHotels() {
        var hotels = this.hotelService.getHotels();
        return new ResponseEntity<>(hotels, HttpStatus.OK);
    }

    @GetMapping("/{hotelId}")
    public ResponseEntity<HotelDto> getHotel(@PathVariable String hotelId) {
        var hotel = this.hotelService.getHotel(hotelId);
        return new ResponseEntity<>(hotel, HttpStatus.OK);
    }

    @PutMapping("/{hotelId}")
    public ResponseEntity<HotelDto> updateUser(@PathVariable String hotelId, @RequestBody HotelDto entity) {
        var updatedHotel = this.hotelService.updateHotel(hotelId, entity);
        return new ResponseEntity<>(updatedHotel, HttpStatus.OK);
    }

    @DeleteMapping("/{hotelId}")
    public ResponseEntity<Boolean> deleteHotel(@PathVariable String hotelId){
        this.hotelService.deleteHotel(hotelId);
        return new ResponseEntity<>(true, HttpStatus.OK);
    }

}
