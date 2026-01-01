package org.example.datamodel;

import org.example.dataaccess.TaskIdManager;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;

public abstract sealed class Task implements Serializable permits SimpleTask, ComplexTask{
    @Serial
    private static final long serialVersionUID = 1L;
    private final int idTask;
    private String statusTask;

    public Task() {
        this.idTask = TaskIdManager.getNextTaskId();
        this.statusTask = "Uncompleted";
    }

    public abstract int estimateDuration();

    public int getIdTask() {
        return idTask;
    }

    public String getStatusTask() {
        return statusTask;
    }

    public void setStatusTask(String statusTask) {
        this.statusTask = statusTask;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Task task = (Task) obj;
        return idTask == task.idTask;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idTask);  // hash based on id
    }


}
