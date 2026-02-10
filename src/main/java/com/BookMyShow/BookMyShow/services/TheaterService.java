package com.BookMyShow.BookMyShow.services;

import com.BookMyShow.BookMyShow.dto.TheaterDto;
import com.BookMyShow.BookMyShow.exception.ResourceNotFoundException;
import com.BookMyShow.BookMyShow.model.Theater;
import com.BookMyShow.BookMyShow.respository.TheaterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service    
public class TheaterService {

    @Autowired
    private TheaterRepository theaterRepository;

    public TheaterDto createTheater (TheaterDto theaterDto) {
        Theater theater = mapToEntity(theaterDto);
        Theater savedTheater = theaterRepository.save(theater);
        return mapToDto(savedTheater);

    }

    private TheaterDto getTheaterById(Long id) {
        Theater theater = theaterRepository.findById(id).
                orElseThrow(() -> new ResourceNotFoundException("Theater not found with id"+ id));
        return mapToDto(theater);
    }

    private List<TheaterDto> getAllTheater(Long id) {
        List<Theater> theaters = theaterRepository.findAll();
        return theaters.stream()
                .map(this :: mapToDto)
                .collect(Collectors.toList());
    }

    private List<TheaterDto> getAllTheaterByCity(String city) {
        List<Theater> theaters = theaterRepository.findByCity(city);
        return theaters.stream()
                .map(this :: mapToDto)
                .collect(Collectors.toList());
    }

    // update theater
    // delete theater

    private TheaterDto mapToDto(Theater theater) {
        TheaterDto theaterDto = new TheaterDto();
        theaterDto.setId(theater.getId());
        theaterDto.setName(theater.getName());
        theaterDto.setAddress(theater.getAddress());
        theaterDto.setCity(theater.getCity());
        theaterDto.setCountry(theater.getCountry());
        theaterDto.setTotalScreens(theater.getTotalScreen());
        return theaterDto;
    }

    private Theater mapToEntity(TheaterDto theaterDto) {
        Theater theater = new Theater();
        theater.setName(theaterDto.getName());
        theater.setAddress(theaterDto.getAddress());
        theater.setCity(theaterDto.getCity());
        theater.setCountry(theaterDto.getCountry());
        theater.setTotalScreen(theaterDto.getTotalScreens());
        return theater;

    }
}
