package com.example.agile.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import java.util.ArrayList;
import java.util.List;

@Entity
public class UserStory {
    //attributes
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String description;
    private String acceptanceCriteria;
    private int storyPoints;
    private int priority;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.TO_DO;

    @ManyToOne(optional = false)
    @JoinColumn(name = "product_backlog_id", nullable = false)
    private ProductBacklog productBacklog;

    @ManyToOne
    @JoinColumn(name = "epic_id")
    private Epic epic;

    @ManyToMany(mappedBy = "userStories")
    private List<SprintBacklog> sprintBacklogs = new ArrayList<>();

    @OneToMany(mappedBy = "userStory", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Task> tasks = new ArrayList<>();

    //constructors
    protected UserStory() {}

    public UserStory(String title, ProductBacklog productBacklog) {
        this.title = title;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAcceptanceCriteria() {
        return acceptanceCriteria;
    }

    public int getStoryPoints() {
        return storyPoints;
    }

    public int getPriority() {
        return priority;
    }

    public Status getStatus() {
        return status;
    }

    public ProductBacklog getProductBacklog() {
        return productBacklog;
    }

    public Epic getEpic() {
        return epic;
    }

    public List<SprintBacklog> getSprintBacklogs() {
        return sprintBacklogs;
    }

    public List<Task> getTasks() {
        return tasks;
    }

    //setters
    public void setDescription(String description) {
        this.description = description;
    }

    public void setAcceptanceCriteria(String acceptanceCriteria) {
        this.acceptanceCriteria = acceptanceCriteria;
    }

    public void setStoryPoints(int storyPoints) {
        this.storyPoints = storyPoints;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public void setProductBacklog(ProductBacklog productBacklog) {
        this.productBacklog = productBacklog;
    }

    public void setEpic(Epic epic) {
        this.epic = epic;
    }

    public void addTask(Task task) {
        tasks.add(task);
        task.setUserStory(this);
    }

    public void removeTask(Task task) {
        tasks.remove(task);
        task.setUserStory(null);
    }
}
