package com.bellianno.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDateTime;

//    Favorito es la relación N:M entre usuarios y prendas guardadas. No uso @ManyToMany porque la relación
//    tiene un dato propio (la fecha), así que es una entidad con clave compuesta (id_usuario, id_prenda)
@Entity
@Getter
@Setter
@Table(name = "favorito")
@NoArgsConstructor
public class Favorito {

    @EmbeddedId
    private FavoritoId id = new FavoritoId();

    // @MapsId: la columna id_usuario es a la vez parte de la clave y clave foránea
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("idUsuario")
    @JoinColumn(name = "id_usuario",
            foreignKey = @ForeignKey(name = "fk_favorito_usuario"))
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("idPrenda")
    @JoinColumn(name = "id_prenda",
            foreignKey = @ForeignKey(name = "fk_favorito_prenda"))
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Prenda prenda;

    @Column(name = "fecha", nullable = false)
    private LocalDateTime fecha;
}
