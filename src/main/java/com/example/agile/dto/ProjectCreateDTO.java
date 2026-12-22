package com.example.agile.dto;

import jakarta.validation.constraints.NotBlank;

public class ProjectCreateDTO {

    @NotBlank(message = "Le nom du projet est obligatoire")
    private String name;

    @NotBlank(message = "La description du projet est obligatoire")
    private String description;

    @NotBlank(message = "Le nom du product backlog est obligatoire")
    private String productBacklogName;

    // getters
    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getProductBacklogName() {
        return productBacklogName;
    }

    // setters
    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setProductBacklogName(String productBacklogName) {
        this.productBacklogName = productBacklogName;
    }
}
