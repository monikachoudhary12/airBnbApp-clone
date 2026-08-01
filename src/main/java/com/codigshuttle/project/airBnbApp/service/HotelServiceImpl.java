package com.codigshuttle.project.airBnbApp.service;

import com.codigshuttle.project.airBnbApp.dto.HotelDto;
import com.codigshuttle.project.airBnbApp.entity.Hotel;
import com.codigshuttle.project.airBnbApp.entity.Room;
import com.codigshuttle.project.airBnbApp.exception.ResourceNotFoundException;
import com.codigshuttle.project.airBnbApp.repository.HotelRepository;
import com.codigshuttle.project.airBnbApp.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class HotelServiceImpl implements  HotelService {


    private  final HotelRepository hotelRepository;
    private  final ModelMapper modelMapper;
    private  final InventoryService inventoryService;
    private  final RoomRepository roomRepository;

    @Override
    public HotelDto createNewHotel(HotelDto hotelDto) {
        log.info("creating  a new hotel with name: {}", hotelDto.getName());
        Hotel hotel= modelMapper.map(hotelDto, Hotel.class);
        hotel.setActive(false);
        hotel= hotelRepository.save(hotel);
        log.info("created a new hotel with ID:{}", hotelDto.getId());

        return modelMapper.map(hotel,HotelDto.class);
    }

    @Override
    public HotelDto getHotelById(Long id) {
        log.info("getting the hotel with id:{}", id);
        Hotel hotel = hotelRepository
                .findById(id)
                .orElseThrow(()->new ResourceNotFoundException("hotel not found with ID:"+id));

        return modelMapper.map(hotel,HotelDto.class);

    }

    @Override
    public HotelDto updateHotelById(Long id, HotelDto hotelDto) {
        log.info("updateHotel with id: {}",id);
        Hotel hotel=hotelRepository
                .findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Hotel not found with id:"+id));
        modelMapper.map(hotelDto, hotel);
        hotel.setId(id);
        hotel = hotelRepository.save(hotel);
        return modelMapper.map(hotel, HotelDto.class);
    }

    @Override
    @Transactional
  public void deletHotelById(Long id) {
//        boolean exists=hotelRepository.existsById(id);
//        if(!exists) throw  new ResourceNotFoundException("hotel not found with id:"+id);
//        hotelRepository.deleteById(id);
        Hotel hotel = hotelRepository
                .findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("hotel not found with id:"+id));

        for(Room room: hotel.getRooms()){
            inventoryService.deleteAllInventories(room);
            roomRepository.deleteById(room.getId());
        }
        hotelRepository.deleteById(id);
    }

    @Override
    @Transactional
    public  void   activateHotel(Long hotelId){
        log.info("Activating the hotel with ID:{}", hotelId);
        Hotel hotel= hotelRepository
                .findById(hotelId)
                .orElseThrow(() -> new ResourceNotFoundException("hotel not found with id:"+hotelId));
        hotel.setActive(true);

        for(Room room:hotel.getRooms()){
            inventoryService.initializeRoomForAYear(room);
        }

    }

}
