package com.learning.todo;

import com.learning.todo.model.Task;
import com.learning.todo.service.TaskService;
import com.learning.todo.util.TaskFormatter;

public class App {

    public static void main(String[] args) {

        TaskService taskService = new TaskService();

        Task task1 = new Task(1, "Explore Maven");
        Task task2 = new Task(2, "Create a Java application");
        Task task3 = new Task(3, "Write JUnit tests");

        taskService.addTask(task1);
        taskService.addTask(task2);
        taskService.addTask(task3);

        taskService.completeTask(1);

        System.out.println("To-Do List Application");
        System.out.println("Total Tasks: " + taskService.getTaskCount());
        System.out.println("\nTasks:");
        for (Task task : taskService.getTasks()) {
            TaskFormatter.printTask(task);
        }
    }
}