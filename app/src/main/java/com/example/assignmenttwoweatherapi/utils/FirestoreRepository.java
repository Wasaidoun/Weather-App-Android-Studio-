package com.example.assignmenttwoweatherapi.utils;

import androidx.lifecycle.MutableLiveData;

import com.example.assignmenttwoweatherapi.model.SavedCityModel;
import com.google.firebase.Timestamp;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FirestoreRepository {

    private final FirebaseFirestore db; //Variable for firebase db
    private final FirebaseAuth auth; //Variable for firebase auth

    //Constructor for class
    public FirestoreRepository() {
        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();
    }

    //Method for saving city
    public void saveCity(String name, String region, String country, IsCitySavedCallback callback) {

        //Check if current user is null
        if (auth.getCurrentUser() == null) {
            callback.onResult(false); //Set on result to false
            return;
        }

        String uid = auth.getCurrentUser().getUid(); //String for user id
        String cityId = (name + "_" + region + "_" + country).toLowerCase().replace(" ", "_"); //String for city id

        //Set value of saved cities
        Map<String, Object> city = new HashMap<>();
        city.put("name", name);
        city.put("region", region);
        city.put("country", country);
        city.put("lastSearched", Timestamp.now());

        callback.onResult(true); //Set on result to true

        //Save city to database
        db.collection("users")
                .document(uid)
                .collection("savedCities")
                .document(cityId)
                .set(city)
                .addOnFailureListener(e -> callback.onResult(false));
    }

    //Method for deleting city
    public void deleteCity(String cityId) {
        //Check if current user is null
        if (auth.getCurrentUser() == null) {
            return;
        }

        String uid = auth.getCurrentUser().getUid(); //String for user id

        //Delete city from database
        db.collection("users")
                .document(uid)
                .collection("savedCities")
                .document(cityId)
                .delete();
    }

    //Method for getting saved cities
    public void listenForSavedCities(FirestoreCallback callback) {

        //Check if current user is null
        if (auth.getCurrentUser() == null) {
            callback.onCallback(new ArrayList<>()); //Set empty array as callback
            return ;
        }

        String uid = auth.getCurrentUser().getUid(); //String for user id

        //Get saved cities from database
        db.collection("users")
                .document(uid)
                .collection("savedCities")
                .addSnapshotListener((value, error) -> {
                    List<SavedCityModel> cityList = new ArrayList<>(); //Setup empty array
                    if (value != null) {
                        //Loop through each city and put value in model
                        for (QueryDocumentSnapshot doc : value) {
                            SavedCityModel city = new SavedCityModel();
                            city.setCityId(doc.getId());
                            city.setName(doc.getString("name"));
                            city.setRegion(doc.getString("region"));
                            city.setCountry(doc.getString("country"));
                            city.setLastSearched(doc.getTimestamp("lastSearched"));
                            cityList.add(city);
                        }
                    }

                    callback.onCallback(cityList); //Return city list as callback
                });
    }

    //Method for checking if city is saved
    public void isCitySaved(String name, String region, String country, IsCitySavedCallback callback) {

        //Check if current user is null
        if (auth.getCurrentUser() == null) {
            callback.onResult(false); //Set on result to false
            return;
        }

        String uid = auth.getCurrentUser().getUid(); //String for user id
        String cityId = (name + "_" + region + "_" + country).toLowerCase().replace(" ", "_"); //String for city id

        //Calls database to see if city is saved
        db.collection("users")
                .document(uid)
                .collection("savedCities")
                .document(cityId)
                .get()
                .addOnSuccessListener(documentSnapshot -> {
                    callback.onResult(documentSnapshot.exists());
                })
                .addOnFailureListener(e -> {
                    callback.onResult(false);
                });
    }

    //Interface for returning city list as callback
    public interface FirestoreCallback {
        void onCallback(List<SavedCityModel> cityList); //Setup callback
    }

    //Inter face to return boolean on save
    public interface IsCitySavedCallback {
        void onResult(boolean isSaved); //Setup on result boolean
    }
}