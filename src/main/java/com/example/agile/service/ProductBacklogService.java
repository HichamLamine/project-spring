package com.example.agile.service;

import com.example.agile.dto.ProductBacklogCreateDTO;
import com.example.agile.dto.ProductBacklogResponseDTO;
import com.example.agile.entity.ProductBacklog;
import com.example.agile.repository.ProductBacklogRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ProductBacklogService {

    private final ProductBacklogRepository repository;

    public ProductBacklogService(ProductBacklogRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public ProductBacklogResponseDTO create(ProductBacklogCreateDTO dto) {
        ProductBacklog backlog = new ProductBacklog(dto.getName());
        ProductBacklog saved = repository.save(backlog);
        return toResponseDTO(saved);
    }

    @Transactional(readOnly = true)
    public ProductBacklogResponseDTO findById(Long id) {
        ProductBacklog backlog = repository
                .findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Product backlog " + id + " introuvable"));
        return toResponseDTO(backlog);
    }

    @Transactional(readOnly = true)
    public List<ProductBacklogResponseDTO> findAll() {
        return repository.findAll().stream().map(this::toResponseDTO).toList();
    }

    private ProductBacklogResponseDTO toResponseDTO(ProductBacklog backlog) {
        return new ProductBacklogResponseDTO(backlog.getId(), backlog.getName());
    }
}
