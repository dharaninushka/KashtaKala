package com.kashtakala.app.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.kashtakala.app.R;
import com.kashtakala.app.adapters.DesignAdapter;
import com.kashtakala.app.models.Design;

import java.util.ArrayList;
import java.util.List;

public class CatalogFragment extends Fragment {

    private RecyclerView recyclerView;
    private DesignAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_catalog, container, false);

        recyclerView = view.findViewById(R.id.recycler_designs);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));

        adapter = new DesignAdapter(getContext(), getSampleDesigns());
        recyclerView.setAdapter(adapter);

        return view;
    }

    // Sample designs — replace imageResId with your actual drawable resources
    private List<Design> getSampleDesigns() {
        List<Design> designs = new ArrayList<>();
        designs.add(new Design(1, "Scandinavian Sofa", "Seating", R.drawable.ic_launcher_background));
        designs.add(new Design(2, "Platform Bed", "Bedroom", R.drawable.ic_launcher_background));
        designs.add(new Design(3, "Wardrobe 3-Door", "Storage", R.drawable.ic_launcher_background));
        designs.add(new Design(4, "Dining Set 6-Seater", "Dining", R.drawable.ic_launcher_background));
        designs.add(new Design(5, "L-Shape Sofa", "Seating", R.drawable.ic_launcher_background));
        designs.add(new Design(6, "Study Table", "Office", R.drawable.ic_launcher_background));
        designs.add(new Design(7, "Shoe Rack", "Storage", R.drawable.ic_launcher_background));
        designs.add(new Design(8, "TV Unit", "Living Room", R.drawable.ic_launcher_background));
        designs.add(new Design(9, "Bunk Bed", "Bedroom", R.drawable.ic_launcher_background));
        designs.add(new Design(10, "Kitchen Cabinet", "Kitchen", R.drawable.ic_launcher_background));
        return designs;
    }
}
