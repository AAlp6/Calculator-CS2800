package uk.ac.rhul.cs2800;

/**
 * A Calculator mode used to evaluate infix string expressions.
 * 
 * @author Alex Aleksandar (alex.aleksandar.2022@live.rhul.ac.uk)
 */
public class StandardCalc implements Calculator {
  OpStack values;
  RevPolCalc rpCalc;

  /**
   * Creates a new OpStack and reverse polish for the standard.
   */
  public StandardCalc() {
    values = new OpStack();
    rpCalc = new RevPolCalc();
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
