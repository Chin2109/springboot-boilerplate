package com.example.gamestore.mapper;

import com.example.gamestore.dto.request.UserCreationRequest;
import com.example.gamestore.dto.request.UserUpdateRequest;
import com.example.gamestore.dto.response.UserResponse;
import com.example.gamestore.entity.User;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(target = "roles", ignore = true)
    User toUser(UserCreationRequest request);

    //à đm hỉu dòi, nó nhận 2 param thì ko biết cái nào update vô cái nào
    //nên giờ có @MappingTarget để classify
    @Mapping(target = "roles", ignore = true)
    User updateUser(@MappingTarget User user, UserUpdateRequest request);

    UserResponse toUserResponse(User user);

    @AfterMapping
    default void createUser(@MappingTarget User user) {
        user.setUserStatus((short) 1);
    }
}
