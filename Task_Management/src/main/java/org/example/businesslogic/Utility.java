package org.example.businesslogic;

import org.example.datamodel.Employee;
import org.example.datamodel.Task;

import java.util.*;

public  class Utility {

  public static List<Map.Entry<String, Integer>> employeesWithWorkDurGreater40(TaskManagement t) {

      Map<String, Integer> employeesAndWorkDurr = new HashMap<>();

      for (Map.Entry<Employee, List<Task>> entry : t.tm.entrySet()) {

          int noHours = t.calculateEmployeeWorkDuration(entry.getKey().getIdEmployee());
          if(noHours>40){
              employeesAndWorkDurr.put(entry.getKey().getName(), noHours);
          }
      }

    //return the employees sorted with the help of a method
      return sortEmployeesByWorkDurationDesc(employeesAndWorkDurr);
  }

    public static Map<String, Map<String, Integer>> employeesAndTheirStatusTask(TaskManagement t) {

        Map<String, Map<String, Integer>> employeesAndTheirStatusTask = new HashMap<>();

        for (Map.Entry<Employee, List<Task>> entry : t.tm.entrySet()) {

            Map<String, Integer> statusCount = getMapWithNumbersOfCompletedAndUncompletedTasks(entry.getValue());
            employeesAndTheirStatusTask.put(entry.getKey().getName(), statusCount);
        }

        return employeesAndTheirStatusTask;
    }


    public static Map<String, Integer> getMapWithNumbersOfCompletedAndUncompletedTasks(List<Task> tasks) {
        int nrC = 0, nrI = 0;

        for (Task task : tasks) {
            if (task.getStatusTask().equals("Completed")) {
                nrC++;
            } else {
                nrI++;
            }
        }

        Map<String, Integer> statusCount = new HashMap<>();
        statusCount.put("Completed", nrC);
        statusCount.put("Uncompleted", nrI);
        return statusCount;
    }

    public static List<Map.Entry<String, Integer>> sortEmployeesByWorkDurationDesc(Map<String, Integer> employeesWithWorkDurGreater40) {

        List<Map.Entry<String, Integer>> entryList = new ArrayList<>(employeesWithWorkDurGreater40.entrySet());

        Collections.sort(entryList, new Comparator<Map.Entry<String, Integer>>() {
            @Override
            public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
                return o2.getValue().compareTo(o1.getValue()); // descending order
            }
        });
        return entryList;
    }

}
