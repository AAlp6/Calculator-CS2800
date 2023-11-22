package uk.ac.rhul.cs2800;

/**
 * A driver class that sets up the MVC framework and begins the application.
 */
public class Driver {

  /**
   * The entry point for the calculator.
   * 
   * @param args - used to choose which view to load
   */
  public static void main(String[] args) {
    ViewInterface view = null;

    CalcModel model = new CalcModel();

    // Decide which view to build
    // GUI view is default.
    if (System.console() == null) {
      view = new CalcView();
    }

    else {
      view = new AsciiView();
    }
    view = CalcView.getInstance();

    new CalcController(model, view);
    // All ready so begin the interface.
    view.startView();
  }
}
