package com.sstbytes.user_service.mapper;

import com.sstbytes.user_service.dto.RegisterRequest;
import com.sstbytes.user_service.dto.UserResponse;
import com.sstbytes.user_service.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toEntity(RegisterRequest request){
        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setFirstname(request.getFirstname());
        user.setLastName(request.getLastName());
        return user;
    }

    public UserResponse toResponse(User user){
        UserResponse newUserResponse = new UserResponse();
        newUserResponse.setId(user.getId());
        newUserResponse.setEmail(user.getEmail());
        newUserResponse.setPassword(user.getPassword());
        newUserResponse.setFirstname(user.getFirstname());
        newUserResponse.setLastName(user.getLastName());
        newUserResponse.setCreatedAt(user.getCreatedAt());
        newUserResponse.setUpdatedAt(user.getUpdatedAt());
        return newUserResponse;
    }
}
