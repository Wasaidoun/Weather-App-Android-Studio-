package com.example.assignmenttwoweatherapi.viewmodel;

import android.text.TextUtils;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.assignmenttwoweatherapi.utils.FirebaseAuthHelper;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import com.google.firebase.auth.FirebaseAuthUserCollisionException;
import com.google.firebase.auth.FirebaseUser;

import java.util.ArrayList;
import java.util.List;

public class RegisterViewModel extends ViewModel {

    private final MutableLiveData<String> result = new MutableLiveData<>(); //Initialize mutable live data
    public LiveData<String> getResult() {
        return result; //Returns weather data
    }
    public void registerCaller(String email, String password){
        List<String> errorList = new ArrayList<>(); //Setup empty array list

        //Check if fields are empty
        if (TextUtils.isEmpty(email)) {
            errorList.add("Please enter email");  //Add error message
        }
        if (TextUtils.isEmpty(password)) {
            errorList.add("Please enter password");  //Add error message
        } else {
            //Check for password validation
            if(password.trim().length() < 8){
                errorList.add("Password must be at least 8 characters");  //Add error message
            }
            if(password.contains(" ")){
                errorList.add("Password cannot have a space");  //Add error message
            }
            if(!password.matches("^(?=.*[A-Z])(?=.*[0-9]).+$")){
                errorList.add("Password must contain one capital letter and one number");  //Add error message
            }
            if(!password.matches("^(?=.*[!@#$%^&*]).+$")){
                errorList.add("Password must contain at least one ! @ # $ % ^ & *");  //Add error message
            }
        }
        //Check if error list is empty
        if(!errorList.isEmpty()){
            String errors = TextUtils.join("\n", errorList); //Set string join error list with new lines
            result.postValue(errors); //post value of errors
            return;
        }

        //Calls register user method in FirbaseAuthHelper
        FirebaseAuthHelper.registerUser(email, password, new FirebaseAuthHelper.AuthCallback() {
            @Override
            public void onSuccess(FirebaseUser user) {
                result.postValue("Success"); //Return result as success
            }

            @Override
            public void onFailure(Exception e) {
                String errors = "";
                if(e instanceof FirebaseAuthUserCollisionException){
                    errors = "Email already exists"; //Set error message
                    result.postValue(errors); //Return error message as result
                } else if (e instanceof FirebaseAuthInvalidCredentialsException) {
                    errors = "Invalid email"; //Set error message
                    result.postValue(errors); //Return error message as result
                } else{
                    errors = "Error: " + e.getMessage(); //Set error message
                    result.postValue(errors); //Return error message as result
                }
            }
        });
    }
}
