package com.sreeram.demo.Service;

import com.sreeram.demo.Entity.Tasks;
import com.sreeram.demo.Repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    @Autowired
    TaskRepository taskRepository;
    public List<Tasks> getAllTasks() {
         return taskRepository.findAll();

    }

    public Tasks getTaskById(Long id) {
        return taskRepository.findById(id).orElse(null);
    }

    public Tasks addTask(Tasks task) {
        return taskRepository.save(task);
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    // Update an entire task (PUT semantics)
    public Tasks updateTask(Long id, Tasks updatedTask) {
        Optional<Tasks> optional = taskRepository.findById(id);
        if (optional.isPresent()) {
            Tasks existing = optional.get();
            // Update fields (except id)
            existing.setName(updatedTask.getName());
            existing.setDescription(updatedTask.getDescription());
            existing.setStatus(updatedTask.getStatus());
            return taskRepository.save(existing);
        }
        return null;
    }

    // Partial update: only status (PATCH semantics)
    public Tasks updateTaskStatus(Long id, String status) {
        Optional<Tasks> optional = taskRepository.findById(id);
        if (optional.isPresent()) {
            Tasks existing = optional.get();
            existing.setStatus(status);
            return taskRepository.save(existing);
        }
        return null;
    }
}
