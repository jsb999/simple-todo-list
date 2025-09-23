package org.example;

import java.util.Scanner;

public class menu{
  
  
  //menu
  public boolean runMenu(ToDoList list, Scanner scanner){
    System.out.println("\nPlease enter a number for the function you would like to use:\n1. Add tasks\n2. Mark tasks as compleated\n3. Show all tasks\n4. Clear all tasks\n-1. Exit");

    int funcIn; //check input for switch statement
    while (true) {
        String input = scanner.nextLine(); 
        try {
            funcIn = Integer.parseInt(input);
            break; // exit loop once input is valid
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number:");
        }
    }
    
    switch(funcIn){
        case 1:
          clearConsole();
          scanner.reset();
          addTasks(list, scanner);
          break;
        case 2:
          clearConsole();
          list.showIncompleatedTasks();
        
          if(list.returnIncompleateTasks().size() != 0){
            System.out.println("Please enter the id of the task you would like to mark as compleated:");

            int id; //check input for switch statement
            while (true) {
                String input = scanner.nextLine(); 
                try {
                    id = Integer.parseInt(input);
                    break; // exit loop once input is valid
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a number:");
                }
            }

            boolean TaskFound = false;
            while(!TaskFound){
              for(int i = 0; i < list.returnIncompleateTasks().size(); i++){
                if(list.returnIncompleateTasks().get(i).getId() == id){
                  list.markCompleate(list.returnIncompleateTasks().get(i));
                  list.returnCompleatedTasks().add(list.returnIncompleateTasks().get(i));
                  list.returnIncompleateTasks().remove(i);
                  System.out.println("Task marked as compleated...");
                  TaskFound = true;
                }
              }
              if(!TaskFound){
                System.out.println("Task not found...");
              }
            }
          }
          
          break;
        case 3:
          clearConsole();
          getTask(list, scanner);
          break;
        case 4:
          clearConsole();
          list.clearTasks();
          break;
        case -1:
          clearConsole();
          System.out.println("\n\n\n\n\n\n\n\n\n\n\n\nThanks for using the task planner...");
          return false;
        default:
          return true;
    }
    return true;
  }

  //get tasks
  public static void getTask(ToDoList list, Scanner scanner){
    clearConsole();
    System.out.println("Please enter a number for the function you would like to use:\n1. Get incompleate tasks\n2. Get compleated tasks\n3. Show all tasks\n-1. Return to menu");

    int funcIn; //check input for switch statement
    while (true) {
        String input = scanner.nextLine(); 
        try {
            funcIn = Integer.parseInt(input);
            break; // exit loop once input is valid
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number:");
        }
    }
    switch(funcIn){
        case 1:
          clearConsole();
          System.out.println();
          list.showIncompleatedTasks();
          break;
        case 2:
          clearConsole();
          System.out.println();
          list.showCompleatedTasks();
          break;
        case 3:
          clearConsole();
          System.out.println();
          list.getAllTasks();
          break;
        case -1:
          clearConsole();
        default:
    }
  }

  //clear console
  public static void clearConsole(){
      //Clears Screen
      for (int i = 0; i < 5; ++i){
        System.out.print("\033[H\033[2J");
        System.out.flush();
      }
  }

  // add tasks
    public static ToDoList addTasks(ToDoList list, Scanner scanner){
      String tempN = "";
      String tempD = "";
      String tempL = "";


      boolean taskLooping = true;
      while(taskLooping){
        if(tempL.toLowerCase().equals("n")){
          taskLooping = false;
          clearConsole();
        } else{
          System.out.println("Please enter the name of the task: ");
          tempN = scanner.nextLine();
          System.out.println("Please enter the description of the task: ");
          tempD = scanner.nextLine();
          list.addTask(new Task(tempN, tempD));
          System.out.println("Task added...\n\n");
          list.getAllTasks();

          //ask if they want to add another task
          boolean inLooping = true;
          while(inLooping){
            System.out.println("\nWould you like to add another task? (y/n)");
            tempL = scanner.nextLine();
            if(tempL.toLowerCase().equals("y") || tempL.toLowerCase().equals("n")){
              inLooping = false;
            } else{
              System.out.println("\nPlease enter a valid response.");
            }
          }
        }
    }
    return list;
  }



}