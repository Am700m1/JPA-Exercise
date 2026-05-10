package org.example.jpaexercise.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class MerchantStock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "Product ID must be filled!")
    @Column(columnDefinition = "int", nullable = false)
    private Integer productId;

    @NotNull(message = "Merchant ID must be filled!")
    @Column(columnDefinition = "int", nullable = false)
    private Integer merchantId;

    @NotNull(message = "Stock must be filled!")
    @Positive(message = "Stock must be a positive number!")
    @Min(value = 11, message = "Stock must be more than 10 initially!")
    @Column(columnDefinition = "int", nullable = false)
    private Integer stock;
}
