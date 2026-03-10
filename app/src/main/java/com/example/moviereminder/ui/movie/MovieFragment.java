package com.example.moviereminder.ui.movie;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.paging.LoadState;
import androidx.recyclerview.widget.GridLayoutManager;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.example.moviereminder.R;
import com.example.moviereminder.data.local.pref.PreferenceManager;
import com.example.moviereminder.databinding.FragmentMovieBinding;

import java.util.Objects;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;
import io.reactivex.disposables.CompositeDisposable;

@AndroidEntryPoint
public class MovieFragment extends Fragment {

    private FragmentMovieBinding binding;
    private MovieViewModel mViewModel;
    private final CompositeDisposable disposable = new CompositeDisposable();

    @Inject
    PreferenceManager preferenceManager;

    private MoviePagingAdapter moviePagingAdapter;

    public static MovieFragment newInstance() {
        return new MovieFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentMovieBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        moviePagingAdapter = new MoviePagingAdapter();

        setupRecyclerView();
        setupSwipeRefresh();
        setupLoadStateListener();

        mViewModel = new ViewModelProvider(this).get(MovieViewModel.class);

        observePagingData();
    }

    private void setupSwipeRefresh(){
        binding.swipeRefreshLayout.setOnRefreshListener(() ->{
            moviePagingAdapter.refresh();
        });
    }

    private void setupRecyclerView(){
        binding.rvMovies.setLayoutManager(new GridLayoutManager(requireContext(), 2));
        binding.rvMovies.setAdapter(
                moviePagingAdapter.withLoadStateFooter(
                        new MovieLoadStateAdapter(v -> moviePagingAdapter.retry())
                )
        );

        GridLayoutManager layoutManager = (GridLayoutManager) binding.rvMovies.getLayoutManager();
        layoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() {
            @Override
            public int getSpanSize(int position) {
                return (moviePagingAdapter.getItemCount() == position
                        && moviePagingAdapter.getItemCount() > 0) ? 2 : 1;
            }
        });
    }

    private void observePagingData(){
        String category = preferenceManager.getCategory();
        int minRating = preferenceManager.getMinRate();
        int minReleaseYear = preferenceManager.getMinReleaseYear();
        String sortBy = preferenceManager.getSortBy();

        disposable.add(
                mViewModel.getMoviePagingData(category, minRating, minReleaseYear, sortBy)
                        .subscribe( pagingData -> {
                            moviePagingAdapter.submitData(getViewLifecycleOwner().getLifecycle(), pagingData);
                        })
        );
    }

    private void setupLoadStateListener(){
        moviePagingAdapter.addLoadStateListener(loadStates -> {
            boolean isInitialLoading = loadStates.getRefresh() instanceof LoadState.Loading;
            binding.progressBar.setVisibility(
                    isInitialLoading && !binding.swipeRefreshLayout.isRefreshing()
                    ? View.VISIBLE : View.GONE
            );

            if (!(loadStates.getRefresh() instanceof  LoadState.Loading)){
                binding.swipeRefreshLayout.setRefreshing(false);
            }

            LoadState.Error errorState = null;
            if (loadStates.getRefresh() instanceof  LoadState.Error){
                errorState = ((LoadState.Error) loadStates.getRefresh());
            } else if (loadStates.getAppend() instanceof  LoadState.Error){
                errorState = ((LoadState.Error) loadStates.getAppend());
            }

            if (errorState != null){
                Toast.makeText(getContext(),  errorState.getError().getMessage(), Toast.LENGTH_SHORT).show();
                Log.d("paging", Objects.requireNonNull(errorState.getError().getMessage()));
            }

            return null;
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        disposable.clear();
        binding = null;
    }

    @Override
    public void onResume() {
        super.onResume();
        moviePagingAdapter.refresh();
    }
}