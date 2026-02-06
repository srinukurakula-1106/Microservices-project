package com.example.taskservice;

import com.example.taskservice.model.Task;
import com.example.taskservice.service.TaskService;
import com.example.taskservice.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class TaskServiceTest {

    @Autowired
    private TaskService taskService;

    @Autowired
    private TaskRepository taskRepository;

    @Test
    void shouldCreateAndFetchTasks() {
        Task task = new Task("Task 1", "Description 1", 1L);

        taskService.create(task);

        List<Task> tasks = taskService.getAllTasks();

        assertEquals(1, tasks.size());
        assertEquals("Task 1", tasks.get(0).getTitle());
    }

    @Test
    void shouldGetTaskById() {
        Task task = new Task("Task 2", "Description 2", 2L);
        Task saved = taskService.create(task);

        Task found = taskService.getTask(saved.getId());

        assertNotNull(found);
        assertEquals("Task 2", found.getTitle());
    }

    @Test
    void shouldUpdateTask() {
        Task task = new Task("Old", "Old Desc", 1L);
        Task saved = taskService.create(task);

        Task updated = new Task("New", "New Desc", 2L);

        Task result = taskService.update(saved.getId(), updated);

        assertEquals("New", result.getTitle());
        assertEquals("New Desc", result.getDescription());
        assertEquals(2L, result.getAssigneeId());
    }

    @Test
    void shouldDeleteTask() {
        Task task = new Task("Delete Me", "Desc", 1L);
        Task saved = taskService.create(task);

        taskService.delete(saved.getId());

        assertTrue(taskRepository.findById(saved.getId()).isEmpty());
    }
}
