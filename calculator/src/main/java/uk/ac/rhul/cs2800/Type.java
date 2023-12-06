package uk.ac.rhul.cs2800;

/**
 * An Enum containing the possible types a user input can take in the interface. If a type is not
 * recognised, it will be INVALID.
 * 
 * @author Alex Aleksandar (alex.aleksandar.2022@live.rhul.ac.uk)
 */

public enum Type {
  STRING("String"), NUMBER("Number"), SYMBOL("Symbol"), INVALID("Invalid");

  private String type;

  /**
   * A Constructor which takes in a string argument corresponding to the type of entry.
   * 
   * @param type - the type of entry as a string.
   */
  private Type(String type) {
    this.type = type;
  }

  /**
   * Returns the type as a string.
   * 
   * @return The type as a string.
   */
  @Override
  public String toString() {
    return type;
  }
}
