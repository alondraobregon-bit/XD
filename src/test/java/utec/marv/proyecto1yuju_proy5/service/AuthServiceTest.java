package utec.marv.proyecto1yuju_proy5.service;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import utec.marv.proyecto1yuju_proy5.dto.AuthDtos.*;
import utec.marv.proyecto1yuju_proy5.entity.User;
import utec.marv.proyecto1yuju_proy5.entity.UserRole;
import utec.marv.proyecto1yuju_proy5.exception.DuplicateResourceException;
import utec.marv.proyecto1yuju_proy5.mapper.ApiMapper;
import utec.marv.proyecto1yuju_proy5.repository.UserRepository;
import utec.marv.proyecto1yuju_proy5.security.JwtService;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {
    @Mock private UserRepository userRepository;
    @Mock private PasswordEncoder passwordEncoder;
    @Mock private AuthenticationManager authenticationManager;
    @Mock private JwtService jwtService;
    @Mock private ApiMapper mapper;
    @Mock private ApplicationEventPublisher eventPublisher;
    @InjectMocks private AuthService authService;

    @Test
    void shouldRegisterUserWhenEmailAndUsernameAreUnique() {
        when(passwordEncoder.encode("Password1")).thenReturn("encoded");
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> {
            User user = invocation.getArgument(0);
            user.setId(1L);
            return user;
        });
        when(jwtService.generateAccessToken(any(User.class))).thenReturn("access");
        when(jwtService.generateRefreshToken(any(User.class))).thenReturn("refresh");

        var response = authService.register(request());

        assertThat(response.accessToken()).isEqualTo("access");
    }

    @Test
    void shouldThrowDuplicateResourceWhenEmailExists() {
        when(userRepository.existsByEmail("ana@test.com")).thenReturn(true);

        assertThatThrownBy(() -> authService.register(request()))
                .isInstanceOf(DuplicateResourceException.class);
    }

    private RegisterRequest request() {
        return new RegisterRequest("Ana", "Lopez", "ana@test.com", "Password1", "ana", 20, UserRole.STUDENT);
    }
}
