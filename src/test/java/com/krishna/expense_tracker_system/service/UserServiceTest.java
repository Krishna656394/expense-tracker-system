package com.krishna.expense_tracker_system.service;
import static org.mockito.ArgumentMatchers.any;
import com.krishna.expense_tracker_system.dto.RegisterRequest;
import com.krishna.expense_tracker_system.dto.UserResponse;
import com.krishna.expense_tracker_system.repository.UserRepository;
import com.krishna.expense_tracker_system.entity.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    @Test
    void register_validRequest_returnsUserResponse() {
        // Arrange: form bharo
        RegisterRequest request = new RegisterRequest();
        request.setName("Test User");
        request.setEmail("test@example.com");
        request.setMobile("9876543210");
        request.setGender("Male");
        request.setDob(LocalDate.of(2003, 11, 7));
        request.setCity("Delhi");
        request.setPassword("Test@1234");
        request.setConfirmPassword("Test@1234");

        // Arrange: nakli storekeeper ko batao ki kya jawab dena hai
        when(userRepository.existsByEmail("test@example.com")).thenReturn(false);
        when(passwordEncoder.encode("Test@1234")).thenReturn("hashedPassword");
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> {
            User user = invocation.getArgument(0);
            user.setId(1L);          // database id deta hai, yahan hum khud de rahe hain
            return user;
        });

        // Act: asli kaam
        UserResponse response = userService.register(request);

        // Assert: result jaancho
        assertEquals(1L, response.getId());
        assertEquals("Test User", response.getName());
        assertEquals("test@example.com", response.getEmail());
        assertEquals("USER", response.getRole());
    }

//    @Test
//    void check_mismatchedPassword(){
//        // Arrange: form bharo
//        RegisterRequest request = new RegisterRequest();
//        request.setName("Test User");
//        request.setEmail("test@example.com");
//        request.setMobile("9876543210");
//        request.setGender("Male");
//        request.setDob(LocalDate.of(2003, 11, 7));
//        request.setCity("Delhi");
//        request.setPassword("Test@1234");
//        request.setConfirmPassword("Test@1234");
//
//        // Arrange : Matching
//        when(userRepository.existsByEmail("test@example.com")).thenReturn(false);
//        when(passwordEncoder.encode("Test@1235")).thenReturn()
//    }
}
