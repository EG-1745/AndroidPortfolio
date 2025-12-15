package com.example.medialibrary.ui.Madlib;

import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.medialibrary.R;

public class MadLibsFragment extends Fragment {

    private View Main1, Main2, Main3, Main4, Main5;
    private EditText NameIN, Action1IN, Action2In, Adjective1IN, Adjective2IN, Emotion1IN, Emotion2IN, DateIN;
    private TextView Car, Space, Home;
    private Animation spin;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_mad_libs, container, false);

        spin = AnimationUtils.loadAnimation(getContext(), R.anim.spin);

        // Views
        Main1 = root.findViewById(R.id.Mainlay1);
        Main2 = root.findViewById(R.id.Mainlay2);
        Main3 = root.findViewById(R.id.Mainlay3);
        Main4 = root.findViewById(R.id.Mainlay4);
        Main5 = root.findViewById(R.id.Mainlay5);

        // Buttons
        Button story1 = root.findViewById(R.id.storybutton1);
        Button story2 = root.findViewById(R.id.storybutton2);
        Button story3 = root.findViewById(R.id.storybutton3);
        Button Generatebutton = root.findViewById(R.id.Generatebutton);

        // EditTexts
        NameIN = root.findViewById(R.id.NameIN);
        Action1IN = root.findViewById(R.id.Action1IN);
        Action2In = root.findViewById(R.id.Action2In);
        Adjective1IN = root.findViewById(R.id.Adjective1IN);
        Adjective2IN = root.findViewById(R.id.Adjective2IN);
        Emotion1IN = root.findViewById(R.id.Emotion1IN);
        Emotion2IN = root.findViewById(R.id.Emotion2IN);
        DateIN = root.findViewById(R.id.DateIN);

        // TextViews
        Home = root.findViewById(R.id.HomeStory);
        Car = root.findViewById(R.id.CarStory);
        Space = root.findViewById(R.id.SpaceStory);

        story1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                v.startAnimation(spin);
                Main1.setVisibility(INVISIBLE);
                Main5.setVisibility(VISIBLE);
            }
        });

        story2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                v.startAnimation(spin);
                Main1.setVisibility(INVISIBLE);
                Main3.setVisibility(VISIBLE);
            }
        });

        story3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                v.startAnimation(spin);
                Main1.setVisibility(INVISIBLE);
                Main4.setVisibility(VISIBLE);
            }
        });

        Generatebutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                v.startAnimation(spin);
                // Get all user input as strings
                String name = NameIN.getText().toString();
                String action1 = Action1IN.getText().toString();
                String action2 = Action2In.getText().toString();
                String adjective1 = Adjective1IN.getText().toString();
                String adjective2 = Adjective2IN.getText().toString();
                String emotion1 = Emotion1IN.getText().toString();
                String emotion2 = Emotion2IN.getText().toString();
                String date = DateIN.getText().toString();

                String homeStoryText = name + " was in the kitchen when suddenly they " + action1 + " very " + adjective1 + " in a fit of " + emotion1 + ". After this they went outside where they " + action2 + " very " + adjective2 + " in another fit of " + emotion2 + " they did this on " + date;
                Home.setText(homeStoryText);
                String SpaceStoryText = name + " was orbiting the moon when they  " + action1 + " very " + adjective1 + " in a fit of " + emotion1 + ". After this they went outside on a space walk when suddenly they " + action2 + " very " + adjective2 + " in another fit of " + emotion2 + " they did this on " + date;
                Space.setText(SpaceStoryText);
                String CarStoryText = name + " was driving in their car right after " + action1 + " very " + adjective1 + " in a fit of " + emotion1 + ". Later on the same drive they " + action2 + " very " + adjective2 + " in another fit of " + emotion2 + " they did this on " + date;
                Car.setText(CarStoryText);

                Main2.setVisibility(INVISIBLE);
                Main1.setVisibility(VISIBLE);
            }
        });

        return root;
    }
}
