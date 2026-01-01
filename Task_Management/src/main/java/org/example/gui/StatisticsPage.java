package org.example.gui;

import org.example.businesslogic.TaskManagement;
import org.example.businesslogic.Utility;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class StatisticsPage
{
    private  TaskManagement taskManagement;

    public StatisticsPage(TaskManagement taskManagement) {

        this.taskManagement = taskManagement;
    }
    public  void showStatistics(){
        JFrame statsFrame = new JFrame("Statistics");
        statsFrame.setSize(600, 400);
        statsFrame.setLocationRelativeTo(null);
        statsFrame.setLayout(new BorderLayout());

        JPanel statsPanel = new JPanel();
        statsPanel.setLayout(new BoxLayout(statsPanel, BoxLayout.Y_AXIS));

        List<Map.Entry<String, Integer>> employeesWithMoreThan40 = Utility.employeesWithWorkDurGreater40(taskManagement);

        StringBuilder workDurationText = new StringBuilder("<html><h3>Employees with Work Duration More Than 40</h3><ul>");
        for (Map.Entry<String, Integer> entry : employeesWithMoreThan40) {
            workDurationText.append("<li>").append(entry.getKey()).append(": <b>ETD ").append(entry.getValue()).append(" hours</b></li>");
        }
        workDurationText.append("</ul></html>");

        JLabel workDurationLabel = new JLabel(workDurationText.toString());

        JPanel workDurationPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        workDurationPanel.add(workDurationLabel);
        workDurationPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        Map<String, Map<String, Integer>> employeeStatus = Utility.employeesAndTheirStatusTask(taskManagement);

        StringBuilder statusText = new StringBuilder("<html><h3>Employee Task Status</h3><ul>");
        for (Map.Entry<String, Map<String, Integer>> entry : employeeStatus.entrySet()) {
            statusText.append("<li><b>").append(entry.getKey()).append(":</b> ").append(entry.getValue()).append("</li>");
        }
        statusText.append("</ul></html>");

        JLabel statusLabel = new JLabel(statusText.toString());

        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statusPanel.add(statusLabel);
        statusPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        statsPanel.add(workDurationPanel);
        statsPanel.add(statusPanel);
        statsFrame.add(statsPanel, BorderLayout.CENTER);
        statsFrame.setVisible(true);
    }
}

