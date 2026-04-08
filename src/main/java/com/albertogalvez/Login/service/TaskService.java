package com.albertogalvez.Login.service;

import com.albertogalvez.Login.model.task;
import com.albertogalvez.Login.model.user;
import com.albertogalvez.Login.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    public List<task> getAllTasks(user user) {
        return taskRepository.findByUserOrderByCreatedAtDesc(user);
    }

    public List<task> getPendingTasks(user user) {
        return taskRepository.findByUserAndCompletedOrderByCreatedAtDesc(user, false);
    }

    public List<task> getCompletedTasks(user user) {
        return taskRepository.findByUserAndCompletedOrderByCreatedAtDesc(user, true);
    }

    @Transactional
    public task createTask(task task, user user) {
        task.setCompleted(false);
        task.setCompletedAt(null);
        task.setUser(user);
        return taskRepository.save(task);
    }

    @Transactional
    public task updateTask(Long id, task taskDetails, user user) {
        task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        if (!task.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("No autorizado");
        }
        task.setTitle(taskDetails.getTitle());
        task.setDescription(taskDetails.getDescription());
        return taskRepository.save(task);
    }

    @Transactional
    public task toggleTaskStatus(Long id, user user) {
        task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        if (!task.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("No autorizado");
        }
        task.setCompleted(!task.isCompleted());
        task.setCompletedAt(task.isCompleted() ? LocalDateTime.now() : null);
        return taskRepository.save(task);
    }

    @Transactional
    public void deleteTask(Long id, user user) {
        task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        if (task.getUser().getId().equals(user.getId())) {
            taskRepository.deleteById(id);
        }
    }

    @Transactional
    public void deleteCompletedTasks(user user) {
        List<task> completedTasks = getCompletedTasks(user);
        taskRepository.deleteAll(completedTasks);
    }
}