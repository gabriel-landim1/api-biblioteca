package com.landim.api_library.service;

import com.landim.api_library.entity.Autor;
import com.landim.api_library.repository.AutorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorService {

    private final AutorRepository autorRepository;

    public AutorService(AutorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }

    public List<Autor> findAll(){
        return autorRepository.findAll();
    }

    public Autor findById(Long id){
        return autorRepository.findById(id).orElseThrow(() -> new RuntimeException("Autor nao encotrado !"));
    }

    public Autor insert(Autor obj){
        Autor autor = new Autor();

        autor.setNome(obj.getNome());
        autor.setIdade(obj.getIdade());
        autor.setSexo(obj.getSexo());

        return autorRepository.save(autor);
    }

    public Autor update(Autor obj, Long id){
        findById(id);
        Autor autor = new Autor();

        autor.setId(id);
        autor.setNome(obj.getNome());
        autor.setIdade(obj.getIdade());
        autor.setSexo(obj.getSexo());

        return autorRepository.save(autor);
    }

    public void delete(Long id){
        findById(id);
        autorRepository.deleteById(id);
    }
}