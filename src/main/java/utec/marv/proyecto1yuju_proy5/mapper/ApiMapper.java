package utec.marv.proyecto1yuju_proy5.mapper;


import org.springframework.stereotype.Component;
import utec.marv.proyecto1yuju_proy5.dto.*;
import utec.marv.proyecto1yuju_proy5.entity.*;

@Component
public class ApiMapper {
    public UserResponse toUserResponse(User user) {
        return new UserResponse(user.getId(), user.getFirstName(), user.getLastName(), user.getEmail(),
                user.getUsername(), user.getAge(), user.getRole(), user.getAccountStatus(), user.getRegisteredAt());
    }

    public MaterialDtos.MaterialResponse toMaterialResponse(AcademicMaterial material) {
        return new MaterialDtos.MaterialResponse(material.getId(), material.getTitle(), material.getDescription(),
                material.getMaterialType(), material.getCategory(), material.getPrice(), material.getFileUrl(),
                material.getPublishedAt(), material.isAvailable(), material.getOwner().getId(),
                material.getOwner().getUsername());
    }

    public MarketplaceDtos.ListingResponse toListingResponse(MarketplaceListing listing) {
        return new MarketplaceDtos.ListingResponse(listing.getId(), listing.getMaterial().getId(), listing.getMaterial().getTitle(),
                listing.getTransactionType(), listing.getPublicationStatus(), listing.getStock(),
                listing.getPublishedAt(), listing.getSeller().getId(), listing.getSeller().getUsername());
    }

    public MarketplaceDtos.TransactionResponse toTransactionResponse(MarketplaceTransaction transaction) {
        return new MarketplaceDtos.TransactionResponse(transaction.getId(), transaction.getBuyer().getId(),
                transaction.getSeller().getId(), transaction.getMaterial().getId(), transaction.getMaterial().getTitle(),
                transaction.getAmount(), transaction.getPaymentMethod(), transaction.getStatus(),
                transaction.getTransactionDate());
    }

    public PlannerDtos.PlannerResponse toPlannerResponse(StudyPlanner planner) {
        return new PlannerDtos.PlannerResponse(planner.getId(), planner.getUser().getId(), planner.getWeeklyGoal(),
                planner.getTargetHours(), planner.getStartDate(), planner.getEndDate(), planner.getPriority(),
                planner.getPlanStatus());
    }

    public ProgressDtos.ProgressResponse toProgressResponse(Progress progress) {
        return new ProgressDtos.ProgressResponse(progress.getId(), progress.getUser().getId(), progress.getStudyHours(),
                progress.getCompletedGoals(), progress.getCurrentStreak(), progress.getMotivationLevel(),
                progress.getLastUpdatedAt());
    }

    public RecommendationDtos.RecommendationResponse toRecommendationResponse(AiRecommendation recommendation) {
        return new RecommendationDtos.RecommendationResponse(recommendation.getId(), recommendation.getUser().getId(),
                recommendation.getContent(), recommendation.getRecommendationType(), recommendation.getRelevance(),
                recommendation.getGeneratedAt());
    }
}
