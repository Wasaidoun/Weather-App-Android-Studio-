package com.example.assignmenttwoweatherapi.view;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.example.assignmenttwoweatherapi.R;
import com.example.assignmenttwoweatherapi.databinding.ActivityMainBinding;
import com.google.firebase.auth.FirebaseAuth;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private FirebaseAuth auth;
    private int trackSelected = R.id.nav_search;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater()); //setup binding
        setContentView(binding.getRoot()); //Set view to binding route
        if (savedInstanceState == null) { //Check if there's a saved instance to prevent data from reloading or screen rotation
            FragmentManager fn = getSupportFragmentManager(); //Get fragment manager
            FragmentTransaction ft = fn.beginTransaction(); //Begin fragment transaction
            ft.replace(binding.fragment.getId(), new SearchFragment()); //Replaces element with main id with searchFragment
            ft.commit(); //Commits transaction
        }


        //Setup item selected listener for bottom nav
        binding.bottomNav.setOnItemSelectedListener(item -> {

            //Check if item select is the same as track already selected
            if (item.getItemId() == trackSelected){
                return true; //Return true to prevent fragment from reloading
            }

            Fragment selected = null; //Empty fragment variable for holding selected fragment

            trackSelected = item.getItemId(); //Set track selected to item selected

            //Check which item was selected
            if (item.getItemId() == R.id.nav_search){
                selected = new SearchFragment(); //Set search fragment as selected fragment

            } else if (item.getItemId() == R.id.nav_saved) {
                selected = new SavedCitiesFragment(); //Set saved fragment as selected fragment

            }else if(item.getItemId() == R.id.nav_logout){
                selected = new LogoutFragment(); //Set logout fragment as selected fragment
            }

            FragmentManager fn = getSupportFragmentManager(); //Get fragment manager
            FragmentTransaction ft = fn.beginTransaction(); //Begin fragment transaction
            ft.replace(binding.fragment.getId(), selected); //Replaces element with fragment id with selected fragment
            ft.commit(); //Commits transaction
            return true;
        });

    }

    //Method for hiding bottom on nav
    public void hideBottomNav() {
        binding.bottomNav.setVisibility(View.GONE); //Hide bottom nav
    }

    //Method for showing bottom nav
    public void showBottomNav() {
        binding.bottomNav.setVisibility(View.VISIBLE); //Show bottom nav
    }

    //Method for setting selected nav item
    public void setTrackSelected(Integer trackSelected){
        this.trackSelected = trackSelected; //Set track selected
    }
}