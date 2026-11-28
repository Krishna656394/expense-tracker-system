package com.krishna.expense_tracker_system.controller;

import com.krishna.expense_tracker_system.dto.ProfileResponse;
import com.krishna.expense_tracker_system.dto.UpdateProfileRequest;
import com.krishna.expense_tracker_system.exception.UnauthorizedException;
import com.krishna.expense_tracker_system.service.ProfileService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profile")
public class ProfileController {

    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    @GetMapping
    public ResponseEntity<ProfileResponse> getProfile(HttpSession session){
        Long userId = (Long) session.getAttribute("userId");
        if(userId == null){
            throw new UnauthorizedException("Not logged in");
        }

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(profileService
                        .getProfile(userId));
    }

    @PutMapping
    public ResponseEntity<ProfileResponse> updateProfile(HttpSession session,
                                                         @Valid @RequestBody UpdateProfileRequest request){

        Long userId = (Long) session.getAttribute("userId");
        if(userId == null){
            throw new UnauthorizedException("Not logged in");
        }

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(profileService
                        .updateProfile(userId, request));
    }
}
