package com.example.gamestore.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.Nationalized;

import java.util.Set;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserCreationRequest {
    @Nationalized
    @Size(min = 3, max = 90, message = "INVALID_NAME")
    String fullName;

    @Nationalized
    @Email(message = "INVALID_EMAIL")
    String email;

    @Nationalized
    String phoneNumber;

    @Nationalized
    String addressNumber;

    @Nationalized
    String addressProvince;

    @Nationalized
    String addressCity;

    @Nationalized
    @Size(min = 3, max = 30)
    String username;

    @Nationalized
    @Size(min = 8, message = "INVALID_PASSWORD")
    String password;

    Set<String> roles;
}
