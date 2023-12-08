package uk.ac.rhul.cs2800;

/**
 * The controller that sits between the calculator model that does actual evaluation and the view
 * that is the part the user interfaces with.
 * 
 * @author Alex Aleksandar (alex.aleksandar.2022@live.rhul.ac.uk)
 */
public class CalcController {
  private CalcModel myModel;
  private ViewInterface myView;
  private boolean isInfix;

  /**
   * Used to handle a calculation, it is notified whenever a calculation is required.
   */
  private void handleCalculation() {}

  /**
   * Used to process a type change, it is notified whenever an expression type change is required.
   */
  private void handleTypeChange() {}

  /**
   * Creates the controller for the calculator.
   * 
   * @param model - The type of calculator (infix or reverse polish)
   * @param view - The view of the calculator (GUI or Ascii)
   */
  CalcController(CalcModel model, ViewInterface view) {}
}
