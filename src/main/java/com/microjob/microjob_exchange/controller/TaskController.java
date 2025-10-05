package com.microjob.microjob_exchange.controller;

import com.microjob.microjob_exchange.model.*;
import com.microjob.microjob_exchange.service.TaskService;
import com.microjob.microjob_exchange.service.ApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;
    private final ApplicationService applicationService;

    @Autowired
    public TaskController(TaskService taskService, ApplicationService applicationService) {
        this.taskService = taskService;
        this.applicationService = applicationService;
    }

    // Create a new task
    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task) {
        Task createdTask = taskService.createTask(task);
        return ResponseEntity.ok(createdTask);
    }

    // Get all tasks
    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks() {
        List<Task> tasks = taskService.getAllTasks();
        return ResponseEntity.ok(tasks);
    }

    // Get task by ID
    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id) {
        Task task = taskService.getTaskById(id);
        return ResponseEntity.ok(task);
    }


    // Submit application for a task
    @PostMapping("/{id}/apply")
    public ResponseEntity<Application> applyForTask(@PathVariable Long id, @RequestBody Application application) {
        Application submittedApplication = applicationService.submitApplication(id, application);
        return ResponseEntity.ok(submittedApplication);
    }

    // Get all applications for a task
    @GetMapping("/{id}/applications")
    public ResponseEntity<List<Application>> getApplicationsForTask(@PathVariable Long id) {
        List<Application> applications = applicationService.getApplicationsByTaskId(id);
        return ResponseEntity.ok(applications);
    }

    // Assign a user to a task
    @PostMapping("/{id}/assign")
    public ResponseEntity<TaskAssignment> assignTask(@PathVariable Long id, @RequestBody TaskAssignment assignment) {
        TaskAssignment assigned = taskService.assignTask(id, assignment);
        return ResponseEntity.ok(assigned);
    }

    // Mark task as complete
    @PostMapping("/{id}/complete")
    public ResponseEntity<TaskCompletion> completeTask(@PathVariable Long id, @RequestBody TaskCompletion completion) {
        TaskCompletion completed = taskService.completeTask(id, completion);
        return ResponseEntity.ok(completed);
    }

    // Process payment for a task (optional - skip if you want)
    // @PostMapping("/{id}/pay")
    // public ResponseEntity<Payment> processPayment(@PathVariable Long id, @RequestBody Payment payment) {
    //     Payment processed = paymentService.processPayment(id, payment);
    //     return ResponseEntity.ok(processed);
    // }
}
