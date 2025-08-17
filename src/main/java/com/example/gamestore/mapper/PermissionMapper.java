package com.example.gamestore.mapper;

import com.example.gamestore.dto.request.PermissionRequest;
import com.example.gamestore.dto.response.PermissionResponse;
import com.example.gamestore.entity.Permission;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PermissionMapper {
    Permission toPermission(PermissionRequest request);

    PermissionResponse toPermissionResponse(Permission permission);
}
