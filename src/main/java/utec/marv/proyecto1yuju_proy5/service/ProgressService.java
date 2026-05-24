package utec.marv.proyecto1yuju_proy5.service;


import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import utec.marv.proyecto1yuju_proy5.dto.ProgressDtos.*;
import utec.marv.proyecto1yuju_proy5.entity.Progress;
import utec.marv.proyecto1yuju_proy5.entity.User;
import utec.marv.proyecto1yuju_proy5.event.ProgressUpdatedEvent;
import utec.marv.proyecto1yuju_proy5.exception.ResourceNotFoundException;
import utec.marv.proyecto1yuju_proy5.mapper.ApiMapper;
import utec.marv.proyecto1yuju_proy5.repository.ProgressRepository;
import utec.marv.proyecto1yuju_proy5.repository.UserRepository;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class ProgressService {
    private final ProgressRepository progressRepository;
    private final UserRepository userRepository;
    private final ApiMapper mapper;
    private final ApplicationEventPublisher eventPublisher;

    @Transactional
    public ProgressResponse update(Long userId, UpdateProgressRequest request) {
        User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Progress progress = progressRepository.findByUserId(userId).orElseGet(Progress::new);
        progress.setUser(user);
        progress.setStudyHours(request.studyHours());
        progress.setCompletedGoals(request.completedGoals());
        progress.setCurrentStreak(request.currentStreak());
        progress.setMotivationLevel(request.motivationLevel());
        progress.setLastUpdatedAt(Instant.now());
        Progress saved = progressRepository.save(progress);
        eventPublisher.publishEvent(new ProgressUpdatedEvent(userId, saved.getCurrentStreak(), saved.getCompletedGoals()));
        return mapper.toProgressResponse(saved);
    }

    @Transactional(readOnly = true)
    public ProgressResponse findByUser(Long userId) {
        return progressRepository.findByUserId(userId).map(mapper::toProgressResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Progress not found"));
    }
}
