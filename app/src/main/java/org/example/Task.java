package org.example;

import java.util.ArrayList;

public class Task{
  private String name;
  private String description;
  private boolean compleated;
  private int id;
  private static ArrayList<Integer> usedIds = new ArrayList<Integer>();

  public Task(String name, String description){
    this.name = name;
    this.description = description;
    this.compleated = false;
    this.id = generateId();
  }
  public Task(){
    this.name = "Default";
    this.description = "Default";
    this.compleated = false;
    this.id = generateId();
  }

  private int generateId(){
    int id = 1;
    while(usedIds.contains(id)){//finds next avalible id
      id++;
    }
    usedIds.add(id);
    return id;
  }

  private void setId(int id){
    boolean idInUse = false;
    for(int i = 0; i < usedIds.size(); i++){
      if(usedIds.get(i) == id){
        System.out.println("Id already in use. Generating new id.");
        id = generateId();
        idInUse = true;
      } 
    }
    if(!idInUse){
      this.id = id;
      usedIds.add(id);
    }
  }

  public int getId(){
    return this.id;
  }

  public String getName(){
    return this.name;
  }
  public String getDescription(){
    return this.description;
  }
  public boolean getCompleated(){
    return this.compleated;
  }
  public void setCompleated(boolean compleated){
    this.compleated = compleated;
  }
}