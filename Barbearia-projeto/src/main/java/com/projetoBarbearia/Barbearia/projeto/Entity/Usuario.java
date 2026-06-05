package com.projetoBarbearia.Barbearia.projeto.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Entity
@Data
@Table(name = "tb_usuario")
public class Usuario {


    @Id
    @Column(name = "usuarioID")
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID usuarioID;

    @Column(name = "nome", length = 50)
    private String nome;

    @Column(name = "email", length = 50)
    private String email;

    @Column(name = "senha", nullable = false)
    private String senha;

    @Column(name = "telefone", length = 15)
    private String telefone;

    @Column(name = "role")
    private String role;
}
