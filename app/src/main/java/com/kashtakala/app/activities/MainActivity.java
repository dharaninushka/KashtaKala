package com.kashtakala.app.activities;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.kashtakala.app.R;
import com.kashtakala.app.fragments.CatalogFragment;
import com.kashtakala.app.fragments.EstimatorFragment;
import com.kashtakala.app.fragments.PortfolioFragment;
import com.kashtakala.app.fragments.QuotesFragment;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNav = findViewById(R.id.bottom_navigation);

        // Load catalog by default
        loadFragment(new CatalogFragment());

        bottomNav.setOnItemSelectedListener(item -> {
            Fragment fragment = null;
            int id = item.getItemId();

            if (id == R.id.nav_catalog) {
                fragment = new CatalogFragment();
            } else if (id == R.id.nav_estimator) {
                fragment = new EstimatorFragment();
            } else if (id == R.id.nav_quotes) {
                fragment = new QuotesFragment();
            } else if (id == R.id.nav_portfolio) {
                fragment = new PortfolioFragment();
            }

            if (fragment != null) {
                loadFragment(fragment);
                return true;
            }
            return false;
        });
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }
}
