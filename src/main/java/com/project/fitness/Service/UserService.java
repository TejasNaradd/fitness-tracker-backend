package com.project.fitness.Service;

import com.project.fitness.Model.User;
import com.project.fitness.Model.UserRole;
import com.project.fitness.Repository.UserRepository;
import com.project.fitness.dto.LoginRequest;
import com.project.fitness.dto.LoginResponse;
import com.project.fitness.dto.RegisterRequest;
import com.project.fitness.dto.UserResponse;
import com.project.fitness.security.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;
    private final AuthenticationManager authenticationManager;

    public UserResponse register(RegisterRequest registerRequest){
//        User user = new User(
//                null,
//                registerRequest.getEmail(),
//                registerRequest.getFirstName(),
//                registerRequest.getLastName(),
//                registerRequest.getPassword(),
//                Instant.parse("2026-06-20T05:44:59.520Z").atZone(ZoneOffset.UTC).toLocalDateTime(),
//                Instant.parse("2026-06-20T05:44:59.520Z").atZone(ZoneOffset.UTC).toLocalDateTime(),
//                List.of(),
//                List.of()
//        );

        UserRole role=registerRequest.getRole()!=null ? registerRequest.getRole():UserRole.USER;
        User user = User.builder()
                .email(registerRequest.getEmail())
                .password(passwordEncoder.encode(registerRequest.getPassword()))
                .firstName(registerRequest.getFirstName())
                .lastName(registerRequest.getLastName())
                .role(role)
                .build();
        User savedUser = userRepository.save(user);
        return mapToResponse(savedUser);
    }

    public UserResponse mapToResponse(User savedUser) {
        UserResponse userResponse = new UserResponse();
        userResponse.setId(savedUser.getId());
        userResponse.setEmail(savedUser.getEmail());
        userResponse.setFirstName(savedUser.getFirstName());
         userResponse.setLastName(savedUser.getLastName());
        userResponse.setPassword(savedUser.getPassword());
        userResponse.setCreatedAt(savedUser.getCreatedAt());
        userResponse.setUpdatedAt(savedUser.getUpdatedAt());
        return userResponse;
    }

    public LoginResponse login(LoginRequest loginRequest) {
        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                loginRequest.getEmail(),
                                loginRequest.getPassword()
                        )
                );

        UserDetails userDetails =
                (UserDetails) authentication.getPrincipal();

        User user =
                userRepository.findByEmail(
                        userDetails.getUsername()
                );

        String token =
                jwtUtils.generateToken(
                        user.getId(),
                        user.getRole().name()
                );

        return new LoginResponse(
                token,
                mapToResponse(user)
        );
    }

//    public User authenticateUser(LoginRequest loginRequest){
//        User user=userRepository.findByEmail(loginRequest.getEmail());
//        if(user==null){
//            throw new RuntimeException("Invalid User");
//        }
//        if(!passwordEncoder.matches(loginRequest.getPassword(),user.getPassword())){
//            throw new RuntimeException("Invalid email or password");
//        }
//        return user;
//    }


}
