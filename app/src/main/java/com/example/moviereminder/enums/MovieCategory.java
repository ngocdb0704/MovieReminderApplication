package com.example.moviereminder.enums;

public enum MovieCategory {
    POPULAR("popular"),
    TOP_RATED("top_rated"),
    UPCOMING("upcoming"),
    NOW_PLAYING("now_playing");

    private final String value;

    MovieCategory(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
