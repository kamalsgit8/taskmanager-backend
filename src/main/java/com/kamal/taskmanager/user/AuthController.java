package com.kamal.taskmanager.user;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
     private final UserService service;

     public AuthController(UserService service)
     {
         this.service = service;
     }

     @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody AuthRequest request)
         {
         return ResponseEntity.status(HttpStatus.CREATED).body(service.register(request));
    }


}

/* Why: 201 Created is the correct status for a new resource, and /api/auth/** keeps account endpoints apart from the task endpoints.*/