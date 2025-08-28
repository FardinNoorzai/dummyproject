package com.example.dummyproject.services;

import com.example.dummyproject.convertors.UserConvertor;
import com.example.dummyproject.dtos.user.UserCreateRequest;
import com.example.dummyproject.dtos.user.UserCreateResponse;
import com.example.dummyproject.dtos.user.UserLoginRequest;
import com.example.dummyproject.dtos.user.UserLoginResponse;
import com.example.dummyproject.models.User;
import com.example.dummyproject.models.Role;
import com.example.dummyproject.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final UserConvertor  userConvertor;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final JwtService jwtService;
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User does not exist"));

        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getEmail())
                .password(user.getPassword())
                .authorities(user.getRoles().stream()
                        .map(role -> "ROLE_" + role.name())
                        .toArray(String[]::new))
                .build();
    }

    public UserCreateResponse createUser(UserCreateRequest request) {
        User user = userConvertor.fromCreateRequest(request);
        user.setRoles(Set.of(Role.USER));
        user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
        user =  userRepository.save(user);
        return userConvertor.toCreateResponse(user);
    }

    public UserLoginResponse generateJwtToken(UserLoginRequest request) {
        User user = userRepository.findByEmail(request.username()).orElseThrow(() -> new UsernameNotFoundException("User does not exist"));
        String token = jwtService.generateToken(user.getEmail());

        UserLoginResponse response = userConvertor.toLoginResponse(user,token);
        return response;
    }



    /// ///////////////////////  ***************************************** ///////////////////////////////
    //Other useful methods for service level should be implemented here

}
