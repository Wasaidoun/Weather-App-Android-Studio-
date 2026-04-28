package com.example.assignmenttwoweatherapi.viewmodel;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.assignmenttwoweatherapi.R;
import com.example.assignmenttwoweatherapi.databinding.SavedCityRowBinding;
import com.example.assignmenttwoweatherapi.model.SavedCityModel;
import com.example.assignmenttwoweatherapi.model.SearchModel;
import com.example.assignmenttwoweatherapi.utils.ItemClickListener;
import com.example.assignmenttwoweatherapi.view.RecycleViewHolder;
import com.example.assignmenttwoweatherapi.view.SavedRecycleViewHolder;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

// Adapter class responsible for displaying saved cities in a RecyclerView
public class SavedCitiesAdapter extends RecyclerView.Adapter<SavedRecycleViewHolder> {

    List<SavedCityModel> savedList; //Initialize variable for search results
    Context context; //Initial context variable
    public ItemClickListener clickListener; //Initialize click listener
    private OnDeleteClickListener deleteListener; //Listener for delete button

    // Constructor initializes adapter with a list of cities
    public SavedCitiesAdapter(Context context, List<SavedCityModel> searchList) {
        this.savedList = searchList;
        this.context = context;
    }

    //Setter for click listener for row
    public void setClickListener(ItemClickListener myListener){
        this.clickListener = myListener;
    }

    // Interface for handling delete button clicks
    public interface OnDeleteClickListener {
        void onDeleteClick(SavedCityModel city);
    }
    // Setter method for delete method
    public void setOnDeleteClickListener(OnDeleteClickListener deleteListener) {
        this.deleteListener = deleteListener;
    }

    @NonNull
    @Override
    public SavedRecycleViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View savedListView = LayoutInflater.from(parent.getContext()).inflate(R.layout.saved_city_row, parent, false); //Inflate item view for recycler

        SavedRecycleViewHolder viewHolder = new SavedRecycleViewHolder(savedListView, clickListener); //Setup adapter passing view and click listener to adater

        return viewHolder; //Returns view holder
    }


    // Binds data from SavedCityModel to the UI components in each row
    @Override
    public void onBindViewHolder(@NonNull SavedRecycleViewHolder holder, int position) {
        SavedCityModel cityModel = savedList.get(position); //Gets object from search at position

        holder.getSavedName().setText(cityModel.getName()); //Sets value of name in item view in recycler view
        holder.getRegionCountry().setText(cityModel.getRegion() + ", " + cityModel.getCountry()); //Sets value of region, country in item view in recycler view

        // Format and display last searched timestamp
        if (cityModel.getLastSearched() != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy h:mm a", Locale.getDefault()); //Setup format
            String formattedDate = sdf.format(cityModel.getLastSearched().toDate()); //Format last searched to date
            holder.getLastSearched().setText("Last searched: " + formattedDate); //Set value of last searched
        } else {
            // Fallback if timestamp is missing
            holder.getLastSearched().setText("Last searched: N/A"); //Set value of last searched
        }

        // Handle delete button click
        holder.getDeleteButton().setOnClickListener(v -> {
            if (deleteListener != null) {
                deleteListener.onDeleteClick(cityModel);
            }
        });
    }

    // Returns total number of items in the list
    @Override
    public int getItemCount() {
        return savedList.size();
    }

}