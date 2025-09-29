package com.example.task2;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    private final List<Task> tasks = new ArrayList<>();
    private long seq = 1L;

    public List<Task> list() {
        return new ArrayList<>(tasks);
    }

    public Task save(Task t) {
        if (t.getId() == null) {
            t.setId(seq++);
            tasks.add(t);
        } else {
            for (int i = 0; i < tasks.size(); i++) {
                if (tasks.get(i).getId().equals(t.getId())) {
                    tasks.set(i, t);
                    return t;
                }
            }
            tasks.add(t);
        }
        return t;
    }

    public Optional<Task> findById(Long id) {
        return tasks.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst();
    }

    public void toggle(Long id) {
        findById(id).ifPresent(t -> t.setCompleted(!t.isCompleted()));
    }

    public void delete(Long id) {
        tasks.removeIf(t -> t.getId().equals(id));
    }
}
