package com.engineering.digest.journalApp.service;

import com.engineering.digest.journalApp.Entity.User;
import com.engineering.digest.journalApp.repository.UserRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.test.context.ActiveProfiles;

import java.util.ArrayList;

import static org.mockito.Mockito.*;
@ActiveProfiles("dev")
// 1. Use MockitoExtension for cleaner, faster, and more reliable tests
@ExtendWith(MockitoExtension.class)
public class UserDetailsServiceImplTests {

    @InjectMocks
    private UserDetailsServiceImpl userDetailsService;

    @Mock
    private UserRepository userRepository;

    @Test
    void LoadUserByUsernameTest() {
        // 2. Setup the mock behavior
        when(userRepository.findByUserName(ArgumentMatchers.anyString()))
                .thenReturn(User.builder()
                        .userName("ram")
                        .password("inrinrick")
                        .roles(new ArrayList<>()) // Ensure roles is not null to avoid errors in your service
                        .build());

        // 3. Execute
        UserDetails user = userDetailsService.loadUserByUsername("ram");

        // 4. Assert
        Assertions.assertNotNull(user);
        Assertions.assertEquals("ram", user.getUsername());
    }
}