package com.example.dummyproject.convertors;

import com.example.dummyproject.dtos.user.UserCreateRequest;
import com.example.dummyproject.dtos.user.UserCreateResponse;
import com.example.dummyproject.dtos.user.UserLoginResponse;
import com.example.dummyproject.models.User;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class UserConvertor {

    public User fromCreateRequest(UserCreateRequest request) {
        return User.builder()
                .firstname(request.firstname())
                .lastname(request.lastname())
                .email(request.email())
                .password(request.password())
                .build();
    }

    public UserCreateResponse toCreateResponse(User user) {
        return new UserCreateResponse(
                user.getId(),
                user.getFirstname(),
                user.getLastname(),
                user.getEmail(),
                user.getRoles().stream().map(Enum::name).collect(Collectors.toSet())
        );
    }

    public UserCreateResponse toResponseWithoutRoles(User user) {
        return new UserCreateResponse(
                user.getId(),
                user.getFirstname(),
                user.getLastname(),
                user.getEmail(),
                null
        );
    }

    public UserLoginResponse toLoginResponse(User user,String token) {
        return new UserLoginResponse(
                user.getEmail(),
                token,
                user.getFirstname(),
                user.getLastname()
        );
    }
}
