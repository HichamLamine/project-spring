package com.example.agile.dto;

import jakarta.validation.constraints.NotBlank;

public class ProductBacklogCreateDTO {

    @NotBlank(message = "Le nom est obligatoire")
    private String name;

    // getters
    public String getName() {
        return name;
    }

    // setters
    public void setName(String name) {
        this.name = name;
    }
}
