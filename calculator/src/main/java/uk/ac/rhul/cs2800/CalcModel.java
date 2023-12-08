package uk.ac.rhul.cs2800;

/**
 * Evaluates an expression - the evaluation can be Standard (infix) or reverse polish.
 * 
 * @author Alex Aleksandar (alex.aleksandar.2022@live.rhul.ac.uk)
 */
public class CalcModel implements Calculator {
  Calculator revPolish;
  Calculator standard;

  /**
   * Creates a new CalcModel object with a rev polish and standard calc.
   */
  public CalcModel() {
    revPolish = new RevPolCalc();
    standard = new StandardCalc();
  }

  /**
   * Returns the result of the evaluation.
   * 
   * @param expression - The string input to be evaluated
   * @param infix - Whether the calc is in infix
   * @return The result of the evaluation
   * @throws InvalidExpression is thrown if an expression that could not be evaluated was passed
   */
  @Override
  public float evaluate(String expression, Boolean infix) throws InvalidExpression {
    return 0.0f;
  }
}
