package uk.ac.rhul.cs2800;

/**
 * An expression was passed to a method that could not be evaluated.
 * 
 * @author Alex Aleksandar
 */

public class InvalidExpression extends Exception {

  public InvalidExpression(String errorMsg) {
    super(errorMsg);
  }
}
