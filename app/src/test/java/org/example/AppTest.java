package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {
  @Test
    void taskHasUniqueId() {
      Task tempT = new Task("Task1", "Desc1");
      Task tempT2 = new Task("Task2", "Desc2");

      assertNotEquals(tempT.getId(), tempT2.getId());
    }
  
  @Test
  void taskDefaultsNotCompleted() {
    Task tempT = new Task("Task1", "Desc1");
    AssertEquals(tempT.getCompleated(),false);
  }

  @Test
  void taskMarkedAsCompleted() {
    Task tempT = new Task("Task1", "Desc");
    tempT.setCompleated(true);      
    AssertEquals(tempT.getCompleated(),false);
  }

  @Test
  void addTaskTest() {
    ToDoList list = new ToDoList();
    list.addTask(new Task("Task1", "Desc"));
    assertEquals(1, list.returnIncompleateTasks().size());
  }

  @Test
  void clearTaskTest(){
    ToDoList list = new ToDoList();
    list.addTask(new Task("Task1", "Desc"));
    list.addTask(new Task("task2","Descript"));
    list.clearTasks();
    assertEquals(0, list.returnIncompleateTasks().size());
  }

  @Test
  void markTaskAsCompleated(){
    ToDoList list = new ToDoList();
    list.addTask(new Task("Task1", "Desc"));
    list.markCompleate(list.returnIncompleateTasks().get(0));
    assertEquals(1, list.returnCompleatedTasks().size());
  }
  
}
