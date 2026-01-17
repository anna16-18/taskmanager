package com.example.taskmanager;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskRepository repository;

    public TaskController(TaskRepository repository) {
        this.repository = repository;
    }

    // Создать задачу
    @PostMapping
    public Task create(@RequestBody Task task) {
        return repository.save(task);
    }

    // Получить все задачи
    @GetMapping
    public List<Task> getAll() {
        return repository.findAll();
    }

    // Удалить задачу
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }
}