package com.online_advertisement.DTO;

import com.online_advertisement.Entity.Role;

public class AuthResponse {

    private String token;
    
    private Role role;
    
    private Long userId;
    
    private String userName;




    // No-Args Constructor
    public AuthResponse() {
    }

    // Parameterized Constructor
    public AuthResponse(String token,Role role,Long userId) {
        this.token = token;
        this.role = role;
        this.userId = userId;


    }

    
    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
    
    // Getter
    public String getToken() {
        return token;
    }

    // Setter
    public void setToken(String token) {
        this.token = token;
    }
    
    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
     
    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    
    @Override
    public String toString() {
    	return "AuthResponse [token=" + token +
                ", role=" + role +
                ", userId=" + userId +
                ", userName=" + userName +
                "]";
    }
}