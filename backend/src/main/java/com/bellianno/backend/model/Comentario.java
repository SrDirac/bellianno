package com.bellianno.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDateTime;

//    Comentario es la conversación entre el administrador y el diseñador sobre un diseño.
//    Cuando el administrador aprueba, rechaza o pide cambios, es un comentario con el campo decision relleno,
//    así la conversación y el historial de decisiones están en la misma tabla (HU-ADM-07, HU-ADM-08)
@Entity
@Getter
@Setter
@Table(name = "comentario")
@NoArgsConstructor
public class Comentario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_comentario")
    private Integer id;

    // Si se borra el diseño se borran también sus comentarios (ON DELETE CASCADE)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_diseno", nullable = false,
            foreignKey = @ForeignKey(name = "fk_comentario_diseno"))
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Diseno diseno;

    // Administrador o diseñador
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_autor", nullable = false,
            foreignKey = @ForeignKey(name = "fk_comentario_usuario"))
    private Usuario autor;

    // Obligatorio también al rechazar o pedir cambios
    @Column(name = "texto", columnDefinition = "TEXT", nullable = false)
    private String texto;

    // Nulo si es un comentario normal; relleno si es una decisión del administrador
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.ENUM)
    @Column(name = "decision")
    private Decision decision;

    @Column(name = "fecha", nullable = false)
    private LocalDateTime fecha;
}
