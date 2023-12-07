package uk.ac.rhul.cs2800;

/**
 * An expression was passed to a method that could not be evaluated.
 * 
 * @author Alex Aleksandar (alex.aleksandar.2022@live.rhul.ac.uk)
 */

public class InvalidExpression extends Exception {

  /**
   * Creates and outputs the exception.
   * 
   * @param errorMsg - The exception message
   */
  public InvalidExpression(String errorMsg) {
    super(errorMsg);
  }
}
