package com.example.moviereminder.ui.movie;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.paging.PagingData;
import androidx.paging.rxjava2.PagingRx;

import com.example.moviereminder.data.remote.dtos.MovieDTO;
import com.example.moviereminder.data.repository.MovieRepository;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.Flowable;

@HiltViewModel
public class MovieViewModel extends ViewModel {

    private final MovieRepository repository;

    @Inject
    public MovieViewModel(MovieRepository repository) {
        this.repository = repository;
    }

    public Flowable<PagingData<MovieDTO>> getMoviePagingData(String category,
                                                             int minRating,
                                                             int minReleaseYear,
                                                             String sortBy){
        return PagingRx.cachedIn(
                repository.getPagingMovies(category, minRating, minReleaseYear, sortBy),
                ViewModelKt.getViewModelScope(this)
        );
    }

    @Override
    protected void onCleared() {
        super.onCleared();
    }
}