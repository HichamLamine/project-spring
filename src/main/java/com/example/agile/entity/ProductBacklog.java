package com.example.agile.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.CascadeType;

@Entity
public class ProductBacklog {

    //attributes
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @OneToMany(mappedBy = "productBacklog",cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Epic> epics = new ArrayList<>();

    //constructors
    protected ProductBacklog() {}

    public ProductBacklog(String name) {
        this.name = name;
        Epic defaultEpic = new Epic("General", "Stories without a specific epic", this);
        defaultEpic.setDefault(true);
        epics.add(defaultEpic);
    }

    //getters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<UserStory> getUserStories() {
            List<UserStory> all = new ArrayList<>();
            for (Epic epic : epics) {
                all.addAll(epic.getUserStories());
            }
            return all;
        }

    public List<Epic> getEpics() {
        return epics;
    }

    public Epic getDefaultEpic() {
            for (Epic epic : epics) {
                if (epic.isDefault()) {
                    return epic;
                }
            }
            throw new IllegalStateException("This backlog has no default epic");
        }

    //setters
    public void setName(String name) {
            this.name = name;
    }

    public void addEpic(Epic epic) {
        epics.add(epic);
        epic.setProductBacklog(this);
    }

    public void removeEpic(Epic epic) {
            if (epic.isDefault()) {
                throw new IllegalStateException("The default epic cannot be removed");
            }
            Epic defaultEpic = getDefaultEpic();
            for (UserStory story : new ArrayList<>(epic.getUserStories())) {
                defaultEpic.addUserStory(story);
            }
            epics.remove(epic);
            epic.setProductBacklog(null);
        }
}
