package edu.course.lab02;

public final class ProjectTask {

    private final String id;
    private final String title;
    private TaskStatus status;
    private int estimatedHours;

    public ProjectTask(String id, String title, TaskStatus status, int estimatedHours) {
        this.id = requireText(id, "Task id");
        this.title = requireText(title, "Task title");

        if (status == null) {
            throw new IllegalArgumentException("Task status cannot be null");
        }
        if (estimatedHours < 0) {
            throw new IllegalArgumentException("Estimated hours cannot be negative");
        }

        this.status = status;
        this.estimatedHours = estimatedHours;
    }

    private static String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be null or empty");
        }
        return value;
    }

    public void changeStatus(TaskStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Task status cannot be null");
        }
        this.status = status;
    }

    public boolean isCompleted() {
        return status == TaskStatus.DONE;
    }

    public void addEstimatedHours(int hours) {
        if (hours <= 0) {
            throw new IllegalArgumentException("Added hours must be positive");
        }
        if (hours > Integer.MAX_VALUE - estimatedHours) {
            throw new IllegalArgumentException("Estimated hours overflow");
        }
        estimatedHours += hours;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public int getEstimatedHours() {
        return estimatedHours;
    }
}
