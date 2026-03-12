package com.studyplanner.planner.controller;

import com.studyplanner.planner.model.Task;
import com.studyplanner.planner.service.TaskService;
import jakarta.servlet.http.HttpSession;
import java.time.LocalDate;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/dashboard";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model, HttpSession session) {
        List<Task> tasks = taskService.getTasksByUser(1L);
        model.addAttribute("tasks", tasks);
        addDashboardStats(model, tasks);
        return "dashboard";
    }

    @GetMapping("/addTask")
    public String addTaskPage(Model model, HttpSession session) {
        model.addAttribute("task", new Task());
        return "add-task";
    }

    @PostMapping("/saveTask")
    public String saveTask(@ModelAttribute Task task, HttpSession session) {
        taskService.saveTask(task);
        return "redirect:/dashboard";
    }

    @GetMapping("/deleteTask/{id}")
    public String deleteTask(
            @PathVariable Long id,
            @RequestParam(defaultValue = "dashboard") String redirectTo,
            HttpSession session) {
        Task task = taskService.getTaskById(id);
        if (task != null) {
            taskService.deleteTask(id);
        }
        return "topics".equalsIgnoreCase(redirectTo) ? "redirect:/topics" : "redirect:/dashboard";
    }

    @GetMapping("/completeTask/{id}")
    public String completeTask(@PathVariable Long id, HttpSession session) {
        Task task = taskService.getTaskById(id);
        if (task != null) {
            task.setStatus("Completed");
            taskService.saveTask(task);
        }
        return "redirect:/topics";
    }

    @GetMapping("/topics")
    public String topics(Model model, HttpSession session) {
        model.addAttribute("tasks", taskService.getTasksByUser(1L));
        return "topics";
    }

    @GetMapping("/notes")
    public String notes(Model model) {
        model.addAttribute("tasks", taskService.getAllTasks());
        return "notes";
    }

    @GetMapping("/review")
    public String review(Model model) {
        model.addAttribute("tasks", taskService.getAllTasks());
        return "review";
    }

    @GetMapping("/analytics")
    public String analyticsPage(HttpSession session) {
        return "analytics";
    }

    @PostMapping("/analytics")
    public String analyticsFilter(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate startDate,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate endDate,
            Model model,
            HttpSession session) {
        model.addAttribute("tasks", taskService.getTasksBetweenDates(1L, startDate, endDate));
        return "analytics";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/dashboard";
    }

    private void addDashboardStats(Model model, List<Task> tasks) {
        long completedTasks = tasks.stream()
                .filter(task -> "Completed".equalsIgnoreCase(task.getStatus()))
                .count();

        int totalEstimatedMinutes = tasks.stream()
                .mapToInt(Task::getEstimatedTime)
                .sum();

        double studyHours = totalEstimatedMinutes / 60.0;
        double completionRate = tasks.isEmpty() ? 0.0 : (completedTasks * 100.0) / tasks.size();

        model.addAttribute("completedTasks", completedTasks);
        model.addAttribute("studyHours", String.format("%.1f", studyHours));
        model.addAttribute("completionRate", Math.round(completionRate));
    }
}
