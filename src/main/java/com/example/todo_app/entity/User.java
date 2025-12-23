package com.example.todo_app.entity;

import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
//import lombok.AllArgsConstructor;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;

@Entity // Marks this class as a JPA entity, mapped to a database table
@Table(name = "Users") // Maps the entity to the "Users" table in the database
public class User {
    
    @Id // Primary key of the entity
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment the id
    private Long id;

    @Column(nullable = false) // Cannot be null in the database
    private String name;

    @Column(nullable = false, unique = true) // Must be unique, cannot be null
    private String username;

    @Column(nullable = false, unique = true) // Must be unique, cannot be null
    private String email;

    @Column(nullable = false) // Cannot be null
    private String password;

    // Many-to-Many relationship with Role entity
    @ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinTable(
        name = "user_roles", // Name of the join table
        joinColumns = @JoinColumn(name = "user_id", referencedColumnName = "id"), // Foreign key to User
        inverseJoinColumns = @JoinColumn(name = "role_id", referencedColumnName = "id") // Foreign key to Role
    )
    private Set<Role> roles; // Set of roles assigned to this user

    // Constructor with all fields
    public User(Long id, String name, String username, String email, String password, Set<Role> roles) {
        this.id = id;
        this.name = name;
        this.username = username;
        this.email = email;
        this.password = password;
        this.roles = roles;
    }

    // Default no-args constructor required by JPA
    public User() {
    }

    // Getters and Setters for all fields
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Set<Role> getRoles() {
        return roles;
    }

    public void setRoles(Set<Role> roles) {
        this.roles = roles;
    }   
}
