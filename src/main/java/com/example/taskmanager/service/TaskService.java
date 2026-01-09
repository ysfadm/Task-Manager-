package com.example.taskmanager.service;

import com.example.taskmanager.api.TaskRequest;
import com.example.taskmanager.model.Task;
import com.example.taskmanager.model.TaskStatus;
import com.example.taskmanager.repository.TaskRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class TaskService {
    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<Task> list() {
        return repository.findAll();
    }

    public Task get(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task not found"));
    }

    public Task create(TaskRequest request) {
        TaskStatus status = request.getStatus() != null ? request.getStatus() : TaskStatus.PENDING;
        Task task = new Task(null, request.getTitle(), request.getDescription(), status);
        return repository.save(task);
    }

    public Task update(Long id, TaskRequest request) {
        TaskStatus status = request.getStatus() != null ? request.getStatus() : TaskStatus.PENDING;
        Task updated = new Task(id, request.getTitle(), request.getDescription(), status);
        return repository.update(id, updated)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task not found"));
    }

    public void delete(Long id) {
        boolean removed = repository.delete(id);
        if (!removed) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Task not found");
        }
    }
}
