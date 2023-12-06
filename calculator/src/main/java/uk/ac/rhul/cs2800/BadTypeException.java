package uk.ac.rhul.cs2800;

/**
 * This is an exception that is raised when an entry object uses a getter that does match its
 * constructor.
 * 
 * @author Alex Aleksandar (alex.aleksandar.2022@live.rhul.ac.uk)
 */
public class BadTypeException extends Exception {

  /**
   * Creates and outputs the exception.
   * 
   * @param errorMsg - The exception message
   */
  public BadTypeException(String errorMsg) {
    super(errorMsg);
  }
}
