package com.bellianno.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.math.BigDecimal;

//    ZonaEnvio son las zonas a las que se envía, con su tarifa y su plazo. Las crea y edita el
//    administrador (HU-ADM-06)
@Entity
@Getter
@Setter
@Table(name = "zona_envio",
        uniqueConstraints = @UniqueConstraint(name = "uq_zona_envio_nombre", columnNames = "nombre"))
@NoArgsConstructor
public class ZonaEnvio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_zona")
    private Short id;

    // «Península», «Baleares»...
    @Column(name = "nombre", length = 60, nullable = false)
    private String nombre;

    @Column(name = "tarifa", precision = 6, scale = 2, nullable = false)
    private BigDecimal tarifa;

    // A partir de este importe el envío es gratis. Nulo si no hay envío gratis
    @Column(name = "envio_gratis_desde", precision = 8, scale = 2)
    private BigDecimal envioGratisDesde;

    // «2-3 días»
    @Column(name = "plazo_dias", length = 20, nullable = false)
    private String plazoDias;

    @ColumnDefault("1")
    @Column(name = "activa", nullable = false, columnDefinition = "TINYINT(1)")
    private Boolean activa = true;
}
