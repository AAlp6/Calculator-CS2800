package uk.ac.rhul.cs2800;


import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TestSymbol {
  private Symbol trySymbol;

  // Test 1
  // Created Symbol enum
  @Test
  void testNames() {
    assertEquals("LEFT_BRACKET", Symbol.LEFT_BRACKET.name());
    assertEquals("RIGHT_BRACKET", Symbol.RIGHT_BRACKET.name());
    assertEquals("TIME", Symbol.TIME.name());
    assertEquals("DIVIDE", Symbol.DIVIDE.name());
    assertEquals("PLUS", Symbol.PLUS.name());
    assertEquals("MINUS", Symbol.MINUS.name());
    assertEquals("INVALID", Symbol.INVALID.name());
  }

  // Test 2
  // Return value initially faked
  // Added toString method
  @Test
  void testToString() {
    assertEquals("(", Symbol.LEFT_BRACKET.toString());
    assertEquals(")", Symbol.RIGHT_BRACKET.toString());
    assertEquals("*", Symbol.TIME.toString());
    assertEquals("/", Symbol.DIVIDE.toString());
    assertEquals("+", Symbol.PLUS.toString());
    assertEquals("-", Symbol.MINUS.toString());
    assertEquals("Invalid", Symbol.INVALID.toString());
  }

  // Test 3
  @Test
  void testAssignedToString() {
    trySymbol = Symbol.LEFT_BRACKET;
    assertEquals("(", trySymbol.toString());

    trySymbol = Symbol.RIGHT_BRACKET;
    assertEquals(")", trySymbol.toString());

    trySymbol = Symbol.TIME;
    assertEquals("*", trySymbol.toString());

    trySymbol = Symbol.DIVIDE;
    assertEquals("/", trySymbol.toString());

    trySymbol = Symbol.PLUS;
    assertEquals("+", trySymbol.toString());

    trySymbol = Symbol.MINUS;
    assertEquals("-", trySymbol.toString());

    trySymbol = Symbol.INVALID;
    assertEquals("Invalid", trySymbol.toString());
  }


}
