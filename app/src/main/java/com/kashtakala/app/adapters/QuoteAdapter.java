package com.kashtakala.app.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.kashtakala.app.R;
import com.kashtakala.app.models.Quote;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class QuoteAdapter extends RecyclerView.Adapter<QuoteAdapter.QuoteViewHolder> {

    private Context context;
    private List<Quote> quotes;

    public QuoteAdapter(Context context, List<Quote> quotes) {
        this.context = context;
        this.quotes = quotes;
    }

    @NonNull
    @Override
    public QuoteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_quote, parent, false);
        return new QuoteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull QuoteViewHolder holder, int position) {
        Quote quote = quotes.get(position);

        holder.tvCustomer.setText(quote.getCustomerName().isEmpty()
                ? "Anonymous Customer" : quote.getCustomerName());
        holder.tvFurniture.setText(quote.getFurnitureType() + " · " + quote.getWoodType());
        holder.tvTotal.setText(String.format("₹%.0f", quote.getTotalCost()));

        // Format timestamp
        String date = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
                .format(new Date(quote.getTimestamp()));
        holder.tvDate.setText(date);
    }

    @Override
    public int getItemCount() {
        return quotes.size();
    }

    public static class QuoteViewHolder extends RecyclerView.ViewHolder {
        TextView tvCustomer, tvFurniture, tvTotal, tvDate;

        public QuoteViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCustomer = itemView.findViewById(R.id.tv_customer_name);
            tvFurniture = itemView.findViewById(R.id.tv_furniture_wood);
            tvTotal = itemView.findViewById(R.id.tv_total_cost);
            tvDate = itemView.findViewById(R.id.tv_quote_date);
        }
    }
}
