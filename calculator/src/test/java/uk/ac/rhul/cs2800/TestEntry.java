package uk.ac.rhul.cs2800;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TestEntry {

  private Entry tryEntry;

  // Test 1
  // Construction passed first try (After creating Entry)
  // Methods: getSymbol, getString, getValue getType were added (getSymbol and getString were added
  // after badTypeException was created).
  // getSymbol and getString were called correctly, but initially returned null
  // Created BadTypeException
  // Added validation to each of these methods, checking if the type of the Entry matches the
  // constructor
  // assertThrows BadTypeException passed after adding validation
  @Test
  void testFloatEntry() throws BadTypeException {
    tryEntry = new Entry(1.0f);
    assertTrue(tryEntry.getValue() == 1.0f, "Test if the value of Entry is 1.0f");

    // Test if exceptions are thrown when using getters which don't match the constructor
    BadTypeException e = assertThrows(BadTypeException.class, () -> tryEntry.getSymbol(),
        "Test if an exception is thrown when trying to use getter for symbol");

    BadTypeException r = assertThrows(BadTypeException.class, () -> tryEntry.getString(),
        "Test if an exception is thrown when trying to use getter for string");

    assertTrue(tryEntry.getType() == Type.NUMBER);
  }

  // Test 2
  @Test
  void testSymbolEntry() throws BadTypeException {
    tryEntry = new Entry(Symbol.DIVIDE);
    assertTrue(tryEntry.getSymbol() == Symbol.DIVIDE, "Test if the value of Entry is 1.0f");

    // Test if exceptions are thrown when using getters which don't match the constructor
    BadTypeException e = assertThrows(BadTypeException.class, () -> tryEntry.getValue(),
        "Test if an exception is thrown when trying to use getter for value");

    BadTypeException r = assertThrows(BadTypeException.class, () -> tryEntry.getString(),
        "Test if an exception is thrown when trying to use getter for string");

    assertTrue(tryEntry.getType() == Type.SYMBOL);
  }


  // Test 3
  @Test
  void testStringEntry() throws BadTypeException {
    tryEntry = new Entry("Hello");
    assertTrue(tryEntry.getString() == "Hello", "Test if the value of Entry is 1.0f");

    // Test if exceptions are thrown when using getters which don't match the constructor
    BadTypeException e = assertThrows(BadTypeException.class, () -> tryEntry.getValue(),
        "Test if an exception is thrown when trying to use getter for value");

    BadTypeException r = assertThrows(BadTypeException.class, () -> tryEntry.getSymbol(),
        "Test if an exception is thrown when trying to use getter for symbol");

    assertTrue(tryEntry.getType() == Type.STRING);
  }

  // Test 4
  // Created methods: hashCode and equals
  @Test
  void testHashAndEquals() {
    tryEntry = new Entry("Hello");
    Entry equalEntry1 = new Entry("Hello");
    Entry entry2 = new Entry(15.0f);

    // Testing equals and hashcode methods for string Entry
    assertTrue(tryEntry.equals(equalEntry1), "String entries should be equal");
    assertTrue(tryEntry.hashCode() == equalEntry1.hashCode(),
        "If equals returns true, the hashcode must be the same");
    Entry equalEntry2 = new Entry(15.0f);
    assertFalse(tryEntry.equals(entry2));

    Entry entry3 = new Entry(Symbol.DIVIDE);
    assertFalse(tryEntry.equals(entry3));

    // Testing equals and hashcode methods for float Entry
    assertTrue(entry2.equals(equalEntry2), "Float entries should be equal");
    assertTrue(entry2.hashCode() == equalEntry2.hashCode(),
        "If equals returns true, the hashcode must be the same");
    assertFalse(entry2.equals(tryEntry));
    assertFalse(entry2.equals(entry3));

    // Testing equals and hashcode methods for symbol Entry
    Entry equalEntry3 = new Entry(Symbol.DIVIDE);
    assertTrue(entry3.equals(equalEntry3), "Symbol entries should be equal");
    assertTrue(entry3.hashCode() == equalEntry3.hashCode(),
        "If equals returns true, the hashcode must be the same");
    assertFalse(entry3.equals(tryEntry));
    assertFalse(entry3.equals(entry2));
  }

  // Test5
  // Initially faked the return value
  // Added toString method
  @Test
  void testToString() {
    tryEntry = new Entry(6.0f);
    Entry symbolEntry = new Entry(Symbol.LEFT_BRACKET);
    Entry stringEntry = new Entry("Hello");
    assertEquals(tryEntry.toString(),
        "Entry: number = 6.0, symbol = null, string = null, type = Number");
    assertEquals(symbolEntry.toString(),
        "Entry: number = 0.0, symbol = (, string = null, type = Symbol");
    assertEquals(stringEntry.toString(),
        "Entry: number = 0.0, symbol = null, string = Hello, type = String");
  }

}
