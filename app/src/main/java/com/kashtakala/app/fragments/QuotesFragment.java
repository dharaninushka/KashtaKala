package com.kashtakala.app.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.kashtakala.app.R;
import com.kashtakala.app.adapters.QuoteAdapter;
import com.kashtakala.app.database.AppDatabase;
import com.kashtakala.app.models.Quote;

import java.util.List;

public class QuotesFragment extends Fragment {

    private RecyclerView recyclerView;
    private QuoteAdapter adapter;
    private TextView tvEmpty;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_quotes, container, false);

        recyclerView = view.findViewById(R.id.recycler_quotes);
        tvEmpty = view.findViewById(R.id.tv_empty_quotes);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Observe quotes from Room DB
        AppDatabase.getInstance(requireContext())
                .quoteDao()
                .getAllQuotes()
                .observe(getViewLifecycleOwner(), quotes -> {
                    if (quotes == null || quotes.isEmpty()) {
                        recyclerView.setVisibility(View.GONE);
                        tvEmpty.setVisibility(View.VISIBLE);
                    } else {
                        recyclerView.setVisibility(View.VISIBLE);
                        tvEmpty.setVisibility(View.GONE);
                        adapter = new QuoteAdapter(getContext(), quotes);
                        recyclerView.setAdapter(adapter);
                    }
                });

        return view;
    }
}
