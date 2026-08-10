package com.learning.todo.service;

import com.learning.todo.model.Task;

import java.util.ArrayList;
import java.util.List;

public class TaskService {

    private final List<Task> tasks = new ArrayList<>();

    public void addTask(Task task) {
        tasks.add(task);
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public Task findTaskById(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                return task;
            }
        }

        return null;
    }

    public void completeTask(int id) {
        Task task = findTaskById(id);

        if (task != null) {
            task.markCompleted();
        }
    }

    public int getTaskCount() {
        return tasks.size();
    }
}