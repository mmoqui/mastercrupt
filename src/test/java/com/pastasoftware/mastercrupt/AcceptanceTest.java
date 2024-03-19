package com.pastasoftware.mastercrupt;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AcceptanceTest {
  @Test
  void testLeeting() {
    UI ui = new UI();
    assertEquals("Leeted: S3cr3t", ui.leetMessage("Secret"));
  }
}