package com.kamal.taskmanager.task;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/tasks")

public class TaskController {
    private final TaskService service;

    public TaskController(TaskService service)
    {
        this.service = service;
    }

    @GetMapping
    public List<Task> getAll(){
        return service.getAll();
    }
    @GetMapping("/{id}")
    public Task getOne(@PathVariable Long id){
        return service.getById(id);
    }

    @PostMapping
    public Task create(@Valid @RequestBody Task task){
        return service.create(task);
    }

    @PutMapping("/{id}")
    public Task update(@PathVariable Long id, @Valid @RequestBody Task updated){
        return service.update(id,updated);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/completed")
    public List<Task> getCompleted(){
        return service.getCompleted();
    }

    @GetMapping("/pending")
    public List<Task> getPending(){
        return service.getPending();
    }


}
