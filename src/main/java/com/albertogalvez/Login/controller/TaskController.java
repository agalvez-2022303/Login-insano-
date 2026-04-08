package com.albertogalvez.Login.controller;

import com.albertogalvez.Login.model.task;
import com.albertogalvez.Login.model.user;
import com.albertogalvez.Login.service.TaskService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    private user getLoggedUser(HttpSession session) {
        return (user) session.getAttribute("user");
    }

    @GetMapping("/")
    public String index(Model model, HttpSession session) {
        user user = getLoggedUser(session);
        if (user == null) return "redirect:/login";

        if (taskService.getAllTasks(user).isEmpty()) {
            task testTask = new task();
            testTask.setTitle("Tarea de prueba");
            testTask.setDescription("Bienvenido a To-Do Insano");
            taskService.createTask(testTask, user);
        }

        model.addAttribute("tasks", taskService.getAllTasks(user));
        model.addAttribute("pendingTasks", taskService.getPendingTasks(user));
        model.addAttribute("completedTasks", taskService.getCompletedTasks(user));
        model.addAttribute("newTask", new task());
        model.addAttribute("username", user.getUsername());

        return "index";
    }

    @PostMapping("/tasks")
    public String createTask(@ModelAttribute task task, HttpSession session) {
        user user = getLoggedUser(session);
        if (user == null) return "redirect:/login";
        taskService.createTask(task, user);
        return "redirect:/";
    }

    @GetMapping("/tasks/{id}/toggle")
    public String toggleTask(@PathVariable Long id, HttpSession session) {
        user user = getLoggedUser(session);
        if (user == null) return "redirect:/login";
        taskService.toggleTaskStatus(id, user);
        return "redirect:/";
    }

    @GetMapping("/tasks/{id}/delete")
    public String deleteTask(@PathVariable Long id, HttpSession session) {
        user user = getLoggedUser(session);
        if (user == null) return "redirect:/login";
        taskService.deleteTask(id, user);
        return "redirect:/";
    }

    @GetMapping("/tasks/delete-completed")
    public String deleteCompletedTasks(HttpSession session) {
        user user = getLoggedUser(session);
        if (user == null) return "redirect:/login";
        taskService.deleteCompletedTasks(user);
        return "redirect:/";
    }

    @PostMapping("/tasks/{id}/update")
    public String updateTask(@PathVariable Long id, @ModelAttribute task task, HttpSession session) {
        user user = getLoggedUser(session);
        if (user == null) return "redirect:/login";
        taskService.updateTask(id, task, user);
        return "redirect:/";
    }
}