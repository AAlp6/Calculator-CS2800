package uk.ac.rhul.cs2800;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.EmptyStackException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestStrStack {
  private StrStack strStack;

  @BeforeEach
  public void stackSetup() {
    strStack = new StrStack();
  }

  @Test
  void testNewNStack() {
    assertEquals(strStack.size(), 0, "Test if a newly created stack has a size of 0");
  }

  @Test
  void testPush() {
    strStack.push("Dog");
    assertEquals(strStack.size(), 1, "Test if pushing an element increments stack size.");
  }

  @Test
  void testPushMultiple() {
    strStack.push("Dog");
    strStack.push("Cat");
    strStack.push("Fish");
    assertEquals(strStack.size(), 3, "Test if pushing 3 elements increments stack size");
  }

  @Test
  void testPushMany() {
    for (int i = 0; i < 1000; i++) {
      strStack.push("Dog");
    }
    assertEquals(strStack.size(), 1000, "Test if 1000 items can be added to the stack");
  }


  @Test
  void testPop() throws EmptyStackException, BadTypeException {
    strStack.push("Dog");
    strStack.push("Cat");
    strStack.pop();
    assertEquals(strStack.size(), 1, "Test if popping an element decrements stack size");
  }


  @Test
  void testPopMultiple() throws EmptyStackException, BadTypeException {
    strStack.push("Dog");
    strStack.push("Cat");
    strStack.pop();
    strStack.pop();
    assertEquals(strStack.size(), 0, "Test if popping both elements brings stack to 0");
  }


  @Test
  void testPopEmpty() {
    EmptyStackException e =
        assertThrows(EmptyStackException.class, () -> strStack.pop(), "Can't pop an empty stack");
  }


  @Test
  void testPopReturn() throws EmptyStackException, BadTypeException {
    strStack.push("Dog");
    strStack.push("Cat");
    assertEquals(strStack.pop(), "Cat", "Test if popping returns Cat");
    assertEquals(strStack.size(), 1, "Test if popping an element decrements stack size");
  }


  @Test
  void testTopEmpty() {
    EmptyStackException e = assertThrows(EmptyStackException.class, () -> strStack.top(),
        "Can't use top on an empty stack");
  }


  @Test
  void testTop() throws EmptyStackException, BadTypeException {
    strStack.push("Dog");
    strStack.push("Cat");
    strStack.push("Fish");
    strStack.pop();
    assertEquals(strStack.top(), "Cat", "Test if the top of the stack is equal to Cat");
  }


  @Test
  void testAllOps() throws EmptyStackException, BadTypeException {
    for (int i = 0; i < 1000; i++) {
      strStack.push("Dog");
    }
    for (int i = 0; i < 990; i++) {
      strStack.pop();
    }
    assertEquals(strStack.top(), "Dog", "Test if the top of the stack is equal to Dog");
    assertEquals(strStack.size(), 10,
        "Test if 1000 items can be added to the stack and 990 removed");
  }


}
