package uk.ac.rhul.cs2800;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TestType {
  private Type tryType;

  // Test 1
  // Created Type enum
  @Test
  void testNames() {
    assertEquals("STRING", Type.STRING.name());
    assertEquals("NUMBER", Type.NUMBER.name());
    assertEquals("SYMBOL", Type.SYMBOL.name());
    assertEquals("INVALID", Type.INVALID.name());
  }

  // Test 2
  // Return value initially faked
  // Added toString method
  @Test
  void testToString() {
    assertEquals("String", Type.STRING.toString());
    assertEquals("Number", Type.NUMBER.toString());
    assertEquals("Symbol", Type.SYMBOL.toString());
    assertEquals("Invalid", Type.INVALID.toString());
  }

  // Test 3
  @Test
  void testAssignedToString() {
    // Making sure to test each type
    tryType = Type.STRING;
    assertEquals("String", tryType.toString());

    tryType = Type.NUMBER;
    assertEquals("Number", tryType.toString());

    tryType = Type.SYMBOL;
    assertEquals("Symbol", tryType.toString());

    tryType = Type.INVALID;
    assertEquals("Invalid", tryType.toString());
  }

}
