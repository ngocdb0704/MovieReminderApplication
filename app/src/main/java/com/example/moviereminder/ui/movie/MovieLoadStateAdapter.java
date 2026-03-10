package com.example.moviereminder.ui.movie;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.paging.LoadState;
import androidx.paging.LoadStateAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.example.moviereminder.databinding.ItemLoadStateBinding;

public class MovieLoadStateAdapter extends LoadStateAdapter<MovieLoadStateAdapter.LoadStateViewHolder> {

    private final View.OnClickListener retryCallback;

    public MovieLoadStateAdapter(View.OnClickListener retryCallback) {
        this.retryCallback = retryCallback;
    }

    @NonNull
    @Override
    public LoadStateViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, @NonNull LoadState loadState) {
        ItemLoadStateBinding binding = ItemLoadStateBinding.inflate(
                LayoutInflater.from(viewGroup.getContext()), viewGroup, false
        );
        return new LoadStateViewHolder(binding, retryCallback);
    }

    @Override
    public void onBindViewHolder(@NonNull LoadStateViewHolder loadStateViewHolder, @NonNull LoadState loadState) {
        loadStateViewHolder.blind(loadState);
    }

    public static class LoadStateViewHolder extends RecyclerView.ViewHolder{

        private final ItemLoadStateBinding binding;
        public LoadStateViewHolder(ItemLoadStateBinding binding, View.OnClickListener retryCallback) {
            super(binding.getRoot());
            this.binding = binding;
            binding.btnRetry.setOnClickListener(retryCallback);
        }

        public void blind(LoadState loadState){
            binding.progressBar.setVisibility(loadState instanceof LoadState.Loading ? View.VISIBLE : View.GONE);
            boolean isError = loadState instanceof LoadState.Error;
            binding.tvError.setVisibility(isError ? View.VISIBLE : View.GONE);
            binding.btnRetry.setVisibility(isError ? View.VISIBLE : View.GONE);
        }
    }
}
