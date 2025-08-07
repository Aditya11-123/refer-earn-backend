package com.example.referral.controller;

import com.example.referral.model.Referral;
import com.example.referral.model.User;
import com.example.referral.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "*") // Allow frontend requests from any domain
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Get user by ID (including referral link and referrals list)
    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        return userService.getUserById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // Add a new referral for a user
    @PostMapping("/{id}/referrals")
    public User addReferral(@PathVariable Long id, @RequestBody Referral referral) {
        return userService.getUserById(id).map(user -> {
            referral.setStatus("Pending"); // Default status when added
            user.getReferrals().add(referral);
            return userService.saveUser(user);
        }).orElseThrow(() -> new RuntimeException("User not found"));
    }
    
    //update a existing referral for a user
    @PutMapping("/{userId}/referrals/{referralId}")
    public User updateReferralStatus(
            @PathVariable Long userId,
            @PathVariable Long referralId,
            @RequestParam String status) {

        return userService.getUserById(userId).map(user -> {
            user.getReferrals().forEach(ref -> {
                if (ref.getId().equals(referralId)) {
                    ref.setStatus(status); // Update status
                }
            });
            return userService.saveUser(user);
        }).orElseThrow(() -> new RuntimeException("User not found"));
    }
    
    //delete a new referral for a user
    @DeleteMapping("/{userId}/referrals/{referralId}")
    public User deleteReferral(
            @PathVariable Long userId,
            @PathVariable Long referralId) {

        return userService.getUserById(userId).map(user -> {
            user.getReferrals().removeIf(ref -> ref.getId().equals(referralId));
            return userService.saveUser(user);
        }).orElseThrow(() -> new RuntimeException("User not found"));
    }

}
