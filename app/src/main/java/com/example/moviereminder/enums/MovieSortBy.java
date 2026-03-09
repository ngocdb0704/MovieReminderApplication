package com.example.moviereminder.enums;

public enum MovieSortBy {
    RATING("rating"),
    RELEASE_YEAR("release_year");

    private final String value;

    MovieSortBy(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
