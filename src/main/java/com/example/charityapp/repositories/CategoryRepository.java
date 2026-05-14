package com.example.charityapp.repositories;

import com.example.charityapp.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

    // ✅ Recherche par nom
    Optional<Category> findByName(String name);

    // ✅ Catégories actives
    List<Category> findByActiveTrue();

    // ✅ Vérifier si nom existe
    boolean existsByName(String name);
}