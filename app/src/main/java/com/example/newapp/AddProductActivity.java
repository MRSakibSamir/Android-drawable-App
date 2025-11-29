package com.example.newapp;


import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.newapp.model.Product;
import com.example.newapp.viewModel.ProductViewModel;


public class AddProductActivity extends AppCompatActivity {

    private EditText editTextName, editTextDescription, editTextCategory,
            editTextPrice, editTextQuantity, editTextSupplier;
    private Button buttonSave;
    private ProductViewModel productViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_product);

        // Setup toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Add New Product");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        initializeViews();
        setupViewModel();
        setupClickListeners();
    }

    private void initializeViews() {
        editTextName = findViewById(R.id.editTextName);
        editTextDescription = findViewById(R.id.editTextDescription);
        editTextCategory = findViewById(R.id.editTextCategory);
        editTextPrice = findViewById(R.id.editTextPrice);
        editTextQuantity = findViewById(R.id.editTextQuantity);
        editTextSupplier = findViewById(R.id.editTextSupplier);
        buttonSave = findViewById(R.id.buttonSave);
    }

    private void setupViewModel() {
        ProductViewModel.Factory factory = new ProductViewModel.Factory(getApplication());
        productViewModel = new androidx.lifecycle.ViewModelProvider(this, factory).get(ProductViewModel.class);
    }

    private void setupClickListeners() {
        buttonSave.setOnClickListener(view -> saveProduct());
    }

    private void saveProduct() {
        String name = editTextName.getText().toString().trim();
        String description = editTextDescription.getText().toString().trim();
        String category = editTextCategory.getText().toString().trim();
        String priceStr = editTextPrice.getText().toString().trim();
        String quantityStr = editTextQuantity.getText().toString().trim();
        String supplier = editTextSupplier.getText().toString().trim();

        if (name.isEmpty()) {
            editTextName.setError("Product name is required");
            return;
        }

        if (category.isEmpty()) {
            editTextCategory.setError("Category is required");
            return;
        }

        try {
            double price = priceStr.isEmpty() ? 0.0 : Double.parseDouble(priceStr);
            int quantity = quantityStr.isEmpty() ? 0 : Integer.parseInt(quantityStr);

            Product product = new Product(name, description, category, price, quantity, supplier);
            productViewModel.insert(product);

            Toast.makeText(this, "Product added successfully", Toast.LENGTH_SHORT).show();
            finish(); // Close activity after saving

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid price and quantity", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}