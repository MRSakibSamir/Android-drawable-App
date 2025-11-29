package com.example.newapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    private DrawerLayout drawerlayout;
    private NavigationView navigationView;
    private Toolbar toolbar;
    private FloatingActionButton fab;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Initialize views
        drawerlayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.nav_view);
        toolbar = findViewById(R.id.toolbar);
        fab = findViewById(R.id.fab);

        // Set toolbar
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Inventory Manager");

        // Drawer toggle (hamburger icon)
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerlayout, toolbar,
                R.string.navigation_drawer_open,
                R.string.navigation_drawer_close
        );
        drawerlayout.addDrawerListener(toggle);
        toggle.syncState();

        // Handle FAB click
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Open Add Product Activity
                Intent intent = new Intent(MainActivity.this, AddProductActivity.class);
                startActivity(intent);
            }
        });

        // Handle drawer menu clicks
        navigationView.setNavigationItemSelectedListener(item -> {
            handleMenuClick(item);
            drawerlayout.closeDrawer(GravityCompat.START);
            return true;
        });

        // Load default fragment on app start
        if (savedInstanceState == null) {
            loadFragment(new HomeFragment());
            navigationView.setCheckedItem(R.id.nav_home);
            setToolbarTitle("Dashboard");
        }

        // Handle back gestures and button
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawerlayout.isDrawerOpen(GravityCompat.START)) {
                    drawerlayout.closeDrawer(GravityCompat.START);
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });
    }

    /**
     * Handle navigation drawer menu clicks
     */
//    private void handleMenuClick(@NonNull MenuItem item) {
//        Fragment selectedFragment = null;
//        int id = item.getItemId();
//
//        if (id == R.id.nav_home) {
//            selectedFragment = new HomeFragment();
//            setToolbarTitle("Dashboard");
//            showFAB();
//        } else if (id == R.id.nav_profile) {
//            selectedFragment = new AboutFragment();
//            setToolbarTitle("About");
//            hideFAB();
//        } else if (id == R.id.nav_message) {
//            selectedFragment = new MessageFragment();
//            setToolbarTitle("Messages");
//            hideFAB();
//        } else if (id == R.id.nav_settings) {
//            selectedFragment = new SettingFragment();
//            setToolbarTitle("Settings");
//            hideFAB();
//        } else if (id == R.id.nav_logout) {
//            finish(); // Close app on logout
//            return;
//        }
//
//        if (selectedFragment != null) {
//            loadFragment(selectedFragment);
//        }
//    }

    private void handleMenuClick(@NonNull MenuItem item) {
        Fragment selectedFragment = null;
        int id = item.getItemId();

        if (id == R.id.nav_home) {
            selectedFragment = new HomeFragment();
            setToolbarTitle("Dashboard");
            showFAB();
        } else if (id == R.id.nav_products) {
            selectedFragment = new ProductsFragment();
            setToolbarTitle("Products");
            hideFAB(); // Products fragment has its own FAB
        } else if (id == R.id.nav_categories) {
            selectedFragment = new CategoriesFragment();
            setToolbarTitle("Categories");
            hideFAB();
        } else if (id == R.id.nav_reports) {
            selectedFragment = new ReportsFragment();
            setToolbarTitle("Reports");
            hideFAB();
        } else if (id == R.id.nav_message) {
            selectedFragment = new MessageFragment();
            setToolbarTitle("Messages");
            hideFAB();
        } else if (id == R.id.nav_settings) {
            selectedFragment = new SettingFragment();
            setToolbarTitle("Settings");
            hideFAB();
        } else if (id == R.id.nav_about) {
            selectedFragment = new AboutFragment();
            setToolbarTitle("About");
            hideFAB();
        } else if (id == R.id.nav_logout) {
            finish(); // Close app on logout
            return;
        }

        if (selectedFragment != null) {
            loadFragment(selectedFragment);
        }
    }

    /**
     * Load fragment into the fragment container
     */
    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }

    public void setToolbarTitle(String title) {
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(title);
        }
    }

    private void showFAB() {
        if (fab != null) {
            fab.show();
        }
    }

    private void hideFAB() {
        if (fab != null) {
            fab.hide();
        }
    }
}