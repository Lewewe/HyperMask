package com.yzc26623.HyperMask;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class CardStackTest {
    @Test public void startsOnTheOldCardAndEndsOnTheNewOne() {
        float[] f = new float[8];
        CardStack stack = new CardStack();
        assertTrue(stack.frame(0f, f));
        assertEquals(1f, f[0], 0.001f);
        assertEquals(1f, f[2], 0.001f);
        assertEquals(0f, f[6], 0.001f);
        assertFalse(stack.frame(0.6f, f));
        assertEquals(0f, f[2], 0.001f);
        assertEquals(1f, f[4], 0.01f);
        assertEquals(0f, f[5], 0.01f);
        assertEquals(0f, f[7], 0.001f);
    }
}