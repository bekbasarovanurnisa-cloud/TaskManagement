package org.example.core;
import java.time.LocalDate;
public abstract class AbstractTask {

    protected int id;
    protected String title;
    protected LocalDate deadline;

    public AbstractTask(int id, String title, LocalDate deadline) {
        this.id = id;
        this.title = title;
        this.deadline = deadline;
    }

    public abstract void display();
}

