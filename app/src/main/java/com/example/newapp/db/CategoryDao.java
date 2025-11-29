package com.example.newapp.db;


import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;


import com.example.newapp.model.Category;

import java.util.List;

@Dao
public interface CategoryDao {
    @Insert
    void insert(Category category);

    @Update
    void update(Category category);

    @Delete
    void delete(Category category);

    @Query("SELECT * FROM categories ORDER BY name ASC")
    LiveData<List<Category>> getAllCategories();

    @Query("SELECT * FROM categories WHERE id = :id")
    LiveData<Category> getCategoryById(int id);

    @Query("SELECT * FROM categories WHERE name LIKE :query")
    LiveData<List<Category>> searchCategories(String query);

    @Query("UPDATE categories SET productCount = productCount + 1 WHERE id = :categoryId")
    void incrementProductCount(int categoryId);

    @Query("UPDATE categories SET productCount = productCount - 1 WHERE id = :categoryId")
    void decrementProductCount(int categoryId);
}