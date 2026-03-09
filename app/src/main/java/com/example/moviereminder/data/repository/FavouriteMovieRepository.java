package com.example.moviereminder.data.repository;

import com.example.moviereminder.data.local.db.dao.FavouriteMovieDao;
import com.example.moviereminder.data.local.db.entity.FavouriteMovieEntity;

import java.util.List;

import javax.inject.Inject;
import javax.inject.Singleton;

import io.reactivex.Completable;
import io.reactivex.Single;

@Singleton
public class FavouriteMovieRepository {
    private final FavouriteMovieDao favouriteMovieDao;

    @Inject
    public FavouriteMovieRepository(FavouriteMovieDao favouriteMovieDao) {
        this.favouriteMovieDao = favouriteMovieDao;
    }

    public Single<List<Integer>> getFavouriteMovieIds(){
        return favouriteMovieDao.getAllFavoriteMovieIds();
    }

    public Completable addFavourite(int movieId){
        return favouriteMovieDao.insertFavorite(new FavouriteMovieEntity(movieId));
    }

    public Completable removeFavourite(int movieId){
        return favouriteMovieDao.deleteFavoriteById(movieId);
    }
}
