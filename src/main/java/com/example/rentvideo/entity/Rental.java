
package com.example.rentvideo.entity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Getter @Setter
public class Rental {
 @Id @GeneratedValue
 private Long id;
 @ManyToOne
 private User user;
 @ManyToOne
 private Video video;
 private boolean active;
 private LocalDateTime rentedAt;
 private LocalDateTime returnedAt;
}
