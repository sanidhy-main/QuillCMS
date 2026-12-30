package com.sanidhy.quillcms.dto.user;

import java.time.LocalDate;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;

public class CreateUserDTO {
    @NotBlank
    @Size(min = 3, max = 20)
    private String username;

    private String bio;

    @Past
    private LocalDate dob;

    @Email
    @NotBlank
    private String email;

    @Pattern(regexp = "^[+]?[0-9]{7,15}$")
    private String mobileNumber;

    @NotBlank
    @Size(min = 8, max = 72)
    private String password;

    public void setUsername(String username) {
        this.username = username;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public void setDob(int year, int month, int day) {
        this.dob = LocalDate.of(year, month, day);
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUsername() {
        return this.username;
    }

    public String getBio() {
        return this.bio;
    }

    public LocalDate getDob() {
        return this.dob;
    }

    public String getEmail() {
        return this.email;
    }

    public String getMobileNumber() {
        return this.mobileNumber;
    }

    public String getPassword() {
        return this.password;
    }
}