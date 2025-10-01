// Purpose: store users. roles column stores comma-separated role names (without ROLE_ prefix), e.g., "ADMIN,USER"

package com.example.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String username;

    @Column(nullable = false)
    private String password; // bcrypt

    @Column(nullable = false)
    private String roles; // e.g. "ADMIN,USER"
}
