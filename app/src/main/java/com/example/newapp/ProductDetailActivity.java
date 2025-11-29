package com.example.newapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelProvider;

import com.example.newapp.model.Product;
import com.example.newapp.viewModel.ProductViewModel;


public class ProductDetailActivity extends AppCompatActivity {

    private TextView textViewName, textViewDescription, textViewCategory,
            textViewPrice, textViewQuantity, textViewSupplier;
    private Button buttonEdit, buttonDelete;
    private ProductViewModel productViewModel;
    private Product currentProduct;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        // Setup toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Product Details");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        initializeViews();
        setupViewModel();
        loadProductData();
        setupClickListeners();
    }

    private void initializeViews() {
        textViewName = findViewById(R.id.textViewName);
        textViewDescription = findViewById(R.id.textViewDescription);
        textViewCategory = findViewById(R.id.textViewCategory);
        textViewPrice = findViewById(R.id.textViewPrice);
        textViewQuantity = findViewById(R.id.textViewQuantity);
        textViewSupplier = findViewById(R.id.textViewSupplier);
        buttonEdit = findViewById(R.id.buttonEdit);
        buttonDelete = findViewById(R.id.buttonDelete);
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
                    displayProductData(product);
                }
            });
        }
    }

    private void displayProductData(Product product) {
        textViewName.setText(product.getName());
        textViewDescription.setText(product.getDescription().isEmpty() ? "No description" : product.getDescription());
        textViewCategory.setText(product.getCategory());
        textViewPrice.setText(String.format("$%.2f", product.getPrice()));
        textViewQuantity.setText(String.valueOf(product.getQuantity()));
        textViewSupplier.setText(product.getSupplier().isEmpty() ? "No supplier" : product.getSupplier());

        // Change color for low stock
        if (product.getQuantity() < 10) {
            textViewQuantity.setTextColor(getColor(android.R.color.holo_red_dark));
        }
    }

    private void setupClickListeners() {
        buttonEdit.setOnClickListener(view -> {
            // Open edit activity
            Intent intent = new Intent(this, EditProductActivity.class);
            intent.putExtra("product_id", currentProduct.getId());
            startActivity(intent);
        });

        buttonDelete.setOnClickListener(view -> {
            if (currentProduct != null) {
                productViewModel.delete(currentProduct);
                Toast.makeText(this, "Product deleted", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}