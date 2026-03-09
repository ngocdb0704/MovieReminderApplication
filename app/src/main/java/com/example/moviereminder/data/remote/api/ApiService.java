package com.example.moviereminder.data.remote.api;

import com.example.moviereminder.data.remote.response.MovieResponse;

import io.reactivex.Single;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface ApiService {
    @GET("movie/{category}")
    Single<MovieResponse> getMoviesByCategory(@Path("category") String category, @Query("page") int page);
}
