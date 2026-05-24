package utec.marv.proyecto1yuju_proy5.service;


import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import utec.marv.proyecto1yuju_proy5.dto.AuthDtos.*;
import utec.marv.proyecto1yuju_proy5.entity.AccountStatus;
import utec.marv.proyecto1yuju_proy5.entity.User;
import utec.marv.proyecto1yuju_proy5.entity.UserRole;
import utec.marv.proyecto1yuju_proy5.event.UserRegisteredEvent;
import utec.marv.proyecto1yuju_proy5.exception.DuplicateResourceException;
import utec.marv.proyecto1yuju_proy5.exception.UnauthorizedException;
import utec.marv.proyecto1yuju_proy5.mapper.ApiMapper;
import utec.marv.proyecto1yuju_proy5.repository.UserRepository;
import utec.marv.proyecto1yuju_proy5.security.JwtService;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final ApiMapper mapper;
    private final ApplicationEventPublisher eventPublisher;

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("Email already registered");
        }
        if (userRepository.existsByUsername(request.username())) {
            throw new DuplicateResourceException("Username already registered");
        }
        User user = new User();
        user.setFirstName(request.firstName());
        user.setLastName(request.lastName());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setUsername(request.username());
        user.setAge(request.age());
        user.setRole(request.role() == null ? UserRole.STUDENT : request.role());
        user.setAccountStatus(AccountStatus.ACTIVE);
        User saved = userRepository.save(user);
        eventPublisher.publishEvent(new UserRegisteredEvent(saved.getId(), saved.getEmail(), saved.getFirstName()));
        return tokens(saved);
    }

    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.email(), request.password()));
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new UnauthorizedException("Invalid credentials"));
        return tokens(user);
    }

    @Transactional(readOnly = true)
    public AuthResponse refresh(RefreshTokenRequest request) {
        if (!jwtService.isRefreshToken(request.refreshToken())) {
            throw new UnauthorizedException("Refresh token required");
        }
        String email = jwtService.parse(request.refreshToken()).getSubject();
        User user = userRepository.findByEmail(email).orElseThrow(() -> new UnauthorizedException("Invalid token"));
        return tokens(user);
    }

    private AuthResponse tokens(User user) {
        return new AuthResponse(jwtService.generateAccessToken(user), jwtService.generateRefreshToken(user),
                mapper.toUserResponse(user));
    }
}
