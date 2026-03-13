package com.klu.fsad.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.fsad.exam.model.Hotel;
import com.klu.fsad.exam.service.HotelService;

@RestController
@RequestMapping("/hotel")
public class HotelController 
{
    @Autowired
    private HotelService hotelService;

    @PostMapping("/add")
    public Hotel addHotel(@RequestBody Hotel hotel)
    {
        return hotelService.addHotel(hotel);
    }

    @PutMapping("/update")
    public Hotel updateHotel(@RequestBody Hotel hotel)
    {
        return hotelService.updateHotel(hotel);
    }
}