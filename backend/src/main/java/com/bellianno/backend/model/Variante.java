package com.bellianno.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

//    Variante es cada combinación de talla y color de una prenda: es lo que se compra y lo que tiene stock.
//    Una prenda no puede repetir la misma talla y color, y el stock nunca baja de 0 (HU-ADM-03, HU-ADM-10)
@Entity
@Getter
@Setter
@Table(name = "variante",
        uniqueConstraints = @UniqueConstraint(name = "uq_variante_prenda_talla_color",
                columnNames = {"id_prenda", "talla", "color"}),
        check = @CheckConstraint(name = "ck_variante_stock", constraint = "stock >= 0"))
@NoArgsConstructor
public class Variante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_variante")
    private Integer id;

    // Si se borra la prenda se borran también sus variantes (ON DELETE CASCADE)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_prenda", nullable = false,
            foreignKey = @ForeignKey(name = "fk_variante_prenda"))
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Prenda prenda;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.ENUM)
    @Column(name = "talla", nullable = false)
    private Talla talla;

    // «Crema», «Verde botella»
    @Column(name = "color", length = 40, nullable = false)
    private String color;

    // Agotada = stock 0, no se guarda aparte
    @Column(name = "stock", nullable = false)
    private Short stock = 0;
}
