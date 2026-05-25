package utec.marv.proyecto1yuju_proy5.controller;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import utec.marv.proyecto1yuju_proy5.dto.AuthDtos.AuthResponse;
import utec.marv.proyecto1yuju_proy5.dto.UserResponse;
import utec.marv.proyecto1yuju_proy5.entity.AccountStatus;
import utec.marv.proyecto1yuju_proy5.entity.UserRole;
import utec.marv.proyecto1yuju_proy5.security.CustomUserDetailsService;
import utec.marv.proyecto1yuju_proy5.security.JwtService;
import utec.marv.proyecto1yuju_proy5.security.SecurityErrorWriter;
import utec.marv.proyecto1yuju_proy5.service.AuthService;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AuthController.class)
class AuthControllerTest {
    @Autowired private MockMvc mockMvc;
    @MockitoBean private AuthService authService;
    @MockitoBean private JwtService jwtService;
    @MockitoBean private CustomUserDetailsService userDetailsService;
    @MockitoBean private SecurityErrorWriter securityErrorWriter;

    @Test
    void shouldReturnCreatedWhenRegisterIsValid() throws Exception {
        when(authService.register(any())).thenReturn(new AuthResponse("access", "refresh",
                new UserResponse(1L, "Ana", "Lopez", "ana@test.com", "ana", 20, UserRole.STUDENT,
                        AccountStatus.ACTIVE, null)));

        mockMvc.perform(post("/api/v1/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"firstName\":\"Ana\",\"lastName\":\"Lopez\",\"email\":\"ana@test.com\",\"password\":\"Password1\",\"username\":\"ana\",\"age\":20}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.accessToken").value("access"));
    }

    @Test
    void shouldReturnCreatedWhenRegisterHasStaleAuthorizationHeader() throws Exception {
        when(authService.register(any())).thenReturn(new AuthResponse("access", "refresh",
                new UserResponse(1L, "Ana", "Lopez", "ana@test.com", "ana", 20, UserRole.STUDENT,
                        AccountStatus.ACTIVE, null)));

        mockMvc.perform(post("/api/v1/auth/register")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer stale-token")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"firstName\":\"Ana\",\"lastName\":\"Lopez\",\"email\":\"ana@test.com\",\"password\":\"Password1\",\"username\":\"ana\",\"age\":20}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.accessToken").value("access"));
    }
}
