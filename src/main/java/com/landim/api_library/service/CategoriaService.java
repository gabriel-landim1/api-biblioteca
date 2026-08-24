package com.landim.api_library.service;

import com.landim.api_library.entity.Categoria;
import com.landim.api_library.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public List<Categoria> findAll(){
        return categoriaRepository.findAll();
    }

    public Categoria findById(Long id){
        return categoriaRepository.findById(id).orElseThrow(() -> new RuntimeException("Categoria nao encotrado !"));
    }

    public Categoria insert(Categoria obj){
        Categoria categoria = new Categoria();

        categoria.setGenero(obj.getGenero());
        categoria.setPublicoAlvo(obj.getPublicoAlvo());

        return categoriaRepository.save(categoria);
    }

    public Categoria update(Categoria obj, Long id){
        findById(id);
        Categoria categoria = new Categoria();

        categoria.setId(id);
        categoria.setGenero(obj.getGenero());
        categoria.setPublicoAlvo(obj.getPublicoAlvo());

        return categoriaRepository.save(categoria);
    }

    public void delete(Long id){
        findById(id);
        categoriaRepository.deleteById(id);
    }
}
