package com.example.sample.controller;

import com.example.sample.model.User;
import info.shyamkumar.securedata.SecureData;
import info.shyamkumar.securedata.config.SecureMaskingProperties;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    // 1. Single object auto-masked by SecureDataAspect
    @GetMapping("/me")
    public User getCurrentUser() {
        return new User(
                "Shyam Kumar",
                "shyamkumar@example.com",
                "+91-9876543210",
                "4111111111111234",
                "123-45-6789"
        );
    }

    // 2. Collection (List) auto-masked by SecureDataAspect
    @GetMapping
    public List<User> getAllUsers() {
        return List.of(
                new User("Shyam Kumar", "shyamkumar@example.com", "9876543210", "4111111111111234", "123-45-6789"),
                new User("Aman Verma", "amanverma@example.com", "9123456789", "5500000000005678", "987-65-4321")
        );
    }

    // 3. POST request body masked and returned
    @PostMapping("/register")
    public User registerUser(@RequestBody User user) {
        return user;
    }

    // 4. Manual masking using SecureData.processData()
    @PostMapping("/manual-mask")
    public User manualMask(@RequestBody User user) {
        return SecureData.processData(user);
    }

    // 5. Global configuration example using SecureMaskingProperties (masking email domain too)
    @GetMapping("/masked-domain")
    public User getUserWithMaskedEmailDomain() {
        SecureMaskingProperties props = SecureMaskingProperties.setConfig();
        boolean previous = props.isEmailDomainMask();
        try {
            props.setEmailDomainMask(true);
            return SecureData.processData(new User(
                    "Shyam Kumar",
                    "shyamkumar@example.com",
                    "9876543210",
                    "4111111111111234",
                    "123-45-6789"
            ));
        } finally {
            props.setEmailDomainMask(previous);
        }
    }
}
