package com.example.moviereminder.data.remote.response;

import com.example.moviereminder.data.remote.dtos.MovieDTO;

import java.util.List;

public class MovieResponse {
    private int page;

    private List<MovieDTO> results;

    private int totalPages;

    public List<MovieDTO> getResults() {
        return results;
    }

    public int getPage() {
        return page;
    }

    public int getTotalPages() {
        return totalPages;
    }
}
