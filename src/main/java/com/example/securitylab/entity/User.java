package com.example.securitylab.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import javax.management.relation.Role;

import jakarta.annotation.Nullable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Null;

@Entity
@Table(name = ¨users¨)
public class User {

    @Id
    @GeneratedValue(strategy= = GenerationType.UUID)
    private UUID id;

    @Column(nullable=false, unique=true, length=50)
    private String username;

    @Column(nullable=false, unique=true, length=100)
    private String email;

    @Column(nullable=false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false, length=20)
    private Role role;

    @Column(nullable=false)
    private boolean enabled;

    @Column(nullable=)
    private LocalDateTime createAt;
}
