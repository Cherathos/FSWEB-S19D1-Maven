
package com.workintech.s18d2.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Entity
@Table(name = "fruit", schema = "fsweb")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Fruit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Fruit name cannot be empty")
    private String name;

    @NotNull(message = "Fruit price is required")
    @Positive(message = "Fruit price must be greater than zero")
    private Double price;

    @NotNull(message = "Fruit type is required")
    @Enumerated(EnumType.STRING)
    private FruitType fruitType;
}
