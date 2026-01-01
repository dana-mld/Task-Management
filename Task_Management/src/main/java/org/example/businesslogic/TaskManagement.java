package org.example.businesslogic;

import org.example.datamodel.Employee;
import org.example.datamodel.Task;

import java.io.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TaskManagement implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    public Map<Employee, List<Task>> tm;

    public TaskManagement()
    {
        tm = new HashMap<>();
    }

    // the employee is added to the map even if they don't have tasks yet
    public void addEmployee(Employee employee) {

        tm.putIfAbsent(employee, new java.util.ArrayList<>());
    }

    //helper method for traversing the employees
   public Employee getEmployee(int id) {

       //search for the employee with the given id
       Employee targetEmployee = null;
       for (Employee e : tm.keySet()) {
           if (e.getIdEmployee() == id) {
               targetEmployee = e;
               break;
           }
       }
       return targetEmployee;
   }

   //method to check if this task has been already assigned to someone or not
   public boolean isTaskAssigned(Task task) {

       for (Map.Entry<Employee, List<Task>> entry : tm.entrySet())
           for (Task t : entry.getValue())
               if(t==task)return true;

       return false;
   }

    public void assignTaskToEmployee(int idEmployee, Task task) {

        Employee targetEmployee = getEmployee(idEmployee);
        //see if an empolyee is already working on this task
        // otherwise assign the task

        if(!isTaskAssigned(task))tm.get(targetEmployee).add(task);
    }

    public int calculateEmployeeWorkDuration(int idEmployee)
    {
        int duration=0;
        Employee targetEmployee = getEmployee(idEmployee);
                //go through all his tasks
                for(Task t: tm.get(targetEmployee)) {
                    if (t.getStatusTask().equals("Completed"))
                        duration+=t.estimateDuration();
                }

        return duration;
    }

    public void modifyTaskStatus(int idEmployee, int idTask)
    {
        Employee targetEmployee = getEmployee(idEmployee);

        //go through all his tasks
        for(Task t: tm.get(targetEmployee)) {
            if (t.getIdTask() == idTask) {
                if(t.getStatusTask().equals("Completed"))
                    t.setStatusTask("Uncompleted");
                else t.setStatusTask("Completed");
            }

        }
    }
}
