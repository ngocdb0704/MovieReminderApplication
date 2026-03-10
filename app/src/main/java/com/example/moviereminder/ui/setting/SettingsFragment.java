package com.example.moviereminder.ui.setting;

import static com.example.moviereminder.utils.Constants.PREF_KEY_MIN_RATING;
import static com.example.moviereminder.utils.Constants.PREF_KEY_MIN_RELEASE_YEAR;
import static com.example.moviereminder.utils.Constants.PREF_NAME;

import android.app.AlertDialog;
import android.os.Build;
import android.os.Bundle;
import android.text.InputType;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.SeekBar;

import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;

import com.example.moviereminder.R;
import com.example.moviereminder.data.local.pref.PreferenceManager;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class SettingsFragment extends PreferenceFragmentCompat {

    @Inject
    PreferenceManager preferenceManager;
    @Override
    public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
        getPreferenceManager().setSharedPreferencesName(PREF_NAME);

        setPreferencesFromResource(R.xml.root_preferences, rootKey);

        Preference ratingPref = findPreference(PREF_KEY_MIN_RATING);
        if (ratingPref != null){
            ratingPref.setSummary(String.valueOf(preferenceManager.getMinRate()));

            ratingPref.setOnPreferenceClickListener( preference -> {
                showSeekBarDialog(ratingPref);
                return true;
            });
        }

        Preference releaseYearPref = findPreference(PREF_KEY_MIN_RELEASE_YEAR);
        if(releaseYearPref != null){
            releaseYearPref.setSummary(String.valueOf(preferenceManager.getMinReleaseYear()));

            releaseYearPref.setOnPreferenceClickListener(preference -> {
                showYearEditTextDialog(releaseYearPref);
                return true;
            });
        }
    }

    private void showYearEditTextDialog(Preference releaseYearPref){
        final EditText editText = new EditText(requireContext());
        editText.setText(String.valueOf(preferenceManager.getMinReleaseYear()));
        editText.setInputType(InputType.TYPE_CLASS_NUMBER);

        FrameLayout container = new FrameLayout(requireContext());
        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        params.setMargins(50, 50, 50, 50);
        editText.setLayoutParams(params);
        container.addView(editText);

        new AlertDialog.Builder(requireContext())
                .setTitle("From Release year")
                .setView(container)
                .setPositiveButton("Ok", (dialog, which) -> {
                    String newValue = String.valueOf(editText.getText());
                    preferenceManager.setMinReleaseYear(Integer.parseInt(newValue));

                    releaseYearPref.setSummary(newValue);
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showSeekBarDialog(Preference ratingPref){
        final SeekBar seekBar = new SeekBar(requireContext());
        seekBar.setMax(10);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            seekBar.setMin(0);
        }
        seekBar.setProgress(preferenceManager.getMinRate());

        FrameLayout container = new FrameLayout(requireContext());
        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        params.setMargins(50, 50, 50, 50);
        seekBar.setLayoutParams(params);
        container.addView(seekBar);

        new AlertDialog.Builder(requireContext())
                .setTitle("Movie with rating from")
                .setView(container)
                .setPositiveButton("Yes", ((dialog, which) ->{
                    int newValue = seekBar.getProgress();
                    preferenceManager.setMinRate(newValue);

                    ratingPref.setSummary(String.valueOf(newValue));
                }))
                .setNegativeButton("No", null)
                .show();
    }
}