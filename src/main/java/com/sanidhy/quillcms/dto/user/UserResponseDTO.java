package com.sanidhy.quillcms.dto.user;

import java.time.LocalDate;
import java.util.Set;
import java.util.HashSet;

public class UserResponseDTO {
    private long id;
    private String username;
    private String bio;
    private LocalDate dob;
    private String email;
    private String mobileNumber;
    private Set<UserResponseDTO> followingSet = new HashSet<>();
    private Set<UserResponseDTO> blockedSet = new HashSet<>();

    public void setId(long id) {
        this.id = id;
    }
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

    public long getId() {
        return this.id;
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
    public Set<UserResponseDTO> getFollowingSet() {
        return this.followingSet;
    }
    public Set<UserResponseDTO> getBlockingSet() {
        return this.blockedSet;
    }
}
