package com.example.moviereminder.di;

import static com.example.moviereminder.utils.Constants.DB_NAME;
import static com.example.moviereminder.utils.Constants.PREF_NAME;

import android.content.Context;
import android.content.SharedPreferences;

import androidx.room.Room;

import com.example.moviereminder.data.local.db.AppDatabase;
import com.example.moviereminder.data.local.db.dao.FavouriteMovieDao;
import com.example.moviereminder.data.repository.FavouriteMovieRepository;

import javax.inject.Singleton;

import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ApplicationContext;
import dagger.hilt.components.SingletonComponent;

@Module
@InstallIn(SingletonComponent.class)
public class DatabaseModule {

    @Provides
    @Singleton
    public AppDatabase provideDatabase(@ApplicationContext Context context){
        return Room.databaseBuilder(context, AppDatabase.class, DB_NAME).build();
    }

    @Provides
    @Singleton
    public FavouriteMovieDao provideDao(AppDatabase database) {
        return database.favouriteMovieDao();
    }

    @Provides
    @Singleton
    public SharedPreferences provideSharedPreferences(@ApplicationContext Context context){
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

}
