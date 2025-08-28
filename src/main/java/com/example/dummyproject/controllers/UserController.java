package com.example.dummyproject.controllers;

import com.example.dummyproject.dtos.user.UserCreateRequest;
import com.example.dummyproject.dtos.user.UserCreateResponse;
import com.example.dummyproject.dtos.user.UserLoginRequest;
import com.example.dummyproject.dtos.user.UserLoginResponse;
import com.example.dummyproject.services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final AuthenticationManager authenticationManager;

    @PostMapping("/auth/signup")
    public ResponseEntity<UserCreateResponse> signup(@RequestBody @Valid UserCreateRequest request) {
        UserCreateResponse userCreateResponse = userService.createUser(request);
        return ResponseEntity.ok(userCreateResponse);
    }
    @PostMapping("/auth/login")
    public ResponseEntity<UserLoginResponse> login(@RequestBody @Valid UserLoginRequest request) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.username(),
                        request.password()
                )
        );

        UserLoginResponse response = userService.generateJwtToken(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<Void> getUsers(Authentication authentication){
        // This method will be implemented later, for now just 200 is being returned
        return ResponseEntity.ok().build();
    }
}
