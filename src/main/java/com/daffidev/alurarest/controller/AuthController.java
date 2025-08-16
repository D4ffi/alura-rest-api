package com.daffidev.alurarest.controller;

import com.daffidev.alurarest.dto.LoginRequest;
import com.daffidev.alurarest.dto.TokenResponse;
import com.daffidev.alurarest.model.Usuario;
import com.daffidev.alurarest.service.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private TokenService tokenService;

    @PostMapping
    public ResponseEntity<TokenResponse> login(@RequestBody @Valid LoginRequest loginRequest) {
        UsernamePasswordAuthenticationToken usernamePassword = 
                new UsernamePasswordAuthenticationToken(loginRequest.login(), loginRequest.password());
        
        var auth = this.authenticationManager.authenticate(usernamePassword);
        
        String token = tokenService.generarToken((Usuario) auth.getPrincipal());
        
        return ResponseEntity.ok(new TokenResponse(token));
    }
}