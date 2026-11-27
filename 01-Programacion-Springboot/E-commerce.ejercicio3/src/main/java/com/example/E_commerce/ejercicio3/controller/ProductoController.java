package com.example.E_commerce.ejercicio3.controller;

import com.example.E_commerce.ejercicio3.DTO.ProductoCreateDTO;
import com.example.E_commerce.ejercicio3.DTO.ProductoDTO;
import com.example.E_commerce.ejercicio3.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }
    @GetMapping
    public ResponseEntity<List<ProductoDTO>> findAll(){
        return ResponseEntity.ok(productoService.findAllActivos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoDTO> findById(@PathVariable UUID id){
        return ResponseEntity.ok(productoService.findById(id));
    }

    @PostMapping
    public ResponseEntity<ProductoDTO> create(@Valid @RequestBody ProductoCreateDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(productoService.create(dto));
    }
}
