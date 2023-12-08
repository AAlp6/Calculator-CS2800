package uk.ac.rhul.cs2800;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TestCalcModel {
  private CalcModel calcModel;

  @Test
  public void testCreateCalcModel() {
    // Test if new RevPolCalc calc can be created
    calcModel = new CalcModel();
  }

  @Test
  public void testEvaluate() throws InvalidExpression {
    calcModel = new CalcModel();
    assertTrue(calcModel.evaluate("Expression", false) == 0.0f);
  }

}
