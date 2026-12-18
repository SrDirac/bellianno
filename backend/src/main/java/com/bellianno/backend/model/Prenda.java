package com.bellianno.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.math.BigDecimal;

//    Prenda es la ficha de cada prenda: lo que no cambia entre tallas ni colores. El precio va aquí porque
//    es el mismo en todas sus variantes; la talla, el color y el stock van en Variante
@Entity
@Getter
@Setter
@Table(name = "prenda",
        check = @CheckConstraint(name = "ck_prenda_precio", constraint = "precio > 0"))
@NoArgsConstructor
public class Prenda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_prenda")
    private Integer id;

    // LAZY: la categoría solo se carga cuando se accede a ella con getCategoria()
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_categoria", nullable = false,
            foreignKey = @ForeignKey(name = "fk_prenda_categoria"))
    private Categoria categoria;

    // Nula si la prenda no pertenece a ningún drop
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_coleccion",
            foreignKey = @ForeignKey(name = "fk_prenda_coleccion"))
    private Coleccion coleccion;

    // Diseño aprobado del que sale la prenda, si sale de uno (HU-ADM-02)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_diseno",
            foreignKey = @ForeignKey(name = "fk_prenda_diseno"))
    private Diseno diseno;

    // «Cárdigan de punto»
    @Column(name = "nombre", length = 80, nullable = false)
    private String nombre;

    @Column(name = "descripcion", columnDefinition = "TEXT", nullable = false)
    private String descripcion;

    // El mismo para todas sus tallas y colores (HU-CL-04)
    @Column(name = "precio", precision = 8, scale = 2, nullable = false)
    private BigDecimal precio;

    // Material y gramaje
    @Column(name = "composicion", length = 120, nullable = false)
    private String composicion;

    // Dónde se fabricó
    @Column(name = "taller", length = 120)
    private String taller;

    @Column(name = "cuidados", length = 255)
    private String cuidados;

    // Ruta de la tabla de medidas de la prenda
    @Column(name = "guia_tallas", length = 255)
    private String guiaTallas;

    // Total de una edición limitada. Es un dato interno para seguir las ventas del drop
    @Column(name = "unidades_edicion")
    private Short unidadesEdicion;

    @ColumnDefault("0")
    @Column(name = "publicada", nullable = false, columnDefinition = "TINYINT(1)")
    private Boolean publicada = false;

    // Baja lógica: la prenda no se borra para no romper los pedidos ya hechos
    @ColumnDefault("0")
    @Column(name = "eliminada", nullable = false, columnDefinition = "TINYINT(1)")
    private Boolean eliminada = false;
}
