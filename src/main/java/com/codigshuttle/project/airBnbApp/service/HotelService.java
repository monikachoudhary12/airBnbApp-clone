package com.codigshuttle.project.airBnbApp.service;

import com.codigshuttle.project.airBnbApp.dto.HotelDto;

public interface HotelService {
    HotelDto createNewHotel(HotelDto hotelDto);

    HotelDto getHotelById(Long id);

    HotelDto updateHotelById(Long id, HotelDto hotelDto);

    void deletHotelById(Long id);

    void activateHotel(Long hotelId);
}
