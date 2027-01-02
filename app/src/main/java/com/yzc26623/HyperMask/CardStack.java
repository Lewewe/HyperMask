// SPDX-License-Identifier: AGPL-3.0-only
// Copyright (C) 2026 Lewewe (HyperMask)
package com.yzc26623.HyperMask;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.Random;
import java.util.function.BiConsumer;
import android.os.Bundle;

import com.os4.musiccover.maskapi.MaskEngine;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * The outgoing card shrinks away to the top and fades; the incoming one rises out of the media
 * player, growing, and lands with a small bounce. Going back a track it runs the other way round: the
 * outgoing card sinks into the player and the incoming one comes down from the top.
 *
 * <p>The card deck is the other style: the old card is flicked off to the left, tilting, and the one
 * under it comes forward. Going back, the card flies in again from the left and lands on top.
 */
public final class CardStack implements MaskEngine {
    private static final double OMEGA = 14.0;
    private static final double ZETA = 0.7;
    /** By now the spring is within half a percent of rest. */
    private static final float SETTLED_S = 0.55f;

    @Override
    public Bundle schema(Context own) {
        Bundle on = item("switch", "on", "HyperMask");
        on.putString("summary", own.getString(R.string.hypermask_summary));
        Bundle style = item("choice", "style", own.getString(R.string.hypermask_style_title));
        ArrayList<String> choices = new ArrayList<>(Arrays.asList(own.getResources().getStringArray(R.array.mask_styles)));
        try {
            // The parent class loader supplies the host API. Older hosts only draw rigid cards.
            MaskEngine.class.getMethod("custom", int.class);
            choices.addAll(Arrays.asList(own.getResources().getStringArray(R.array.mask_canvas_styles)));
        } catch (NoSuchMethodException ignored) {}
        style.putStringArrayList("choices", choices);
        style.putString("requires", "on");
        Bundle group = new Bundle();
        group.putString("title", own.getString(R.string.hypermask_group_effects));
        group.putParcelableArrayList("items", new ArrayList<>(Arrays.asList(on, style)));
        Bundle schema = new Bundle();
        schema.putParcelableArrayList("groups", new ArrayList<>(Arrays.asList(group)));
        return schema;
    }

    private static Bundle item(String type, String key, String title) {
        Bundle b = new Bundle();
        b.putString("type", type);
        b.putString("key", key);
        b.putString("title", title);
        return b;
    }

    static final int PIXEL = 5, GRID = 14;
    private static final float PIXEL_SECONDS = 0.72f;
    /** Fixed, so a block never flickers from one frame to the next. */
    private static final int[] RANK = shuffled(GRID * GRID);
    private Path blocks;

    @Override public boolean custom(int style) {
        return style == PIXEL;
    }

    /** The old card whole, then the new one over it in the blocks that have already changed. */
    @Override public void draw(int style, float seconds, boolean back, Canvas canvas, RectF bounds,
                               BiConsumer<Canvas, Boolean> paintCard) {
        // Going back runs the same change backwards, with the two cards swapped.
        float p = clamp(seconds / PIXEL_SECONDS), t = back ? 1f - p : p;
        if (blocks == null) blocks = new Path();
        blocks.rewind();
        float w = bounds.width() / GRID, h = bounds.height() / GRID;
        for (int i = 0; i < RANK.length; i++) {
            if (!swapped(i, t)) continue;
            float x = bounds.left + (i % GRID) * w, y = bounds.top + (i / GRID) * h;
            blocks.addRect(x, y, x + w + 0.5f, y + h + 0.5f, Path.Direction.CW);
        }
        paintCard.accept(canvas, back);
        if (blocks.isEmpty()) return;
        int save = canvas.save();
        canvas.clipPath(blocks);
        paintCard.accept(canvas, !back);
        canvas.restoreToCount(save);
    }

    static boolean swapped(int block, float t) {
        return RANK[block] < Math.round(t * RANK.length);
    }

    private static int[] shuffled(int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = i;
        Random random = new Random(14);
        for (int i = n - 1; i > 0; i--) {
            int j = random.nextInt(i + 1), swap = a[i];
            a[i] = a[j];
            a[j] = swap;
        }
        return a;
    }

