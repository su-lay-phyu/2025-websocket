package com.example.websocket.controller;

import com.example.websocket.model.entities.User;
import com.example.websocket.model.requests.AuthRequest;
import com.example.websocket.model.requests.SignupRequest;
import com.example.websocket.model.responses.AuthResponse;
import com.example.websocket.security.JwtTokenUtil;
import com.example.websocket.service.UserDetailsService;
import com.example.websocket.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RequestMapping("/api/auth")
@Slf4j
@RestController
public class AuthController {

    private final JwtTokenUtil jwtTokenUtil;
    private final UserDetailsService userDetailsService;
    private final UserService userService;
    private final AuthenticationManager authenticationManager;

    @PostMapping("/signup")
    public ResponseEntity<?>signup(@RequestBody SignupRequest request)
    {
        User user=userService.saveUser(request);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<?>login(@RequestBody AuthRequest auth)
    {
        log.info("Login request received for user : {}",auth.username());
        Authentication authentication=authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(auth.username(),auth.password()));
        SecurityContextHolder.getContext().setAuthentication(authentication);
        UserDetails userDetails=userDetailsService.loadUserByUsername(auth.username());
        String token=jwtTokenUtil.generateToken(userDetails);
        return ResponseEntity.ok(AuthResponse.builder().token(token).username(userDetails.getUsername()).build());
    }


}
