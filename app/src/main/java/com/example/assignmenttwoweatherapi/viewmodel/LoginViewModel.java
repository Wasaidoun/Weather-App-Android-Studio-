package com.example.assignmenttwoweatherapi.viewmodel;

import android.text.TextUtils;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.assignmenttwoweatherapi.utils.FirebaseAuthHelper;
import com.google.firebase.auth.FirebaseUser;

import java.util.ArrayList;
import java.util.List;

public class LoginViewModel extends ViewModel {

    private final MutableLiveData<String> result = new MutableLiveData<>(); //Initialize mutable live data
    public LiveData<String> getResult() {
        return result; //Returns result
    }

    //Method for calling login
    public void loginCaller(String email, String password){
        List<String> errorList = new ArrayList<>(); //Setup empty array list

        //Check if fields are empty
        if (TextUtils.isEmpty(email)) {
            errorList.add("Enter an email address"); //Add error message
        }
        if (TextUtils.isEmpty(password)) {
            errorList.add("Enter a valid password"); //Add error message

        }
        //Check if error list is empty
        if(!errorList.isEmpty()){
            String errors = TextUtils.join("\n", errorList); //Set string join error list with new lines
            result.postValue(errors); //post value of errors
            return;
        }

        //Calls sign in method in FirbaseAuthHelper
        FirebaseAuthHelper.signIn(email, password, new FirebaseAuthHelper.AuthCallback() {
            @Override
            public void onSuccess(FirebaseUser user) {
                result.postValue("Success"); //Return result as success
            }

            @Override
            public void onFailure(Exception e) {
                result.postValue("Error: " + e.getMessage()); //Return error message as result
            }
        });
    }
}
