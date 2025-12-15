package com.example.medialibrary.ui.guessnumba;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.example.medialibrary.R;
import com.example.medialibrary.databinding.FragmentGuessNumbaBinding;

public class GuessNumbaFragment extends Fragment {

    private FragmentGuessNumbaBinding binding;
    private GuessNumbaViewModel viewModel;
    private Animation spin;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentGuessNumbaBinding.inflate(inflater, container, false);
        viewModel = new ViewModelProvider(this).get(GuessNumbaViewModel.class);

        spin = AnimationUtils.loadAnimation(getContext(), R.anim.spin);

        setupGameModeSelection();
        setupUserGuessing();
        setupComputerGuessing();
        setupNewGameButton();

        observeViewModel();

        return binding.getRoot();
    }

    private void setupGameModeSelection() {
        binding.gameModeGroup.setOnCheckedChangeListener((group, checkedId) -> {
            viewModel.startNewGame();
            if (checkedId == binding.userGuessesMode.getId()) {
                binding.userGuessLayout.setVisibility(View.VISIBLE);
                binding.computerGuessLayout.setVisibility(View.GONE);
                binding.userGuessHighScore.setVisibility(View.VISIBLE);
                binding.computerGuessHighScore.setVisibility(View.GONE);
            } else if (checkedId == binding.computerGuessesMode.getId()) {
                binding.computerGuessLayout.setVisibility(View.VISIBLE);
                binding.userGuessLayout.setVisibility(View.GONE);
                binding.userGuessHighScore.setVisibility(View.GONE);
                binding.computerGuessHighScore.setVisibility(View.VISIBLE);
                binding.startComputerGuessButton.setEnabled(true);
                binding.higherButton.setEnabled(false);
                binding.lowerButton.setEnabled(false);
                binding.correctButton.setEnabled(false);
            }
        });
    }

    private void setupUserGuessing() {
        binding.submitGuessButton.setOnClickListener(v -> {
            v.startAnimation(spin);
            try {
                int guess = Integer.parseInt(binding.userGuessInput.getText().toString());
                viewModel.handleUserGuess(guess);
            } catch (NumberFormatException e) {
                binding.userGuessFeedback.setText("Invalid input.");
            }
        });
    }

    private void setupComputerGuessing() {
        binding.startComputerGuessButton.setOnClickListener(v -> {
            v.startAnimation(spin);
            viewModel.startComputerGuess();
            binding.startComputerGuessButton.setEnabled(false);
        });
        binding.higherButton.setOnClickListener(v -> {
            v.startAnimation(spin);
            viewModel.handleComputerGuess("higher");
        });
        binding.lowerButton.setOnClickListener(v -> {
            v.startAnimation(spin);
            viewModel.handleComputerGuess("lower");
        });
        binding.correctButton.setOnClickListener(v -> {
            v.startAnimation(spin);
            viewModel.handleComputerGuess("correct");
        });
    }

    private void setupNewGameButton() {
        binding.newGameButton.setOnClickListener(v -> {
            v.startAnimation(spin);
            viewModel.startNewGame();
            binding.userGuessInput.setText("");
            if(binding.computerGuessesMode.isChecked()){
                binding.startComputerGuessButton.setEnabled(true);
            }
        });
    }

    private void observeViewModel() {
        viewModel.getUserGuessFeedback().observe(getViewLifecycleOwner(), feedback -> binding.userGuessFeedback.setText(feedback));
        viewModel.getComputerGuessText().observe(getViewLifecycleOwner(), text -> {
            binding.computerGuessText.setText(text);
            boolean hasGuess = text != null && text.contains("?");
            binding.higherButton.setEnabled(hasGuess);
            binding.lowerButton.setEnabled(hasGuess);
            binding.correctButton.setEnabled(hasGuess);
        });

        viewModel.getIsUserGuessCorrect().observe(getViewLifecycleOwner(), isCorrect -> {
            binding.submitGuessButton.setEnabled(!isCorrect);
        });

        viewModel.getIsComputerGuessCorrect().observe(getViewLifecycleOwner(), isCorrect -> {
            if (isCorrect) {
                binding.higherButton.setEnabled(false);
                binding.lowerButton.setEnabled(false);
                binding.correctButton.setEnabled(false);
                binding.startComputerGuessButton.setEnabled(false);
            }
        });

        viewModel.getUserGuessHighScore().observe(getViewLifecycleOwner(), highScore -> {
            if (highScore > 0) {
                binding.userGuessHighScore.setText("High Score (Fewest Guesses): " + highScore);
            }
        });

        viewModel.getComputerGuessHighScore().observe(getViewLifecycleOwner(), highScore -> {
            if (highScore > 0) {
                binding.computerGuessHighScore.setText("High Score (Most Guesses): " + highScore);
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}