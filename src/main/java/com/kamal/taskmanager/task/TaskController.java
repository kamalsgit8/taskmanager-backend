package com.kamal.taskmanager.task;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/tasks")

public class TaskController {
    private final TaskRepository repository;

    public TaskController(TaskRepository repository)
    {
        this.repository = repository;
    }
    @GetMapping
    public List<Task> getAll(){
        return repository.findAll();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Task> getOne(@PathVariable Long id){
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Task create(@RequestBody Task task){
        return repository.save(task);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> update(@PathVariable Long id, @Valid @RequestBody Task updated) {
        return repository.findById(id).map(task -> {
            task.setTitle(updated.getTitle());
            task.setDescription(updated.getDescription());
            task.setCompleted(updated.isCompleted());
            return ResponseEntity.ok(repository.save(task));

        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id)
    {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/completed")
    public List<Task> getCompleted()
    {
        return repository.findByCompleted(true);
    }

    @GetMapping("/pending")
    public List<Task> getPending()
    {
        return repository.findByCompleted(false);
    }

}
