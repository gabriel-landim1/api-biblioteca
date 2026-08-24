package com.landim.api_library.controller;

import com.landim.api_library.entity.Autor;
import com.landim.api_library.service.AutorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/autor")
public class AutorController {

    private final AutorService autorService;

    public AutorController(AutorService autorService) {
        this.autorService = autorService;
    }

    @GetMapping
    public ResponseEntity<List<Autor>> findAll(){
        return ResponseEntity.ok().body(autorService.findAll());
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Autor> findById(@PathVariable Long id){
        return ResponseEntity.ok().body(autorService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Autor> insert(@Valid @RequestBody Autor obj){
        return ResponseEntity.status(HttpStatus.CREATED).body(autorService.insert(obj));
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<Autor> update(@Valid @RequestBody Autor obj, @PathVariable Long id){
        return ResponseEntity.ok().body(autorService.update(obj, id));
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        autorService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
