package com.example.agile.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.util.ArrayList;
import java.util.List;

@Entity
public class ProductBacklog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    protected ProductBacklog() {}

    public ProductBacklog(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @OneToMany(mappedBy = "productBacklog")
    private List<UserStory> userStories = new ArrayList<>();

    @OneToMany(mappedBy = "productBacklog")
    private List<Epic> epics = new ArrayList<>();

    public List<UserStory> getUserStories() {
        return userStories;
    }

    public List<Epic> getEpics() {
        return epics;
    }
}
