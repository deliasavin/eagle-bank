package com.eaglebank.demo.users;

import com.eaglebank.demo.exception.UserNotFoundException;
import com.eaglebank.demo.users.dto.CreateUserRequest;
import com.eaglebank.demo.users.dto.UserResponse;
import com.eaglebank.demo.users.mapper.UserMapper;
import com.eaglebank.demo.users.model.UserEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserMapper userMapper;
    private final UserRepository userRepository;

    @Autowired
    public UserService(UserMapper userMapper, UserRepository userRepository) {
        this.userMapper = userMapper;
        this.userRepository = userRepository;
    }

    public UserResponse createUser(CreateUserRequest createUserRequest) {
        UserEntity userEntity = userMapper.toEntity(createUserRequest);
        var user = userRepository.save(userEntity);

        return userMapper.toResponse(user);
    }

    public UserResponse getUserById(String id) {
        var user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User was not found."));
        return userMapper.toResponse(user);
    }
}
