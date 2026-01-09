package com.example.taskmanager.repository;

import com.example.taskmanager.model.Task;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Repository;

@Repository
public class TaskRepository {
    private final Map<Long, Task> storage = new ConcurrentHashMap<>();
    private final AtomicLong idSequence = new AtomicLong(0);

    public List<Task> findAll() {
        return new ArrayList<>(storage.values());
    }

    public Optional<Task> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    public Task save(Task task) {
        Long id = idSequence.incrementAndGet();
        task.setId(id);
        storage.put(id, task);
        return task;
    }

    public Optional<Task> update(Long id, Task updated) {
        if (!storage.containsKey(id)) {
            return Optional.empty();
        }
        updated.setId(id);
        storage.put(id, updated);
        return Optional.of(updated);
    }

    public boolean delete(Long id) {
        return storage.remove(id) != null;
    }
}
