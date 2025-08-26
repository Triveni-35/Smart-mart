package com.examly.springapp.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDTO {
    
	private Long userId;
    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Invalid email format")
	private String email;
    @NotBlank(message = "Password cannot be blank")
	private String password;
    @NotBlank(message = "Username cannot be blank")
	private String username;
    @NotBlank(message = "Phone number cannot be blank")
    @Pattern(regexp = "^\\d{10}$", message = "Invalid phone number")
	private String mobileNumber;
    @NotBlank(message = "User role cannot be blank")
    @Pattern(regexp = "^(ADMIN|USER)$", message = "Role must be 'ADMIN' or 'USER'")
    private String userRole;
}
