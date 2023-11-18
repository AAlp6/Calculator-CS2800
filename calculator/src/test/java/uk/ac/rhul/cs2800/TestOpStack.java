package uk.ac.rhul.cs2800;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.EmptyStackException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestOpStack {
  private OpStack opStack;

  @BeforeEach
  public void stackSetup() {
    opStack = new OpStack();
  }

  @Test
  void testNewNStack() {
    assertEquals(opStack.size(), 0, "Test if a newly created stack has a size of 0");
  }

  @Test
  void testPush() {
    opStack.push(Symbol.PLUS);
    assertEquals(opStack.size(), 1, "Test if pushing an element increments stack size.");
  }

  @Test
  void testPushMultiple() {
    opStack.push(Symbol.PLUS);
    opStack.push(Symbol.MINUS);
    opStack.push(Symbol.DIVIDE);
    assertEquals(opStack.size(), 3, "Test if pushing 3 elements increments stack size");
  }

  @Test
  void testPushMany() {
    for (int i = 0; i < 1000; i++) {
      opStack.push(Symbol.PLUS);
    }
    assertEquals(opStack.size(), 1000, "Test if 1000 items can be added to the stack");
  }


  @Test
  void testPop() throws EmptyStackException, BadTypeException {
    opStack.push(Symbol.PLUS);
    opStack.push(Symbol.MINUS);
    opStack.pop();
    assertEquals(opStack.size(), 1, "Test if popping an element decrements stack size");
  }


  @Test
  void testPopMultiple() throws EmptyStackException, BadTypeException {
    opStack.push(Symbol.PLUS);
    opStack.push(Symbol.MINUS);
    opStack.pop();
    opStack.pop();
    assertEquals(opStack.size(), 0, "Test if popping both elements brings stack to 0");
  }


  @Test
  void testPopEmpty() {
    EmptyStackException e =
        assertThrows(EmptyStackException.class, () -> opStack.pop(), "Can't pop an empty stack");
  }


  @Test
  void testPopReturn() throws EmptyStackException, BadTypeException {
    opStack.push(Symbol.PLUS);
    opStack.push(Symbol.MINUS);
    assertEquals(opStack.pop(), Symbol.MINUS, "Test if popping returns minus");
    assertEquals(opStack.size(), 1, "Test if popping an element decrements stack size");
  }


  @Test
  void testTopEmpty() {
    EmptyStackException e = assertThrows(EmptyStackException.class, () -> opStack.top(),
        "Can't use top on an empty stack");
  }


  @Test
  void testTop() throws EmptyStackException, BadTypeException {
    opStack.push(Symbol.PLUS);
    opStack.push(Symbol.MINUS);
    opStack.push(Symbol.DIVIDE);
    opStack.pop();
    assertEquals(opStack.top(), Symbol.MINUS, "Test if the top of the stack is equal to minus");
  }


  @Test
  void testAllOps() throws EmptyStackException, BadTypeException {
    for (int i = 0; i < 1000; i++) {
      opStack.push(Symbol.PLUS);
    }
    for (int i = 0; i < 990; i++) {
      opStack.pop();
    }
    assertEquals(opStack.top(), Symbol.PLUS, "Test if the top of the stack is equal to plus");
    assertEquals(opStack.size(), 10,
        "Test if 1000 items can be added to the stack and 990 removed");
  }


}
