package com.example.medialibrary.ui.guessnumba;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class GuessNumbaViewModel extends ViewModel {

    private final MutableLiveData<String> userGuessFeedback = new MutableLiveData<>();
    private final MutableLiveData<String> computerGuessText = new MutableLiveData<>();
    private final MutableLiveData<Boolean> isUserGuessCorrect = new MutableLiveData<>();
    private final MutableLiveData<Boolean> isComputerGuessCorrect = new MutableLiveData<>();
    private final MutableLiveData<Integer> userGuessHighScore = new MutableLiveData<>(0);
    private final MutableLiveData<Integer> computerGuessHighScore = new MutableLiveData<>(0);

    private int numberToGuess;
    private int computerMin = 1;
    private int computerMax = 100;
    private int userGuessCount = 0;
    private int computerGuessCount = 0;

    public GuessNumbaViewModel() {
        startNewGame();
    }

    public void startNewGame() {
        numberToGuess = new java.util.Random().nextInt(100) + 1;
        computerMin = 1;
        computerMax = 100;
        userGuessCount = 0;
        computerGuessCount = 0;
        userGuessFeedback.setValue("");
        computerGuessText.setValue("");
        isUserGuessCorrect.setValue(false);
        isComputerGuessCorrect.setValue(false);
    }

    public void handleUserGuess(int guess) {
        userGuessCount++;
        if (guess < numberToGuess) {
            userGuessFeedback.setValue("Too low!");
        } else if (guess > numberToGuess) {
            userGuessFeedback.setValue("Too high!");
        } else {
            userGuessFeedback.setValue("You got it in " + userGuessCount + " guesses!");
            isUserGuessCorrect.setValue(true);
            if (userGuessHighScore.getValue() == 0 || userGuessCount < userGuessHighScore.getValue()) {
                userGuessHighScore.setValue(userGuessCount);
            }
        }
    }

    public void startComputerGuess() {
        computerGuessCount = 1;
        int guess = (computerMin + computerMax) / 2;
        computerGuessText.setValue("Is your number " + guess + "?");
    }

    public void handleComputerGuess(String feedback) {
        if (computerGuessText.getValue() == null || computerGuessText.getValue().isEmpty() || !computerGuessText.getValue().contains("?")) {
            return; // No guess to handle yet
        }
        String[] parts = computerGuessText.getValue().split(" ");
        int lastGuess;
        try {
            String numberStr = parts[parts.length - 1].replace("?", "");
            lastGuess = Integer.parseInt(numberStr);
        } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
            return; // Not a valid guess string
        }

        if (feedback.equals("higher")) {
            computerMin = lastGuess + 1;
        } else if (feedback.equals("lower")) {
            computerMax = lastGuess - 1;
        } else if (feedback.equals("correct")) {
            computerGuessText.setValue("I guessed it in " + computerGuessCount + " guesses!");
            isComputerGuessCorrect.setValue(true);
            if (computerGuessCount > computerGuessHighScore.getValue()) {
                computerGuessHighScore.setValue(computerGuessCount);
            }
            return;
        }

        if (computerMin > computerMax) {
            computerGuessText.setValue("You must have made a mistake!");
            isComputerGuessCorrect.setValue(true);
            return;
        }

        computerGuessCount++;
        int guess = (computerMin + computerMax) / 2;
        computerGuessText.setValue("Is your number " + guess + "?");
    }

    public LiveData<String> getUserGuessFeedback() {
        return userGuessFeedback;
    }

    public LiveData<String> getComputerGuessText() {
        return computerGuessText;
    }

    public LiveData<Boolean> getIsUserGuessCorrect() {
        return isUserGuessCorrect;
    }

    public LiveData<Boolean> getIsComputerGuessCorrect() {
        return isComputerGuessCorrect;
    }

    public LiveData<Integer> getUserGuessHighScore() {
        return userGuessHighScore;
    }

    public LiveData<Integer> getComputerGuessHighScore() {
        return computerGuessHighScore;
    }
}
