package utec.marv.proyecto1yuju_proy5.dto;

import com.example.proyecto_dbp.entity.AccountStatus;
import com.example.proyecto_dbp.entity.UserRole;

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