    @Override
    public boolean frame(int style, float seconds, boolean back, float[] out) {
        float t = Math.max(0f, seconds);
        if (custom(style)) {
            boolean active = t < PIXEL_SECONDS;
            put(out, 0, 1f, 0f, active ? 1f : 0f, 0f);
            put(out, 6, 1f, 0f, 1f, 0f);
            out[12] = 1f;
            return active;
        }
        float p = spring(t);
        if (style == 1) {
            deck(t, p, back, out);
            return t < SETTLED_S;
        }
        if (style == 2) {
            carousel(t, p, back, out);
            return t < SETTLED_S;
        }
        if (style == 3) {
            focus(t, back, out);
            return t < SETTLED_S;
        }
        if (style == 4) {
            drop(t, p, back, out);
            return t < SETTLED_S;
        }
        out[12] = back ? 1f : 0f;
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
            put(out, 6, top, -(1f - top) / 2f, fadeIn, blurIn);
        } else {
            float top = 1f - 0.52f * Math.min(1f, p);
            float low = 0.2f + 0.8f * p;
            put(out, 0, top, -(1f - top) / 2f, fadeOut, blurOut);
            put(out, 6, low, 1f - low, fadeIn, blurIn);
        }
        return t < SETTLED_S;
    }

    private static void deck(float t, float p, boolean back, float[] out) {
        // How far the flicked card is from the deck: 0 on it, 1 gone.
        float away = back ? 1f - p : 1f - (float) Math.pow(1f - clamp(t / 0.36f), 3);
        float under = 1f - 0.14f * (back ? clamp(p) : 1f - clamp(p));
        out[12] = back ? 0f : 1f;
        int top = back ? 6 : 0, bottom = back ? 0 : 6;
        float topAlpha = back ? clamp(t / 0.1f) : 1f - clamp((t - 0.22f) / 0.14f);
        put(out, top, 1f, 0f, topAlpha, 0f);
        out[top + 4] = -1.3f * away;
        out[top + 5] = -14f * away;
        put(out, bottom, under, (1f - under) * 0.45f,
                back ? 1f - clamp((t - 0.3f) / 0.15f) : 1f,
                4f * (back ? clamp(t / 0.25f) : 1f - clamp(t / 0.3f)));
    }

    /** Both cards ride a turntable: the old one off to one side, the new one in from the other. */
    private static void carousel(float t, float p, boolean back, float[] out) {
        float side = back ? -1f : 1f;
        float q = clamp(p);
        out[12] = 0f;
        put(out, 0, 1f - 0.35f * q, 0f, 1f - clamp((t - 0.08f) / 0.14f), 0f);
        out[4] = -0.9f * side * q;
        out[5] = -8f * side * q;
        put(out, 6, 0.65f + 0.35f * p, 0f, clamp(t / 0.1f), 0f);
        out[10] = 0.9f * side * (1f - p);
        out[11] = 8f * side * (1f - p);
    }

    /** The old card goes out of focus as the new one comes into it, barely moving. */
    private static void focus(float t, boolean back, float[] out) {
        float way = back ? -1f : 1f;
        float in = 1f - (float) Math.pow(1f - clamp(t / 0.45f), 3);
        out[12] = 1f;
        put(out, 0, 1f + 0.1f * way * clamp(t / 0.3f), 0f, 1f - clamp((t - 0.08f) / 0.2f),
                20f * clamp(t / 0.2f));
        put(out, 6, 1f - 0.08f * way * (1f - in), 0f, 1f, 20f * (1f - clamp(t / 0.4f)));
    }

    /** The old card tips over and falls; the new one drops into its place and bounces. */
    private static void drop(float t, float p, boolean back, float[] out) {
        float way = back ? -1f : 1f;
        float fall = clamp(t / 0.32f) * clamp(t / 0.32f);
        out[12] = 1f;
        put(out, 0, 1f, 1.1f * way * fall, 1f - clamp((t - 0.2f) / 0.12f), 0f);
        out[5] = 14f * way * fall;
        put(out, 6, 1f, -0.9f * way * (1f - p), clamp(t / 0.12f), 0f);
    }

    private static void put(float[] out, int i, float scale, float down, float alpha, float blur) {
        out[i + 4] = 0f;
        out[i + 5] = 0f;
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