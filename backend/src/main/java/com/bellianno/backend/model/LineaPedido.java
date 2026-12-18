package com.bellianno.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

//    LineaPedido es cada variante comprada en un pedido. Una variante solo aparece una vez por pedido
//    (si se compran dos, cantidad = 2). El precio se copia al comprar para que no cambie después
@Entity
@Getter
@Setter
@Table(name = "linea_pedido",
        uniqueConstraints = @UniqueConstraint(name = "uq_linea_pedido_variante", columnNames = {"id_pedido", "id_variante"}),
        check = @CheckConstraint(name = "ck_linea_pedido_cantidad", constraint = "cantidad > 0"))
@NoArgsConstructor
public class LineaPedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_linea")
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_pedido", nullable = false,
            foreignKey = @ForeignKey(name = "fk_linea_pedido_pedido"))
    private Pedido pedido;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_variante", nullable = false,
            foreignKey = @ForeignKey(name = "fk_linea_pedido_variante"))
    private Variante variante;

    @Column(name = "cantidad", nullable = false)
    private Short cantidad;

    // Precio en el momento de la compra
    @Column(name = "precio_unitario", precision = 8, scale = 2, nullable = false)
    private BigDecimal precioUnitario;
}
