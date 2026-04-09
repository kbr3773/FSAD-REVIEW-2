package com.fullstack.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "resources")
public class Resource {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String type; // fitness / food / mental
    private String description;
    private String goalTag;

    public Resource() {}

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getType() { return type; }
    public String getDescription() { return description; }
    public String getGoalTag() { return goalTag; }

    public void setTitle(String title) { this.title = title; }
    public void setType(String type) { this.type = type; }
    public void setDescription(String description) { this.description = description; }
    public void setGoalTag(String goalTag) { this.goalTag = goalTag; }
}