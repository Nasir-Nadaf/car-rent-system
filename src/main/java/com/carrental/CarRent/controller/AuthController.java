package com.carrental.CarRent.controller;

import com.carrental.CarRent.dto.*;
import com.carrental.CarRent.entity.User;
import com.carrental.CarRent.jwt.JwtUtil;
import com.carrental.CarRent.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
        if (userRepository.findByUsername(req.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body("Username already exists");
        }
        User u = User.builder()
                .username(req.getUsername())
                .password(passwordEncoder.encode(req.getPassword()))
                .fullName(req.getFullName())
                .email(req.getEmail())
                .phone(req.getPhone())
                .roles("ROLE_CUSTOMER")
                .build();
        userRepository.save(u);
        return ResponseEntity.ok("User registered");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest req) {
        var userOpt = userRepository.findByUsername(req.getUsername());
        if (userOpt.isEmpty()) return ResponseEntity.status(401).body("Invalid credentials");
        User u = userOpt.get();
        if (!passwordEncoder.matches(req.getPassword(), u.getPassword())) return ResponseEntity.status(401).body("Invalid credentials");
        String token = jwtUtil.generateToken(u.getUsername(), u.getRoles());
        return ResponseEntity.ok(new AuthResponse(token));
    }
    
    
    
    
    public static void main(String[] args) {
//    	for (int i = 0; i < 10; i++) {
//    		int j =i;
//    		System.out.println( ++j+ "   : Nufikha");
//		}
//    	System.out.println(0<10);
//    	System.out.println(1<10);
//    	System.out.println(2<10);
//    	System.out.println(3<10);
//    	System.out.println(4<10);
//    	System.out.println(5<10);
//    	System.out.println(6<10);
//    	System.out.println(7<10);
//    	System.out.println(8<10);
//    	System.out.println(9<10);
//    	System.out.println(10<10); 
    	
    	if(false) {
    		System.out.println("tum sahi ho ");
    	}else {
    		System.out.println("tum galat ho ");
    	}
    	  
		
	}
}



















