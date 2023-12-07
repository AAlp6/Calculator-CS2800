package uk.ac.rhul.cs2800;

import java.util.EmptyStackException;

/**
 * A specialised stack for storing symbols and only symbols.
 * 
 * @author Alex Aleksandar (alex.aleksandar.2022@live.rhul.ac.uk)
 */
public class OpStack {
  Stack opStack = new Stack();

  /**
   * Returns the amount of symbol entries in the stack.
   * 
   * @return The size of the stack.
   */
  public int size() {
    return opStack.size();
  }

  /**
   * Returns whether the stack is empty or not.
   * 
   * @return A boolean value, true if it is empty, false if it is not.
   */
  public boolean isEmpty() {
    return opStack.isEmpty();
  }

  /**
   * Adds a new symbol to the stack.
   * 
   * @param i - The symbol to be added to the stack.
   */
  public void push(Symbol i) {
    opStack.push(new Entry(i));
  }

  /**
   * Remove and return the symbol at the top of the stack.
   * 
   * @return The symbol at the top of the stack.
   * @throws EmptyStackException Is thrown if a "pop" operation happens on an empty stack.
   * @throws BadTypeException is thrown if a getter that does not match the constructor (of the
   *         Entry) is used.
   */
  public Symbol pop() throws EmptyStackException, BadTypeException {
    return opStack.pop().getSymbol();
  }

  /**
   * Returns the symbol at the top of the stack without removing it.
   * 
   * @return The symbol at the top of the stack.
   * @throws EmptyStackException is thrown if "top" is called on an empty stack.
   * @throws BadTypeException is thrown if a getter that does not match the constructor (of the
   *         Entry) is used.
   */
  public Symbol top() throws EmptyStackException, BadTypeException {
    return opStack.top().getSymbol();
  }

}
