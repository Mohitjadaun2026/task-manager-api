package com.mohit.taskmanager.controller;

import com.mohit.taskmanager.model.Task;
import com.mohit.taskmanager.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // Create
    @PostMapping
    public Task createTask(@RequestBody Task task) {
        return taskService.createTask(task);
    }

    // Get All
    @GetMapping
    public List<Task> getAllTasks() {
        return taskService.getAllTasks();
    }

    // Get By Id
    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable String id) {
        return taskService.getTaskById(id);
    }

    // Update
    @PutMapping("/{id}")
    public Task updateTask(@PathVariable String id,
                           @RequestBody Task task) {
        return taskService.updateTask(id, task);
    }

    // Delete
    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable String id) {

        taskService.deleteTask(id);

        return "Task deleted successfully";
    }
}