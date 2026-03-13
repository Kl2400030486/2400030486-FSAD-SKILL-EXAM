package com.klu.fsad.exam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.fsad.exam.model.Hotel;

public interface HotelRepo extends JpaRepository<Hotel,Integer>
{

}