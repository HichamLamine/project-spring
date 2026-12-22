package com.example.agile.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Epic {

    //attributes
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    private boolean isDefault = false;

    @ManyToOne(optional = false)
    @JoinColumn(name = "product_backlog_id", nullable = false)
    private ProductBacklog productBacklog;

    @OneToMany(mappedBy = "epic")
    private List<UserStory> userStories = new ArrayList<>();

    //constructors
    protected Epic() {}

    public Epic(String title, String description, ProductBacklog productBacklog) {
        this.title = title;
        this.description = description;
        this.productBacklog = productBacklog;
    }

    //getters
    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public boolean isDefault() {
        return isDefault;
    }

    public List<UserStory> getUserStories() {
        return userStories;
    }

    public ProductBacklog getProductBacklog() {
        return productBacklog;
    }

    //setters
    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDefault(boolean isDefault) {
        this.isDefault = isDefault;
    }

    public void setProductBacklog(ProductBacklog productBacklog) {
        this.productBacklog = productBacklog;
    }

    public void addUserStory(UserStory story) {
        userStories.add(story);
        story.setEpic(this);
    }

    public void removeUserStory(UserStory story) {
        userStories.remove(story);
        story.setEpic(null);
    }

}
