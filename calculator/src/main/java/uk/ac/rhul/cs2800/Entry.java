package uk.ac.rhul.cs2800;

import java.util.Objects;

/**
 * A container class used to store either a String , Float or Symbol input by the user with its type
 * (type is assumed to invalid unless there is an appropriate constructor supplied).
 * 
 * @author Alex Aleksandar (alex.aleksandar.2022@live.rhul.ac.uk)
 * 
 */

public class Entry {

  private float number;
  private Symbol symbol;
  private String str;
  private Type type = Type.INVALID;

  /**
   * Constructor to create a new Entry with a float value.
   * 
   * @param value - The float value to be stored in the entry.
   */
  public Entry(float value) {
    number = value;
    type = Type.NUMBER;
  }

  /**
   * Constructor to create a new Entry with a symbol value.
   * 
   * @param which - The symbolic value to be stored in the entry.
   *
   */
  public Entry(Symbol which) {
    symbol = which;
    type = Type.SYMBOL;
  }

  /**
   * Constructor to create a new Entry with a string value.
   * 
   * @param str - The string value to be stored in the entry.
   */
  public Entry(String str) {
    this.str = str;
    type = Type.STRING;
  }


  /**
   * Returns the value of the Entry if and only if it is a float Entry.
   * 
   * @return The numerical value of the Entry.
   * @throws BadTypeException This is thrown if a getter that does not match the constructor is
   *         used.
   */
  public float getValue() throws BadTypeException {
    if (type == Type.NUMBER) {
      return number;
    } else {
      throw new BadTypeException("Cannot use getValue with this type");

    }

  }

  /**
   * Returns the symbol of the Entry if and only if it is a symbol Entry.
   * 
   * @return The symbolic value of the Entry.
   * @throws BadTypeException This is thrown if a getter that does not match the constructor is
   *         used.
   */
  public Symbol getSymbol() throws BadTypeException {
    if (type == Type.SYMBOL) {
      return symbol;
    } else {
      throw new BadTypeException("Cannot use getSymbol with this type");

    }
  }

  /**
   * Returns the value of the Entry if and only if it is a string Entry.
   * 
   * @return The string value of the Entry.
   * @throws BadTypeException This is thrown if a getter that does not match the constructor is
   *         used.
   */
  public String getString() throws BadTypeException {
    if (type == Type.STRING) {
      return str;
    } else {
      throw new BadTypeException("Cannot use getString with this type");

    }
  }

  /**
   * Returns the type of the Entry.
   * 
   * @return The type of the Entry.
   */
  public Type getType() {
    return type;
  }

  /**
   * Generates a hash code value of the object.
   * 
   * @return The computed hash code value of the object.
   *
   */
  @Override
  public int hashCode() {
    return Objects.hash(number, symbol, str, type);
  }


  /**
   * Compares two Entry objects. Objects are only equal if they are the same type AND if the
   * information of that type is equal
   *
   * @return True or false depending on whether the objects are equal.
   */
  @Override
  public boolean equals(Object obj) {
    Entry otherEntry = (Entry) obj;
    return Float.floatToIntBits(number) == Float.floatToIntBits(otherEntry.number)
        && this.symbol == otherEntry.symbol && Objects.equals(str, otherEntry.str)
        && type == otherEntry.type;
  }

  /**
   * Displays information (number, symbol, str and its type) about the Entry as a string.
   * 
   * @return The information of the Entry as a string.
   */
  @Override
  public String toString() {
    return "Entry: number = " + number + ", symbol = " + symbol + ", string = " + str + ", type = "
        + type.toString();
  }


}
