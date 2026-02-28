package com.finca.cafes.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "variedad_cafe")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class VariedadCafe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    private String origen;

    private Integer altitudOptima;
}