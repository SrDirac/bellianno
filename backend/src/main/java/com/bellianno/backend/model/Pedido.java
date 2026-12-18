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

//    Pedido es una compra confirmada. Cada pedido tiene un solo cliente, un pago, una factura y como mucho
//    una incidencia, por eso esos datos van como columnas y no en tablas aparte.
//    gastos_envio, porcentaje_iva e importe_descuento guardan el valor en el momento de la compra, para que
//    la factura no cambie aunque luego cambien las tarifas. El total no se guarda: se calcula con las líneas
@Entity
@Getter
@Setter
@Table(name = "pedido",
        uniqueConstraints = {
                @UniqueConstraint(name = "uq_pedido_numero", columnNames = "numero_pedido"),
                @UniqueConstraint(name = "uq_pedido_token_acceso", columnNames = "token_acceso"),
                @UniqueConstraint(name = "uq_pedido_referencia_pago", columnNames = "referencia_pago"),
                @UniqueConstraint(name = "uq_pedido_numero_factura", columnNames = "numero_factura")},
        // O lo hace un usuario registrado, o un invitado con nombre y email (HU-CI-01)
        check = @CheckConstraint(name = "ck_pedido_usuario_o_invitado",
                constraint = "(id_usuario IS NOT NULL AND email_invitado IS NULL) OR "
                        + "(id_usuario IS NULL AND email_invitado IS NOT NULL AND nombre_invitado IS NOT NULL)"))
@NoArgsConstructor
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pedido")
    private Integer id;

    // El número que ve el cliente
    @Column(name = "numero_pedido", columnDefinition = "CHAR(10)", nullable = false)
    private String numeroPedido;

    // Nulo si compra un invitado
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario",
            foreignKey = @ForeignKey(name = "fk_pedido_usuario"))
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_direccion", nullable = false,
            foreignKey = @ForeignKey(name = "fk_pedido_direccion"))
    private Direccion direccion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_zona", nullable = false,
            foreignKey = @ForeignKey(name = "fk_pedido_zona_envio"))
    private ZonaEnvio zona;

    // Código canjeado, si lo hay
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_codigo",
            foreignKey = @ForeignKey(name = "fk_pedido_codigo_descuento"))
    private CodigoDescuento codigo;

    // Datos del invitado: solo se rellenan si el pedido no tiene usuario
    @Column(name = "nombre_invitado", length = 120)
    private String nombreInvitado;

    @Column(name = "email_invitado", length = 120)
    private String emailInvitado;

    @Column(name = "telefono_invitado", length = 20)
    private String telefonoInvitado;

    // Código del enlace para seguir el pedido sin cuenta (HU-CI-02)
    @Column(name = "token_acceso", columnDefinition = "CHAR(32)", nullable = false)
    private String tokenAcceso;

    @Column(name = "fecha", nullable = false)
    private LocalDateTime fecha;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.ENUM)
    @ColumnDefault("'CONFIRMADO'")
    @Column(name = "estado", nullable = false)
    private EstadoPedido estado = EstadoPedido.CONFIRMADO;

    @Column(name = "gastos_envio", precision = 6, scale = 2, nullable = false)
    private BigDecimal gastosEnvio;

    @Column(name = "porcentaje_iva", precision = 5, scale = 2, nullable = false)
    private BigDecimal porcentajeIva;

    @ColumnDefault("0.00")
    @Column(name = "importe_descuento", precision = 8, scale = 2, nullable = false)
    private BigDecimal importeDescuento = BigDecimal.ZERO;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.ENUM)
    @Column(name = "metodo_pago", nullable = false)
    private MetodoPago metodoPago;

    // Referencia de la pasarela de pago. Nunca se guardan datos de la tarjeta
    @Column(name = "referencia_pago", length = 80)
    private String referenciaPago;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.ENUM)
    @ColumnDefault("'PENDIENTE'")
    @Column(name = "estado_pago", nullable = false)
    private EstadoPago estadoPago = EstadoPago.PENDIENTE;

    // El PDF de la factura se genera a partir del pedido
    @Column(name = "numero_factura", length = 20)
    private String numeroFactura;

    @Column(name = "transportista", length = 60)
    private String transportista;

    @Column(name = "numero_seguimiento", length = 60)
    private String numeroSeguimiento;

    // Retraso, pérdida o dirección incorrecta
    @Column(name = "incidencia", length = 255)
    private String incidencia;
}
