package com.example.cinaeste

import com.example.cinaeste.Movie
import com.example.cinaeste.MovieRepository

class MovieListViewModel {

    fun getFavoriteMovies():List<Movie>{
        return MovieRepository.getFavoriteMovies();
    }

    fun getRecentMovies():List<Movie>{
        return MovieRepository.getRecentMovies();
    }
}