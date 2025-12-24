
package com.example.rentvideo.entity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter
public class Video {
 @Id @GeneratedValue
 private Long id;
 private String title;
 private String director;
 private String genre;
 private boolean available = true;
}
