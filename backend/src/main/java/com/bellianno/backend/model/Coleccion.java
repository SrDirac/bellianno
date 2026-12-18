package com.bellianno.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDateTime;

//    Coleccion guarda las colecciones y los drops con su lanzamiento programado. Antes de la fecha de
//    lanzamiento sus prendas no se pueden comprar; al llegar, una tarea programada las publica (HU-ADM-09)
@Entity
@Getter
@Setter
@Table(name = "coleccion",
        uniqueConstraints = @UniqueConstraint(name = "uq_coleccion_nombre", columnNames = "nombre"),
        check = @CheckConstraint(name = "ck_coleccion_fechas",
                constraint = "fecha_fin IS NULL OR fecha_fin > fecha_lanzamiento"))
@NoArgsConstructor
public class Coleccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_coleccion")
    private Short id;

    // «Drop 01»
    @Column(name = "nombre", length = 60, nullable = false)
    private String nombre;

    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "imagen_portada", length = 255)
    private String imagenPortada;

    @Column(name = "fecha_lanzamiento", nullable = false)
    private LocalDateTime fechaLanzamiento;

    @Column(name = "fecha_fin")
    private LocalDateTime fechaFin;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.ENUM)
    @ColumnDefault("'PROGRAMADA'")
    @Column(name = "estado", nullable = false)
    private EstadoColeccion estado = EstadoColeccion.PROGRAMADA;
}
