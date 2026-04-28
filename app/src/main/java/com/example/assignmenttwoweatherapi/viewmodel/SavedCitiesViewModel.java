package com.example.assignmenttwoweatherapi.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.assignmenttwoweatherapi.model.SavedCityModel;
import com.example.assignmenttwoweatherapi.utils.FirestoreRepository;

import java.util.List;

public class SavedCitiesViewModel extends ViewModel {

    private final MutableLiveData<List<SavedCityModel>> savedCities = new MutableLiveData<>(); //Variable for mutable live data
    private final FirestoreRepository firestoreRepository = new FirestoreRepository(); //Variable for firebase repo

    //Getter for live data
    public LiveData<List<SavedCityModel>> getSavedCities() {
        return savedCities;
    }

    //Method for loading saved cities
    public void loadSavedCities() {
        //Calls listenForSavedCities in firebase repo
        firestoreRepository.listenForSavedCities(cityList -> {
            savedCities.setValue(cityList); //Set of value of saved cities as cityList
        });
    }

    //Method for deleting a saved city
    public void deleteCity(String cityId) {
        //Calls delete city method in firestore repo
        firestoreRepository.deleteCity(cityId);
    }
}