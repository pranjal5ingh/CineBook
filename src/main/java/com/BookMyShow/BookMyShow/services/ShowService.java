package com.BookMyShow.BookMyShow.services;

import com.BookMyShow.BookMyShow.dto.*;
import com.BookMyShow.BookMyShow.exception.ResourceNotFoundException;
import com.BookMyShow.BookMyShow.model.Movie;
import com.BookMyShow.BookMyShow.model.Screen;
import com.BookMyShow.BookMyShow.model.Show;
import com.BookMyShow.BookMyShow.model.ShowSeat;
import com.BookMyShow.BookMyShow.respository.MovieRepository;
import com.BookMyShow.BookMyShow.respository.ScreenRepository;
import com.BookMyShow.BookMyShow.respository.ShowRepository;
import com.BookMyShow.BookMyShow.respository.ShowSeatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ShowService {

    @Autowired
    private ShowRepository showRepository;
    @Autowired
    private MovieRepository movieRepository;
    @Autowired
    private ScreenRepository screenRepository;
    @Autowired
    private ShowSeatRepository  showSeatRepository;


    public ShowDto createShow(ShowDto showDto) {
        Show show = new Show();
        Movie movie = movieRepository.findById(showDto.getMovie().getMovieId())
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found"));

        Screen screen = screenRepository.findById(showDto.getScreen().getScreenId())
                .orElseThrow(() -> new ResourceNotFoundException("Screen not found"));

        show.setMovie(movie);
        show.setScreen(screen);
        show.setStartTime(showDto.getStartTime());
        show.setEndTime(showDto.getEndTime());

        Show savedShow = showRepository.save(show);

        List<ShowSeat> availableSeats =
                showSeatRepository.findByShowIdAndStatus(savedShow.getId(),"AVAILABLE");

        return mapToShowDto(savedShow, availableSeats);

    }

    public ShowDto getShowById(Long id) {
        Show show = showRepository.findById(id)
                 .orElseThrow(() -> new ResourceNotFoundException("Show not found with id : " + id ));
        List<ShowSeat> availableSeats =
                showSeatRepository.findByShowIdAndStatus(show.getId(),"AVAILABLE");
        return mapToShowDto(show, availableSeats);

    }

    public List<ShowDto> getAllShows() {
        List<Show> shows = showRepository.findAll();

        return shows.stream()
                .map(show -> {
                    List<ShowSeat> availableSeats = showSeatRepository.findByShowIdAndStatus(show.getId(),"AVAILABLE");
                    return mapToShowDto(show, availableSeats);
                })
                .collect(Collectors.toList());
    }
    public List<ShowDto> getShowsByMovie(Long movieId) {
        List<Show> shows = showRepository.findByMovieId(movieId);

        return shows.stream()
                .map(show -> {
                    List<ShowSeat> availableSeats = showSeatRepository.findByShowIdAndStatus(show.getId(),"AVAILABLE");
                    return mapToShowDto(show, availableSeats);
                })
                .collect(Collectors.toList());
    }

    public List<ShowDto> getShowsByScreen(Long screenId) {
        List<Show> shows = showRepository.findByScreenId(screenId);

        return shows.stream()
                .map(show -> {
                    List<ShowSeat> availableSeats = showSeatRepository.findByShowIdAndStatus(show.getId(),"AVAILABLE");
                    return mapToShowDto(show, availableSeats);
                })
                .collect(Collectors.toList());
    }

    public List<ShowDto> getShowsByMovieAndCity(Long movieId, String city) {
        List<Show> shows = showRepository.findByMovie_IdAndScreen_Theater_City(movieId, city);

        return shows.stream()
                .map(show -> {
                    List<ShowSeat> availableSeats = showSeatRepository.findByShowIdAndStatus(show.getId(),"AVAILABLE");
                    return mapToShowDto(show, availableSeats);
                })
                .collect(Collectors.toList());
    }

    public List<ShowDto> getShowsByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        List<Show> shows = showRepository.findByStartTimeBetween(startDate, endDate);

        return shows.stream()
                .map(show -> {
                    List<ShowSeat> availableSeats = showSeatRepository.findByShowIdAndStatus(show.getId(),"AVAILABLE");
                    return mapToShowDto(show, availableSeats);
                })
                .collect(Collectors.toList());
    }


    private ShowDto mapToShowDto(Show show, List<ShowSeat> availableSeats) {
        ShowDto showDto = new ShowDto();
        showDto.setId(show.getId());
        showDto.setStartTime(show.getStartTime());
        showDto.setEndTime(show.getEndTime());

        showDto.setMovie(new MovieDto(
                show.getMovie().getId(),
                show.getMovie().getTitle(),
                show.getMovie().getDescription(),
                show.getMovie().getLanguage(),
                show.getMovie().getGenre(),
                show.getMovie().getDurationMins(),
                show.getMovie().getDirector(),
                show.getMovie().getReleaseDate(),
                show.getMovie().getPosterUrl()
        ));

        TheaterDto theaterDto = new  TheaterDto(
                show.getScreen().getTheater().getId(),
                show.getScreen().getTheater().getName(),
                show.getScreen().getTheater().getAddress(),
                show.getScreen().getTheater().getCity(),
                show.getScreen().getTheater().getCountry(),
                show.getScreen().getTheater().getTotalScreen()
        );

        showDto.setScreen(new ScreenDto(
                show.getScreen().getId(),
                show.getScreen().getName(),
                show.getScreen().getTotalSeats(),
                theaterDto
        ));
        List<ShowSeatDto> seatDtos = availableSeats.stream()
                .map(seat ->{
                    ShowSeatDto seatDto = new ShowSeatDto();
                    seatDto.setId(seat.getId());
                    seatDto.setStatus(seat.getStatus());
                    seatDto.setPrice(seat.getPrice());

                    SeatDto baseSeatDto = new SeatDto();
                    baseSeatDto.setId(seat.getSeat().getId());
                    baseSeatDto.setSeatNo(seat.getSeat().getSeatNumber());
                    baseSeatDto.setSeatType(seat.getSeat().getSeatType());
                    baseSeatDto.setBasePrice(seat.getSeat().getBasePrice());
                    seatDto.setSeat(baseSeatDto);

                    return seatDto;
                })
                .collect(Collectors.toList());

        showDto.setAvilableSeats(seatDtos);
        return showDto;
    }

}
