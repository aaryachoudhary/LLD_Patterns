package DesignBookMyshow;

import DesignBookMyshow.Enums.City;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TheatreController {
    Map<City, List<Theatre>> cityAndTheatre;
    List<Theatre> allTheatre;

    TheatreController() {
        cityAndTheatre = new HashMap<>();
        allTheatre = new ArrayList<>();
    }

    void addTheatre(Theatre theatre, City city) {
        allTheatre.add(theatre);
        List<Theatre> theatres = cityAndTheatre.getOrDefault(city, new ArrayList<>());
        theatres.add(theatre);
        cityAndTheatre.put(city, theatres);
    }

    Map<Theatre, List<Show>> getAllShow(Movie movie, City city) {
        //get all theatres of this city
        Map<Theatre, List<Show>> theatreAndShows = new HashMap<>();
        List<Theatre> theatres = cityAndTheatre.get(city);
        //filter the theatres that run this movie
        for(Theatre theatre : allTheatre) {
            List<Show> givenMovieShows = new ArrayList<>();
            List<Show> shows = theatre.getShows();
            for (Show show : shows) {
                if(show.movie.getMovieId() == movie.getMovieId()) {
                    givenMovieShows.add(show);
                }
            }
            if(!givenMovieShows.isEmpty()) {
                theatreAndShows.put(theatre, givenMovieShows);
            }
        }
        return theatreAndShows;
    }
}
