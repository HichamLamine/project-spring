package com.example.agile.dto;

import java.time.LocalDateTime;

public class ProjectResponseDTO {

    private Long id;
    private String name;
    private String description;
    private LocalDateTime createdAt;
    private ProductBacklogResponseDTO productBacklog;

    public ProjectResponseDTO() {}

    public ProjectResponseDTO(
        Long id,
        String name,
        String description,
        LocalDateTime createdAt,
        ProductBacklogResponseDTO productBacklog
    ) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.createdAt = createdAt;
        this.productBacklog = productBacklog;
    }

    // getters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public ProductBacklogResponseDTO getProductBacklog() {
        return productBacklog;
    }

    // setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setProductBacklog(ProductBacklogResponseDTO productBacklog) {
        this.productBacklog = productBacklog;
    }
}
