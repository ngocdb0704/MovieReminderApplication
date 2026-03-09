package com.example.moviereminder.data.remote;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.paging.PagingState;
import androidx.paging.rxjava2.RxPagingSource;

import com.example.moviereminder.data.remote.api.ApiService;
import com.example.moviereminder.data.remote.dtos.MovieDTO;
import com.example.moviereminder.data.remote.response.MovieResponse;
import com.example.moviereminder.data.repository.FavouriteMovieRepository;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;

public class MoviePagingSource extends RxPagingSource<Integer, MovieDTO> {
    private final ApiService apiService;

    private final FavouriteMovieRepository favouriteMovieRepository;
    private final String category;
    private final String sortBy;

    public MoviePagingSource(ApiService apiService, FavouriteMovieRepository favouriteMovieRepository, String category, String sortBy) {
        this.apiService = apiService;
        this.favouriteMovieRepository = favouriteMovieRepository;
        this.category = category;
        this.sortBy = sortBy;
    }

    @NonNull
    @Override
    public Single<LoadResult<Integer, MovieDTO>> loadSingle(@NonNull LoadParams<Integer> loadParams) {
        int page = loadParams.getKey() != null ? loadParams.getKey() : 1;

        Single<MovieResponse> apiMovieSingle = apiService.getMoviesByCategory(category, page);
        Single<List<Integer>> favouriteIdsSingle = favouriteMovieRepository.getFavouriteMovieIds();

        return Single.zip(
                apiMovieSingle,
                favouriteIdsSingle,
                (movieResponse, favouriteIdsList) ->{
                    Set<Integer> favouriteIdsSet = new HashSet<>(favouriteIdsList);
                    List<MovieDTO> movies = movieResponse.getResults();
                    for(MovieDTO movie : movies){
                        movie.setIsFavourite(favouriteIdsSet.contains(movie.getId()));
                    }
                    return movieResponse;
                }
        ).subscribeOn(Schedulers.io())
                .map(movieResponse -> toLoadResult(movieResponse, page))
                .onErrorReturn(LoadResult.Error::new);
    }

    private LoadResult<Integer, MovieDTO> toLoadResult(MovieResponse response, int page){
        List<MovieDTO> movies = response.getResults();
        if(sortBy.equals("rating")) movies.sort(Comparator.comparingDouble(MovieDTO::getVoteAverage));
        else if (sortBy.equals("release_date")) movies.sort(Comparator.comparing(MovieDTO::getReleaseDate).reversed());
        return new LoadResult.Page<>(
                movies,
                page == 1 ? null : page - 1,
                page == response.getTotalPages() ? null : page + 1
        );
    }

    @Nullable
    @Override
    public Integer getRefreshKey(@NonNull PagingState<Integer, MovieDTO> pagingState) {
        return null;
    }
}
