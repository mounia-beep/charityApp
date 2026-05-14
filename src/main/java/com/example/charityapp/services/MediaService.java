package com.example.charityapp.services;

import com.example.charityapp.entities.Media;
import java.util.List;

public interface MediaService {

    // Gestion des médias
    Media addMedia(Media media);
    Media updateMedia(Long id, Media updatedMedia);
    void deleteMedia(Long id);
    void deleteMediaByAction(Long actionId);

    // Recherche
    Media findById(Long id);
    List<Media> getMediaByAction(Long actionId);
    List<Media> getPrimaryMediaByAction(Long actionId);

    // Utilitaires
    Media setAsPrimary(Long mediaId, Long actionId);
    boolean hasMedia(Long actionId);
    int countMediaByAction(Long actionId);
}