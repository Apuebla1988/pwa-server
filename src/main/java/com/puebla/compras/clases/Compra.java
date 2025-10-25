package com.puebla.compras.clases;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Compra {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;   // antes "descripcion"
    private Integer cantidad = 1; // default 1
    private Boolean comprado = false; // default false
}

