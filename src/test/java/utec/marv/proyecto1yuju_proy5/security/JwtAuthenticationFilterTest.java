package utec.marv.proyecto1yuju_proy5.security;

import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;

class JwtAuthenticationFilterTest {
    private final JwtAuthenticationFilter filter = new JwtAuthenticationFilter(
            mock(JwtService.class),
            mock(CustomUserDetailsService.class),
            new SecurityErrorWriter());

    @Test
    void shouldNotFilterAuthEndpoints() {
        MockHttpServletRequest request = new MockHttpServletRequest("POST", "/api/v1/auth/register");

        assertThat(filter.shouldNotFilter(request)).isTrue();
    }

    @Test
    void shouldNotFilterCorsPreflightRequests() {
        MockHttpServletRequest request = new MockHttpServletRequest("OPTIONS", "/api/v1/materials");

        assertThat(filter.shouldNotFilter(request)).isTrue();
    }

    @Test
    void shouldFilterProtectedEndpoints() {
        MockHttpServletRequest request = new MockHttpServletRequest("GET", "/api/v1/users");

        assertThat(filter.shouldNotFilter(request)).isFalse();
    }
}

