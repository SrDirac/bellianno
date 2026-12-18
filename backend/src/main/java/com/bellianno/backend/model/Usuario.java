package com.bellianno.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDateTime;

//    Usuario es toda persona con cuenta: administradores, diseñadores y clientes registrados.
//    El rol decide qué puede hacer cada uno. Los invitados no tienen fila aquí, sus datos van en el pedido
@Entity
@Getter
@Setter
@Table(name = "usuario",
        uniqueConstraints = @UniqueConstraint(name = "uq_usuario_email", columnNames = "email"))
@NoArgsConstructor
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Integer id;

    @Column(name = "nombre", length = 60, nullable = false)
    private String nombre;

    @Column(name = "apellidos", length = 100)
    private String apellidos;

    // Con el email se inicia sesión, por eso no se puede repetir (HU-CR-01)
    @Column(name = "email", length = 120, nullable = false)
    private String email;

    // Solo se guarda el resumen cifrado de la contraseña, nunca la contraseña
    @Column(name = "contrasena_hash", length = 255, nullable = false)
    private String contrasenaHash;

    @Column(name = "telefono", length = 20)
    private String telefono;

    // Lo guardo como texto (ADMINISTRADOR, CLIENTE...) y no como número, así si cambio el orden del enum
    // los datos que ya están guardados no cambian de significado
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.ENUM)
    @Column(name = "rol", nullable = false)
    private Rol rol;

    @Column(name = "fecha_alta", nullable = false)
    private LocalDateTime fechaAlta;

    // Baja lógica: el usuario no se borra para no perder sus pedidos
    @ColumnDefault("1")
    @Column(name = "activo", nullable = false, columnDefinition = "TINYINT(1)")
    private Boolean activo = true;
}
