package com.example.gamestore.entity;

import com.example.gamestore.validator.DobConstraint;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.Nationalized;

import java.time.LocalDate;
import java.util.Set;


@Entity
@Table(name = "users")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id", nullable = false)
    Integer id;

    @Nationalized
    @Column(name = "full_name", nullable = false, length = 90)
    String fullName;

    @Column(name = "dob")
    @DobConstraint(minAge = 18, message = "INVALID_DOB")
    LocalDate dob;

    @Nationalized
    @Column(name = "email", nullable = false, length = 30)
    String email;

    @Nationalized
    @Column(name = "phone_number", nullable = false, length = 11)
    String phoneNumber;

    @Nationalized
    @Column(name = "address_number", nullable = false, length = 100)
    String addressNumber;

    @Nationalized
    @Column(name = "address_province", nullable = false, length = 100)
    String addressProvince;

    @Nationalized
    @Column(name = "address_city", nullable = false, length = 100)
    String addressCity;

    @Nationalized
    @Column(name = "username", nullable = false, length = 20)
    String username;

    @Nationalized
    @Column(name = "password", length = 200)
    String password;

    @Column(name = "user_status", columnDefinition = "tinyint not null")
    Short userStatus;

    @ManyToMany
    Set<Role> roles;
}