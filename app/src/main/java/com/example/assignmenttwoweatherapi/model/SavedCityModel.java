package com.example.assignmenttwoweatherapi.model;

import com.google.firebase.Timestamp;

public class SavedCityModel {

    //Variable for holding city information
    private String cityId;
    private String name;
    private String region;
    private String country;
    private Timestamp lastSearched;

    public SavedCityModel() {
        // Required empty constructor for Firestore
    }

    public SavedCityModel(String cityId, String name, String region, String country, Timestamp lastSearched) {
        this.cityId = cityId;
        this.name = name;
        this.region = region;
        this.country = country;
        this.lastSearched = lastSearched;
    }

    //Getter and Setter for variables
    public String getCityId() {
        return cityId;
    }

    public void setCityId(String cityId) {
        this.cityId = cityId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public Timestamp getLastSearched() {
        return lastSearched;
    }

    public void setLastSearched(Timestamp lastSearched) {
        this.lastSearched = lastSearched;
    }
}