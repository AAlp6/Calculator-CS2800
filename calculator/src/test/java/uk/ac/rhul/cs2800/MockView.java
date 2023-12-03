package uk.ac.rhul.cs2800;

import java.util.function.Consumer;
import java.util.function.Function;

/**
 * Used by the test suite as a View - it is convenient to have a mock view with public fields.
 */
public class MockView implements ViewInterface {
  public Function<String, Integer> evaluateMethodToBeNotified = null;
  public Consumer<Boolean> setAdderToBeNotified = null;

  public void addCalculateObserver(Function<String, Integer> evaluate) {
    evaluateMethodToBeNotified = evaluate;
  }

  public void addChangeCalculationObserver(Consumer<Boolean> isAdder) {
    setAdderToBeNotified = isAdder;
  }

  public void startView() {

  }

  // ------NEWER--

  @Override
  public void addCalculateObserver(Runnable f) {
    // TODO Auto-generated method stub

  }

  @Override
  public void addTypeObserver(Consumer<OpType> c) {
    // TODO Auto-generated method stub

  }

  @Override
  public String getExpression() {
    // TODO Auto-generated method stub
    return null;
  }

  @Override
  public void setAnswer(String a) {
    // TODO Auto-generated method stub

  }
}
