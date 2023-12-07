package uk.ac.rhul.cs2800;

/**
 * A class to create the view of choice for the user, they can choose between a GUI view or an Ascii
 * view.
 * 
 * @author Alex Aleksandar (alex.aleksandar.2022@live.rhul.ac.uk)
 */
public class ViewFactory {

  /**
   * Used to select which view to generate.
   * 
   * @param type - The type of view the user selected.
   * @return The view object.
   */
  public static ViewInterface create(String type) {
    switch (type) {
      case "Ascii":
        return new AsciiView();
      case "GUI":
        return CalcView.getInstance();
      default:
        return null;
    }
  }
}
