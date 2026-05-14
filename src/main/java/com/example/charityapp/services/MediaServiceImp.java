package com.example.charityapp.services;

import com.example.charityapp.entities.Media;
import com.example.charityapp.repositories.MediaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MediaServiceImp implements MediaService {

    @Autowired
    private MediaRepository mediaRepository;

    @Override
    public Media addMedia(Media media) {
        media.setUploadDate(LocalDateTime.now());

        // Si c'est le premier média de l'action, le mettre comme principal
        if (countMediaByAction(media.getCharityActionId()) == 0) {
            media.setPrimary(true);
        }

        return mediaRepository.save(media);
    }

    @Override
    public Media updateMedia(Long id, Media updatedMedia) {
        Media existing = findById(id);
        if (existing != null) {
            updatedMedia.setId(id);
            updatedMedia.setUploadDate(existing.getUploadDate());
            updatedMedia.setCharityActionId(existing.getCharityActionId());
            return mediaRepository.save(updatedMedia);
        }
        throw new RuntimeException("Média non trouvé");
    }

    @Override
    public void deleteMedia(Long id) {
        Media media = findById(id);
        if (media != null) {
            // Si c'était le média principal, définir un autre comme principal
            if (media.isPrimary()) {
                List<Media> otherMedia = getMediaByAction(media.getCharityActionId());
                if (!otherMedia.isEmpty()) {
                    Media newPrimary = otherMedia.get(0);
                    newPrimary.setPrimary(true);
                    mediaRepository.save(newPrimary);
                }
            }
            mediaRepository.delete(media);
        }
    }

    @Override
    public void deleteMediaByAction(Long actionId) {
        List<Media> medias = getMediaByAction(actionId);
        mediaRepository.deleteAll(medias);
    }

    @Override
    public Media findById(Long id) {
        return mediaRepository.findById(id).orElse(null);
    }

    @Override
    public List<Media> getMediaByAction(Long actionId) {
        return mediaRepository.findByCharityActionId(actionId);
    }

    @Override
    public List<Media> getPrimaryMediaByAction(Long actionId) {
        return mediaRepository.findByCharityActionIdAndPrimaryTrue(actionId);
    }

    @Override
    public Media setAsPrimary(Long mediaId, Long actionId) {
        // Enlever le statut primary de tous les médias de l'action
        List<Media> actionMedia = getMediaByAction(actionId);
        for (Media m : actionMedia) {
            if (m.isPrimary()) {
                m.setPrimary(false);
                mediaRepository.save(m);
            }
        }

        // Définir le nouveau média comme principal
        Media media = findById(mediaId);
        if (media != null) {
            media.setPrimary(true);
            return mediaRepository.save(media);
        }
        throw new RuntimeException("Média non trouvé");
    }

    @Override
    public boolean hasMedia(Long actionId) {
        return countMediaByAction(actionId) > 0;
    }

    @Override
    public int countMediaByAction(Long actionId) {
        return mediaRepository.countByCharityActionId(actionId);
    }
}