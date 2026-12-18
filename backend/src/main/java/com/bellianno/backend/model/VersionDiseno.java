package com.bellianno.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDateTime;

//    Cada vez que el diseñador envía o reenvía un diseño se crea una versión nueva con su archivo.
//    Las anteriores no se borran (HU-DIS-03). El número no se repite dentro del mismo diseño
@Entity
@Getter
@Setter
@Table(name = "version_diseno",
        uniqueConstraints = @UniqueConstraint(name = "uq_version_diseno_numero", columnNames = {"id_diseno", "numero"}))
@NoArgsConstructor
public class VersionDiseno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_version")
    private Integer id;

    // Si se borra el diseño se borran también sus versiones (ON DELETE CASCADE)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_diseno", nullable = false,
            foreignKey = @ForeignKey(name = "fk_version_diseno"))
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Diseno diseno;

    // 1, 2, 3...
    @Column(name = "numero", nullable = false)
    private Short numero;

    @Column(name = "descripcion", columnDefinition = "TEXT", nullable = false)
    private String descripcion;

    // Ruta de la imagen o el PDF subido (JPG, PNG o PDF)
    @Column(name = "ruta_archivo", length = 255, nullable = false)
    private String rutaArchivo;

    // Nula mientras la versión es un borrador
    @Column(name = "fecha_envio")
    private LocalDateTime fechaEnvio;
}
