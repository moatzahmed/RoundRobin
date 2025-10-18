package com.example.roundrobinschedule;

import javafx.beans.property.SimpleIntegerProperty;

public class DataRow {
    private SimpleIntegerProperty PID;
    private SimpleIntegerProperty burstTime;
    private SimpleIntegerProperty turnAroundTime;
    private SimpleIntegerProperty waitingTime;
    private SimpleIntegerProperty responseTime;

    public DataRow(int PID,int responseTime ,int burstTime, int turnAroundTime, int waitingTime) {
        this.PID = new SimpleIntegerProperty(PID);
        this.burstTime = new SimpleIntegerProperty(burstTime);
        this.turnAroundTime = new SimpleIntegerProperty(turnAroundTime);
        this.waitingTime = new SimpleIntegerProperty(waitingTime);
        this.responseTime = new SimpleIntegerProperty(responseTime);
    }

    public void setPID(int PID) {
        this.PID.set(PID);
    }

    public void setBurstTime(int burstTime) {
        this.burstTime.set(burstTime);
    }

    public void setTurnAroundTime(int turnAroundTime) {
        this.turnAroundTime.set(turnAroundTime);
    }

    public void setWaitingTime(int waitingTime) {
        this.waitingTime.set(waitingTime);
    }

    public void setResponseTime(int responseTime) {
        this.responseTime.set(responseTime);
    }


    public SimpleIntegerProperty PIDProperty() {
        return PID;
    }


    public SimpleIntegerProperty burstTimeProperty() {
        return burstTime;
    }


    public SimpleIntegerProperty turnAroundTimeProperty() {
        return turnAroundTime;
    }


    public SimpleIntegerProperty waitingTimeProperty() {
        return waitingTime;
    }

    public int getResponseTime() {
        return responseTime.get();
    }
}
