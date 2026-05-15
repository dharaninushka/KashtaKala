package com.kashtakala.app.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.textfield.TextInputEditText;
import com.kashtakala.app.R;
import com.kashtakala.app.activities.QuoteDetailActivity;
import com.kashtakala.app.utils.WoodCalculator;

public class EstimatorFragment extends Fragment {

    private TextInputEditText etLength, etWidth, etHeight;
    private Spinner spinnerWood, spinnerFurniture;
    private Button btnCalculate, btnCreateQuote;
    private TextView tvArea, tvBoards, tvMaterialCost, tvResultSection;

    private double lastArea = 0;
    private double lastMaterialCost = 0;
    private int lastWoodIndex = 0;
    private String lastFurnitureType = "";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_estimator, container, false);

        etLength = view.findViewById(R.id.et_length);
        etWidth = view.findViewById(R.id.et_width);
        etHeight = view.findViewById(R.id.et_height);
        spinnerWood = view.findViewById(R.id.spinner_wood);
        spinnerFurniture = view.findViewById(R.id.spinner_furniture);
        btnCalculate = view.findViewById(R.id.btn_calculate);
        btnCreateQuote = view.findViewById(R.id.btn_create_quote);
        tvArea = view.findViewById(R.id.tv_area);
        tvBoards = view.findViewById(R.id.tv_boards);
        tvMaterialCost = view.findViewById(R.id.tv_material_cost);
        tvResultSection = view.findViewById(R.id.tv_result_section);

        // Setup spinners
        ArrayAdapter<String> woodAdapter = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_spinner_item, WoodCalculator.WOOD_TYPES);
        woodAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerWood.setAdapter(woodAdapter);

        ArrayAdapter<String> furnitureAdapter = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_spinner_item, WoodCalculator.FURNITURE_TYPES);
        furnitureAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerFurniture.setAdapter(furnitureAdapter);

        btnCalculate.setOnClickListener(v -> calculate());
        btnCreateQuote.setOnClickListener(v -> openQuoteScreen());

        return view;
    }

    private void calculate() {
        String lStr = etLength.getText().toString().trim();
        String wStr = etWidth.getText().toString().trim();
        String hStr = etHeight.getText().toString().trim();

        if (lStr.isEmpty() || wStr.isEmpty() || hStr.isEmpty()) {
            Toast.makeText(getContext(), "Please enter all dimensions", Toast.LENGTH_SHORT).show();
            return;
        }

        double L = Double.parseDouble(lStr);
        double W = Double.parseDouble(wStr);
        double H = Double.parseDouble(hStr);

        if (L <= 0 || W <= 0 || H <= 0) {
            Toast.makeText(getContext(), "Dimensions must be greater than 0", Toast.LENGTH_SHORT).show();
            return;
        }

        lastWoodIndex = spinnerWood.getSelectedItemPosition();
        lastFurnitureType = WoodCalculator.FURNITURE_TYPES[spinnerFurniture.getSelectedItemPosition()];

        lastArea = WoodCalculator.calculateArea(lastFurnitureType, L, W, H);
        int boards = WoodCalculator.calculateBoards(lastArea);
        lastMaterialCost = WoodCalculator.calculateMaterialCost(lastArea, lastWoodIndex);

        // Show results
        tvResultSection.setVisibility(View.VISIBLE);
        tvArea.setText(String.format("%.1f sq.ft", lastArea));
        tvBoards.setText(boards + " boards (8×4 ft)");
        tvMaterialCost.setText(String.format("₹%.0f", lastMaterialCost));
        btnCreateQuote.setVisibility(View.VISIBLE);
    }

    private void openQuoteScreen() {
        if (lastArea == 0) {
            Toast.makeText(getContext(), "Calculate first", Toast.LENGTH_SHORT).show();
            return;
        }
        Intent intent = new Intent(getActivity(), QuoteDetailActivity.class);
        intent.putExtra("materialCost", lastMaterialCost);
        intent.putExtra("area", lastArea);
        intent.putExtra("woodType", WoodCalculator.getWoodName(lastWoodIndex));
        intent.putExtra("furnitureType", lastFurnitureType);
        startActivity(intent);
    }
}
