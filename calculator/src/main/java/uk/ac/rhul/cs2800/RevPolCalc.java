package uk.ac.rhul.cs2800;

/**
 * A Calculator mode used to evaluate reverse polish string expressions.
 * 
 * @author Alex Aleksandar (alex.aleksandar.2022@live.rhul.ac.uk)
 */
public class RevPolCalc implements Calculator {
  NumStack values;

  /**
   * Creates a new NumStack to use for the reverse polish.
   */
  public RevPolCalc() {
    values = new NumStack();
  }

  /**
   * Returns the result of the evaluation.
   * 
   * @param what - The string input to be evaluated
   * @param infix - Whether the calc is in infix
   * @return The result of the evaluation
   * @throws InvalidExpression is thrown if an expression that could not be evaluated was passed
   */
  public float evaluate(String what, Boolean infix) throws InvalidExpression {
    return 0.0f;
  }

}
