package com.project.fitness.dto;


import com.project.fitness.Model.UserRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {


    private String firstName;
    private String lastName;
    @NotBlank(message = "Email is required")
    @Email(message = "enter a valid email")
    private String email;
    @NotBlank(message = "password is needed")
    @Size(min = 6,message = "Password should be atleast length 6")
    private String password;
    private UserRole role;
}
