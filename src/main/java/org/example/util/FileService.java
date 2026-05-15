package org.example.util;

import org.example.core.Task;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class FileService {

    public static void saveTasks(String fileName, List<Task> tasks) {

        try (FileWriter writer = new FileWriter(fileName)) {

            for (Task t : tasks) {
                writer.write(
                        t.getId() + ";" +
                                t.getTitle() + ";" +
                                t.getDescription() + ";" +
                                t.getPriority() + ";" +
                                t.getStatus() + ";" +
                                t.getDeadline() + "\n"
                );
            }

            System.out.println("Tasks saved to file!");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

