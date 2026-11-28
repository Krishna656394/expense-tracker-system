package com.krishna.expense_tracker_system.service;

import com.krishna.expense_tracker_system.dto.LoginRequest;
import com.krishna.expense_tracker_system.dto.RegisterRequest;
import com.krishna.expense_tracker_system.dto.UserResponse;
import com.krishna.expense_tracker_system.entity.Role;
import com.krishna.expense_tracker_system.entity.User;
import com.krishna.expense_tracker_system.exception.EmailAlreadyExistsException;
import com.krishna.expense_tracker_system.exception.UnauthorizedException;
import com.krishna.expense_tracker_system.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse register(RegisterRequest request){

        // 1. Password aur confirm password same hone chahiye
        if (!request.getPassword().equals(request.getConfirmPassword())) {
            throw new IllegalArgumentException("Passwords do not match");
        }

        // 2. Email ko saaf karo
        String email = request.getEmail().trim().toLowerCase();

        // 3. Email pehle se hai to error (yaha ! nahi lagta)
        if (userRepository.existsByEmail(email)) {
            throw new EmailAlreadyExistsException("Email already exists");
        }

        // 4. Naya user banao
        User user = new User();
        user.setName(request.getName());
        user.setEmail(email);
        user.setMobile(request.getMobile());
        user.setGender(request.getGender());
        user.setDob(request.getDob());
        user.setCity(request.getCity());

        // 5. Password hash karke set karo (email check ke baad)
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        // 6. Role set karo
        user.setRole(Role.USER);

        // 7. Save karo
        User savedUser = userRepository.save(user);

        // 8. Receipt banao (id saved user se aati hai)
        return new UserResponse(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail(),
                savedUser.getRole().name()
        );
    }

    public UserResponse login(LoginRequest request) {

        String email = request.getEmail()
                .trim()
                .toLowerCase();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UnauthorizedException(
                                "Invalid email or password"
                        ));

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {

            throw new UnauthorizedException(
                    "Invalid email or password"
            );
        }

        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole().name()
        );
    }

    public UserResponse getUserById(Long id){
        User user = userRepository.findById(id)
                .orElseThrow(()->
                        new UnauthorizedException("Not logged in")
                );
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole().name()
        );
    }

}
