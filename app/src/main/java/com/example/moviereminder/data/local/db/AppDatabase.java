package com.example.moviereminder.data.local.db;

import static com.example.moviereminder.utils.Constants.DB_NAME;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.moviereminder.data.local.db.dao.FavouriteMovieDao;
import com.example.moviereminder.data.local.db.entity.FavouriteMovieEntity;

@Database(entities = {FavouriteMovieEntity.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    public abstract FavouriteMovieDao favouriteMovieDao();

    public static volatile AppDatabase INSTANCE;

    public static AppDatabase getInstance(Context context){
        if (INSTANCE == null){
            synchronized (AppDatabase.class){
                if (INSTANCE == null){
                    INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class, DB_NAME
                    ).build();
                }
            }
        }
        return INSTANCE;
    }
}