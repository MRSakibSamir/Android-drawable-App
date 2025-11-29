package com.example.newapp.viewModel;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import android.app.Application;

import com.example.newapp.db.AppDatabase;
import com.example.newapp.db.ProductDao;
import com.example.newapp.model.Product;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ProductViewModel extends ViewModel {
    private ProductDao productDao;
    private ExecutorService executorService;

    public ProductViewModel(Application application) {
        AppDatabase database = AppDatabase.getInstance(application);
        productDao = database.productDao();
        executorService = Executors.newSingleThreadExecutor();
    }

    public void insert(Product product) {
        executorService.execute(() -> productDao.insert(product));
    }

    public void update(Product product) {
        executorService.execute(() -> productDao.update(product));
    }

    public void delete(Product product) {
        executorService.execute(() -> productDao.delete(product));
    }

    public LiveData<List<Product>> getAllProducts() {
        return productDao.getAllProducts();
    }

    // Add this method
    public LiveData<Product> getProductById(int id) {
        return productDao.getProductById(id);
    }

    public LiveData<List<Product>> getLowStockProducts() {
        return productDao.getLowStockProducts(10);
    }

    public LiveData<List<Product>> searchProducts(String query) {
        return productDao.searchProducts("%" + query + "%");
    }

    public static class Factory implements ViewModelProvider.Factory {
        private Application application;

        public Factory(Application application) {
            this.application = application;
        }

        @NonNull
        @Override
        public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
            if (modelClass.isAssignableFrom(ProductViewModel.class)) {
                return (T) new ProductViewModel(application);
            }
            throw new IllegalArgumentException("Unknown ViewModel class");
        }
    }
}