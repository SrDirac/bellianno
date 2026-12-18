package com.bellianno.backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

//    Clave compuesta de Favorito: el par usuario-prenda. Una clave compuesta tiene que implementar
//    Serializable y equals/hashCode para que Hibernate pueda comparar dos claves
@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class FavoritoId implements Serializable {

    @Column(name = "id_usuario")
    private Integer idUsuario;

    @Column(name = "id_prenda")
    private Integer idPrenda;
}
