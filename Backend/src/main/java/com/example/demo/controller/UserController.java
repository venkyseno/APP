package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:5173") // allow frontend
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // ==========================
    // GET USER BY MOBILE
    // ==========================
    @GetMapping("/{mobile}")
    public ResponseEntity<?> getUser(@PathVariable String mobile) {

        Optional<User> optionalUser = userRepository.findByMobile(mobile);

        if (optionalUser.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("User not found");
        }

        return ResponseEntity.ok(optionalUser.get());
    }

    // ==========================
    // CREATE USER
    // ==========================
    @PostMapping("/create")
    public ResponseEntity<?> createUser(@RequestBody User user) {

        Optional<User> existing = userRepository.findByMobile(user.getMobile());

        if (existing.isPresent()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("User already exists");
        }

        User saved = userRepository.save(user);
        return ResponseEntity.ok(saved);
    }

    // ==========================
    // LOGIN USER
    // ==========================
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User loginRequest) {

    System.out.println("Incoming Mobile: " + loginRequest.getMobile());
    System.out.println("Incoming Password: " + loginRequest.getPassword());

    Optional<User> optionalUser = userRepository.findByMobile(loginRequest.getMobile());

    if (optionalUser.isEmpty()) {
        return ResponseEntity.status(401).body("User not found");
    }

    User user = optionalUser.get();

    System.out.println("DB Password: " + user.getPassword());

    if (!user.getPassword().equals(loginRequest.getPassword())) {
        return ResponseEntity.status(401).body("Invalid password");
    }

    System.out.println("Login success");

    return ResponseEntity.ok(user);
}


}
