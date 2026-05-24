package utec.marv.proyecto1yuju_proy5.dto;


import jakarta.validation.constraints.*;
import utec.marv.proyecto1yuju_proy5.entity.UserRole;

public final class AuthDtos {
    private AuthDtos() {
    }

    public record RegisterRequest(
            @NotBlank @Size(max = 80) String firstName,
            @NotBlank @Size(max = 80) String lastName,
            @Email @NotBlank String email,
            @NotBlank @Size(min = 8, max = 80)
            @Pattern(regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d).+$", message = "Password must contain uppercase, lowercase and number")
            String password,
            @NotBlank @Size(min = 3, max = 40) String username,
            @NotNull @Min(13) @Max(100) Integer age,
            UserRole role) {
    }

    public record LoginRequest(@Email @NotBlank String email, @NotBlank String password) {
    }

    public record RefreshTokenRequest(@NotBlank String refreshToken) {
    }

    public record AuthResponse(String accessToken, String refreshToken, UserResponse user) {
    }
}
