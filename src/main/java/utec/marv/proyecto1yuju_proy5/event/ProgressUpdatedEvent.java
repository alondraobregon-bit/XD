package utec.marv.proyecto1yuju_proy5.event;

public record ProgressUpdatedEvent(Long userId, Integer currentStreak, Integer completedGoals) {
}
