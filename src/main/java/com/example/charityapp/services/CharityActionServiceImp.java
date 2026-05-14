package com.example.charityapp.services;

import com.example.charityapp.entities.CharityAction;
import com.example.charityapp.repositories.CharityActionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CharityActionServiceImp implements CharityActionService {

    @Autowired
    private CharityActionRepository charityActionRepository;

    @Override
    public CharityAction createAction(CharityAction action) {
        action.setCreationDate(LocalDateTime.now());
        action.setLastUpdateDate(LocalDateTime.now());
        action.setStatus("ACTIVE");
        action.setCurrentAmount(BigDecimal.ZERO);
        return charityActionRepository.save(action);
    }

    @Override
    public CharityAction updateAction(Long id, CharityAction updatedAction) {
        CharityAction existing = findById(id);
        if (existing != null) {
            updatedAction.setId(id);
            updatedAction.setCreationDate(existing.getCreationDate());
            updatedAction.setLastUpdateDate(LocalDateTime.now());
            updatedAction.setCurrentAmount(existing.getCurrentAmount());
            return charityActionRepository.save(updatedAction);
        }
        throw new RuntimeException("Action non trouvée");
    }

    @Override
    public void archiveAction(Long id) {
        CharityAction action = findById(id);
        if (action != null) {
            action.setStatus("ARCHIVED");
            charityActionRepository.save(action);
        }
    }

    @Override
    public void deleteAction(Long id) {
        CharityAction action = findById(id);
        if (action != null) {
            charityActionRepository.delete(action);
        }
    }

    @Override
    public CharityAction findById(Long id) {
        return charityActionRepository.findById(id).orElse(null);
    }

    @Override
    public List<CharityAction> getActionsByOrganization(Long organizationId) {
        return charityActionRepository.findByOrganizationId(organizationId);
    }

    @Override
    public List<CharityAction> getActiveActions() {
        return charityActionRepository.findByStatus("ACTIVE");
    }

    @Override
    public List<CharityAction> getActionsByCategory(Long categoryId) {
        return charityActionRepository.findByCategoryId(categoryId);
    }

    @Override
    public List<CharityAction> searchActions(String keyword, Long categoryId) {
        if (keyword != null && !keyword.isEmpty() && categoryId != null) {
            return charityActionRepository.findByTitleContainingAndCategoryId(keyword, categoryId);
        } else if (keyword != null && !keyword.isEmpty()) {
            return charityActionRepository.findByTitleContaining(keyword);
        } else if (categoryId != null) {
            return charityActionRepository.findByCategoryId(categoryId);
        }
        return getActiveActions();
    }

    @Override
    public BigDecimal updateCurrentAmount(Long actionId) {
        // À compléter avec DonationService
        return BigDecimal.ZERO;
    }

    @Override
    public BigDecimal getProgress(Long actionId) {
        CharityAction action = findById(actionId);
        if (action != null && action.getFundraisingGoal().compareTo(BigDecimal.ZERO) > 0) {
            return action.getCurrentAmount()
                    .multiply(new BigDecimal(100))
                    .divide(action.getFundraisingGoal(), 2, BigDecimal.ROUND_HALF_UP);
        }
        return BigDecimal.ZERO;
    }
}