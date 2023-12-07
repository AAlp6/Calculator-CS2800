package uk.ac.rhul.cs2800;

import java.util.ArrayList;
import java.util.EmptyStackException;
import java.util.List;

/**
 * An implementation of a stack which will contain Entry objects. A stack can store: string, float
 * or symbol entries.
 * 
 * @author Alex Aleksandar (alex.aleksandar.2022@live.rhul.ac.uk)
 */
public class Stack {

  private List<Entry> entryStack = new ArrayList<Entry>();
  private int size = 0;

  /**
   * Returns the number of Entry objects in the stack.
   * 
   * @return The size of the stack.
   */
  public int size() {
    return size;
  }

  /**
   * Returns whether the stack is empty or not.
   * 
   * @return A boolean value, true if it is empty, false if it is not.
   */
  public boolean isEmpty() {
    return (size <= 0);
  }

  /**
   * Adds a new Entry object to the stack.
   * 
   * @param newEntry - The entry object to be added to the stack.
   */
  public void push(Entry newEntry) {
    entryStack.add(newEntry);
    size++;
  }

  /**
   * Remove and return the Entry object at the top of the stack.
   * 
   * @return The Entry object at the top of the stack.
   * @throws EmptyStackException Is thrown if a "pop" operation happens on an empty stack.
   */
  public Entry pop() throws EmptyStackException {
    if (isEmpty()) {
      throw new EmptyStackException();
    } else {
      return entryStack.remove(--size);
    }

  }

  /**
   * Returns the Entry at the top of the stack without removing it.
   * 
   * @return The Entry object at the top of the stack.
   * @throws EmptyStackException is thrown if "top" is called on an empty stack.
   */
  public Entry top() throws EmptyStackException {
    if (isEmpty()) {
      throw new EmptyStackException();
    } else {
      return entryStack.get(size - 1);
    }
  }

}
