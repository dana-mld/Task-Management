package org.example.gui;

import org.example.businesslogic.TaskManagement;
import org.example.dataaccess.SerializationTask;
import org.example.dataaccess.TaskManagementSerialization;
import org.example.datamodel.*;

import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.TreePath;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.util.List;

public class MainPage {
    private static DefaultListModel<Employee> employeeModel = new DefaultListModel<>(); //the way we would print data (employees)
    private static DefaultListModel<Task> taskModel = new DefaultListModel<>(); //the way we would print data (tasks)
    private static JList<Employee> employeesList = new JList<>(employeeModel); //we keep here the list of employees
    private static JList<Task> tasksList = new JList<>(taskModel);
    private static TaskManagement taskManager=new TaskManagement();
    private static final String DATA_FILE1 = "taskManagerData.ser";
    private static final String DATA_FILE2 = "tasks.ser";

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

           loadData();
           createAndShowGUI();
        });
    }

    private static void createAndShowGUI() {
        JFrame frame = new JFrame("Task Manager");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        Color backgroundColor = new Color(45, 45, 45);
        Color textColor = new Color(230, 230, 230);
        Color buttonColor = new Color(0, 100, 0);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(backgroundColor);

        JPanel leftTopPanel = new JPanel();
        leftTopPanel.setBackground(backgroundColor);
        JLabel employeesLabel = new JLabel("EMPLOYEES");
        employeesLabel.setFont(new Font("Arial", Font.BOLD, 20));
        employeesLabel.setForeground(textColor);
        JButton addEmployeeButton = new JButton("+");
        styleButton(addEmployeeButton, buttonColor, textColor);
        addEmployeeButton.addActionListener(e -> addEmployee());
        leftTopPanel.add(employeesLabel);
        leftTopPanel.add(addEmployeeButton);

        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(backgroundColor);
        JButton assignTaskButton = new JButton("Assign task");
        JButton statisticsButton = new JButton("Statistics");
        styleButton(assignTaskButton, buttonColor, textColor);
        styleButton(statisticsButton, buttonColor, textColor);
        assignTaskButton.addActionListener(e -> assignTask());
        statisticsButton.addActionListener(e ->
        {
           StatisticsPage st= new StatisticsPage(taskManager);
           st.showStatistics();

        });
        centerPanel.add(assignTaskButton);
        centerPanel.add(statisticsButton);

        JPanel rightTopPanel = new JPanel();
        rightTopPanel.setBackground(backgroundColor);
        JLabel tasksLabel = new JLabel("TASKS");
        tasksLabel.setFont(new Font("Arial", Font.BOLD, 20));
        tasksLabel.setForeground(textColor);
        JButton addTaskButton = new JButton("+");
        styleButton(addTaskButton, buttonColor, textColor);
        addTaskButton.addActionListener(e -> addTask());
        rightTopPanel.add(tasksLabel);
        rightTopPanel.add(addTaskButton);

        topPanel.add(leftTopPanel, BorderLayout.WEST);
        topPanel.add(centerPanel, BorderLayout.CENTER);
        topPanel.add(rightTopPanel, BorderLayout.EAST);

        JPanel mainPanel = new JPanel(new GridLayout(1, 2));
        mainPanel.setBackground(backgroundColor);
        mainPanel.add(new JScrollPane(employeesList)); //for printing all the employees and tasks
        mainPanel.add(new JScrollPane(tasksList));

        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(mainPanel, BorderLayout.CENTER);

        employeesList.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    Employee selectedEmployee = employeesList.getSelectedValue();
                    if (selectedEmployee != null) {

                        showEmployeeTasks(selectedEmployee);
                    }
                }
            }
        });

        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                saveData();
            }
        });

        frame.setVisible(true);
    }

    private static void addEmployee() {
        String name = JOptionPane.showInputDialog("Enter Employee Name:");
        if (name != null && !name.trim().isEmpty()) {
            Employee newEmployee = new Employee(name);
            taskManager.addEmployee(newEmployee);
            //we add the employee to the TaskManagement, so all the employees will be there,
            // even if they don't have tasks assigned yet

            employeeModel.addElement(newEmployee);
            //we add it to the employeeModel,
            // the format we will use to display the employees will be a String
        }
    }

    //In this implementation, a task can be assigned to only one employee
    //and can be assigned to an employee only once (a message dialog will appear otherwise)

    private static void assignTask() {
        Task selectedTask = tasksList.getSelectedValue();
        Employee selectedEmployee = employeesList.getSelectedValue();
        if (selectedTask != null && selectedEmployee != null) {

            if(taskManager.isTaskAssigned(selectedTask)) {
                JOptionPane.showMessageDialog(null, "An employee is already working on this this task.");
                employeesList.clearSelection();}
            else {
                taskManager.assignTaskToEmployee(selectedEmployee.getIdEmployee(), selectedTask);
                JOptionPane.showMessageDialog(null, "Task assigned successfully.");
                tasksList.clearSelection();
                employeesList.clearSelection();
              }
        } else {
            JOptionPane.showMessageDialog(null, "Select both an Employee and a Task.");
        }
    }

    private static void addTask() {
        String[] options = {"Simple Task", "Complex Task"};
        int choice = JOptionPane.showOptionDialog(null, "Select Task Type:", "Task Type",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);

        if (choice == 0) {
            // add Simple Task
           createSimpleTaskDialog(null, null);

        } else if (choice == 1) {
            // add Complex Task
            int ok=0;
            ComplexTask CT=new ComplexTask();
            createComplexTaskDialog(CT);
            taskModel.addElement(CT);
        }
    }

    private static void createSimpleTaskDialog(ComplexTask CT, DefaultListModel<Task> taskListModel) {
        JPanel panel = new JPanel(new GridLayout(2, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField startField = new JTextField();
        JTextField endField = new JTextField();
        startField.setFont(new Font("Arial", Font.PLAIN, 14));
        endField.setFont(new Font("Arial", Font.PLAIN, 14));

        panel.add(new JLabel("⏳ Start Hour:"));
        panel.add(startField);
        panel.add(new JLabel("⌛ End Hour:"));
        panel.add(endField);

        int result = JOptionPane.showConfirmDialog(null, panel, "➕ Add Simple Task",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            try {
                int startHour = Integer.parseInt(startField.getText());
                int endHour = Integer.parseInt(endField.getText());

                SimpleTask simpleTask = new SimpleTask(startHour, endHour);
                if (CT != null) {
                    CT.addSimpleTask(simpleTask);
                    taskListModel.addElement(simpleTask);
                } else {
                    //for the case when a task is only simple (it's not a subtask of a complex one)
                    taskModel.addElement(simpleTask);

                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "❌ Invalid input. Please enter numeric values.");
            }
        }
    }

    private static void createComplexTaskDialog(ComplexTask CT) {
        JDialog dialog = new JDialog((JFrame) null, "Add Complex Task", true);
        dialog.setSize(400, 350);
        dialog.setLayout(new BorderLayout());


        DefaultListModel<Task> taskListModel = new DefaultListModel<>();
        JList<Task> taskList = new JList<>(taskListModel);
        taskList.setFont(new Font("Arial", Font.PLAIN, 14));
        taskList.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        JScrollPane scrollPane = new JScrollPane(taskList);


        JButton addSimpleTaskBtn = new JButton("➕ Add Simple Task");
        JButton addComplexTaskBtn = new JButton("➕ Add Complex Task");
        JButton confirmBtn = new JButton("✅ Confirm");
        Color textColor = new Color(230, 230, 230);
        Color buttonColor = new Color(0, 100, 0);

        styleButton(addSimpleTaskBtn, buttonColor, textColor);
        styleButton(addComplexTaskBtn, buttonColor, textColor);
        styleButton(confirmBtn, buttonColor, textColor);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addSimpleTaskBtn);
        buttonPanel.add(addComplexTaskBtn);

        dialog.add(scrollPane, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.NORTH);
        dialog.add(confirmBtn, BorderLayout.SOUTH);

        addSimpleTaskBtn.addActionListener(e ->
            createSimpleTaskDialog(CT, taskListModel)
        );

        addComplexTaskBtn.addActionListener(e -> {
                ComplexTask complexTask = new ComplexTask();
               createComplexTaskDialog(complexTask);
               CT.addComplexTask(complexTask);
        });

  //a Complex subtask has all the elements the user wants, now the confirm button is pressed
        confirmBtn.addActionListener(e -> {
           if (!taskListModel.isEmpty()) {
                    dialog.dispose();
            }
            else {
                JOptionPane.showMessageDialog(dialog, "A complex task must contain at least one subtask.");
            }
        });

        dialog.getContentPane().setBackground(Color.WHITE);
        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);
    }

    private static void showEmployeeTasks(Employee employee) {
        JFrame taskFrame = new JFrame("Tasks for " + employee.getName());
        taskFrame.setSize(700, 400);
        taskFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        DefaultMutableTreeNode root = new DefaultMutableTreeNode("Tasks");
        JTree taskTree = new JTree(root);

        populateTree(root, taskManager.tm.getOrDefault(employee, new java.util.ArrayList<>()));

        taskTree.expandPath(new TreePath(root.getPath()));


        taskTree.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent evt) {
                TreePath path = taskTree.getPathForLocation(evt.getX(), evt.getY());
                if (path == null) return;
                Object root = taskTree.getModel().getRoot();
                DefaultMutableTreeNode selectedNode = (DefaultMutableTreeNode) path.getLastPathComponent();

                if (selectedNode.getParent() != null && selectedNode.getParent() == root) {
                    taskTree.setSelectionPath(path);
                    Task selectedTask = (Task) selectedNode.getUserObject();
                    if (evt.getClickCount() == 2) {
                        modifyTaskStatus(employee, selectedTask);
                    }
                }
            }
        });
        JScrollPane scrollPane = new JScrollPane(taskTree);
        taskFrame.add(scrollPane);
        taskFrame.setLocationRelativeTo(null);
        taskFrame.setVisible(true);


    }

    private static void populateTree(DefaultMutableTreeNode parent, List<Task> tasks) {
        for (Task task : tasks) {
            DefaultMutableTreeNode node = new DefaultMutableTreeNode(task);
            parent.add(node);
            if (task instanceof ComplexTask) {
                populateTree(node, ((ComplexTask) task).getTasks());
            }
        }
    }

    private static void modifyTaskStatus(Employee employee, Task selectedTask) {
        int choice = JOptionPane.showConfirmDialog(null,
                "This task is " + selectedTask.getStatusTask() + " for now. Do you want to modify the status?",
                "Update Status", JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {
            taskManager.modifyTaskStatus(employee.getIdEmployee(), selectedTask.getIdTask());
        }
    }

    private static void styleButton (JButton button, Color bgColor, Color fgColor){
            button.setBackground(bgColor);
            button.setForeground(fgColor);
            button.setFocusPainted(false);
            button.setFont(new Font("Arial", Font.BOLD, 14));
        }

        //load and save data

    public static void loadData() {

        File file1 = new File(DATA_FILE1);

            if (file1.exists() && file1.length() > 0) { // check if file exists and is not empty
                taskManager = TaskManagementSerialization.loadData(DATA_FILE1);
                //load employees in employeesModel
                for (Employee e : taskManager.tm.keySet())
                 employeeModel.addElement(e);
            }
            //otherwise the object taskManager is new and with no data

        File file2 = new File(DATA_FILE2);

            if (file2.exists() && file2.length() > 0) {
                java.util.List<Task> tasks = SerializationTask.loadTasks(DATA_FILE2);
                taskModel.clear();
                for (Task task : tasks) {
                    taskModel.addElement(task);
                }
            }

        }

    // save all data
    public static void saveData() {

        TaskManagementSerialization.saveData(taskManager, DATA_FILE1);
        SerializationTask.saveTasks(getTasks(), DATA_FILE2);
    }

    //we use this bc there is a LIST of tasks, employees
    private static java.util.List<Task> getTasks() {
        java.util.List<Task> tasks = new java.util.ArrayList<>();
        for (int i = 0; i < taskModel.size(); i++) {
            tasks.add(taskModel.getElementAt(i));
        }
        return tasks;
    }

    private static java.util.List<Employee> getEmployees() {
        java.util.List<Employee> employees = new java.util.ArrayList<>();
        for (int i = 0; i < employeeModel.size(); i++) {
            employees.add(employeeModel.getElementAt(i));
        }
        return employees;
    }


}