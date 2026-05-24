package utec.marv.proyecto1yuju_proy5.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "progress_records")
public class Progress {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Min(0)
    @Column(nullable = false)
    private Integer studyHours = 0;

    @Min(0)
    @Column(nullable = false)
    private Integer completedGoals = 0;

    @Min(0)
    @Column(nullable = false)
    private Integer currentStreak = 0;

    @Min(1)
    @Max(10)
    @Column(nullable = false)
    private Integer motivationLevel = 5;

    @Column(nullable = false)
    private Instant lastUpdatedAt = Instant.now();
}
