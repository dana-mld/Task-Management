package org.example.dataaccess;

import org.example.businesslogic.TaskManagement;

import java.io.*;

public class TaskManagementSerialization {

    public static void saveData(TaskManagement taskManagement, String filename) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            out.writeObject(taskManagement);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static TaskManagement loadData(String filename) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            return (TaskManagement) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new TaskManagement();
        }
    }
}
