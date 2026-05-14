package com.example.charityapp.repositories;

import com.example.charityapp.entities.CharityAction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CharityActionRepository extends JpaRepository<CharityAction, Long> {

    // ✅ Recherche par organisation
    List<CharityAction> findByOrganizationId(Long organizationId);

    // ✅ Recherche par statut
    List<CharityAction> findByStatus(String status);

    // ✅ Recherche par catégorie
    List<CharityAction> findByCategoryId(Long categoryId);

    // ✅ Recherche par mot-clé dans le titre
    List<CharityAction> findByTitleContaining(String keyword);

    // ✅ Recherche par mot-clé et catégorie
    List<CharityAction> findByTitleContainingAndCategoryId(String keyword, Long categoryId);

    // ✅ Actions actives par catégorie
    List<CharityAction> findByStatusAndCategoryId(String status, Long categoryId);
}