package com.project.fitness.Controller;

import com.project.fitness.Model.User;
import com.project.fitness.Service.UserService;
import com.project.fitness.dto.LoginRequest;
import com.project.fitness.dto.LoginResponse;
import com.project.fitness.dto.RegisterRequest;
import com.project.fitness.dto.UserResponse;
import com.project.fitness.security.JwtUtils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final JwtUtils  jwtUtils;

    @PostMapping("/register")
    public ResponseEntity<UserResponse>  register(@Valid  @RequestBody RegisterRequest registerRequest) {
        return ResponseEntity.ok(userService.register(registerRequest));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest){
        try{
//                User user=userService.authenticateUser(loginRequest);
//                String token=jwtUtils.generateToken(user.getId(),user.getRole().name());
//                return ResponseEntity.ok(
//                        new LoginResponse(token,userService.mapToResponse(user))
//                );
            return ResponseEntity.ok(userService.login(loginRequest));

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(401).build();
        }
    }
}
