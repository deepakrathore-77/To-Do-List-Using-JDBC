import com.todoapp.ManageTask;
import com.todoapp.Tasks;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;



public class Main {
    public static void main(String[] args) throws IOException {
        System.out.println("Welcome to TO-DO List App...");
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        while(true){
            System.out.println("1.Add Task");
            System.out.println("2.Delete Task");
            System.out.println("3.Display Tasks");
            System.out.println("4.Exit");

            System.out.print("Enter your choice : ");
            int ch = Integer.parseInt(br.readLine());
            if(ch == 1){
                //Add Task
                System.out.print("Enter Task which you want to add : ");
                String task = br.readLine();
              boolean ans =  ManageTask.addTask(task);
              if(ans){
                  System.out.println("Task Added Successfully");
              }
              else{
                  System.out.println("Something went wrong");
              }
            }

            else if(ch == 2){
                //Delete Task
                System.out.print("Enter Task id(no.) which you want to delete : ");
                int tid = Integer.parseInt(br.readLine());
                boolean ans =  ManageTask.deleteTask(tid);
                if(ans){
                    System.out.println("Task Deleted Successfully");
                }
                else{
                    System.out.println("Something went wrong");
                }

            }
            else if(ch == 3){
                //Display Tasks

                boolean ans =  ManageTask.showTasks();
                if(ans){
                    System.out.println("Task Printed Successfully");
                }
                else{
                    System.out.println("Something went wrong");
                }
            }
            else if (ch == 4) {
                //Exit
                System.out.println("Thank You for using this app....");
                break;
            }
            else{
                System.out.println("Please Enter a valid choice");
            }
        }
    }
}