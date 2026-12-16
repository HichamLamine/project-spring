package com.example.agile.dto;

public class ProductBacklogResponseDTO {

    private Long id;
    private String name;

    public ProductBacklogResponseDTO() {}

    public ProductBacklogResponseDTO(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    // getters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    // setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }
}
