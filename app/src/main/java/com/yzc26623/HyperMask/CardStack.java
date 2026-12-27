// SPDX-License-Identifier: AGPL-3.0-only
// Copyright (C) 2026 Lewewe (HyperMask)
package com.yzc26623.HyperMask;

import com.os4.musiccover.maskapi.MaskEngine;

/**
 * The outgoing card shrinks away to the top and fades; the incoming one rises out of the media
 * player, growing, and lands with a small bounce.
 */
public final class CardStack implements MaskEngine {
    private static final double OMEGA = 14.0;
    private static final double ZETA = 0.7;
    /** By now the spring is within half a percent of rest. */
    private static final float SETTLED_S = 0.55f;

    @Override
    public boolean frame(float seconds, float[] out) {
        float t = Math.max(0f, seconds);
        float p = spring(t);
        // Outgoing: its top edge stays put while it shrinks.
        float old = 1f - 0.52f * Math.min(1f, p);
        out[0] = old;
        out[1] = -(1f - old) / 2f;
        out[2] = 1f - clamp((t - 0.12f) / 0.1f);
        out[3] = 12f * clamp(t / 0.1f);
        // Incoming: the further from full size, the lower it is.
        float in = 0.2f + 0.8f * p;
        out[4] = in;
        out[5] = 1f - in;
        out[6] = clamp(t / 0.1f);
        out[7] = 12f * (1f - clamp(t / 0.2f));
        return t < SETTLED_S;
    }

    /** An underdamped spring from 0 to 1, released at rest. */
    private static float spring(float t) {
        double wd = OMEGA * Math.sqrt(1.0 - ZETA * ZETA);
        return (float) (1.0 - Math.exp(-ZETA * OMEGA * t)
                * (Math.cos(wd * t) + ZETA * OMEGA / wd * Math.sin(wd * t)));
    }

    private static float clamp(float v) {
        return Math.max(0f, Math.min(1f, v));
    }
}