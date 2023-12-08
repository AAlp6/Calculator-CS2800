package uk.ac.rhul.cs2800;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TestStandardCalc {
  private StandardCalc standCalc;

  @Test
  public void testCreateStandCalc() {
    // Test if new Standard calc can be created
    standCalc = new StandardCalc();
  }

  @Test
  public void testEvaluate() throws InvalidExpression {
    standCalc = new StandardCalc();
    assertTrue(standCalc.evaluate("Expression", true) == 0.0f);
  }

}
