package com.example.assignmenttwoweatherapi.utils;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class FirebaseAuthHelper {

    private static final FirebaseAuth mAuth = FirebaseAuth.getInstance(); //Variable for firebase auth

    //Method for registering user
    public static void registerUser(String email, String password, AuthCallback callback) {
        //Call create user from firebase
        mAuth.createUserWithEmailAndPassword(email, password).addOnCompleteListener( task ->
        {
            //Check for success
            if(task.isSuccessful()){
                callback.onSuccess(mAuth.getCurrentUser()); //Return user
            } else {
                callback.onFailure(task.getException()); //Return exception message
            }
        });
    }

    //Method for logging in user
    public static void signIn(String email, String password, AuthCallback callback) {
        //Calls sign in from firebase
        mAuth.signInWithEmailAndPassword(email, password).addOnCompleteListener( task -> {
            //Check for success
            if(task.isSuccessful()){
                callback.onSuccess(FirebaseAuth.getInstance().getCurrentUser()); //Return user in current instance
            } else {
                callback.onFailure(task.getException()); //Return exception message
            }
        });
    }

    //interface to pass callback to view model
    public interface AuthCallback {
        void onSuccess(FirebaseUser user); //Setup on success
        void onFailure(Exception e); //Setup on failure
    }
}

