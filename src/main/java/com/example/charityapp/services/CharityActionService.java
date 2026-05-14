package com.example.charityapp.services;

import com.example.charityapp.entities.CharityAction;
import java.math.BigDecimal;
import java.util.List;

public interface CharityActionService {

    // Création
    CharityAction createAction(CharityAction action);

    // Modification
    CharityAction updateAction(Long id, CharityAction updatedAction);

    // Archivage
    void archiveAction(Long id);
    void deleteAction(Long id);

    // Recherche
    CharityAction findById(Long id);
    List<CharityAction> getActionsByOrganization(Long organizationId);
    List<CharityAction> getActiveActions();
    List<CharityAction> getActionsByCategory(Long categoryId);
    List<CharityAction> searchActions(String keyword, Long categoryId);

    // Suivi
    BigDecimal updateCurrentAmount(Long actionId);
    BigDecimal getProgress(Long actionId);
}
