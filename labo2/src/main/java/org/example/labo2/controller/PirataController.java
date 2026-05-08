package org.example.labo2.controller;

import lombok.AllArgsConstructor;
import org.example.labo2.entity.Pirata;
import org.example.labo2.service.PirataService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.example.labo2.dto.PirataDto;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/pirata")
@AllArgsConstructor
public class PirataController {
    private PirataService service;

    @PostMapping("/create")
    public ResponseEntity<Pirata> createProduct(@RequestBody PirataDto data){
        var response = service.create(data);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<Pirata> getProduct(@PathVariable UUID id) {
        var data = service.findById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(data);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> removedProduct(@PathVariable UUID id){
        service.deleteById(id);
        return ResponseEntity.status(HttpStatus.OK).body("piara deleted successfully");
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Pirata> updateProduct(@PathVariable UUID id, @RequestBody PirataDto data){
        var update = service.update(id, data);
        return ResponseEntity.status(HttpStatus.OK).body(update);
    }
}