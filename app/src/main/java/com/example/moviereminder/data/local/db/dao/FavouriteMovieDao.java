package com.example.moviereminder.data.local.db.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.moviereminder.data.local.db.entity.FavouriteMovieEntity;

import java.util.List;

import io.reactivex.Completable;
import io.reactivex.Single;

@Dao
public interface FavouriteMovieDao {
    @Query("SELECT id FROM favourite_movies")
    Single<List<Integer>> getAllFavoriteMovieIds();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertFavorite(FavouriteMovieEntity movie);

    @Query("DELETE FROM favourite_movies WHERE id = :id")
    Completable deleteFavoriteById(int id);

}
