package com.example.charityapp.services;

import com.example.charityapp.entities.Category;
import com.example.charityapp.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public Category createCategory(Category category) {
        // Vérifier si une catégorie avec le même nom existe déjà
        if (existsByName(category.getName())) {
            throw new RuntimeException("Une catégorie avec ce nom existe déjà");
        }

        // Par défaut, la catégorie est active
        category.setActive(true);

        return categoryRepository.save(category);
    }

    @Override
    public Category updateCategory(Long id, Category updatedCategory) {
        Category existing = findById(id);
        if (existing == null) {
            throw new RuntimeException("Catégorie non trouvée");
        }

        // Vérifier si le nouveau nom n'est pas déjà utilisé par une autre catégorie
        if (!existing.getName().equals(updatedCategory.getName())
                && existsByName(updatedCategory.getName())) {
            throw new RuntimeException("Une catégorie avec ce nom existe déjà");
        }

        existing.setName(updatedCategory.getName());
        existing.setDescription(updatedCategory.getDescription());
        existing.setIcon(updatedCategory.getIcon());
        existing.setActive(updatedCategory.isActive());

        return categoryRepository.save(existing);
    }

    @Override
    public void deleteCategory(Long id) {
        Category category = findById(id);
        if (category == null) {
            throw new RuntimeException("Catégorie non trouvée");
        }

        // ⚠️ Ici, tu pourras ajouter une vérification :
        // Vérifier si des actions utilisent cette catégorie
        // Si oui, ne pas supprimer ou les reassigner

        categoryRepository.delete(category);
    }

    @Override
    public Category findById(Long id) {
        return categoryRepository.findById(id).orElse(null);
    }

    @Override
    public Category findByName(String name) {
        return categoryRepository.findByName(name).orElse(null);
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public List<Category> getActiveCategories() {
        return categoryRepository.findByActiveTrue();
    }

    @Override
    public boolean existsByName(String name) {
        return categoryRepository.existsByName(name);
    }

    @Override
    public int countCategories() {
        return (int) categoryRepository.count();
    }
}