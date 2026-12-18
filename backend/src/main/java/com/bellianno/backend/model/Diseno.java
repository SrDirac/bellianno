package com.bellianno.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDateTime;

//    Diseno es la propuesta que sube un diseñador. Guarda el título y el estado actual; los archivos
//    de cada envío están en VersionDiseno y la conversación con el administrador en Comentario
@Entity
@Getter
@Setter
@Table(name = "diseno")
@NoArgsConstructor
public class Diseno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_diseno")
    private Integer id;

    // Usuario con rol DISENADOR que propone el diseño
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_disenador", nullable = false,
            foreignKey = @ForeignKey(name = "fk_diseno_usuario"))
    private Usuario disenador;

    @Column(name = "titulo", length = 120, nullable = false)
    private String titulo;

    // El estado se guarda porque cambia con cada decisión del administrador
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.ENUM)
    @ColumnDefault("'BORRADOR'")
    @Column(name = "estado", nullable = false)
    private EstadoDiseno estado = EstadoDiseno.BORRADOR;

    @Column(name = "fecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion;
}
