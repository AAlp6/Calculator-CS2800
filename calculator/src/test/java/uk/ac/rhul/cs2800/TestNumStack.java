package uk.ac.rhul.cs2800;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.EmptyStackException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestNumStack {
  private NumStack noStack;

  @BeforeEach
  public void stackSetup() {
    noStack = new NumStack();
  }

  @Test
  void testNewNStack() {
    assertEquals(noStack.size(), 0, "Test if a newly created stack has a size of 0");
  }

  @Test
  void testPush() {
    noStack.push(1.0f);
    assertEquals(noStack.size(), 1, "Test if pushing an element increments stack size.");
  }

  @Test
  void testPushMultiple() {
    noStack.push(1.0f);
    noStack.push(2.0f);
    noStack.push(3.0f);
    assertEquals(noStack.size(), 3, "Test if pushing 3 elements increments stack size");
  }

  @Test
  void testPushMany() {
    for (int i = 0; i < 1000; i++) {
      noStack.push(i);
    }
    assertEquals(noStack.size(), 1000, "Test if 1000 items can be added to the stack");
  }


  @Test
  void testPop() throws EmptyStackException, BadTypeException {
    noStack.push(1);
    noStack.push(2);
    noStack.pop();
    assertEquals(noStack.size(), 1, "Test if popping an element decrements stack size");
  }


  @Test
  void testPopMultiple() throws EmptyStackException, BadTypeException {
    noStack.push(1);
    noStack.push(2);
    noStack.pop();
    noStack.pop();
    assertEquals(noStack.size(), 0, "Test if popping both elements brings stack to 0");
  }


  @Test
  void testPopEmpty() {
    EmptyStackException e =
        assertThrows(EmptyStackException.class, () -> noStack.pop(), "Can't pop an empty stack");
  }


  @Test
  void testPopReturn() throws EmptyStackException, BadTypeException {
    noStack.push(1);
    noStack.push(2);
    assertEquals(noStack.pop(), 2, "Test if popping returns 2");
    assertEquals(noStack.size(), 1, "Test if popping an element decrements stack size");
  }


  @Test
  void testTopEmpty() {
    EmptyStackException e = assertThrows(EmptyStackException.class, () -> noStack.top(),
        "Can't use top on an empty stack");
  }


  @Test
  void testTop() throws EmptyStackException, BadTypeException {
    noStack.push(1);
    noStack.push(2);
    noStack.push(3);
    noStack.pop();
    assertEquals(noStack.top(), 2, "Test if the top of the stack is equal to 2");
  }


  @Test
  void testAllOps() throws EmptyStackException, BadTypeException {
    for (int i = 0; i < 1000; i++) {
      noStack.push(i);
    }
    for (int i = 0; i < 990; i++) {
      noStack.pop();
    }
    assertEquals(noStack.top(), 9.0, "Test if the top of the stack is equal to 9.0");
    assertEquals(noStack.size(), 10,
        "Test if 1000 items can be added to the stack and 990 removed, leaving 10");
  }


}
