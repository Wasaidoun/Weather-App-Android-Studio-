package com.example.assignmenttwoweatherapi.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.example.assignmenttwoweatherapi.R;
import com.example.assignmenttwoweatherapi.databinding.ActivityRegisterBinding;
import com.example.assignmenttwoweatherapi.viewmodel.RegisterViewModel;
import com.google.firebase.auth.FirebaseAuth;

public class Register extends AppCompatActivity {

    ActivityRegisterBinding binding; //Variable for binding
    RegisterViewModel viewModel; //Variable for view model

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRegisterBinding.inflate(getLayoutInflater()); //Inflate layout
        setContentView(binding.getRoot()); //Set content view
        binding.textLogin.setText(Html.fromHtml(getString(R.string.login_text))); //Set text of loginText using html to do underline
        viewModel = new ViewModelProvider(this).get(RegisterViewModel.class); //Set up view modelt

        //Observe result data in order to see if user successfully registered
        viewModel.getResult().observe(this, result -> {
            //Check if result is Success
            if(result.equals("Success")){
                binding.loadingSpinner.setVisibility(View.GONE); //Remove loading icon from view
                binding.errorsRegister.setVisibility(View.GONE); //Remove errors from view
                FirebaseAuth.getInstance().signOut(); //Sign out of firebase to prevent user from skipping login screen
                Intent intObj = new Intent(getApplicationContext(), Login.class); //Set up intent object
                startActivity(intObj); //Start activity with intent object
                finish(); //finish activity
            }else {
                binding.loadingSpinner.setVisibility(View.GONE); //Remove loading icon from view
                binding.errorsRegister.setVisibility(View.VISIBLE); //Show errors text view in view
                binding.errorsRegister.setText(result); //Set text to errors returned in result

            }
        });
        //Setup on click listener to send user to login activity
        binding.textLogin.setOnClickListener(view -> {
            Intent intObj = new Intent(getApplicationContext(), Login.class); //Setup intent object
            startActivity(intObj); //Start Activity
        });

        //Setup on click listener to send register information
        binding.btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                binding.loadingSpinner.setVisibility(View.VISIBLE); //Show loading icon
                viewModel.registerCaller(binding.getREmail.getText().toString(), binding.getRPassword.getText().toString()); //Call register caller method in view model
            }
        });
    }
}