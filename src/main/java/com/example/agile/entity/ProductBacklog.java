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

    //attributes
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @OneToMany(mappedBy = "productBacklog")
    private List<UserStory> userStories = new ArrayList<>();

    @OneToMany(mappedBy = "productBacklog")
    private List<Epic> epics = new ArrayList<>();

    //constructors
    protected ProductBacklog() {}

    public ProductBacklog(String name) {
        this.name = name;
    }

    //getters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<UserStory> getUserStories() {
        return userStories;
    }

    public List<Epic> getEpics() {
        return epics;
    }

    //setters
    public void setName(String name) {
            this.name = name;
    }

    public void addUserStory(UserStory story) {
        userStories.add(story);
        story.setProductBacklog(this);
    }

    public void removeUserStory(UserStory story) {
        userStories.remove(story);
        story.setProductBacklog(null);
    }

    public void addEpic(Epic epic) {
        epics.add(epic);
        epic.setProductBacklog(this);
    }

    public void removeEpic(Epic epic) {
        for (UserStory story : epic.getUserStories()) {
            story.setEpic(null);
        }
        epic.getUserStories().clear();
        epics.remove(epic);
        epic.setProductBacklog(null);
    }
}
