package com.microjob.microjob_exchange.service;

import com.microjob.microjob_exchange.model.Application;
import com.microjob.microjob_exchange.model.Task;
import com.microjob.microjob_exchange.repository.ApplicationRepository;
import com.microjob.microjob_exchange.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final TaskRepository taskRepository;

    @Autowired
    public ApplicationService(ApplicationRepository applicationRepository,
                              TaskRepository taskRepository) {
        this.applicationRepository = applicationRepository;
        this.taskRepository = taskRepository;
    }

    public Application submitApplication(Long taskId, Application application) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        application.setTask(task);
        return applicationRepository.save(application);
    }

    public List<Application> getApplicationsByTaskId(Long taskId) {
        return applicationRepository.findByTaskId(taskId);
    }
}