package com.bellianno.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDateTime;

//    AvisoDrop guarda los correos apuntados al aviso de lanzamiento de un drop (HU-CL-08). No hace falta
//    tener cuenta. Un mismo correo solo se apunta una vez a cada drop
@Entity
@Getter
@Setter
@Table(name = "aviso_drop",
        uniqueConstraints = {
                @UniqueConstraint(name = "uq_aviso_drop_coleccion_email", columnNames = {"id_coleccion", "email"}),
                @UniqueConstraint(name = "uq_aviso_drop_token_baja", columnNames = "token_baja")})
@NoArgsConstructor
public class AvisoDrop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_aviso")
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_coleccion", nullable = false,
            foreignKey = @ForeignKey(name = "fk_aviso_drop_coleccion"))
    private Coleccion coleccion;

    @Column(name = "email", length = 120, nullable = false)
    private String email;

    // Código del enlace para darse de baja desde el propio correo
    @Column(name = "token_baja", columnDefinition = "CHAR(32)", nullable = false)
    private String tokenBaja;

    // Se guarda al aceptar la política de privacidad
    @Column(name = "fecha_alta", nullable = false)
    private LocalDateTime fechaAlta;

    @ColumnDefault("0")
    @Column(name = "avisado", nullable = false, columnDefinition = "TINYINT(1)")
    private Boolean avisado = false;
}
