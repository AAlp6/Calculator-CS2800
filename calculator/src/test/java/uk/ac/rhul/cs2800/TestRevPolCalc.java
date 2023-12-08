package uk.ac.rhul.cs2800;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TestRevPolCalc {
  private RevPolCalc rpCalc;

  @Test
  public void testCreateRPCalc() {
    // Test if new RevPolCalc calc can be created
    rpCalc = new RevPolCalc();
  }

  @Test
  public void testEvaluate() throws InvalidExpression {
    rpCalc = new RevPolCalc();
    assertTrue(rpCalc.evaluate("Expression", false) == 0.0f);
  }

}
