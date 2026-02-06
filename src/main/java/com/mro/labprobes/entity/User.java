package com.mro.labprobes.entity;

import jakarta.persistence.*; //It allows mapping objects to tables

@Entity                     // 👈 It tells to JPA, this is a table
@Table(name = "users")   // 👈 table name in PostgreSQL
public class User {

    @Id                     // 👈 Primary Key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    public User() { // It's necessary to implement a empty constructor because JPA needs to instantiate the entity without knowing anything about the customized constructors. 
    }

    // Convenience constructor:
    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }
    
    // Getter:
    public Long getId() {
        return id;
    }
    // Setter:
    public void setId(Long id) {
        this.id = id;
    }
    // Getter:
    public String getName() {
        return name;
    }
    // Setter:
    public void setName(String name) {
        this.name = name;
    }
	// Getter:	
    public String getEmail() {
        return email;
    }
	// Setter:
    public void setEmail(String email) {
        this.email = email;
    }
}
