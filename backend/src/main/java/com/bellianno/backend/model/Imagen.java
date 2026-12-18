package com.bellianno.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

//    Imagen guarda las fotos de la ficha de cada prenda, en orden. El color es opcional: si se indica,
//    la foto solo se enseña al elegir ese color; si es nulo, vale para todos
@Entity
@Getter
@Setter
@Table(name = "imagen")
@NoArgsConstructor
public class Imagen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_imagen")
    private Integer id;

    // Si se borra la prenda se borran también sus fotos (ON DELETE CASCADE)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_prenda", nullable = false,
            foreignKey = @ForeignKey(name = "fk_imagen_prenda"))
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Prenda prenda;

    @Column(name = "ruta", length = 255, nullable = false)
    private String ruta;

    // Descripción de la foto para los lectores de pantalla (accesibilidad)
    @Column(name = "texto_alternativo", length = 160, nullable = false)
    private String textoAlternativo;

    @Column(name = "orden", nullable = false)
    private Byte orden;

    @Column(name = "color", length = 40)
    private String color;
}
