package com.landim.api_library.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity
@Table(name = "categoria")
@Data
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nao pode estar vazio !")
    private String genero;

    @NotNull(message = "Nao pode estar vazio !")
    @Enumerated(EnumType.STRING)
    private PublicoAlvo publicoAlvo;
}
