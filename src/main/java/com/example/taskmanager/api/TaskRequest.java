package com.example.taskmanager.api;

import com.example.taskmanager.model.TaskStatus;
import jakarta.validation.constraints.NotBlank;

public class TaskRequest {
    @NotBlank(message = "Title cannot be empty")
    private String title;
    private String description;
    private TaskStatus status;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }
}
