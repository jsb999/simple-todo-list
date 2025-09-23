package org.example;

import java.util.ArrayList;

public class ToDoList{
  private ArrayList<Task> incompleateTasks = new ArrayList<Task>(); //defult array for tasks
  private ArrayList<Task> compleatedTasks = new ArrayList<Task>();
  
  public void addTask(Task task){  //defult incompleate
    //add task to list
    incompleateTasks.add(task);
  }
  public void markCompleate(Task task){
    //mark task as complete
    task.setCompleated(true);
  }
  public void showCompleatedTasks(){
    //show all completed tasks
    if(compleatedTasks.size() == 0){
      System.out.println("No compleated tasks");
    }else {
      System.out.println("Compleated Tasks(Name : Id):");
      for(int i = 0; i < compleatedTasks.size(); i++){
        System.out.println(compleatedTasks.get(i).getName() + " : " + compleatedTasks.get(i).getId() + "\n\t" + compleatedTasks.get(i).getDescription());
      }
    }
  }
  public void showIncompleatedTasks(){
    //show all incompleted tasks
    if(incompleateTasks.size() == 0){
      System.out.println("No incompleated tasks");
    } else{
      System.out.println("Incompleated Tasks(Name : Id):");
      for(int i = 0; i < incompleateTasks.size(); i++){
        System.out.println(incompleateTasks.get(i).getName() + " : " + incompleateTasks.get(i).getId() + "\n\t" + incompleateTasks.get(i).getDescription());
      }
    }
  }

  public void getAllTasks(){
    //show all tasks
    //show incompleated tasks
    showIncompleatedTasks();
    //show compleated tasks
    showCompleatedTasks();
  }

  public void clearTasks(){
    //clear all tasks
    incompleateTasks.clear();
    compleatedTasks.clear();
  }

  public ArrayList<Task> returnTasks(){
    //return all tasks
    ArrayList <Task> allTasks = new ArrayList<Task>();
    for(int i = 0; i < incompleateTasks.size(); i++){
      allTasks.add(incompleateTasks.get(i));
    }
    for(int i = 0; i < compleatedTasks.size(); i++){
      allTasks.add(compleatedTasks.get(i));
    }
    return allTasks;
  }
  public ArrayList<Task> returnIncompleateTasks(){
    //return incompleated tasks
    return incompleateTasks;
  }
  public ArrayList<Task> returnCompleatedTasks(){
    //return compleated tasks
    return compleatedTasks;
  }
}