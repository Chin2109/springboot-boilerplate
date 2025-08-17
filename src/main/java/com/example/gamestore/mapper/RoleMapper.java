package com.example.gamestore.mapper;

import com.example.gamestore.dto.request.RoleRequest;
import com.example.gamestore.dto.response.RoleResponse;
import com.example.gamestore.entity.Role;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RoleMapper {
    @Mapping(target = "permissionSet", ignore = true)
    Role toRole(RoleRequest request);

    RoleResponse toRoleResponse(Role role);
}
