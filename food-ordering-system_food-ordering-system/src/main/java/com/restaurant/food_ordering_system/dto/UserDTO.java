
package com.restaurant.food_ordering_system.dto;

public class UserDTO {

    // Used for both login and register requests from frontend
    private String name;        // not needed for login, required for register
    private String email;
    private String password;
    private String role;      
    private String phone;
    private String address;

    public UserDTO() {}

    public UserDTO(String name, String email, String password,
                   String role, String phone, String address) {
        this.name     = name;
        this.email    = email;
        this.password = password;
        this.role     = role;
        this.phone    = phone;
        this.address  = address;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}