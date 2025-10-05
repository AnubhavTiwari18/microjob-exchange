package com.microjob.microjob_exchange.service;

import com.microjob.microjob_exchange.model.*;
import com.microjob.microjob_exchange.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final TaskAssignmentRepository assignmentRepository;
    private final TaskCompletionRepository completionRepository;
    private final PaymentRepository paymentRepository;

    @Autowired
    public TaskService(TaskRepository taskRepository,
                       TaskAssignmentRepository assignmentRepository,
                       TaskCompletionRepository completionRepository,
                       PaymentRepository paymentRepository) {
        this.taskRepository = taskRepository;
        this.assignmentRepository = assignmentRepository;
        this.completionRepository = completionRepository;
        this.paymentRepository = paymentRepository;
    }

    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
    }

    public TaskAssignment assignTask(Long taskId, TaskAssignment assignment) {
        assignment.setTask(getTaskById(taskId));
        return assignmentRepository.save(assignment);
    }

    public TaskCompletion completeTask(Long taskId, TaskCompletion completion) {
        completion.setTask(getTaskById(taskId));
        return completionRepository.save(completion);
    }

    public Payment processPayment(Long taskId, Payment payment) {
        payment.setTask(getTaskById(taskId));
        return paymentRepository.save(payment);
    }
}