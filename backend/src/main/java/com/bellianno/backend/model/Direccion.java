package com.bellianno.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

//    Dirección de envío. Las de los clientes registrados se guardan en su cuenta; las de los invitados
//    no tienen usuario. Si se edita una dirección que ya se usó en un pedido, la antigua se archiva
//    (activa = false) y se crea otra, para que el pedido siga apuntando a la dirección a la que se envió
@Entity
@Getter
@Setter
@Table(name = "direccion")
@NoArgsConstructor
public class Direccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_direccion")
    private Integer id;

    // LAZY: el usuario solo se carga cuando se accede a él con getUsuario().
    // Puede ser nulo si la dirección la escribió un invitado
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario",
            foreignKey = @ForeignKey(name = "fk_direccion_usuario"))
    private Usuario usuario;

    @Column(name = "destinatario", length = 120, nullable = false)
    private String destinatario;

    // Calle y número
    @Column(name = "linea1", length = 120, nullable = false)
    private String linea1;

    // Piso, puerta...
    @Column(name = "linea2", length = 120)
    private String linea2;

    @Column(name = "codigo_postal", columnDefinition = "CHAR(5)", nullable = false)
    private String codigoPostal;

    @Column(name = "ciudad", length = 60, nullable = false)
    private String ciudad;

    @Column(name = "provincia", length = 60, nullable = false)
    private String provincia;

    @Column(name = "telefono", length = 20, nullable = false)
    private String telefono;

    // Solo una por usuario. Se controla desde la aplicación al marcar otra como predeterminada
    @ColumnDefault("0")
    @Column(name = "predeterminada", nullable = false, columnDefinition = "TINYINT(1)")
    private Boolean predeterminada = false;

    @ColumnDefault("1")
    @Column(name = "activa", nullable = false, columnDefinition = "TINYINT(1)")
    private Boolean activa = true;
}
