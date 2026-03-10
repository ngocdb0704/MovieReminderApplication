package com.example.moviereminder.data.local.pref;

import static com.example.moviereminder.utils.Constants.PREF_KEY_CATEGORY;
import static com.example.moviereminder.utils.Constants.PREF_KEY_MIN_RATING;
import static com.example.moviereminder.utils.Constants.PREF_KEY_MIN_RELEASE_YEAR;
import static com.example.moviereminder.utils.Constants.PREF_KEY_SORT_BY;
import static com.example.moviereminder.utils.Constants.PREF_NAME;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.moviereminder.enums.MovieCategory;
import com.example.moviereminder.enums.MovieSortBy;

import javax.inject.Inject;

import dagger.hilt.android.qualifiers.ApplicationContext;

public class PreferenceManager {

    private final SharedPreferences sharedPreferences;

    @Inject
    public PreferenceManager(@ApplicationContext Context context) {
        this.sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void setCategory(String category){
        sharedPreferences.edit().putString(PREF_KEY_CATEGORY, category).apply();
    }

    public String getCategory(){
        return sharedPreferences.getString(PREF_KEY_CATEGORY, MovieCategory.POPULAR.getValue());
    }

    public void setMinRate(int rate){
        sharedPreferences.edit().putInt(PREF_KEY_MIN_RATING, rate).apply();
    }

    public int getMinRate(){
        return sharedPreferences.getInt(PREF_KEY_MIN_RATING, 0);
    }

    public void setMinReleaseYear(int year){
        sharedPreferences.edit().putInt(PREF_KEY_MIN_RELEASE_YEAR, year).apply();
    }

    public int getMinReleaseYear(){
        return sharedPreferences.getInt(PREF_KEY_MIN_RELEASE_YEAR, 0);
    }

    public void setSortBy(String key){
        sharedPreferences.edit().putString(PREF_KEY_SORT_BY, key).apply();
    }

    public String getSortBy(){
        return sharedPreferences.getString(PREF_KEY_SORT_BY, MovieSortBy.RATING.getValue());
    }
}
