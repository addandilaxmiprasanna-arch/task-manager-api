package com.example.taskmanager.Controller;

import com.example.taskmanager.Model.Task;
import com.example.taskmanager.Service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskService service;

    @GetMapping
    public List<Task> getTasks() {
        return service.getTasks();
    }

    @PostMapping
    public String createTask(@RequestBody Task task) {
        service.createTask(task);
        return "Task created successfully";
    }
}
