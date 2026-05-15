package org.example.thread;

import org.example.core.Task;
import org.example.logic.TaskManager;

public class ReminderThread extends Thread{
    private TaskManager manager;

    public ReminderThread(TaskManager manager) {
        this.manager = manager;
    }
    public void run() {
        while (true) {
            for (Task t : manager.getTasks()) {
                if (t.getStatus().name().equals("NEW")) {
                    System.out.println("Reminder: Task " + t.getId() + " not done!");
                }
            }
            try {
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                System.out.println("Thread error");
            }
        }
    }
}
