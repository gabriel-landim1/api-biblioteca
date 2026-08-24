package com.landim.api_library.controller;

import com.landim.api_library.entity.Livro;
import com.landim.api_library.service.LivroService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/livro")
public class LivroController {

    private final LivroService livroService;

    public LivroController(LivroService livroService) {
        this.livroService = livroService;
    }

    @GetMapping
    public ResponseEntity<List<Livro>> findAll(){
        return ResponseEntity.ok().body(livroService.findAll());
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Livro> findById(@Valid @PathVariable Long id){
        return ResponseEntity.ok().body(livroService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Livro> insert(@Valid @RequestBody Livro obj){
        return ResponseEntity.status(HttpStatus.CREATED).body(livroService.insert(obj));
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<Livro> update(@Valid @RequestBody Livro obj, @PathVariable Long id){
        return ResponseEntity.ok().body(livroService.update(obj, id));
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        livroService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
