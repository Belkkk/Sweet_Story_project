package com.shop.SweetStory.auth.service;

import com.shop.SweetStory.auth.dto.RegisterRequest;
import com.shop.SweetStory.auth.entity.User;
import com.shop.SweetStory.auth.repository.UserRepository;
import com.shop.SweetStory.common.security.JwtService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private JwtService jwtService;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private AuthService authService;

    @Test
    void register_shouldNormalizeEmailAndCreateNonAdminUser() {
        RegisterRequest request = new RegisterRequest(
                "  Nikita  ",
                "  User@Example.COM  ",
                "secret123",
                "  +375291234567  "
        );

        when(userRepository.existsByEmail("user@example.com")).thenReturn(false);
        when(passwordEncoder.encode("secret123")).thenReturn("hashed-secret");
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> {
            User u = invocation.getArgument(0);
            u.setId(1L);
            return u;
        });
        when(jwtService.generateToken(any(User.class))).thenReturn("jwt-token");

        AuthService.AuthSession session = authService.register(request);

        assertEquals("jwt-token", session.token());
        assertEquals("user@example.com", session.response().user().email());
        assertEquals("Nikita", session.response().user().name());
        assertFalse(session.response().user().isAdmin());
        verify(userRepository).save(any(User.class));
    }

    @Test
    void register_shouldThrowWhenEmailAlreadyExists() {
        RegisterRequest request = new RegisterRequest(
                "Nikita",
                "user@example.com",
                "secret123",
                "+375291234567"
        );

        when(userRepository.existsByEmail("user@example.com")).thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> authService.register(request));
        verify(userRepository, never()).save(any());
        verifyNoInteractions(jwtService);
    }
}