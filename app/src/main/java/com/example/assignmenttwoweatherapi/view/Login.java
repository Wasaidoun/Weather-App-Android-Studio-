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
import com.example.assignmenttwoweatherapi.databinding.ActivityLoginBinding;
import com.example.assignmenttwoweatherapi.viewmodel.LoginViewModel;
import com.google.firebase.auth.FirebaseAuth;

public class Login extends AppCompatActivity {

    ActivityLoginBinding binding; //Variable for binding

    LoginViewModel viewModel; //Variable for view model


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityLoginBinding.inflate(getLayoutInflater()); //Inflates layout
        setContentView(binding.getRoot()); //Sets content view
        binding.textRegister.setText(Html.fromHtml(getString(R.string.register_text))); //Set text of registerText using html to do underline
        FirebaseAuth mAuth = FirebaseAuth.getInstance(); //Gets instance of firebase

        //Check if current user is null and if its null send user to main activity
        if (mAuth.getCurrentUser() != null) {
            Intent intent = new Intent(Login.this, MainActivity.class); //Set up intent object
            startActivity(intent); //Start activity with intent object
            finish(); //finish activity
        }

        viewModel = new ViewModelProvider(this).get(LoginViewModel.class); //Setup view model

        //Observe result in order to send user to activity after login or showing errors
        viewModel.getResult().observe(this, result -> {
            //Check if result is Success
            if(result.equals("Success")){
                binding.loadingSpinnerLogin.setVisibility(View.GONE); //Remove loading icon from view
                binding.errorsLogin.setVisibility(View.GONE); //Remove errors from view
                Intent intObj = new Intent(getApplicationContext(), MainActivity.class); //Set up intent object
                startActivity(intObj); //Start activity with intent object
                finish(); //finish activity
            }else {
                binding.loadingSpinnerLogin.setVisibility(View.GONE); //Remove loading icon from view
                binding.errorsLogin.setVisibility(View.VISIBLE); //Show errors text view in view
                binding.errorsLogin.setText(result); //Set text to errors returned in result
            }
        });

        //Setup on click listener to send user to register activity
        binding.textRegister.setOnClickListener(view -> {
            Intent intObj = new Intent(getApplicationContext(), Register.class); //Setup intent object
            startActivity(intObj); //Start Activity
        });

        //Setup on click listener to send login information
        binding.btnLogin.setOnClickListener(view -> {
            binding.loadingSpinnerLogin.setVisibility(View.VISIBLE); //Show loading icon
            viewModel.loginCaller(binding.getEmail.getText().toString(), binding.getPassword.getText().toString()); //Call login caller method in view model
        });
    }
}