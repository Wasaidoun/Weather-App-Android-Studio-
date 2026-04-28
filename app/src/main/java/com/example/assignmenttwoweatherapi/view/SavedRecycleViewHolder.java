package com.example.assignmenttwoweatherapi.view;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.assignmenttwoweatherapi.R;
import com.example.assignmenttwoweatherapi.utils.ItemClickListener;

public class SavedRecycleViewHolder extends RecyclerView.ViewHolder {

    ImageView imageView; //Initialize variable for image view
    TextView name; //Initialize name text view
    TextView regionCountry; //Initialize region text view
    TextView lastSearched; //Initialize country text view
    Button deleteButton; //Initialize delete button
    ItemClickListener clickListener; //Initialize event listen

    //Getter for variable
    public ImageView getImageView() {
        return imageView;
    }
    public TextView getSavedName() {
        return name;
    }
    public TextView getRegionCountry() {
        return regionCountry;
    }
    public TextView getLastSearched() {
        return lastSearched;
    }
    public Button getDeleteButton(){return deleteButton;}

    //Recycler view holder
    public SavedRecycleViewHolder(@NonNull View itemView, ItemClickListener clickListener) {
        super(itemView); //Set item view

        imageView = itemView.findViewById(R.id.imageViewSaved); //Set image
        name = itemView.findViewById(R.id.cityName); //Set name
        regionCountry = itemView.findViewById(R.id.cityRegionCountry); //Set region
        lastSearched = itemView.findViewById(R.id.lastSearched); //Set country
        deleteButton = itemView.findViewById(R.id.btnDelete); //Set delete button

        this.clickListener = clickListener; //Set click listener

        //Setup click event for each item
        itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                clickListener.onCLick(view, getAbsoluteAdapterPosition());
            }
        });


    }
}
