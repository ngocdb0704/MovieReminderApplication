package com.example.moviereminder.data.repository;

import androidx.paging.Pager;
import androidx.paging.PagingConfig;
import androidx.paging.PagingData;
import androidx.paging.PagingDataTransforms;
import androidx.paging.rxjava2.PagingRx;

import com.example.moviereminder.data.remote.MoviePagingSource;
import com.example.moviereminder.data.remote.api.ApiService;
import com.example.moviereminder.data.remote.dtos.MovieDTO;

import javax.inject.Inject;
import javax.inject.Singleton;

import io.reactivex.Flowable;

@Singleton
public class MovieRepository {

    private static final int DEFAULT_INITIAL_PAGE = 3;
    private final ApiService apiService;
    private final FavouriteMovieRepository favouriteMovieRepository;

    @Inject
    public MovieRepository(ApiService apiService, FavouriteMovieRepository favouriteMovieRepository) {
        this.apiService = apiService;
        this.favouriteMovieRepository = favouriteMovieRepository;
    }

    public Flowable<PagingData<MovieDTO>> getPagingMovies(String category,
                                                          int minRating,
                                                          int minReleaseYear,
                                                          String sortBy){
        Pager<Integer, MovieDTO> pager = new Pager<>(
                new PagingConfig(
                        20,
                        10,
                        true,
                        20* DEFAULT_INITIAL_PAGE
                ),
                () -> new MoviePagingSource(apiService, favouriteMovieRepository, category, sortBy)
        );

        return PagingRx.getFlowable(pager)
                .map(pagingData -> PagingDataTransforms.filter(
                        pagingData,
                        Runnable::run,
                        movieDTO -> isMovieMatchFilter(movieDTO, minRating, minReleaseYear)
                ));
    }

    private boolean isMovieMatchFilter(MovieDTO movieDTO, int minRating, int minReleaseYear){
        boolean matchRating = movieDTO.getVoteAverage() >= minRating;
        boolean matchReleaseYear = true;

        String releaseDate = movieDTO.getReleaseDate();
        if (releaseDate != null && releaseDate.length() >= 4){
            try{
                int year = Integer.parseInt(releaseDate.substring(0, 4));
                matchReleaseYear = year >= minReleaseYear;
            } catch (NumberFormatException e){
                matchReleaseYear = false;
            }
        } else {
            matchReleaseYear = (minReleaseYear <= 0);
        }
        return matchRating && matchReleaseYear;
    }
}
