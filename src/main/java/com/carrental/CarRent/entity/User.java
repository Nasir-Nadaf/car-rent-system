package com.carrental.CarRent.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;


@Column(unique = true, nullable = false)
private String username;


@Column(nullable = false)
private String password; // stored encoded


private String fullName;
private String email;
private String phone;


/** Roles stored as comma-separated: ROLE_ADMIN,ROLE_CUSTOMER */
private String roles;


private LocalDateTime createdAt = LocalDateTime.now();
}
