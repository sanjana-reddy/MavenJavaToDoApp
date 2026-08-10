package com.learning.todo.util;

import com.learning.todo.model.Task;

public final class TaskFormatter {

    private TaskFormatter() {
    }

    public static void printTask(Task task) {
        if (task != null) {
            String status = task.isCompleted()
                    ? "Completed"
                    : "Pending";

            System.out.println(
                    task.getId() + " - "
                            + task.getTitle()
                            + " [" + status + "]"
            );
        }
    }
}