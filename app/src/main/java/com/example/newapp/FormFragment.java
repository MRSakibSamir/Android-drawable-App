package com.example.newapp;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class FormFragment extends Fragment {

    EditText userName, userPass;
    Button btnSubmit;

    @SuppressLint("MissingInflatedId")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_form, container, false);

        // Initialize views
        userName = view.findViewById(R.id.nameInput);
        userPass = view.findViewById(R.id.passwordInput);
        btnSubmit = view.findViewById(R.id.submitButton);

        // Set click listener
        btnSubmit.setOnClickListener(v -> {
            String name = userName.getText().toString().trim();
            String pass = userPass.getText().toString().trim();

            // Simple validation
            if (name.isEmpty()) {
                userName.setError("Enter your name");
            } else if (pass.isEmpty()) {
                userPass.setError("Enter your password");
            } else {
                Toast.makeText(getContext(), "Name: " + name + "\nPassword: " + pass, Toast.LENGTH_SHORT).show();
                // You can add navigation or other actions here
            }
        });

        return view; // Don't forget to return the view
    }

    // Fragment parameters
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";
    private String mParam1;
    private String mParam2;

    public FormFragment() {
        // Required empty public constructor
    }

    public static FormFragment newInstance(String param1, String param2) {
        FormFragment fragment = new FormFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }
}
