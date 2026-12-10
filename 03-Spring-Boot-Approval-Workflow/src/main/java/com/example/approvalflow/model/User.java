package com.example.approvalflow.model;

import java.time.Instant;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.example.approvalflow.enums.Role;

@Document(collection = "users")
public class User
{
    @Id private String id;
    private String name;
    private String email;
    private String passwordHash;
    private Role role;
    private boolean active;
    private int activeRequestCount;
    private Instant lastLoginAt;
    private Instant createdAt;
    private Instant updatedAt;
    private int version;
  // getters, setters, constructors
}
