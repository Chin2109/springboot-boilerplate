package com.example.gamestore.dto.request;

import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.Nationalized;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AuthenticationRequest {
    @Nationalized
    @Size(min = 3, max = 30)
    String username;

    @Nationalized
    @Size(min = 8, message = "INVALID_PASSWORD")
    String password;
}
