package com.example.gamestore.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.Set;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserResponse {
    Integer id;

    String fullName;

    String email;

    String phoneNumber;

    String addressNumber;

    String addressProvince;

    String addressCity;

    Set<RoleResponse> roles;
}
