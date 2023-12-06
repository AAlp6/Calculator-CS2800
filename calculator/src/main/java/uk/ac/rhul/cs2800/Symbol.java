package uk.ac.rhul.cs2800;

/**
 * An Enum containing the possible symbols a user input can take in the interface. If a symbol is
 * not recognised, it will be INVALID.
 * 
 * @author Alex Aleksandar (alex.aleksandar.2022@live.rhul.ac.uk)
 */

enum Symbol {
  LEFT_BRACKET("("), RIGHT_BRACKET(")"), TIME("*"), DIVIDE("/"), PLUS("+"), MINUS("-"), INVALID(
      "Invalid");

  private String symbol;

  /**
   * A Constructor which takes in a string argument corresponding to the symbol entry.
   * 
   * @param type - the symbol of an entry as a string.
   */
  private Symbol(String symbol) {
    this.symbol = symbol;
  }

  /**
   * Returns the symbol as a string.
   * 
   * @return The symbol as a string.
   */
  @Override
  public String toString() {
    return symbol;
  }
}
