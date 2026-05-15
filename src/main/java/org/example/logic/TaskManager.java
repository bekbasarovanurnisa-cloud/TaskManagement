package org.example.logic;

import org.example.errors.TaskNotFoundException;
import org.example.core.Task;
import org.example.core.TaskStatus;

import java.util.*;

public class TaskManager implements Manageable<Task>{
    private List<Task> tasks = new ArrayList<>();
    private Set<Integer> ids = new HashSet<>();

    @Override
    public void addTask(Task task) {

        tasks.add(task);
        ids.add(task.getId());

    }

    @Override
    public void deleteTask(int id) {
        Task task = findTask(id);
        tasks.remove(task);
        ids.remove(id);
    }

    public void showTasks() {

        tasks.sort(new Comparator<Task>() {
            public int compare(Task a, Task b) {
                return a.getDeadline().compareTo(b.getDeadline());
            }
        });

        Iterator<Task> it = tasks.iterator();

        while (it.hasNext()) {
            it.next().display();
        }
    }

    public void completeTask(int id) {
        Task task = findTask(id);
        task.setStatus(TaskStatus.DONE);
    }

    private Task findTask(int id) {

        for (Task t : tasks) {
            if (t.getId() == id)
                return t;
        }

        throw new TaskNotFoundException("Task not found");
    }

    public List<Task> getTasks() {
        return tasks;
    }
}
