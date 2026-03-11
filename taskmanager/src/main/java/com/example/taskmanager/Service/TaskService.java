package com.example.taskmanager.Service;
import com.example.taskmanager.Model.Task;
import com.example.taskmanager.Repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
        @Autowired
        private TaskRepository repository;

        public List<Task> getTasks() {
            return repository.findAll();
        }

        public void createTask(Task task) {
            repository.save(task);
        }
    }

