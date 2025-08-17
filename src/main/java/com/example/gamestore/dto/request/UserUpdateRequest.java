package com.example.gamestore.dto.request;

import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.Nationalized;

import java.util.Set;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserUpdateRequest {
    @Nationalized
    String fullName;

    @Nationalized
    String email;

    @Nationalized
    String phoneNumber;

    @Nationalized
    String addressNumber;

    @Nationalized
    String addressProvince;

    @Nationalized
    String addressCity;

    Set<String> roles;
}