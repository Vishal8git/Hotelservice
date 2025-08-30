package com.microservice.hotelservice.Hotelservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.microservice.hotelservice.Hotelservice.entities.Hotel;

public interface HotelRepository extends JpaRepository<Hotel, String> {

}
