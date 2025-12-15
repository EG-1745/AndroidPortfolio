package com.example.medialibrary.ui.SciFi;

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

public class ScifiNameGenFragment extends Fragment {

    private EditText FName, LName, City, School, SibIN, PetIN;
    private Button button;
    private TextView Para;
    private Animation spin;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_scifi_name_gen, container, false);

        spin = AnimationUtils.loadAnimation(getContext(), R.anim.spin);

        FName = root.findViewById(R.id.FName);
        LName = root.findViewById(R.id.LName);
        City = root.findViewById(R.id.City);
        School = root.findViewById(R.id.School);
        SibIN = root.findViewById(R.id.SibIN);
        PetIN = root.findViewById(R.id.PetIN);
        button = root.findViewById(R.id.button);
        Para = root.findViewById(R.id.Para);

        button.setOnClickListener(v -> {
            v.startAnimation(spin);
            String FirstName = FName.getText().toString();
            String LastName = LName.getText().toString();
            String CityName = City.getText().toString();
            String SchoolName = School.getText().toString();
            String Sibling = SibIN.getText().toString();
            String Pet = PetIN.getText().toString();

            if (FirstName.isEmpty() || LastName.isEmpty() || CityName.isEmpty() || SchoolName.isEmpty() || Sibling.isEmpty() || Pet.isEmpty()) {
                Para.setText("Please fill out all fields.");
                return;
            }

            String p1 = FirstName.substring(0, 3);
            String p2 = LastName.substring(0, 2);
            String p3 = CityName.substring(0, 3);
            String p4 = SchoolName.substring(0, 2);
            String p5 = Sibling.substring(0, 3);
            String p6 = Pet.substring(0, 2);

            String scifiFirstName = p1.toLowerCase() + p2.toLowerCase();
            String scifiLastName = p3.toLowerCase() + p4.toLowerCase();
            String scifiPlanet = p5.toLowerCase() + p6.toLowerCase();

            String paragraph = "Welcome to the future, " +
                    Character.toUpperCase(scifiFirstName.charAt(0)) + scifiFirstName.substring(1) + " " +
                    Character.toUpperCase(scifiLastName.charAt(0)) + scifiLastName.substring(1) +
                    " from planet " + Character.toUpperCase(scifiPlanet.charAt(0)) + scifiPlanet.substring(1) + "!";

            Para.setText(paragraph);
        });

        return root;
    }
}
