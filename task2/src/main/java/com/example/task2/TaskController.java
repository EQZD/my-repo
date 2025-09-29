package com.example.task2;

import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @GetMapping("/tasks")
    public String listTasks(@RequestParam(value = "id", required = false) Long id,
                            Model model) {
        List<Task> tasks;
        if (id == null) {
            tasks = taskService.list();
        } else {
            tasks = taskService.findById(id).map(List::of).orElse(List.of());
        }
        model.addAttribute("tasks", tasks);
        model.addAttribute("searchId", id);
        return "tasks";
    }

    @GetMapping("/tasks/{id}")
    @ResponseBody
    public ResponseEntity<?> getTask(@PathVariable Long id) {
        return taskService.findById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/tasks/save")
    public String saveTask(@RequestParam(required = false) Long id,
                           @RequestParam String name,
                           @RequestParam String description,
                           @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate deadlineDate,
                           @RequestParam(defaultValue = "false") boolean completed) {
        Task t = new Task(id, name, description, deadlineDate, completed);
        taskService.save(t);
        return "redirect:/tasks";
    }

    @PostMapping("/tasks/toggle/{id}")
    public String toggle(@PathVariable Long id) {
        taskService.toggle(id);
        return "redirect:/tasks";
    }

    @PostMapping("/tasks/delete/{id}")
    public String delete(@PathVariable Long id) {
        taskService.delete(id);
        return "redirect:/tasks";
    }
}