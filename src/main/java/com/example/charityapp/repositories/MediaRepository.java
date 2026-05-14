package com.example.charityapp.repositories;

import com.example.charityapp.entities.Media;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MediaRepository extends JpaRepository<Media, Long> {

    // ✅ Recherche par action
    List<Media> findByCharityActionId(Long charityActionId);

    // ✅ Recherche image principale
    List<Media> findByCharityActionIdAndPrimaryTrue(Long charityActionId);

    // ✅ Compter les médias d'une action
    int countByCharityActionId(Long charityActionId);

    // ✅ Supprimer tous les médias d'une action
    void deleteByCharityActionId(Long charityActionId);
}