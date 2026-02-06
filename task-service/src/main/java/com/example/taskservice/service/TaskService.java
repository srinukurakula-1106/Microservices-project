package com.example.taskservice.service;

import com.example.taskservice.client.UserClient;
import com.example.taskservice.model.Task;
import com.example.taskservice.repository.TaskRepository;
import feign.FeignException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class TaskService {

    private final TaskRepository repository;
    private final UserClient userClient;

    public TaskService(TaskRepository repository, UserClient userClient) {
        this.repository = repository;
        this.userClient = userClient;
    }

    public Task createTask(Task task) {

        try {
            // 🔍 Validate user via Eureka + Feign
            userClient.getUserById(task.getAssigneeId());

        } catch (FeignException.NotFound ex) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Assignee user not found"
            );

        } catch (FeignException ex) {
            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "User service is unavailable"
            );
        }

        return repository.save(task);
    }

    public Task getTaskById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Task not found"
                        ));
    }
}
