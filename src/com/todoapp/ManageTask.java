package com.todoapp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class ManageTask {
    public static boolean addTask(String task){
        boolean f = false;
        try{
            Connection con = GenerateConnection.createConnection();
            String query = "insert into tasks(task) values(?)";
            PreparedStatement st = con.prepareStatement(query);
            st.setString(1, task);
            st.executeUpdate();
            f = true;
        }
        catch(Exception e){
            e.printStackTrace();
        }
        return f;
    }

    public static boolean deleteTask(int tid){
        boolean f = false;
        try{
            Connection con = GenerateConnection.createConnection();
            String query = "delete from tasks where tid=?";
            PreparedStatement st = con.prepareStatement(query);
            st.setInt(1,tid);
            st.executeUpdate();
            f = true;
        }
        catch(Exception e){
            e.printStackTrace();
        }
        return f;
    }

    public static boolean showTasks(){
        boolean f = false;
        try{
            Connection con = GenerateConnection.createConnection();
            String query = "select * from tasks";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);
            while(rs.next()){
                int tid = rs.getInt(1);
                String task = rs.getString(2);

                System.out.println("Task No. "+tid+"\n"+"Task : "+task);
                System.out.println("--------------------------------");
            }
            f = true;
        }
        catch(Exception e){
            e.printStackTrace();
        }
        return f;
    }
}
