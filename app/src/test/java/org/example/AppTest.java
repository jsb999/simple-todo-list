package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

class AppTest {
  private ToDoList list;

  @BeforeEach
  void setUp() {
      list = new ToDoList();
  }

  @Test
    void taskHasUniqueId() {
        Task t1 = new Task("Task1", "Desc1");
        Task t2 = new Task("Task2", "Desc2");

        assertNotEquals(t1.getId(), t2.getId(), "Each task should have a unique ID");
    }
}
