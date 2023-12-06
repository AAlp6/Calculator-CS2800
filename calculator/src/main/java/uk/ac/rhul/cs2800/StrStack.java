package uk.ac.rhul.cs2800;

import java.util.EmptyStackException;

/**
 * A specialised stack for storing strings and only strings.
 * 
 * @author Alex Aleksandar (alex.aleksandar.2022@live.rhul.ac.uk)
 */
public class StrStack {
  Stack strStack = new Stack();

  /**
   * Returns the amount of string entries in the stack.
   * 
   * @return The size of the stack.
   */
  public int size() {
    return strStack.size();
  }

  /**
   * Returns whether the stack is empty or not.
   * 
   * @return A boolean value, true if it is empty, false if it is not.
   */
  public boolean isEmpty() {
    return strStack.isEmpty();
  }

  /**
   * Adds a new string to the stack.
   * 
   * @param i - The string to be added to the stack.
   */
  public void push(String i) {
    strStack.push(new Entry(i));
  }

  /**
   * Remove and return the string at the top of the stack.
   * 
   * @return The string at the top of the stack.
   * @throws EmptyStackException Is thrown if a "pop" operation happens on an empty stack.
   * @throws BadTypeException is thrown if a getter that does not match the constructor (of the
   *         Entry) is used.
   */
  public String pop() throws EmptyStackException, BadTypeException {
    return strStack.pop().getString();
  }

  /**
   * Returns the string at the top of the stack without removing it.
   * 
   * @return The string at the top of the stack.
   * @throws EmptyStackException is thrown if "top" is called on an empty stack.
   * @throws BadTypeException is thrown if a getter that does not match the constructor (of the
   *         Entry) is used.
   */
  public String top() throws EmptyStackException, BadTypeException {
    return strStack.top().getString();
  }

}
