package com.acleda.categoryservice.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

//add setter and getter cz variables are private
//Encapsulation
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Entity
@Table(name="category")
public class Category {
    @Id
    @Column(nullable = false, unique = true)
    private String catId;

    @Size(max=300, message="description cannot exceed 300 characters")
    @NotBlank(message = "title is mandatory")
    private String title;

    @NotBlank(message="description cannot be empty")
    @Size(max=500, message="description cannot exceed 500 characters")
    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    Boolean isActive;
}
