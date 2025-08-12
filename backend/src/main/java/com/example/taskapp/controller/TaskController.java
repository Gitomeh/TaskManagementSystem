package com.example.taskapp.controller;

import com.example.taskapp.model.Task;
import com.example.taskapp.repository.TaskRepository;
import com.example.taskapp.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskRepository taskRepo;
    private final UserRepository userRepo;

    public TaskController(TaskRepository taskRepo, UserRepository userRepo) {
        this.taskRepo = taskRepo;
        this.userRepo = userRepo;
    }

    @GetMapping
    public List<Task> list(@RequestParam(required = false) String status,
                           @RequestParam(required = false) Long assignee) {
        if (status != null) return taskRepo.findByStatus(status);
        if (assignee != null) return taskRepo.findByAssigneeId(assignee);
        return taskRepo.findAll();
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Task t) {
        if (t.getAssigneeId() != null && !userRepo.existsById(t.getAssigneeId())) {
            return ResponseEntity.badRequest().body("Invalid assignee ID");
        }
        Task savedTask = taskRepo.save(t);
        return ResponseEntity.ok(savedTask);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Task t) {
        if (t.getAssigneeId() != null && !userRepo.existsById(t.getAssigneeId())) {
            return ResponseEntity.badRequest().body("Invalid assignee ID");
        }
        return taskRepo.findById(id)
                .map(existing -> {
                    existing.setTitle(t.getTitle());
                    existing.setDescription(t.getDescription());
                    existing.setStatus(t.getStatus());
                    existing.setPriority(t.getPriority());
                    existing.setAssigneeId(t.getAssigneeId());
                    taskRepo.save(existing);
                    return ResponseEntity.ok(existing);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        taskRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
