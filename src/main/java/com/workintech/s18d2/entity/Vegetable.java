
package com.workintech.s18d2.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Entity
@Table(name = "vegetable", schema = "fsweb")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Vegetable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Vegetable name cannot be empty")
    private String name;

    @NotNull(message = "Vegetable price is required")
    @Positive(message = "Vegetable price must be greater than zero")
    private Double price;

    @NotNull(message = "isGrownOnTree field is required")
    private Boolean isGrownOnTree;


    public void setGrownOnTree(boolean growOnTree) {
        this.isGrownOnTree = growOnTree;
    }
    
    public Boolean isGrownOnTree() {
        return isGrownOnTree;
    }
}
