package uk.ac.rhul.cs2800;

/**
 * This is an exception that is raised when an entry object uses a getter that does match its
 * constructor.
 * 
 * @author Alex Aleksandar
 */
public class BadTypeException extends Exception {

  public BadTypeException(String errorMsg) {
    super(errorMsg);
  }
}
