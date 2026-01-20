package com.usuario.usuario.entities;

import jakarta.persistence.*;
import lombok.*;

@Data
@Entity
@Table(name = "usu")
public class UsuarioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @Column(unique = true)
    private String email;

    @Column(nullable = false)
    private String senha;


}
