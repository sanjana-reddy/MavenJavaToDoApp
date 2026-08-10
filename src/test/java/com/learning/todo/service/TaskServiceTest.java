package com.learning.todo.service;

import com.learning.todo.model.Task;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TaskServiceTest {

    @Test
    void shouldAddTask() {

        TaskService taskService = new TaskService();

        Task task = new Task(1, "Learn Maven");

        taskService.addTask(task);

        assertEquals(1, taskService.getTaskCount());
    }

    @Test
    void shouldFindTaskById() {

        TaskService taskService = new TaskService();

        Task task = new Task(1, "Learn Maven");

        taskService.addTask(task);

        Task result = taskService.findTaskById(1);

        assertNotNull(result);
        assertEquals("Learn Maven", result.getTitle());
    }

    @Test
    void shouldCompleteTask() {

        TaskService taskService = new TaskService();

        Task task = new Task(1, "Learn Maven");

        taskService.addTask(task);
        taskService.completeTask(1);

        assertTrue(task.isCompleted());
    }

    @Test
    void shouldReturnNullForUnknownTask() {

        TaskService taskService = new TaskService();

        Task result = taskService.findTaskById(999);

        assertNull(result);
    }
}