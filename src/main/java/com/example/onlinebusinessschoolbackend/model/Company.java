package com.example.onlinebusinessschoolbackend.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Company {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private int company_id;

    @NotBlank
    @Size(max = 300)
    @Column(nullable = false, length = 300)
    private String company_name;

    @NotBlank
    @Size(max = 20)
    @Column(nullable = false, length = 20, unique = true)
    private String org_number;


    @Size(max = 300)
    @Column(length = 300)
    private String contact_email;


    @Size(max = 20)
    @Column(length = 20)
    private String phone_number;
}
