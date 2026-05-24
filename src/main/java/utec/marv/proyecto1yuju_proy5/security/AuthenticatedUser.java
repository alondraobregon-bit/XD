package utec.marv.proyecto1yuju_proy5.security;


import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import utec.marv.proyecto1yuju_proy5.entity.UserRole;

import java.util.Collection;
import java.util.List;

public record AuthenticatedUser(Long id, String email, String password, UserRole role) implements UserDetails {
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + role.name()));
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return email;
    }
}
