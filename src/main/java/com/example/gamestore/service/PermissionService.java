package com.example.gamestore.service;

import com.example.gamestore.dto.request.PermissionRequest;
import com.example.gamestore.dto.response.PermissionResponse;
import com.example.gamestore.entity.Permission;
import com.example.gamestore.mapper.PermissionMapper;
import com.example.gamestore.repository.PermissionRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class PermissionService {
    PermissionRepository permissionRepository;
    PermissionMapper permissionMapper;

    public PermissionResponse createPermission(PermissionRequest request) {
        Permission permission = permissionMapper.toPermission(request);
        permissionRepository.save(permission);

        return permissionMapper.toPermissionResponse(permission);
    }

    public List<PermissionResponse> getAll() {
        List<Permission> permissions = permissionRepository.findAll();

        //List<PermissionResponse> returnList = new ArrayList<>();
        //for(Permission per : permissions) {
        //  returnList.add(permissionMapper.toPermissionResponse(per));
        //}
        //return returnList;
        return permissions.stream().map(permissionMapper::toPermissionResponse)
                .collect(Collectors.toList());
    }

    public void delete(String permission) {
        permissionRepository.deleteById(permission);
    }
}
