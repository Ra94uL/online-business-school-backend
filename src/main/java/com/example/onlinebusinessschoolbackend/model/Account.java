package com.example.onlinebusinessschoolbackend.model;


import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int account_id;

    @NotBlank
    @Size(max = 100)
    @Column(nullable = false, length = 100,unique = true)
    private String email;

    @NotBlank
    @Size(max = 300)
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(nullable = false,length = 300)
    private String password_hash;

   @ManyToMany
   @JoinTable(name = "AccountRole",
           joinColumns = @JoinColumn(name = "account_id"),
   inverseJoinColumns = @JoinColumn(name = "role_id"))
   private Set<Role> roles = new HashSet<>();


}
