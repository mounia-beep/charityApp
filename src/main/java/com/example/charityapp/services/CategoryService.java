package com.example.charityapp.services;

import com.example.charityapp.entities.Category;
import java.util.List;

public interface CategoryService {

    // Création
    Category createCategory(Category category);

    // Modification
    Category updateCategory(Long id, Category updatedCategory);

    // Suppression
    void deleteCategory(Long id);

    // Recherche
    Category findById(Long id);
    Category findByName(String name);
    List<Category> getAllCategories();
    List<Category> getActiveCategories();

    // Utilitaires
    boolean existsByName(String name);
    int countCategories();
}