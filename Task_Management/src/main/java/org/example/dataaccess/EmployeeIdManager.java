package org.example.dataaccess;

import java.io.*;

public class EmployeeIdManager {
    private static final String FILE_NAME = "last_id.txt";
    private static int lastId = loadLastId();

    private static int loadLastId() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            return Integer.parseInt(reader.readLine().trim()); //where to start reading
        } catch (IOException | NumberFormatException e) {
            return 0;
        }
    }

    private static void saveLastId() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            writer.write(String.valueOf(lastId));
        } catch (IOException e) {
            System.err.println("Error saving last ID: " + e.getMessage());
        }
    }

    public static int getNextId() {
        lastId++;
        saveLastId();
        return lastId;
    }
}
