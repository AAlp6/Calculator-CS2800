package uk.ac.rhul.cs2800;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.EmptyStackException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestStack {
  private Stack tryStack;

  @BeforeEach
  public void stackSetup() {
    tryStack = new Stack();
  }

  
  @Test
  void testNewStack() {
    assertEquals(tryStack.size(), 0, "Test if a newly created stack has a size of 0");
  }

  
  @Test
  void testPush() {
    tryStack.push(new Entry(1));
    assertEquals(tryStack.size(), 1, "Test if pushing an element increments stack size.");
  }
  
  
  @Test
  void testPushMultipleTypes() {
    tryStack.push(new Entry("Hello"));
    tryStack.push(new Entry(1.0f));
    tryStack.push(new Entry(Symbol.PLUS));
    assertEquals(tryStack.size(), 3,
        "Test if pushing 3 elements of different types increments stack size");
  }

  
  @Test
  void testPushMany() {
    for (int i = 0; i < 1000; i++) {
      tryStack.push(new Entry(i));
    }
    assertEquals(tryStack.size(), 1000, "Test if 1000 items can be added to the stack");
  }


  
  
  @Test
  void testPop() {
    tryStack.push(new Entry("Dog"));
    tryStack.push(new Entry("Cat"));
    tryStack.pop();
    assertEquals(tryStack.size(), 1, "Test if popping an element decrements stack size");
  }


  @Test
  void testPopMultiple() {
    tryStack.push(new Entry("Dog"));
    tryStack.push(new Entry("Cat"));
    tryStack.pop();
    tryStack.pop();
    assertEquals(tryStack.size(), 0, "Test if popping both elements brings stack to 0");
  }


  @Test
  void testPopEmpty() {
    EmptyStackException e =
        assertThrows(EmptyStackException.class, () -> tryStack.pop(), "Can't pop an empty stack");
  }


  @Test
  void testPopReturn() throws EmptyStackException, BadTypeException {
    tryStack.push(new Entry("Dog"));
    tryStack.push(new Entry("Cat"));
    assertEquals(tryStack.pop().getString(), "Cat", "Test if popping returns Cat");
    assertEquals(tryStack.size(), 1, "Test if popping an element decrements stack size");
  }


  @Test
  void testTopEmpty() {
    EmptyStackException e = assertThrows(EmptyStackException.class, () -> tryStack.top(),
        "Can't use top on an empty stack");
  }

  
  @Test
  void testTop() throws EmptyStackException, BadTypeException {
    tryStack.push(new Entry("Dog"));
    tryStack.push(new Entry("Cat"));
    tryStack.push(new Entry("Fish"));
    tryStack.pop();
    assertEquals(tryStack.top().getString(), "Cat", "Test if the top of the stack is equal to cat");
  }

  
  @Test
  void testAllOps() throws EmptyStackException, BadTypeException {
    for (int i = 0; i < 1000; i++) {
      tryStack.push(new Entry(i));
    }
    for (int i = 0; i < 990; i++) {
      tryStack.pop();
    }
    assertEquals(tryStack.top().getValue(), 9.0, "Test if the top of the stack is equal to 9.0");
    assertEquals(tryStack.size(), 10,
        "Test if 1000 items can be added to the stack and 990 removed, leaving 10");
  }

}
