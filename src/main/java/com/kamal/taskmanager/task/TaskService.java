package com.kamal.taskmanager.task;

import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class TaskService {
    public TaskRepository repository;
    public TaskService(TaskRepository repository)
    {
        this.repository = repository;
    }

    public List<Task> getAll(){
        return repository.findAll();
    }

    public Task getById(Long id){
        return repository.findById(id)
                .orElseThrow(()-> new TaskNotFoundException((id)));
    }

    public Task create(Task task)
    {
        return repository.save(task);
    }

    public Task update(Long id, Task updated){
        Task task = getById(id);
        task.setTitle(updated.getTitle());
        task.setDescription(updated.getDescription());
        task.setCompleted(updated.isCompleted());
        return repository.save(task);
    }

    public void delete(Long id)
    {
        repository.delete(getById(id));
    }

    public List<Task> getCompleted()
    {
        return repository.findByCompleted(true);
    }

public List<Task> getPending(){
        return repository.findByCompleted(false);
}


}
