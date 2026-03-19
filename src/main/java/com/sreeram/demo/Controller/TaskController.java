package com.sreeram.demo.Controller;

import com.sreeram.demo.Entity.Tasks;
import com.sreeram.demo.Service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/tasks")
@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class TaskController {

    @Autowired
    TaskService taskService;

    @GetMapping("/allTasks")
    public List<Tasks> getAllTasks() {
        return  taskService.getAllTasks();

    }
    @GetMapping("/getTask/{id}")
    public Tasks getTaskById(@PathVariable Long id) {
        return taskService.getTaskById(id);
    }

    @PostMapping("/addTask")
    public Tasks addTask(@RequestBody Tasks task) {
        return taskService.addTask(task);
}
    @DeleteMapping("/deleteTask/{id}")
    public void deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
    }


    @PutMapping("/updateTask/{id}")
    public Tasks updateTask(@PathVariable Long id, @RequestBody Tasks task) {
        return taskService.updateTask(id, task);
    }

    @PatchMapping("/updateTask/{id}")
    public Tasks patchUpdateTask(@PathVariable Long id, @RequestBody Tasks task) {
        return taskService.updateTask(id, task);
    }


    @PatchMapping("/updateTask/{id}/status")
    public Tasks updateTaskStatus(@PathVariable Long id, @RequestBody String status) {
        return taskService.updateTaskStatus(id, status);
    }
}