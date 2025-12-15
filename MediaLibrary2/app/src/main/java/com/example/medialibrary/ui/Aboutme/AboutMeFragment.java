package com.example.medialibrary.ui.Aboutme;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.medialibrary.WebViewActivity;
import com.example.medialibrary.databinding.FragmentAboutMeBinding;

public class AboutMeFragment extends Fragment {

    private FragmentAboutMeBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        AboutMeViewModel aboutMeViewModel =
                new ViewModelProvider(this).get(AboutMeViewModel.class);

        binding = FragmentAboutMeBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        final TextView textView = binding.textAboutMe;
        aboutMeViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);

        binding.textAboutMe.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), WebViewActivity.class);
            intent.putExtra("url", "https://www.linkedin.com/in/ethan-gilles-9b703322b/");
            startActivity(intent);
        });

        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}