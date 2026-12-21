package com.example.agile.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Project {

    // attributes
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @OneToOne(optional = false, cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "product_backlog_id", nullable = false, unique = true)
    private ProductBacklog productBacklog;

    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SprintBacklog> sprintBacklogs = new ArrayList<>();

    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProjectMember> memberships = new ArrayList<>();

    // constructors
    protected Project() {}

    public Project(String name, String description, ProductBacklog productBacklog) {
        this.name = name;
        this.description = description;
        this.productBacklog = productBacklog;
    }

    @PrePersist
    void onCreate() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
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

    public ProductBacklog getProductBacklog() {
        return productBacklog;
    }

    public List<SprintBacklog> getSprintBacklogs() {
        return sprintBacklogs;
    }

    public List<ProjectMember> getMemberships() {
        return memberships;
    }

    // setters
    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setProductBacklog(ProductBacklog productBacklog) {
        this.productBacklog = productBacklog;
    }

    // helpers
    public void addSprintBacklog(SprintBacklog sprintBacklog) {
        sprintBacklogs.add(sprintBacklog);
        sprintBacklog.setProject(this);
    }

    public void removeSprintBacklog(SprintBacklog sprintBacklog) {
        sprintBacklogs.remove(sprintBacklog);
        sprintBacklog.setProject(null);
    }

    public void addMembership(ProjectMember membership) {
        memberships.add(membership);
        membership.setProject(this);
    }

    public void removeMembership(ProjectMember membership) {
        memberships.remove(membership);
        membership.setProject(null);
    }
}
