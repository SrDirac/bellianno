package com.bellianno.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.hibernate.annotations.ColumnDefault;

import java.math.BigDecimal;
import java.time.LocalDateTime;

//    Devolucion es la solicitud de devolución de una línea de pedido y su reembolso (HU-CR-08, HU-ADM-05).
//    Rechazarla exige un motivo. Que no se devuelva más de lo comprado se comprueba en la aplicación,
//    porque un CHECK no puede mirar la cantidad de otra tabla
@Entity
@Getter
@Setter
@Table(name = "devolucion",
        check = {
                @CheckConstraint(name = "ck_devolucion_cantidad", constraint = "cantidad > 0"),
                @CheckConstraint(name = "ck_devolucion_motivo_rechazo",
                        constraint = "estado <> 'RECHAZADA' OR motivo_rechazo IS NOT NULL")})
@NoArgsConstructor
public class Devolucion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_devolucion")
    private Integer id;

    // La línea identifica el pedido y la prenda que se devuelve
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_linea", nullable = false,
            foreignKey = @ForeignKey(name = "fk_devolucion_linea_pedido"))
    private LineaPedido linea;

    @Column(name = "cantidad", nullable = false)
    private Short cantidad;

    @Column(name = "motivo", length = 255, nullable = false)
    private String motivo;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.ENUM)
    @ColumnDefault("'SOLICITADA'")
    @Column(name = "estado", nullable = false)
    private EstadoDevolucion estado = EstadoDevolucion.SOLICITADA;

    @Column(name = "motivo_rechazo", length = 255)
    private String motivoRechazo;

    @Column(name = "importe_reembolso", precision = 8, scale = 2)
    private BigDecimal importeReembolso;

    @Column(name = "fecha_solicitud", nullable = false)
    private LocalDateTime fechaSolicitud;

    @Column(name = "fecha_resolucion")
    private LocalDateTime fechaResolucion;
}
