package com.example.taskapp.repository;
import com.example.taskapp.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface TaskRepository extends JpaRepository<Task,Long> {
    List<Task> findByStatus(String status);
    List<Task> findByAssigneeId(Long assigneeId);
}
