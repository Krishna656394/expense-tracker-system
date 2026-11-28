package com.krishna.expense_tracker_system.service;

import com.krishna.expense_tracker_system.dto.ProfileResponse;
import com.krishna.expense_tracker_system.dto.UpdateProfileRequest;
import com.krishna.expense_tracker_system.entity.User;
import com.krishna.expense_tracker_system.exception.UnauthorizedException;
import com.krishna.expense_tracker_system.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class ProfileService {
    private final UserRepository userRepository;

    public ProfileService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    private User findUser(Long userId){
        return userRepository
                .findById(userId)
                .orElseThrow(()->
                        new UnauthorizedException("User Not Exist"));
    }

    public ProfileResponse getProfile(Long userId){
        User user = findUser(userId);
        return toProfileResponse(user);
    }

    public ProfileResponse updateProfile(Long userId, UpdateProfileRequest request){
        // Find User By Id
        User user = findUser(userId);

        // Update User Details..
        user.setName(request.getName());
        user.setMobile(request.getMobile());
        user.setDob(request.getDob());
        user.setCity(request.getCity());
        user.setGender(request.getGender());

        if(request.getMonthlyBudget() != null){
            user.setMonthlyBudget(request.getMonthlyBudget());
        }

        // Save User Updated Details.
        userRepository.save(user);

        // Send Response Back to Controller.
        return toProfileResponse(user);
    }

    // Generate Profile Response..
    private ProfileResponse toProfileResponse(User user){
        return new ProfileResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getMobile(),
                user.getGender(),
                user.getDob(),
                user.getCity(),
                user.getMonthlyBudget()
        );
    }
}
