package com.example.moviereminder.utils;

import static com.example.moviereminder.utils.Constants.TMDB_IMAGE_URL;

import android.widget.ImageView;

import androidx.databinding.BindingAdapter;

import com.bumptech.glide.Glide;
import com.example.moviereminder.R;

public class BindingAdapters {
    @BindingAdapter("imageUrl")
    public static void loadImage(ImageView view, String url){
        if (url != null){
            String fullUrl = TMDB_IMAGE_URL + url;
            Glide.with(view.getContext())
                    .load(fullUrl)
                    .placeholder(R.drawable.placeholder)
                    .error(R.drawable.error)
                    .into(view);
        }
    }
}
