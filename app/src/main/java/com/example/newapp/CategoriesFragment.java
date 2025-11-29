package com.example.newapp;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.newapp.R;

import com.example.newapp.model.Category;
import com.example.newapp.viewModel.CategoryViewModel;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputEditText;

import java.util.List;

public class CategoriesFragment extends Fragment {

    private CategoryViewModel categoryViewModel;
    private RecyclerView recyclerView;
    private CategoryAdapter adapter;
    private TextView emptyView;
    private MaterialButton btnAddCategory;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_categories, container, false);

        initializeViews(view);
        setupRecyclerView();
        setupViewModel();
        setupClickListeners();

        return view;
    }

    private void initializeViews(View view) {
        recyclerView = view.findViewById(R.id.recyclerView);
        emptyView = view.findViewById(R.id.emptyView);
        btnAddCategory = view.findViewById(R.id.btnAddCategory);
    }

    private void setupRecyclerView() {
        adapter = new CategoryAdapter();
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(adapter);

        // Set click listeners for category items
        adapter.setOnItemClickListener(new CategoryAdapter.OnItemClickListener() {
            @Override
            public void onEditClick(Category category) {
                showEditCategoryDialog(category);
            }

            @Override
            public void onDeleteClick(Category category) {
                showDeleteConfirmationDialog(category);
            }

            @Override
            public void onCategoryClick(Category category) {
                // Navigate to products in this category
                // You can implement this later
            }
        });
    }

    private void setupViewModel() {
        CategoryViewModel.Factory factory = new CategoryViewModel.Factory(requireActivity().getApplication());
        categoryViewModel = new ViewModelProvider(this, factory).get(CategoryViewModel.class);

        categoryViewModel.getAllCategories().observe(getViewLifecycleOwner(), categories -> {
            adapter.setCategories(categories);
            toggleEmptyView(categories.isEmpty());
        });
    }

    private void setupClickListeners() {
        btnAddCategory.setOnClickListener(v -> {
            showAddCategoryDialog();
        });
    }

    private void toggleEmptyView(boolean isEmpty) {
        if (isEmpty) {
            recyclerView.setVisibility(View.GONE);
            emptyView.setVisibility(View.VISIBLE);
        } else {
            recyclerView.setVisibility(View.VISIBLE);
            emptyView.setVisibility(View.GONE);
        }
    }

    private void showAddCategoryDialog() {
        View dialogView = LayoutInflater.from(getContext()).inflate(R.layout.dialog_add_category, null);
        TextInputEditText editTextName = dialogView.findViewById(R.id.editTextCategoryName);
        TextInputEditText editTextDescription = dialogView.findViewById(R.id.editTextCategoryDescription);

        new MaterialAlertDialogBuilder(requireContext())
                .setTitle("Add New Category")
                .setView(dialogView)
                .setPositiveButton("Add", (dialog, which) -> {
                    String name = editTextName.getText().toString().trim();
                    String description = editTextDescription.getText().toString().trim();

                    if (!name.isEmpty()) {
                        Category category = new Category(name, description);
                        categoryViewModel.insert(category);
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showEditCategoryDialog(Category category) {
        View dialogView = LayoutInflater.from(getContext()).inflate(R.layout.dialog_add_category, null);
        TextInputEditText editTextName = dialogView.findViewById(R.id.editTextCategoryName);
        TextInputEditText editTextDescription = dialogView.findViewById(R.id.editTextCategoryDescription);

        editTextName.setText(category.getName());
        editTextDescription.setText(category.getDescription());

        new MaterialAlertDialogBuilder(requireContext())
                .setTitle("Edit Category")
                .setView(dialogView)
                .setPositiveButton("Update", (dialog, which) -> {
                    String name = editTextName.getText().toString().trim();
                    String description = editTextDescription.getText().toString().trim();

                    if (!name.isEmpty()) {
                        category.setName(name);
                        category.setDescription(description);
                        categoryViewModel.update(category);
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showDeleteConfirmationDialog(Category category) {
        new MaterialAlertDialogBuilder(requireContext())
                .setTitle("Delete Category")
                .setMessage("Are you sure you want to delete '" + category.getName() + "'?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    categoryViewModel.delete(category);
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}