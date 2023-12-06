package uk.ac.rhul.cs2800;

import java.util.EmptyStackException;

/**
 * A specialised stack for storing numbers and only numbers.
 * 
 * @author Alex Aleksandar (alex.aleksandar.2022@live.rhul.ac.uk)
 */
public class NumStack {
  Stack noStack = new Stack();

  /**
   * Returns the amount of number entries in the stack.
   * 
   * @return The size of the stack.
   */
  public int size() {
    return noStack.size();
  }

  /**
   * Returns whether the stack is empty or not.
   * 
   * @return A boolean value, true if it is empty, false if it is not.
   */
  public boolean isEmpty() {
    return noStack.isEmpty();
  }

  /**
   * Adds a new number to the stack.
   * 
   * @param i - The number to be added to the stack.
   */
  public void push(float i) {
    noStack.push(new Entry(i));
  }

  /**
   * Remove and return the number at the top of the stack.
   * 
   * @return The number at the top of the stack.
   * @throws EmptyStackException Is thrown if a "pop" operation happens on an empty stack.
   * @throws BadTypeException is thrown if a getter that does not match the constructor (of the
   *         Entry) is used.
   */
  public float pop() throws EmptyStackException, BadTypeException {
    return noStack.pop().getValue();
  }

  /**
   * Returns the number at the top of the stack without removing it.
   * 
   * @return The number at the top of the stack.
   * @throws EmptyStackException is thrown if "top" is called on an empty stack.
   * @throws BadTypeException is thrown if a getter that does not match the constructor (of the
   *         Entry) is used.
   */
  public float top() throws EmptyStackException, BadTypeException {
    return noStack.top().getValue();
  }

}
