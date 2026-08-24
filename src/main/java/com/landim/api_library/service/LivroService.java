package com.landim.api_library.service;

import com.landim.api_library.entity.Autor;
import com.landim.api_library.entity.Categoria;
import com.landim.api_library.entity.Livro;
import com.landim.api_library.repository.AutorRepository;
import com.landim.api_library.repository.CategoriaRepository;
import com.landim.api_library.repository.LivroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivroService {

    private final LivroRepository livroRepository;
    private final AutorRepository autorRepository;
    private final CategoriaRepository categoriaRepository;

    public LivroService(LivroRepository livroRepository, AutorRepository autorRepository, CategoriaRepository categoriaRepository) {
        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;
        this.categoriaRepository = categoriaRepository;
    }

    public List<Livro> findAll(){
        return livroRepository.findAll();
    }

    public Livro findById(Long id){
        return livroRepository.findById(id).orElseThrow(() -> new RuntimeException("Livro nao encontrado !"));
    }

    public Livro insert(Livro obj){

        Autor autor = autorRepository.findById(obj.getAutor().getId()).orElseThrow(() -> new RuntimeException("Autor nao encontrado !"));
        Categoria categoria = categoriaRepository.findById(obj.getCategoria().getId()).orElseThrow(() -> new RuntimeException("Categoria nao encontrada !"));

        obj.setAutor(autor);
        obj.setCategoria(categoria);

        return livroRepository.save(obj);
    }

    public Livro update(Livro obj, Long id){
        findById(id);
        Autor autor = autorRepository.findById(obj.getAutor().getId()).orElseThrow(() -> new RuntimeException("Autor nao encontrado !"));
        Categoria categoria = categoriaRepository.findById(obj.getCategoria().getId()).orElseThrow(() -> new RuntimeException("Categoria nao encontrada !"));

        obj.setId(id);
        obj.setAutor(autor);
        obj.setCategoria(categoria);

        return livroRepository.save(obj);
    }

    public void delete(Long id){
        findById(id);
        livroRepository.deleteById(id);
    }
}
