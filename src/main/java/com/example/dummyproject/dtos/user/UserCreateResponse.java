package com.example.dummyproject.dtos.user;

import java.util.Set;

public record UserCreateResponse(
        String id,
        String firstname,
        String lastname,
        String email,
        Set<String> roles
) {}
