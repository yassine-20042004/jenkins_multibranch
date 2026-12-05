package com.tp;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AppTest {

    @Test
    void testAddPositiveNumbers() {
        assertEquals(5, App.add(2, 3));
        assertEquals(100, App.add(42, 58));
    }

    @Test
    void testAddNegativeAndZero() {
        assertEquals(-5, App.add(-2, -3));
        assertEquals(0, App.add(-5, 5));
        assertEquals(-7, App.add(-7, 0));
    }

    @Test
    void testIsPalindromeValidWithSpacesAndMixedCase() {
        assertTrue(App.isPalindrome("Radar"));
        assertTrue(App.isPalindrome("Engage le jeu que je le gagne"));
        assertTrue(App.isPalindrome("Esope reste ici et se repose"));
    }

    @Test
    void testIsPalindromeInvalid() {
        assertFalse(App.isPalindrome("Jenkins"));
        assertFalse(App.isPalindrome("Multibranch Pipeline"));
    }

    @Test
    void testIsPalindromeEdgeCases() {
        assertFalse(App.isPalindrome(null));
        assertTrue(App.isPalindrome(""));
        assertTrue(App.isPalindrome("   "));
        assertTrue(App.isPalindrome("a"));
    }

    @Test
    void testReverseNormalString() {
        assertEquals("snikneJ", App.reverse("Jenkins"));
        assertEquals("54321", App.reverse("12345"));
    }

    @Test
    void testReverseEdgeCases() {
        assertNull(App.reverse(null));
        assertEquals("", App.reverse(""));
        assertEquals("x", App.reverse("x"));
    }
}
