package com.example.gamestore.service;

import com.example.gamestore.dto.request.UserCreationRequest;
import com.example.gamestore.dto.request.UserUpdateRequest;
import com.example.gamestore.dto.response.UserResponse;
import com.example.gamestore.entity.User;
import com.example.gamestore.enums.ErrorCode;
import com.example.gamestore.exception.AppException;
import com.example.gamestore.mapper.UserMapper;
import com.example.gamestore.repository.RoleRepository;
import com.example.gamestore.repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;

@Service
//Tự đưa những properties là final vào constructor
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserService {
    UserRepository userRepository;
    UserMapper userMapper;
    PasswordEncoder passwordEncoder;
    RoleRepository roleRepository;

    public UserResponse createRequest(UserCreationRequest request) {
        User user = userMapper.toUser(request);
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new AppException(ErrorCode.USER_EXISTED);
        }

        var roles = roleRepository.findAllById(request.getRoles());
        var roleSet = new HashSet<>(roles);
        user.setRoles(new HashSet<>(roleSet));

        userRepository.save(user);

        return userMapper.toUserResponse(user);
    }

    @PreAuthorize("hasAuthority('ROlE_ADMIN')")
    public List<User> getUsers() {
        return userRepository.findAll();
    }

    public User getUser(int userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public UserResponse getMyInfo() {
        var context = SecurityContextHolder.getContext();
        String username = context.getAuthentication().getName();

        Optional<User> user = userRepository.findByUsername(username);

        return userMapper.toUserResponse(user.get());
    }

    public UserResponse updateUser(int userId, UserUpdateRequest request) {
        User user = userMapper.updateUser(getUser(userId), request);
        userRepository.save(user);

        UserResponse userResponse = userMapper.toUserResponse(user);
        return userResponse;
    }

    public String deleteUser(int userId) {
        User user = getUser(userId);
        user.setUserStatus((short) 0);
        userRepository.save(user);

        return "User deleted hehe";
    }
}
