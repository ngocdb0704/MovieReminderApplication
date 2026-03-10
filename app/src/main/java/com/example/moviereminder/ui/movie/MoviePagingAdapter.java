package com.example.moviereminder.ui.movie;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.paging.PagingDataAdapter;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.example.moviereminder.data.remote.dtos.MovieDTO;
import com.example.moviereminder.databinding.ItemMovieBinding;

public class MoviePagingAdapter extends PagingDataAdapter<MovieDTO, MoviePagingAdapter.MovieViewHolder> {

    public MoviePagingAdapter(){
        super(DIFF_CALLBACK);
    }

    @NonNull
    @Override
    public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemMovieBinding binding = ItemMovieBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false
        );
        return new MovieViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
        MovieDTO movieDTO = getItem(position);
        if (movieDTO != null){
            holder.bind(movieDTO);
        }
    }

    private static final DiffUtil.ItemCallback<MovieDTO> DIFF_CALLBACK =
            new DiffUtil.ItemCallback<MovieDTO>() {
                @Override
                public boolean areItemsTheSame(@NonNull MovieDTO oldItem, @NonNull MovieDTO newItem) {
                    return oldItem.equals(newItem);
                }

                @Override
                public boolean areContentsTheSame(@NonNull MovieDTO oldItem, @NonNull MovieDTO newItem) {
                    return oldItem.equals(newItem);
                }
            };

    public static class MovieViewHolder extends RecyclerView.ViewHolder{

        private final ItemMovieBinding binding;


        public MovieViewHolder(ItemMovieBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(MovieDTO movieDTO){
            binding.setMovie(movieDTO);
            binding.executePendingBindings();
        }
    }
}
