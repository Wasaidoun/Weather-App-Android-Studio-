package com.example.assignmenttwoweatherapi.viewmodel;

import androidx.lifecycle.ViewModel;

import com.google.firebase.auth.FirebaseAuth;

public class LogoutViewModel extends ViewModel {
    private FirebaseAuth auth; //Variable for firebase auth

    //Constructor for view model
    public LogoutViewModel() {
        auth = FirebaseAuth.getInstance();
    }

    //Method for logout
    public void logout() {
        auth.signOut(); //Calls sign out method from firebase auth
    }
}
