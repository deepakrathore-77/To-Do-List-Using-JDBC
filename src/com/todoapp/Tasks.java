package com.todoapp;

public class Tasks {
    private int tid;
    private String task;

    public int getTid() {
        return tid;
    }
    public void setTid(int tid){
        this.tid = tid;
    }

    public String getTask() {
        return task;
    }

    public void setTask(String task) {
        this.task = task;
    }

    public Tasks(int tid,String task){
        super();
        this.tid = tid;
        this.task = task;
    }
    public Tasks(String task){
        super();
        this.task = task;
    }

}
