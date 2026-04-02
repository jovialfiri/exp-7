package com.example.todo.service;

import com.example.todo.model.Task;
import com.example.todo.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task createTask(Task task){
        return taskRepository.save(task);
    }

    public List<Task> getAllTasks(){
        return taskRepository.findAll();
    }

    public Task getTaskById(Integer id){
        Optional<Task> task = taskRepository.findById(id);
        return task.orElse(null);
    }

    public Task updateTask(Integer id, Task newTask){
        Optional<Task> task = taskRepository.findById(id);

        if(task.isPresent()){
            Task t = task.get();
            t.setTitle(newTask.getTitle());
            t.setStatus(newTask.isStatus());
            return taskRepository.save(t);
        }
        return null;
    }

    public void deleteTask(Integer id){
        taskRepository.deleteById(id);
    }
}