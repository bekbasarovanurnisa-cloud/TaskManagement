package org.example;

import org.example.core.Priority;
import org.example.core.Task;
import org.example.util.FileService;
import org.example.logic.StatisticsService;
import org.example.logic.TaskManager;
import org.example.thread.ReminderThread;
import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        TaskManager manager = new TaskManager();

        new ReminderThread(manager).start();

        while (true) {
            System.out.println("\n=== TASK MANAGER ===");
            System.out.println("1. Add task");
            System.out.println("2. Show tasks");
            System.out.println("3. Complete task");
            System.out.println("4. Delete task");
            System.out.println("5. Statistics");
            System.out.println("0. Exit");

            int choice;
            while (true) {
                System.out.print("Enter your choice: ");
                if (scanner.hasNextInt()) {
                    choice = scanner.nextInt();
                     scanner.nextLine();
                    break;
                } else {
                    System.out.println("Please enter a number!");
                    scanner.nextLine();
                }
            }

            switch (choice) {

                case 1:
                    System.out.print("Title: ");
                    String title = scanner.next();

                    System.out.print("Description: ");
                    String desc = scanner.next();

                    System.out.print("Priority (LOW, MEDIUM, HIGH): ");
                    Priority priority = null;

                    while (priority == null) {
                        String input = scanner.next().toUpperCase();
                        if (input.equals("LOW") || input.equals("MEDIUM") || input.equals("HIGH")) {
                            priority = Priority.valueOf(input);
                        } else {
                            System.out.println("Wrong input! Enter LOW, MEDIUM or HIGH:");
                        }
                    }
                    System.out.print("Days until deadline: ");
                    int days = scanner.nextInt();

                    LocalDate date = LocalDate.now().plusDays(days);

                    Task task = new Task(title, desc, priority, date);
                    manager.addTask(task);
                    System.out.println("Task added.");
                    break;


                case 2:
                    manager.showTasks();
                    break;

                case 3:
                    System.out.print("ID: ");
                    try {
                        int id = scanner.nextInt();
                        manager.completeTask(id);
                        System.out.println("Task completed.");
                    } catch (Exception e) {
                        System.out.println("Task not found!");
                    }
                    break;

                case 4:
                    System.out.print("ID: ");
                    int id = scanner.nextInt();
                    try {
                        manager.deleteTask(id);
                    } catch (Exception e) {
                        System.out.println("Task not found!");
                    }
                    break;


                case 5:
                    StatisticsService.showStatistics(manager);
                    break;

                case 0:
                    FileService.saveTasks("tasks.txt", manager.getTasks());
                    System.out.println("Tasks saved. Bye!");
                    return;

            }
        }
    }

    }
