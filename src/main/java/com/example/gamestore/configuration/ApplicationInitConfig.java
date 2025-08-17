package com.example.gamestore.configuration;

import com.example.gamestore.repository.RoleRepository;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Slf4j
public class ApplicationInitConfig {
    PasswordEncoder passwordEncoder;
    RoleRepository roleRepository;

//    @Bean
//    ApplicationRunner applicationRunner(UserRepository userRepository) {
//        return args -> {
//            try {
//                log.info("⚙️ ApplicationInitConfig is running...");
//
//                if (userRepository.findByUsername("admin").isEmpty()) {
//
//                    var roles = roleRepository.findAllById(Role.ADMIN.name());
//
//                    User user = User.builder()
//                            .username("admin")
//                            .password(passwordEncoder.encode("admin0000"))
//                            .roles(roles)
//                            .fullName("ADMIN")
//                            .email("null")
//                            .phoneNumber("null")
//                            .addressNumber("null")
//                            .addressProvince("null")
//                            .addressCity("null")
//                            .userStatus((short) 1)
//                            .build();
//
//                    userRepository.save(user);
//                    log.warn("default admin has been created with default password as: 'admin0000'. Please change password");
//                }
//            } catch (Exception e) {
//                log.error("Error in ApplicationInitConfig: ", e);
//            }
//        };
//    }
}
