package com.example.gamestore.configuration;

import com.example.gamestore.dto.request.ApiResponse;
import com.example.gamestore.dto.request.IntrospectRequest;
import com.example.gamestore.enums.ErrorCode;
import com.example.gamestore.service.AuthenticationService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.nimbusds.jose.JOSEException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.converter.Converter;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtException;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;

import javax.crypto.spec.SecretKeySpec;
import java.text.ParseException;

@Configuration
@EnableWebSecurity
//Yêu cầu muốn truy cập endpoints nhất định thì cần jwt phù hợp (Authorization: Author type: Bearer token)
public class SecurityConfig {
    @Value("${jwt.signer-key}")
    private String signerKey;
    @Autowired
    private AuthenticationService authenticationService;


    @Bean
    public SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception {

        final String[] GET_PUBLIC_ENDPOINT = {"/users"};
        final String[] POST_PUBLIC_ENDPOINT = {"/auth/sign-in", "/auth/introspect"
                , "/auth/logout"};

        httpSecurity.authorizeHttpRequests(request ->
                request.requestMatchers(HttpMethod.GET, GET_PUBLIC_ENDPOINT)
                        .hasAnyAuthority("ROLE_ADMIN")
                        .requestMatchers(HttpMethod.POST, POST_PUBLIC_ENDPOINT).permitAll()
                        .anyRequest().authenticated()
        );

        httpSecurity.oauth2ResourceServer(oath2 ->
                oath2.jwt(jwtConfigurer ->
                        jwtConfigurer.decoder(customJwtDecoder())
                                .jwtAuthenticationConverter(jwtAuthenticationConverter()))
        );

        httpSecurity
                .exceptionHandling(exception ->
                        exception.accessDeniedHandler(customAccessDeniedHandler())
                                .authenticationEntryPoint(customAuthenticationEntryPoint())
                );


        httpSecurity.csrf(AbstractHttpConfigurer::disable);

        return httpSecurity.build();
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(10);
    }

    @Bean
    public JwtDecoder customJwtDecoder() {
        SecretKeySpec secretKeySpec = new SecretKeySpec(signerKey.getBytes(), "HS512");
        NimbusJwtDecoder nimbusDecoder = NimbusJwtDecoder
                .withSecretKey(secretKeySpec)
                .macAlgorithm(MacAlgorithm.HS512)
                .build();

        return (String token) -> {

            try {
                var response = authenticationService.introspect(
                        IntrospectRequest.builder()
                                .token(token)
                                .build()
                );

                if (!response.isValid()) {
                    throw new JwtException("Token is invalid!");
                }

                // Token hợp lệ → decode bằng NimbusJwtDecoder
                return nimbusDecoder.decode(token);

            } catch (ParseException | JOSEException e) {
                throw new JwtException(e.getMessage());
            }
        };
    }

    @Bean
    public AccessDeniedHandler customAccessDeniedHandler() {
        return (request, response, accessDeniedException) -> {
            response.setStatus(HttpStatus.FORBIDDEN.value());
            response.setContentType("application/json");

            ApiResponse apiResponse = ApiResponse.builder()
                    .code(ErrorCode.UNAUTHORIZED.getCode())
                    .message(ErrorCode.UNAUTHORIZED.getMessage())
                    .build();

            ObjectMapper mapper = new ObjectMapper();
            String responseBody = mapper.writeValueAsString(apiResponse);

            response.getWriter().write(responseBody);
        };
    }

    @Bean
    public AuthenticationEntryPoint customAuthenticationEntryPoint() {
        return (request, response, authException) -> {
            response.setStatus(HttpStatus.UNAUTHORIZED.value());
            response.setContentType("application/json");

            ApiResponse apiResponse = ApiResponse.builder()
                    .code(ErrorCode.UNAUTHENTICATED.getCode())
                    .message(ErrorCode.UNAUTHENTICATED.getMessage())
                    .build();

            ObjectMapper mapper = new ObjectMapper();
            String responseBody = mapper.writeValueAsString(apiResponse);

            response.getWriter().write(responseBody);
        };
    }

    @Bean
    public Converter<Jwt, ? extends AbstractAuthenticationToken> jwtAuthenticationConverter() {
        JwtGrantedAuthoritiesConverter authoritiesConverter = new JwtGrantedAuthoritiesConverter();

        // Đọc từ claim "scope"
        authoritiesConverter.setAuthoritiesClaimName("scope");

        // Bỏ prefix mặc định "SCOPE_"
        authoritiesConverter.setAuthorityPrefix("");

        JwtAuthenticationConverter jwtAuthenticationConverter = new JwtAuthenticationConverter();
        jwtAuthenticationConverter.setJwtGrantedAuthoritiesConverter(authoritiesConverter);

        return jwtAuthenticationConverter;
    }
}
