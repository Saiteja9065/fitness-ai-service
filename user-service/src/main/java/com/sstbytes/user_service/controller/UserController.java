package com.sstbytes.user_service.controller;


import com.sstbytes.user_service.dto.RegisterRequest;
import com.sstbytes.user_service.dto.UserResponse;
import com.sstbytes.user_service.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/{userId}")
    public ResponseEntity<UserResponse> getUserProfile(@PathVariable String userId){
        return ResponseEntity.ok(userService.getUserProfile(userId));
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> onboardUser(@Valid @RequestBody RegisterRequest request){
        return ResponseEntity.ok(userService.registerUser(request));
    }

//    @GetMapping("/{userId}/validate")
//    public ResponseEntity<Boolean> validateUser(@PathVariable String userId){
//        return ResponseEntity.ok(userService.existsUserById(userId));
//    }
}
