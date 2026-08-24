package com.landim.api_library.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity
@Table(name = "autor")
@Data
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nao pode estar vazio !")
    private String nome;

    @NotNull(message = "Nao pode estar vazio !")
    private Long idade;

    @NotNull(message = "Nao pode estar vazio !")
    @Enumerated(EnumType.STRING)
    private Sexo sexo;
}