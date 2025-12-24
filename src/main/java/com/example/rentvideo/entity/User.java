
package com.example.rentvideo.entity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter
public class User {
 @Id @GeneratedValue
 private Long id;
 @Column(unique=true)
 private String email;
 private String password;
 private String firstName;
 private String lastName;
 @Enumerated(EnumType.STRING)
 private Role role;
 public enum Role { CUSTOMER, ADMIN }
}
