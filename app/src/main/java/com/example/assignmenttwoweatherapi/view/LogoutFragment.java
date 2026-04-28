package com.example.assignmenttwoweatherapi.view;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.assignmenttwoweatherapi.R;
import com.example.assignmenttwoweatherapi.databinding.FragmentLogoutBinding;
import com.example.assignmenttwoweatherapi.databinding.FragmentSearchBinding;
import com.example.assignmenttwoweatherapi.viewmodel.LogoutViewModel;
import com.example.assignmenttwoweatherapi.viewmodel.SearchViewModel;


public class LogoutFragment extends Fragment {

    LogoutViewModel viewModel; //Variable for view model
    FragmentLogoutBinding binding; //Variable for binding


    public LogoutFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentLogoutBinding.inflate(inflater, container, false); //Inflates fragment
        viewModel = new ViewModelProvider(this).get(LogoutViewModel.class); //Hook up view model

        //Setup on click listener for logout button
        binding.button.setOnClickListener(view ->{
            viewModel.logout(); //Call logout method in view model
            Intent intObj = new Intent(requireContext(), Login.class); //Setup intent obj
            startActivity(intObj); //Start activity
        });
        // Inflate the layout for this fragment
        return binding.getRoot();
    }
}