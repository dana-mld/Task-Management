package org.example.dataaccess;

import java.io.*;

public class TaskIdManager {
    private static final String FILE_NAME = "last_task_id.txt";
    private static int lastTaskId = loadLastTaskId();

    private static int loadLastTaskId() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            return Integer.parseInt(reader.readLine().trim()); //where to start reading
        } catch (IOException | NumberFormatException e) {
            return 0;
        }
    }

    private static void saveLastTaskId() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            writer.write(String.valueOf(lastTaskId));
        } catch (IOException e) {
            System.err.println("Error saving last task ID: " + e.getMessage());
        }
    }

    public static int getNextTaskId() {
        lastTaskId++;
        saveLastTaskId();
        return lastTaskId;
    }
}
