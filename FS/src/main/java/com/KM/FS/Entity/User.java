package com.KM.FS.Entity;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;


@Entity
@Table(name = "User",uniqueConstraints = {@UniqueConstraint(columnNames = "userName"),@UniqueConstraint(columnNames = "regNum"),@UniqueConstraint(columnNames = "email")})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long regNum;
    @Column(nullable = false)
    private String username;
    private String firstName;
    private String lastName;
    @Column(nullable = false)
    private String email;
    @Column(nullable = false)
    private String password;
    private String phone;
    private LocalDateTime createAt;
    private List<String> roles;

}
