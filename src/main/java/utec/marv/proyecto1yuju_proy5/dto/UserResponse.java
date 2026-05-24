package utec.marv.proyecto1yuju_proy5.dto;



import utec.marv.proyecto1yuju_proy5.entity.AccountStatus;
import utec.marv.proyecto1yuju_proy5.entity.UserRole;

import java.time.Instant;

public record UserResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        String username,
        Integer age,
        UserRole role,
        AccountStatus accountStatus,
        Instant registeredAt) {
}
