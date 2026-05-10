package org.example.jpaexercise.Model;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Check;

import java.util.ArrayList;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @NotEmpty(message = "Username must be filled!")
    @Size(min = 6, message = "Username must consist of at least 6 characters!")
    @Column(columnDefinition = "varchar(20)", nullable = false)
    private String username;


    @NotEmpty(message = "Password must be filled!")
    @Size(min = 7, message = "Password must consist of at least 7 characters!")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=]).*$", message = "Password must have characters, digits, and special character!")
    @Column(columnDefinition = "varchar(25)", nullable = false)
    private String password;


    @Email
    @Column(columnDefinition = "varchar(30)", nullable = false)
    private String email;


    @NotEmpty(message = "Role must be filled!")
    @Pattern(regexp = "^(Admin|Customer)$", message = "role must be either Admin or Customer!")
    @Column(columnDefinition = "varchar(8)", nullable = false)
    @Check(constraints = "role IN ('admin', 'customer')")
    private String role;


    @NotNull(message = "Balance must be filled")
    @Positive(message = "Balance must be a positive number!")
    @Column(columnDefinition = "double", nullable = false)
    private Double balance;


    private ArrayList<Integer> wishlist;
}
