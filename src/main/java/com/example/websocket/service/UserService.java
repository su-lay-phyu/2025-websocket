package com.example.websocket.service;

import com.example.websocket.model.dtos.UserDTO;
import com.example.websocket.model.entities.User;
import com.example.websocket.model.entities.UserRole;
import com.example.websocket.model.exceptions.BadRequestException;
import com.example.websocket.model.mapper.UserMapper;
import com.example.websocket.model.requests.SignupRequest;
import com.example.websocket.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    public User saveUser(SignupRequest request)
    {
        Optional<User> user=userRepository.findByUsername(request.getUsername());
        if(user.isPresent() && user!=null)
        {
            throw new BadRequestException("User already exist!");
        }
        User newUser=new User();
        newUser.setUsername(request.getUsername());
        newUser.setPassword(passwordEncoder.encode(request.getPassword()));
        newUser.setRole(UserRole.ROLE_USER);
        return userRepository.save(newUser);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }


    public List<UserDTO> searchUsers(String query) {
        return userRepository.findByUsernameContainingIgnoreCase(query)
                .stream()
                .map(userMapper::toDto)
                .collect(Collectors.toList());
    }

}
