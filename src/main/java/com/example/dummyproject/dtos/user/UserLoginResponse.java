package com.example.dummyproject.dtos.user;


public record UserLoginResponse(String username, String jwtToken,String firstname,String lastname) {
}
