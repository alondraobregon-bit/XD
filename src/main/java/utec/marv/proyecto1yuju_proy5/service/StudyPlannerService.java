package utec.marv.proyecto1yuju_proy5.service;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import utec.marv.proyecto1yuju_proy5.dto.PlannerDtos.*;
import utec.marv.proyecto1yuju_proy5.entity.StudyPlanner;
import utec.marv.proyecto1yuju_proy5.entity.User;
import utec.marv.proyecto1yuju_proy5.exception.InvalidOperationException;
import utec.marv.proyecto1yuju_proy5.exception.ResourceNotFoundException;
import utec.marv.proyecto1yuju_proy5.mapper.ApiMapper;
import utec.marv.proyecto1yuju_proy5.repository.StudyPlannerRepository;
import utec.marv.proyecto1yuju_proy5.repository.UserRepository;

@Service
@RequiredArgsConstructor
public class StudyPlannerService {
    private final StudyPlannerRepository plannerRepository;
    private final UserRepository userRepository;
    private final ApiMapper mapper;

    @Transactional
    public PlannerResponse upsert(Long userId, UpsertPlannerRequest request) {
        if (request.endDate().isBefore(request.startDate())) {
            throw new InvalidOperationException("End date must be after start date");
        }
        User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        StudyPlanner planner = plannerRepository.findByUserId(userId).orElseGet(StudyPlanner::new);
        planner.setUser(user);
        planner.setWeeklyGoal(request.weeklyGoal());
        planner.setTargetHours(request.targetHours());
        planner.setStartDate(request.startDate());
        planner.setEndDate(request.endDate());
        planner.setPriority(request.priority());
        planner.setPlanStatus(request.planStatus());
        return mapper.toPlannerResponse(plannerRepository.save(planner));
    }

    @Transactional(readOnly = true)
    public PlannerResponse findByUser(Long userId) {
        return plannerRepository.findByUserId(userId).map(mapper::toPlannerResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Planner not found"));
    }
}
