package com.example.assignmenttwoweatherapi.view;

import android.os.Bundle;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProvider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.assignmenttwoweatherapi.R;
import com.example.assignmenttwoweatherapi.databinding.FragmentCityWeatherBinding;
import com.example.assignmenttwoweatherapi.utils.FirestoreRepository;
import com.example.assignmenttwoweatherapi.viewmodel.CityWeatherViewModel;


/**
 * A simple {@link Fragment} subclass.
 * Use the {@link CityWeatherFragment#} factory method to
 * create an instance of this fragment.
 */
public class CityWeatherFragment extends Fragment {

    private String name; //Variable for name
    private String region; //Variable for region
    private String country; //Variable for country
    CityWeatherViewModel cityWeatherViewModel; //Variable for view model
    FragmentCityWeatherBinding binding; //Variable constructor

    //Constructor with filter param
    public CityWeatherFragment(){

    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        assert getArguments() != null; //Asser argument aren't null
        name = getArguments().getString("name"); //Gets string value from argument using key
        region = getArguments().getString("region"); //Gets string value from argument using key
        country = getArguments().getString("country"); //Gets string value from argument using key
        binding = FragmentCityWeatherBinding.inflate(inflater, container, false); //Inflates fragment
        cityWeatherViewModel = new ViewModelProvider(this).get(CityWeatherViewModel.class); //Hook up view model
        cityWeatherViewModel.Refresh(name); //Call refresh method in view model to get api data
        cityWeatherViewModel.checkIfCitySaved(name,region,country); //Call method to check if city is saved

        //Observe weather data in order to keep data on changes to view
        cityWeatherViewModel.getWeatherData().observe(getViewLifecycleOwner(), weatherData -> {
            //Sets text of current conditions card with values from weather data
            binding.cityCountryName.setText(weatherData.getName() + ", " + weatherData.getCountry());
            binding.temperature.setText("Temperature: " + weatherData.getCelsius() + weatherData.getFahrenheit());
            binding.weatherCondition.setText(weatherData.getCondition());

            //Sets text of feels like card with values from weather data
            binding.windChill.setText("Wind chill: " + weatherData.getWindChillCelsius() + weatherData.getWindChillFahrenheit());
            binding.feelsLike.setText("Feels like: " + weatherData.getFeelsLikeCelsius() + weatherData.getFeelsLikeFahrenheit());
            binding.humidity.setText(weatherData.getHumidity());

            //Sets text of wind card with values from weather data
            binding.windSpeed.setText(weatherData.getWindSpeed());
            binding.windDirection.setText(weatherData.getWindDirection());


        });
        //Observe city saved data in order to hide saved button
        cityWeatherViewModel.getCitySaved().observe(getViewLifecycleOwner(), citySaved -> {
            //Check if city is saved
            if (citySaved != null && citySaved){
                binding.saveButton.setVisibility(View.GONE); //Remove visibility of save button
            }else {
                binding.saveButton.setVisibility(View.VISIBLE); //Show save button on screen
            }
        });

        //Set on click listener for save button
        binding.saveButton.setOnClickListener(v -> {
            binding.saveButton.setVisibility(View.GONE); //Hide save button
            cityWeatherViewModel.citySavedCaller(name, region, country); //Calls citySavedCaller in view model passing the 3 args
        });

        //Observe save call result in order to let user know
        cityWeatherViewModel.getSaveCallResult().observe(getViewLifecycleOwner(), saveResult -> {
            //Check if save result is successful
            if (saveResult != null && saveResult) {
                Toast.makeText(requireContext(), "City saved", Toast.LENGTH_SHORT).show(); //Notify user of save
                cityWeatherViewModel.checkIfCitySaved(name,region, country); //Call method in view model to check if city is saved
            } else {
                Toast.makeText(requireContext(), "Failed to save city", Toast.LENGTH_SHORT).show(); //Notify user of failure
            }
        });


        binding.returnButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ((MainActivity) requireActivity()).showBottomNav(); //Shows nav bar
                ((MainActivity) requireActivity()).setTrackSelected(R.id.nav_search); //Sets selected menu item back to save
                FragmentManager fn = getActivity().getSupportFragmentManager(); //Get fragment manager
                FragmentTransaction ft = fn.beginTransaction(); //Begin fragment transaction
                ft.replace(R.id.fragment, new SearchFragment()); //Replaces element with main id with searchFragment
                ft.commit(); //Commits transaction
            }
        });

        // Inflate the layout for this fragment
        return binding.getRoot();
    }

    //Method for passing city name to be used for api

    public static CityWeatherFragment passArgument(String name, String region, String country){
        CityWeatherFragment fragment = new CityWeatherFragment(); //Creates new fragment
        Bundle bundle = new Bundle(); //Creates new bundle
        bundle.putString("name", name); //Put city name into bundle attaching it specified key
        bundle.putString("region", region); //Put region into bundle attaching it specified key
        bundle.putString("country", country); //Put country into bundle attaching it specified key
        fragment.setArguments(bundle); //Sets arguments for fragment using the bundle
        return fragment; //returns fragment
    }
}