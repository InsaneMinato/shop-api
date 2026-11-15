package dev.shop.root.user;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.LinkedHashMap;

@RestController
public class UserController {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder =
            PasswordEncoderFactories.createDelegatingPasswordEncoder();

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/users")
    Iterable<User> findAll() {
        return userRepository.findAll();
    }

    @PostMapping("/users")
    ResponseEntity<Object> newUser(@RequestBody User newUser) {
        newUser.setPassword(passwordEncoder.encode(newUser.getPassword()));
        if (userRepository.findByUsername(newUser.getUsername()) != null) {
            LinkedHashMap<String, String> response = new LinkedHashMap<>();
            response.put("error", "User already exists");
            return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
        }
        userRepository.save(newUser);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/users/{id}")
    User findUser(@PathVariable long id) {
        return userRepository.findById(id);
    }

    @PostMapping("/users/login")
    User loginUser(@RequestBody User user) {
        User foundUser = userRepository.findByUsername(user.getUsername());
        if (foundUser != null && passwordEncoder.matches(user.getPassword(), foundUser.getPassword())) {
            return foundUser;
        } else {
            return null;
        }
    }

    @PutMapping("/users/{id}")
    User updateUser(@RequestBody User newUser, @PathVariable long id) {
        User user = userRepository.findById(id);
        if (user != null) {
            user.setUsername(newUser.getUsername());
            user.setPassword(newUser.getPassword());
            return userRepository.save(user);
        }
        return null;
    }

    @DeleteMapping("/users/{id}")
    void deleteUser(@PathVariable long id){
            userRepository.deleteById(id);
    }
}
