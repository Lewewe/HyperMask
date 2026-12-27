// SPDX-License-Identifier: AGPL-3.0-only
// Copyright (C) 2026 Lewewe (HyperMask)
package com.yzc26623.HyperMask;

import com.os4.musiccover.maskapi.MaskEngine;

/**
 * The outgoing card shrinks away to the top and fades; the incoming one rises out of the media
 * player, growing, and lands with a small bounce. Going back a track it runs the other way round: the
 * outgoing card sinks into the player and the incoming one comes down from the top.
 */
public final class CardStack implements MaskEngine {
    private static final double OMEGA = 14.0;
    private static final double ZETA = 0.7;
    /** By now the spring is within half a percent of rest. */
    private static final float SETTLED_S = 0.55f;

    @Override
    public boolean frame(float seconds, boolean back, float[] out) {
        float t = Math.max(0f, seconds);
        float p = spring(t);
        float fadeOut = 1f - clamp((t - 0.12f) / 0.1f);
        float blurOut = 12f * clamp(t / 0.1f);
        float fadeIn = clamp(t / 0.1f);
        float blurIn = 12f * (1f - clamp(t / 0.2f));
        // Two places a card can be: at the top, its top edge kept, or low, the further from full
        // size the lower. Going back swaps which card takes which.
        if (back) {
            float low = 1f - 0.8f * Math.min(1f, p);
            float top = 0.48f + 0.52f * p;
            put(out, 0, low, 1f - low, fadeOut, blurOut);
            put(out, 4, top, -(1f - top) / 2f, fadeIn, blurIn);
        } else {
            float top = 1f - 0.52f * Math.min(1f, p);
            float low = 0.2f + 0.8f * p;
            put(out, 0, top, -(1f - top) / 2f, fadeOut, blurOut);
            put(out, 4, low, 1f - low, fadeIn, blurIn);
        }
        return t < SETTLED_S;
    }

    private static void put(float[] out, int i, float scale, float down, float alpha, float blur) {
        out[i] = scale;
        out[i + 1] = down;
        out[i + 2] = alpha;
        out[i + 3] = blur;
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