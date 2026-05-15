package com.kashtakala.app.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.kashtakala.app.R;
import com.kashtakala.app.database.AppDatabase;
import com.kashtakala.app.models.Quote;
import com.kashtakala.app.utils.WoodCalculator;

import java.util.concurrent.Executors;

public class QuoteDetailActivity extends AppCompatActivity {

    private TextInputEditText etCustomerName, etLabour, etProfit, etNotes;
    private TextView tvMaterialCost, tvTotal, tvFurnitureInfo;
    private Button btnSave;

    private double materialCost;
    private double area;
    private String woodType;
    private String furnitureType;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quote_detail);

        // Get data from Estimator
        materialCost = getIntent().getDoubleExtra("materialCost", 0);
        area = getIntent().getDoubleExtra("area", 0);
        woodType = getIntent().getStringExtra("woodType");
        furnitureType = getIntent().getStringExtra("furnitureType");

        etCustomerName = findViewById(R.id.et_customer_name);
        etLabour = findViewById(R.id.et_labour_cost);
        etProfit = findViewById(R.id.et_profit_percent);
        etNotes = findViewById(R.id.et_notes);
        tvMaterialCost = findViewById(R.id.tv_material_cost_display);
        tvTotal = findViewById(R.id.tv_total_display);
        tvFurnitureInfo = findViewById(R.id.tv_furniture_info);
        btnSave = findViewById(R.id.btn_save_quote);

        tvMaterialCost.setText(String.format("₹%.0f", materialCost));
        tvFurnitureInfo.setText(furnitureType + " · " + woodType
                + " · " + String.format("%.1f sq.ft", area));

        // Live total update
        etLabour.addTextChangedListener(new SimpleTextWatcher(() -> updateTotal()));
        etProfit.addTextChangedListener(new SimpleTextWatcher(() -> updateTotal()));

        btnSave.setOnClickListener(v -> saveQuote());
    }

    private void updateTotal() {
        try {
            double labour = etLabour.getText().toString().isEmpty()
                    ? 0 : Double.parseDouble(etLabour.getText().toString());
            double profit = etProfit.getText().toString().isEmpty()
                    ? 0 : Double.parseDouble(etProfit.getText().toString());
            double total = WoodCalculator.calculateTotal(materialCost, labour, profit);
            tvTotal.setText(String.format("₹%.0f", total));
        } catch (NumberFormatException e) {
            tvTotal.setText("₹0");
        }
    }

    private void saveQuote() {
        String customer = etCustomerName.getText().toString().trim();
        String labourStr = etLabour.getText().toString().trim();
        String profitStr = etProfit.getText().toString().trim();
        String notes = etNotes.getText().toString().trim();

        if (labourStr.isEmpty()) {
            etLabour.setError("Enter labour cost");
            return;
        }

        double labour = Double.parseDouble(labourStr);
        double profit = profitStr.isEmpty() ? 0 : Double.parseDouble(profitStr);
        double total = WoodCalculator.calculateTotal(materialCost, labour, profit);

        Quote quote = new Quote(
                customer, furnitureType, woodType,
                0, 0, 0,
                area, 0,
                materialCost, labour, profit, total,
                notes, System.currentTimeMillis()
        );

        // Save on background thread
        Executors.newSingleThreadExecutor().execute(() -> {
            AppDatabase.getInstance(this).quoteDao().insertQuote(quote);
            runOnUiThread(() -> {
                Toast.makeText(this, "Quote saved!", Toast.LENGTH_SHORT).show();
                finish();
            });
        });
    }
}
