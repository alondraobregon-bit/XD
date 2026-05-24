package utec.marv.proyecto1yuju_proy5.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "study_planners")
public class StudyPlanner {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @NotBlank
    @Size(max = 250)
    @Column(nullable = false, length = 250)
    private String weeklyGoal;

    @Min(1)
    @Column(nullable = false)
    private Integer targetHours;

    @NotNull
    @Column(nullable = false)
    private LocalDate startDate;

    @FutureOrPresent
    @NotNull
    @Column(nullable = false)
    private LocalDate endDate;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Priority priority;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private PlanStatus planStatus = PlanStatus.ACTIVE;
}
