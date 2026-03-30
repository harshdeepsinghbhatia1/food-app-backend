
package com.restaurant.food_ordering_system.controller;

import com.restaurant.food_ordering_system.dto.DTOMapper;
import com.restaurant.food_ordering_system.dto.UserDTO;
import com.restaurant.food_ordering_system.entity.User;
import com.restaurant.food_ordering_system.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:3000")  // React dev server
public class UserController {

    @Autowired
    private UserService userService;

    //  Register — POST /api/users/register
    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> register(
            @RequestBody UserDTO userDTO) {

        User user = userService.register(DTOMapper.toUserEntity(userDTO));

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Registration successful");
        response.put("userId", user.getUserId());
        response.put("name",   user.getName());
        response.put("email",  user.getEmail());
        response.put("role",   user.getRole().name());

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

   
    // Stores user in session after successful login
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(
            @RequestBody UserDTO userDTO,
            HttpSession session) {

        User user = userService.login(userDTO.getEmail(), userDTO.getPassword());

        // Store in session — React reads this to know who is logged in
        session.setAttribute("loggedInUser", user.getUserId());
        session.setAttribute("userRole",     user.getRole().name());

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Login successful");
        response.put("userId",  user.getUserId());
        response.put("name",    user.getName());
        response.put("email",   user.getEmail());
        response.put("role",    user.getRole().name());

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    //  Logout — POST /api/users/logout
    @PostMapping("/logout")
    public ResponseEntity<Map<String, Object>> logout(HttpSession session) {
        session.invalidate();

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Logged out successfully");

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    //  Get user profile — GET /api/users/{userId}
    @GetMapping("/{userId}")
    public ResponseEntity<Map<String, Object>> getUserById(
            @PathVariable Long userId) {

        User user = userService.getUserById(userId);

        Map<String, Object> response = new HashMap<>();
        response.put("userId",  user.getUserId());
        response.put("name",    user.getName());
        response.put("email",   user.getEmail());
        response.put("role",    user.getRole().name());
        response.put("phone",   user.getPhone());
        response.put("address", user.getAddress());

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}