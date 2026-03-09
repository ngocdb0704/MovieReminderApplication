package com.example.moviereminder.data.remote;

import static com.example.moviereminder.utils.Constants.TMDB_API_KEY;

import androidx.annotation.NonNull;

import java.io.IOException;

import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

public class AuthInterceptor implements Interceptor {

    @NonNull
    @Override
    public Response intercept(@NonNull Chain chain) throws IOException {
        Request originalRequest = chain.request();
        HttpUrl originalUrl = originalRequest.url();

        HttpUrl url = originalUrl.newBuilder()
                .addQueryParameter("api_key", TMDB_API_KEY)
                .build();

        Request newRequest = originalRequest.newBuilder()
                .url(url)
                .build();

        return chain.proceed(newRequest);
    }
}
