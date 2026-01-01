package org.example.datamodel;

public final class SimpleTask extends Task {
    private int startHour;
    private int endHour;

    public SimpleTask(int startHour, int endHour) {
        super();
        this.startHour = startHour;
        this.endHour = endHour;
    }

    @Override
    public int estimateDuration() {
        if(startHour<endHour)
        return endHour - startHour;
        else return (24-startHour)+ endHour;
    }

    public int getStartHour() {
        return startHour;
    }

    public void setStartHour(int startHour) {
        this.startHour = startHour;
    }

    public int getEndHour() {
        return endHour;
    }

    public void setEndHour(int endHour) {
       this.endHour = endHour;
    }

    public String toString() {
        return "Task: SIMPLE          Estimated duration: "+ this.estimateDuration();
    }

}
