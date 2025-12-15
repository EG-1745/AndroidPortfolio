package com.example.medialibrary.ui.SciFi;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class ScifiNameGenViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public ScifiNameGenViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("This is scifi name gen fragment");
    }

    public LiveData<String> getText() {
        return mText;
    }
}