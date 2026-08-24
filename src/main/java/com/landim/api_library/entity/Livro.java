package com.landim.api_library.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Table(name = "livros")
@Data
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nao pode estar vazio !")
    private String titulo;

    @NotBlank(message = "Nao pode estar vazio !")
    private String idioma;

    @NotNull(message = "Nao pode estar vazio !")
    private Integer anoPublicacao;

    @NotNull(message = "Nao pode estar vazio !")
    private BigDecimal preco;

    @ManyToOne
    @JoinColumn(name = "livro_id")
    private Autor autor;

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;
}
