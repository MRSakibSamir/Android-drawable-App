package com.example.newapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.lifecycle.ViewModelProvider;

import com.example.newapp.model.Product;
import com.example.newapp.viewModel.ProductViewModel;

public class EditProductActivity extends AppCompatActivity {

    private EditText editTextName, editTextDescription, editTextCategory,
            editTextPrice, editTextQuantity, editTextSupplier;
    private TextView textProductId;
    private Button buttonUpdate, buttonCancel;
    private ProductViewModel productViewModel;
    private Product currentProduct;
    private CardView cardProductId; // Add this

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_product);

        // Setup toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Edit Product");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        initializeViews();
        setupViewModel();
        loadProductData();
        setupClickListeners();
    }

    private void initializeViews() {
        editTextName = findViewById(R.id.editTextName);
        editTextDescription = findViewById(R.id.editTextDescription);
        editTextCategory = findViewById(R.id.editTextCategory);
        editTextPrice = findViewById(R.id.editTextPrice);
        editTextQuantity = findViewById(R.id.editTextQuantity);
        editTextSupplier = findViewById(R.id.editTextSupplier);
        textProductId = findViewById(R.id.textProductId);
        buttonUpdate = findViewById(R.id.buttonUpdate);
        buttonCancel = findViewById(R.id.buttonCancel);
        cardProductId = findViewById(R.id.cardProductId); // Add this

    }

    private void setupViewModel() {
        ProductViewModel.Factory factory = new ProductViewModel.Factory(getApplication());
        productViewModel = new ViewModelProvider(this, factory).get(ProductViewModel.class);
    }

    private void loadProductData() {
        int productId = getIntent().getIntExtra("product_id", -1);

        if (productId != -1) {
            productViewModel.getProductById(productId).observe(this, product -> {
                if (product != null) {
                    currentProduct = product;
                    populateForm(product);
                } else {
                    Toast.makeText(this, "Product not found", Toast.LENGTH_SHORT).show();
                    finish();
                }
            });
        } else {
            Toast.makeText(this, "Invalid product ID", Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    private void populateForm(Product product) {
        editTextName.setText(product.getName());
        editTextDescription.setText(product.getDescription());
        editTextCategory.setText(product.getCategory());
        editTextPrice.setText(String.valueOf(product.getPrice()));
        editTextQuantity.setText(String.valueOf(product.getQuantity()));
        editTextSupplier.setText(product.getSupplier());

        // Show product ID (optional)
        textProductId.setText(String.valueOf(product.getId()));
        cardProductId.setVisibility(View.VISIBLE); // Use the CardView directly
    }

    private void setupClickListeners() {
        buttonUpdate.setOnClickListener(view -> updateProduct());

        buttonCancel.setOnClickListener(view -> {
            onBackPressed();
        });
    }

    private void updateProduct() {
        if (currentProduct == null) return;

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

            // Update the current product
            currentProduct.setName(name);
            currentProduct.setDescription(description);
            currentProduct.setCategory(category);
            currentProduct.setPrice(price);
            currentProduct.setQuantity(quantity);
            currentProduct.setSupplier(supplier);
            currentProduct.setUpdatedAt(System.currentTimeMillis());

            productViewModel.update(currentProduct);

            Toast.makeText(this, "Product updated successfully", Toast.LENGTH_SHORT).show();
            finish();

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