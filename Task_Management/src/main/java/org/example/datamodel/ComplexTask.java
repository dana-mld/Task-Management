package org.example.datamodel;

import java.util.ArrayList;
import java.util.List;

public final class ComplexTask extends Task {
    private List<Task> tasks;

    public ComplexTask() {
        super();
        tasks = new ArrayList<>();
    }

    public List<Task> getTasks() {
        return new ArrayList<>(tasks);
    }

    public void setTasks(List<Task> tasks) {
        this.tasks = tasks;
    }

    public void addSimpleTask(SimpleTask task) {
        tasks.add(task);
    }

    public void addComplexTask(ComplexTask task) {
         tasks.add(task);
    }

    public void deleteTask(SimpleTask task) {
       tasks.remove(task);
    }

    public void removeComplexTask(ComplexTask task) {
     tasks.remove(task);
    }

    @Override
    public int estimateDuration() {
        int duration = 0;
        for (Task task : tasks) {
            duration += task.estimateDuration();
        }
        return duration;
    }

    public String toString()
    {
        return "Task: COMPLEX " +   "    Estimated duration: " + this.estimateDuration();
    }

}
