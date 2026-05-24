package com.example.proyecto_dbp.mapper;

import com.example.proyecto_dbp.dto.MaterialDtos.MaterialResponse;
import com.example.proyecto_dbp.dto.MarketplaceDtos.ListingResponse;
import com.example.proyecto_dbp.dto.MarketplaceDtos.TransactionResponse;
import com.example.proyecto_dbp.dto.PlannerDtos.PlannerResponse;
import com.example.proyecto_dbp.dto.ProgressDtos.ProgressResponse;
import com.example.proyecto_dbp.dto.RecommendationDtos.RecommendationResponse;
import com.example.proyecto_dbp.dto.UserResponse;
import com.example.proyecto_dbp.entity.AcademicMaterial;
import com.example.proyecto_dbp.entity.AiRecommendation;
import com.example.proyecto_dbp.entity.MarketplaceListing;
import com.example.proyecto_dbp.entity.MarketplaceTransaction;
import com.example.proyecto_dbp.entity.Progress;
import com.example.proyecto_dbp.entity.StudyPlanner;
import com.example.proyecto_dbp.entity.User;
import org.springframework.stereotype.Component;

@Component
public class ApiMapper {
    public UserResponse toUserResponse(User user) {
        return new UserResponse(user.getId(), user.getFirstName(), user.getLastName(), user.getEmail(),
                user.getUsername(), user.getAge(), user.getRole(), user.getAccountStatus(), user.getRegisteredAt());
    }

    public MaterialResponse toMaterialResponse(AcademicMaterial material) {
        return new MaterialResponse(material.getId(), material.getTitle(), material.getDescription(),
                material.getMaterialType(), material.getCategory(), material.getPrice(), material.getFileUrl(),
                material.getPublishedAt(), material.isAvailable(), material.getOwner().getId(),
                material.getOwner().getUsername());
    }

    public ListingResponse toListingResponse(MarketplaceListing listing) {
        return new ListingResponse(listing.getId(), listing.getMaterial().getId(), listing.getMaterial().getTitle(),
                listing.getTransactionType(), listing.getPublicationStatus(), listing.getStock(),
                listing.getPublishedAt(), listing.getSeller().getId(), listing.getSeller().getUsername());
    }

    public TransactionResponse toTransactionResponse(MarketplaceTransaction transaction) {
        return new TransactionResponse(transaction.getId(), transaction.getBuyer().getId(),
                transaction.getSeller().getId(), transaction.getMaterial().getId(), transaction.getMaterial().getTitle(),
                transaction.getAmount(), transaction.getPaymentMethod(), transaction.getStatus(),
                transaction.getTransactionDate());
    }

    public PlannerResponse toPlannerResponse(StudyPlanner planner) {
        return new PlannerResponse(planner.getId(), planner.getUser().getId(), planner.getWeeklyGoal(),
                planner.getTargetHours(), planner.getStartDate(), planner.getEndDate(), planner.getPriority(),
                planner.getPlanStatus());
    }

    public ProgressResponse toProgressResponse(Progress progress) {
        return new ProgressResponse(progress.getId(), progress.getUser().getId(), progress.getStudyHours(),
                progress.getCompletedGoals(), progress.getCurrentStreak(), progress.getMotivationLevel(),
                progress.getLastUpdatedAt());
    }

    public RecommendationResponse toRecommendationResponse(AiRecommendation recommendation) {
        return new RecommendationResponse(recommendation.getId(), recommendation.getUser().getId(),
                recommendation.getContent(), recommendation.getRecommendationType(), recommendation.getRelevance(),
                recommendation.getGeneratedAt());
    }
}
