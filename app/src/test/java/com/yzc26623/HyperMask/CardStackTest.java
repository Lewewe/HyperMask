package com.yzc26623.HyperMask;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class CardStackTest {
    private final CardStack stack = new CardStack();
    private final float[] f = new float[13];

    @Test public void goingBackSinksTheOldCardAndBringsTheNewOneDown() {
        stack.frame(0, 0.1f, true, f);
        assertTrue(f[1] > 0f);
        assertTrue(f[7] < 0f);
    }

    @Test public void theDeckFlicksLeftAndReturnsFromTheLeftOnTop() {
        stack.frame(1, 0.1f, false, f);
        assertTrue(f[4] < 0f);
        assertTrue(f[12] > 0.5f);
        stack.frame(1, 0.05f, true, f);
        assertTrue(f[10] < 0f);
        assertTrue(f[12] < 0.5f);
    }

    @Test public void everyStyleStartsOnTheOldCardAndEndsOnTheNewOne() {
        for (int style = 0; style < 5; style++) {
            for (boolean back : new boolean[] {false, true}) {
                assertTrue(stack.frame(style, 0f, back, f));
                assertEquals(1f, f[0], 0.001f);
                assertEquals(1f, f[2], 0.001f);
                assertEquals(0f, f[4], 0.001f);
                assertFalse(stack.frame(style, 0.6f, back, f));
                assertEquals(0f, f[2], 0.001f);
                assertEquals(1f, f[6], 0.01f);
                assertEquals(0f, f[7], 0.01f);
                assertEquals(1f, f[8], 0.001f);
                assertEquals(0f, f[9], 0.001f);
                assertEquals(0f, f[10], 0.02f);
                assertEquals(0f, f[11], 0.2f);
            }
        }
    }

    @Test public void theNewStylesMoveTheirOwnWay() {
        stack.frame(2, 0.1f, false, f);
        assertTrue(f[4] < 0f && f[10] > 0f);
        stack.frame(2, 0.1f, true, f);
        assertTrue(f[4] > 0f && f[10] < 0f);
        stack.frame(3, 0.1f, false, f);
        assertTrue(f[3] > 0f && f[9] > 0f && f[4] == 0f);
        stack.frame(4, 0.1f, false, f);
        assertTrue(f[1] > 0f && f[7] < 0f);
    }

    @Test public void pixelEndsInsideTheHostsCeiling() {
        assertTrue(stack.custom(CardStack.PIXEL));
        for (int style = 0; style < CardStack.PIXEL; style++) assertFalse(stack.custom(style));
        for (boolean back : new boolean[] {false, true}) {
            assertTrue(stack.frame(CardStack.PIXEL, 0f, back, f));
            assertFalse(stack.frame(CardStack.PIXEL, 0.9f, back, f));
        }
    }

    @Test public void eachBlockOfTheNewCardArrivesOnceAndStays() {
        for (int i = 0; i < CardStack.GRID * CardStack.GRID; i++) {
            assertFalse(CardStack.swapped(i, 0f));
            assertTrue(CardStack.swapped(i, 1f));
            if (CardStack.swapped(i, 0.4f)) assertTrue(CardStack.swapped(i, 0.6f));
        }
    }
}