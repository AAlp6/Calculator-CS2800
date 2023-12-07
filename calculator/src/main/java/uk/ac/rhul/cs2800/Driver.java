package uk.ac.rhul.cs2800;

/**
 * A driver class that sets up the MVC framework and begins the application.
 * 
 * @author Alex Aleksandar (alex.aleksandar.2022@live.rhul.ac.uk)
 */
public class Driver {

  /**
   * The entry point of the calculator.
   * 
   * @param args - used to choose which view to load.
   */
  public static void main(String[] args) {
    ViewFactory viewFactory = new ViewFactory();
    CalcModel model = new CalcModel();

    // Decide which view to build
    // GUI view is default.
    ViewInterface view = ViewFactory.create(System.console() == null ? "GUI" : "Ascii");

    new CalcController(model, view);
    // All ready so begin the interface.
    view.startView();

  }
}
