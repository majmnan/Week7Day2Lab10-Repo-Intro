package com.example.jobseekingsystem.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @Size(min = 4, message = "length of name should be greater than 4")
    @Pattern(regexp = "^[A-Za-z ]{4,30}$")
    @Column(columnDefinition = "varchar(30) not null")
    private String name;

    @NotNull
    @Email
    @Size(max = 30)
    @Column(columnDefinition = "varchar(30) not null unique")
    private String email;

    @NotNull
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=]).{8,20}$", message = "password should has a capital letter, a small letter, a special character, a digit and at least 8 characters")
    @Column(columnDefinition = "varchar(20) not null")
    private String password;

    @NotNull
    @Pattern(regexp = "^(?i)(JOB_SEEKER|EMPLOYER)$")
    @Column(columnDefinition = "varchar(10) not null")
    private String role;
}
