package com.shopdoor.controller;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class HomeController {

    @GetMapping("/home")
    public Map<String, Object> home() {
        return Map.of(
                "welcomeMessage", "Welcome to Shopdoor",
                "user", Map.of(
                        "name", "Authenticated User",
                        "role", "CUSTOMER"
                )
        );
    }
}



// package com.shopdoor.controller;

// import com.shopdoor.entity.User;
// import com.shopdoor.repository.UserRepository;
// import com.shopdoor.service.JwtService;
// import jakarta.servlet.http.HttpServletRequest;
// import lombok.RequiredArgsConstructor;
// import org.springframework.web.bind.annotation.*;

// import java.util.Map;

// @RestController
// @RequestMapping("/api/v1")
// @RequiredArgsConstructor
// public class HomeController {

//     private final JwtService jwtService;
//     private final UserRepository userRepository;

//     @GetMapping("/home")
//     public Map<String, Object> home(HttpServletRequest request) {
//         // Extract JWT token from Authorization header
//         String authHeader = request.getHeader("Authorization");
//         if (authHeader == null || !authHeader.startsWith("Bearer ")) {
//             throw new RuntimeException("Missing or invalid Authorization header");
//         }

//         String token = authHeader.substring(7);
//         String email = jwtService.extractEmail(token); // Extract email from token

//         User user = userRepository.findByEmail(email)
//                 .orElseThrow(() -> new RuntimeException("User not found"));

//         return Map.of(
//                 "welcomeMessage", "Welcome to Shopdoor",
//                 "user", Map.of(
//                         "name", user.getName(),
//                         "role", user.getRole()
//                 )
//         );
//     }
// }

