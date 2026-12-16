package com.example.agile.controller;

import com.example.agile.dto.ProductBacklogCreateDTO;
import com.example.agile.dto.ProductBacklogResponseDTO;
import com.example.agile.service.ProductBacklogService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/backlogs")
public class ProductBacklogController {

    private final ProductBacklogService service;

    public ProductBacklogController(ProductBacklogService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ProductBacklogResponseDTO> create(@Valid @RequestBody ProductBacklogCreateDTO dto) {
        ProductBacklogResponseDTO created = service.create(dto);
        return ResponseEntity.created(URI.create("/api/backlogs/" + created.getId())).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductBacklogResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<ProductBacklogResponseDTO>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }
}
