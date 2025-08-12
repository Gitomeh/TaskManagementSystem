package com.example.taskapp.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    @Column(length = 2000)
    private String description;
    private String status;
    private String priority;
    private Long assigneeId;
    private Long creatorId;
    private Instant createdAt = Instant.now();
    private Instant updatedAt = Instant.now();

    public Task() {}

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String t) { title = t; updatedAt = Instant.now(); }
    public String getDescription() { return description; }
    public void setDescription(String d) { description = d; updatedAt = Instant.now(); }
    public String getStatus() { return status; }
    public void setStatus(String s) { status = s; updatedAt = Instant.now(); }
    public String getPriority() { return priority; }
    public void setPriority(String p) { priority = p; updatedAt = Instant.now(); }
    public Long getAssigneeId() { return assigneeId; }
    public void setAssigneeId(Long a) { assigneeId = a; updatedAt = Instant.now(); }
    public Long getCreatorId() { return creatorId; }
    public void setCreatorId(Long c) { creatorId = c; updatedAt = Instant.now(); }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
}
