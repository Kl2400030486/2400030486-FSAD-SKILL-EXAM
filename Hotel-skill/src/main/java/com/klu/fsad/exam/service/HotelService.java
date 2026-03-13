package com.klu.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.fsad.exam.model.Hotel;
import com.klu.fsad.exam.repository.HotelRepo;

@Service
public class HotelService 
{
    @Autowired
    private HotelRepo hotelRepository;

    public Hotel addHotel(Hotel hotel)
    {
        return hotelRepository.save(hotel);
    }

    public Hotel updateHotel(Hotel hotel)
    {
        return hotelRepository.save(hotel);
    }
}