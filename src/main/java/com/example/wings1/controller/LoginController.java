package com.example.wings1.controller;


import com.example.wings1.dto.LoginDTO;
import com.example.wings1.security.JwtService;
import com.example.wings1.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class LoginController {

    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private LoginService loginService;
    @Autowired
    private JwtService jwtService;


    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> authenticateUser(@RequestBody LoginDTO authenticationRequest) throws Exception{
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authenticationRequest.getEmail(), authenticationRequest.getPassword()));
        } catch (BadCredentialsException e) {
            Map<String, Object> map = new HashMap<>();
            map.put("message", "Invalid credentials");
            return ResponseEntity.badRequest().body(map);
        }

        UserDetails userDetails = loginService.loadUserByUsername(authenticationRequest.getEmail());
        String token = jwtService.generateToken(userDetails);
        Map<String, Object> resp = new HashMap<>();
        resp.put("jwt", token);
        resp.put("status", Integer.valueOf(200));
        return ResponseEntity.ok(resp);
    }
}
