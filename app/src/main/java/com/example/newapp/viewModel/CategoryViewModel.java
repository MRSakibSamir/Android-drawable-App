package com.example.newapp.viewModel;


import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import android.app.Application;

import com.example.newapp.db.AppDatabase;
import com.example.newapp.db.CategoryDao;
import com.example.newapp.model.Category;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CategoryViewModel extends ViewModel {
    private CategoryDao categoryDao;
    private ExecutorService executorService;

    public CategoryViewModel(Application application) {
        AppDatabase database = AppDatabase.getInstance(application);
        categoryDao = database.categoryDao();
        executorService = Executors.newSingleThreadExecutor();
    }

    public void insert(Category category) {
        executorService.execute(() -> categoryDao.insert(category));
    }

    public void update(Category category) {
        executorService.execute(() -> categoryDao.update(category));
    }

    public void delete(Category category) {
        executorService.execute(() -> categoryDao.delete(category));
    }

    public LiveData<List<Category>> getAllCategories() {
        return categoryDao.getAllCategories();
    }

    public LiveData<Category> getCategoryById(int id) {
        return categoryDao.getCategoryById(id);
    }

    public LiveData<List<Category>> searchCategories(String query) {
        return categoryDao.searchCategories("%" + query + "%");
    }

    public void incrementProductCount(int categoryId) {
        executorService.execute(() -> categoryDao.incrementProductCount(categoryId));
    }

    public void decrementProductCount(int categoryId) {
        executorService.execute(() -> categoryDao.decrementProductCount(categoryId));
    }

    public static class Factory implements ViewModelProvider.Factory {
        private Application application;

        public Factory(Application application) {
            this.application = application;
        }

        @Override
        public <T extends ViewModel> T create(Class<T> modelClass) {
            if (modelClass.isAssignableFrom(CategoryViewModel.class)) {
                return (T) new CategoryViewModel(application);
            }
            throw new IllegalArgumentException("Unknown ViewModel class");
        }
    }
}