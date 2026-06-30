package com.hashclick.userservice.dto;
import jakarta.validation.constraints.*;

public class RegisterRequest {
    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;

    public String getName() { return name; } public void setName(String n) { name = n; }
    public String getEmail() { return email; } public void setEmail(String e) { email = e; }
    public String getPassword() { return password; } public void setPassword(String p) { password = p; }
}
