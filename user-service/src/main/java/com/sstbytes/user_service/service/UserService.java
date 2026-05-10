package com.sstbytes.user_service.service;

import com.sstbytes.user_service.dto.RegisterRequest;
import com.sstbytes.user_service.dto.UserResponse;
import com.sstbytes.user_service.mapper.UserMapper;
import com.sstbytes.user_service.model.User;
import com.sstbytes.user_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    private final UserMapper mapper;

    public UserResponse registerUser(RegisterRequest request){

        if(userRepository.existsByEmail(request.getEmail())){
            throw new RuntimeException("User already exists with this email");
        }
        User savedUser = userRepository.save(mapper.toEntity(request));

        return mapper.toResponse(savedUser);
    }

    public UserResponse getUserProfile(String id){
        User user = userRepository.findById(id).orElseThrow(()-> new RuntimeException("User not found"));
        return mapper.toResponse(user);
    }
}
