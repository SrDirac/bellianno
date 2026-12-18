package com.bellianno.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//    Categoria es el tipo de prenda (punto, camisería, pantalones...) para navegar y filtrar el catálogo
@Entity
@Getter
@Setter
@Table(name = "categoria",
        uniqueConstraints = @UniqueConstraint(name = "uq_categoria_nombre", columnNames = "nombre"))
@NoArgsConstructor
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_categoria")
    private Short id;

    @Column(name = "nombre", length = 60, nullable = false)
    private String nombre;
}
