package com.example.gamestore.controller;

import com.example.gamestore.dto.request.ApiResponse;
import com.example.gamestore.dto.request.RoleRequest;
import com.example.gamestore.dto.response.RoleResponse;
import com.example.gamestore.service.RoleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/roles")
public class RoleController {
    @Autowired
    RoleService roleService;

    @PostMapping
    ApiResponse<RoleResponse> create(@RequestBody RoleRequest request) {
        return ApiResponse.<RoleResponse>builder()
                .code(100)
                .message("Created new role!")
                .result(roleService.createRole(request))
                .build();
    }

    @GetMapping()
    ApiResponse<List<RoleResponse>> getAll() {
        return ApiResponse.<List<RoleResponse>>builder()
                .code(100)
                .message("Role list:")
                .result(roleService.getAll())
                .build();
    }

    @DeleteMapping("/{role}")
    ApiResponse<Void> delete(@PathVariable String role) {
        roleService.delete(role);

        return ApiResponse.<Void>builder()
                .code(100)
                .message("Role Deleted")
                .build();
    }

}
