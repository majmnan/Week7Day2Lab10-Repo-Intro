package com.example.jobseekingsystem.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class JobPost {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @Size(min = 4, message = "length of title should be greater than 4")
    @Column(columnDefinition = "varchar(30) not null")
    private String title;

    @NotNull
    @Size(min = 4, message = "length of description should be greater than 4")
    @Column(columnDefinition = "varchar(50) not null")
    private String description;

    @NotNull
    @Size(min = 4, message = "length of location should be greater than 4")
    @Column(columnDefinition = "varchar(20) not null")
    private String location;

    @NotNull
    @PositiveOrZero
    @Column(columnDefinition = "double not null")
    private Double salary;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Column(columnDefinition = "date")
    private LocalDate postDate;

}