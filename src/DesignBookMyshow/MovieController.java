package DesignBookMyshow;

import DesignBookMyshow.Enums.City;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MovieController {

    Map<City, List<Movie>> cityAndMovies;
    List<Movie> allMovies;

    MovieController() {
        cityAndMovies = new HashMap<>();
        allMovies = new ArrayList<>();
    }

    void addMovie(Movie movie, City city) {
        allMovies.add(movie);
        List<Movie> movies = cityAndMovies.getOrDefault(city, new ArrayList<>());
        movies.add(movie);
        cityAndMovies.put(city, movies);
    }

    Movie getMovieByName(String movieName) {
        for (Movie movie : allMovies) {
            if ((movie.getMovieName()).equals(movieName)) {
                return movie;
            }
        }
        return null;
    }

    List<Movie> getMoviesByCity(City city) {
        return cityAndMovies.get(city);
    }

    //REMOVE movie from a particular city, make use of cityVsMovies map

    //UPDATE movie of a particular city, make use of cityVsMovies map

    //CRUD operation based on Movie ID, make use of allMovies list

}
