package org.example.jpaexercise.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.AssertFalse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Product Name must be filled!")
    @Size(min = 3, message = "Product must consist of at least three characters!")
    @Column(columnDefinition = "varchar(20)", nullable = false)
    private String name;

    @NotNull(message = "Product Price must be filled!")
    @Column(columnDefinition = "double", nullable = false)
    private Double price;

    @NotNull(message = "Category ID must be filled!")
    @Column(columnDefinition = "int", nullable = false)
    private Integer categoryID;

//    @NotNull(message = "is offer must be filled!")
    @Column(columnDefinition = "boolean", nullable = false)
    private Boolean isOffer;
}
