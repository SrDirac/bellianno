package com.bellianno.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.math.BigDecimal;
import java.time.LocalDateTime;

//    CodigoDescuento son los códigos que el cliente escribe al comprar («DROP01»), con su porcentaje,
//    sus fechas de validez y su límite de usos (HU-CL-06)
@Entity
@Getter
@Setter
@Table(name = "codigo_descuento",
        uniqueConstraints = @UniqueConstraint(name = "uq_codigo_descuento_codigo", columnNames = "codigo"),
        check = @CheckConstraint(name = "ck_codigo_descuento_porcentaje",
                constraint = "porcentaje > 0 AND porcentaje <= 100"))
@NoArgsConstructor
public class CodigoDescuento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_codigo")
    private Short id;

    @Column(name = "codigo", length = 20, nullable = false)
    private String codigo;

    @Column(name = "porcentaje", precision = 5, scale = 2, nullable = false)
    private BigDecimal porcentaje;

    @Column(name = "fecha_inicio", nullable = false)
    private LocalDateTime fechaInicio;

    @Column(name = "fecha_fin")
    private LocalDateTime fechaFin;

    // Nulo = sin límite de usos
    @Column(name = "usos_maximos")
    private Integer usosMaximos;

    @ColumnDefault("1")
    @Column(name = "activo", nullable = false, columnDefinition = "TINYINT(1)")
    private Boolean activo = true;
}
