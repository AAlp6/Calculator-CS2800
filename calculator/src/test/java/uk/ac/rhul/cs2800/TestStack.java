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

  // Test 1
  // Test was originally faked
  @Test
  void testNewStack() {
    assertEquals(tryStack.size(), 0, "Test if a newly created stack has a size of 0");
  }

  // Test 2
  // Added push method which adds to the stack (and should increment the size value)
  // Test was originally faked
  @Test
  void testPush() {
    tryStack.push(new Entry(1));
    assertEquals(tryStack.size(), 1, "Test if pushing an element increments stack size.");
  }

  // Test 3
  // Test was originally faked
  @Test
  void testPushMultipleTypes() {
    tryStack.push(new Entry("Hello"));
    tryStack.push(new Entry(1.0f));
    tryStack.push(new Entry(Symbol.PLUS));
    assertEquals(tryStack.size(), 3,
        "Test if pushing 3 elements of different types increments stack size");
  }

  // Test 4
  // Test was originally faked
  @Test
  void testPushMany() {
    for (int i = 0; i < 1000; i++) {
      tryStack.push(new Entry(i));
    }
    assertEquals(tryStack.size(), 1000, "Test if 1000 items can be added to the stack");
  }

  // Test 5
  // Updated pop method to remove the element from the stack
  // Test was originally faked
  @Test
  void testPop() {
    tryStack.push(new Entry("Dog"));
    tryStack.push(new Entry("Cat"));
    tryStack.pop();
    assertEquals(tryStack.size(), 1, "Test if popping an element decrements stack size");
  }


  // Test 6
  // Test was originally faked
  @Test
  void testPopMultiple() {
    tryStack.push(new Entry("Dog"));
    tryStack.push(new Entry("Cat"));
    tryStack.pop();
    tryStack.pop();
    assertEquals(tryStack.size(), 0, "Test if popping both elements brings stack to 0");
  }

  // Test 7
  // Method isEmpty added
  // Added throws declaration to pop
  // Code for testing size properly implemented
  @Test
  void testPopEmpty() {
    EmptyStackException e =
        assertThrows(EmptyStackException.class, () -> tryStack.pop(), "Can't pop an empty stack");
  }

  // Test 8
  // Updated pop method to return the removed element
  // Tests for size weren't faked from this point onward (All previous tests which faked size were
  // refactored to reflect this)
  @Test
  void testPopReturn() throws EmptyStackException, BadTypeException {
    tryStack.push(new Entry("Dog"));
    tryStack.push(new Entry("Cat"));
    assertEquals(tryStack.pop().getString(), "Cat", "Test if popping returns Cat");
    assertEquals(tryStack.size(), 1, "Test if popping an element decrements stack size");
  }

  // Test 9
  // Created top method
  @Test
  void testTopEmpty() {
    EmptyStackException e = assertThrows(EmptyStackException.class, () -> tryStack.top(),
        "Can't use top on an empty stack");
  }

  // Test 10
  // Updated top to retrieve element but not remove it
  // Got an out of bounds error, so I changed it to return entries.get(size-1)
  @Test
  void testTop() throws EmptyStackException, BadTypeException {
    tryStack.push(new Entry("Dog"));
    tryStack.push(new Entry("Cat"));
    tryStack.push(new Entry("Fish"));
    tryStack.pop();
    assertEquals(tryStack.top().getString(), "Cat", "Test if the top of the stack is equal to cat");
  }

  // Test 11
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
