package org.example.core;

import java.time.LocalDate;
public class Task extends AbstractTask{
    private static int counter = 1;

    private String description;
    private Priority priority;
    private TaskStatus status;

    public Task(String title, String description, Priority priority, LocalDate deadline) {
        super(counter++, title, deadline);
        this.description = description;
        this.priority = priority;
        this.status = TaskStatus.NEW;
    }

    public void display() {
        System.out.println(id + " | " + title + " | " + priority + " | " + status + " | " + deadline);
    }

    public int getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public TaskStatus getStatus() {

        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public Priority getPriority() {
        return priority;
    }

    public LocalDate getDeadline() {
        return deadline;
    }
}

