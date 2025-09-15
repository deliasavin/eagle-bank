package com.eaglebank.demo.users.mapper;

import com.eaglebank.demo.users.dto.CreateUserRequest;
import com.eaglebank.demo.users.dto.UserResponse;
import com.eaglebank.demo.users.model.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "createdTimestamp", ignore = true)
    @Mapping(target = "updatedTimestamp", ignore = true)
    UserEntity toEntity(CreateUserRequest createUserRequest);

    UserResponse toResponse(UserEntity userEntity);
}
