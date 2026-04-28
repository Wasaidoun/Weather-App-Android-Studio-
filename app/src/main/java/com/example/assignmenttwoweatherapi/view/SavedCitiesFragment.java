package com.example.assignmenttwoweatherapi.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.assignmenttwoweatherapi.R;
import com.example.assignmenttwoweatherapi.utils.ItemClickListener;
import com.example.assignmenttwoweatherapi.viewmodel.SavedCitiesAdapter;
import com.example.assignmenttwoweatherapi.databinding.FragmentSavedCitiesBinding;
import com.example.assignmenttwoweatherapi.model.SavedCityModel;
import com.example.assignmenttwoweatherapi.viewmodel.SavedCitiesViewModel;
import com.example.assignmenttwoweatherapi.viewmodel.SearchAdapter;

import java.util.ArrayList;
import java.util.List;

// Fragment responsible for displaying the user's saved cities from Firestore
public class SavedCitiesFragment extends Fragment implements ItemClickListener {

    private FragmentSavedCitiesBinding binding; //Variable for binding
    private SavedCitiesViewModel viewModel; //Variable for view model
    private SavedCitiesAdapter adapter; //Variable for adapter
    private List<SavedCityModel> cityList; //Variable for list of saved cities

    public SavedCitiesFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentSavedCitiesBinding.inflate(inflater, container, false); //Inflate layout
        viewModel = new ViewModelProvider(this).get(SavedCitiesViewModel.class); //Setup view model
        cityList = new ArrayList<>(); //Setup empty array list
        LinearLayoutManager layoutManager = new LinearLayoutManager(requireContext()); //Setup linear layout for recycler
        binding.savedCitiesRecyclerView.setLayoutManager(layoutManager); //Pass layout manage to recycler
        adapter = new SavedCitiesAdapter(getContext(),cityList); //Pass search result for saved cities adpater
        binding.savedCitiesRecyclerView.setAdapter(adapter); //Set adapter for saved cities recycler view
        adapter.setClickListener(this); //Setup on click listener event to search adapters click event
        viewModel.loadSavedCities(); //Call load cities method in view model

        // Observe LiveData so UI updates automatically
        viewModel.getSavedCities().observe(getViewLifecycleOwner(), savedCities -> {
            cityList.clear(); //Clear city list
            cityList.addAll(savedCities); //Adds saved cities to city list
            adapter.notifyDataSetChanged(); //Notify adapter of change

            // Show empty state message if there are no saved cities
            if (savedCities.isEmpty()) {
                binding.emptyStateText.setVisibility(View.VISIBLE); //show empty state text
            } else {
                binding.emptyStateText.setVisibility(View.GONE); //Hide empty state text
            }
        });



        //Setup on click listener for delete
        adapter.setOnDeleteClickListener(city -> {
            viewModel.deleteCity(city.getCityId()); //Calls delete method in view model
        });

        return binding.getRoot(); //Return binding root
    }


    @Override
    public void onCLick(View v, int pos) {
        ((MainActivity) requireActivity()).hideBottomNav(); //Calls hide nav method in main activity
        FragmentManager fn = getActivity().getSupportFragmentManager(); //Get fragment manager
        FragmentTransaction ft = fn.beginTransaction(); //Begin fragment transaction
        ft.replace(R.id.fragment, CityWeatherFragment.passArgument(cityList.get(pos).getName(), cityList.get(pos).getRegion(), cityList.get(pos).getCountry())); //Replaces element with main id with searchFragment
        ft.commit(); //Commits transaction

    }
}