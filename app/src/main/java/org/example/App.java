package org.example;

import java.util.Scanner;

public class App {
  public static void main(String[] args) {
    ToDoList list = new ToDoList();
    menu menu = new menu();
    Scanner scanner = new Scanner(System.in);

    boolean looping = true;
    System.out.println("Welcome to the task planner...");
    while(looping){
      looping = menu.runMenu(list, scanner);
    }
  }
}