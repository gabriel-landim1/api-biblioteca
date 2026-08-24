package com.landim.api_library.controller;

import com.landim.api_library.entity.Categoria;
import com.landim.api_library.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categoria")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public ResponseEntity<List<Categoria>> findAll(){
        return ResponseEntity.ok().body(categoriaService.findAll());
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Categoria> findById(@PathVariable Long id){
        return ResponseEntity.ok().body(categoriaService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Categoria> insert(@Valid @RequestBody Categoria obj){
        return ResponseEntity.status(HttpStatus.CREATED).body(categoriaService.insert(obj));
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<Categoria> update(@Valid @RequestBody Categoria obj, @PathVariable Long id){
        return ResponseEntity.ok().body(categoriaService.update(obj, id));
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        categoriaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
