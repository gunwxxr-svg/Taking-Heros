package com.outfit7.funnetworks.util;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public class Glyphs {
    public static Bitmap getBitmap(String txt, int textSize, String color, boolean thin, boolean inverted) {
        return getBitmap(txt, textSize, textSize / (!thin ? 4.0f : 6.0f), color, inverted);
    }

    public static Bitmap getBitmap(String txt, float textSize, float textStrokeSize, String color, boolean inverted) {
        Paint strokePaint = new Paint();
        if (!inverted) {
            strokePaint.setColor(Color.parseColor(color));
        } else {
            strokePaint.setARGB(255, 255, 255, 255);
        }
        strokePaint.setTextSize(textSize);
        strokePaint.setTypeface(Typeface.DEFAULT_BOLD);
        strokePaint.setStyle(Paint.Style.STROKE);
        strokePaint.setStrokeWidth(textStrokeSize);
        strokePaint.setStrokeJoin(Paint.Join.ROUND);
        strokePaint.setAntiAlias(true);
        Paint textPaint = new Paint();
        if (!inverted) {
            textPaint.setARGB(255, 255, 255, 255);
        } else {
            textPaint.setColor(Color.parseColor(color));
        }
        textPaint.setTextSize(textSize);
        textPaint.setTypeface(Typeface.DEFAULT_BOLD);
        textPaint.setAntiAlias(true);
        int fontAbove = Math.round((-strokePaint.ascent()) + textStrokeSize);
        int fontBelow = Math.round(strokePaint.descent() + textStrokeSize);
        int maxTextWidth = Math.round(textPaint.measureText(txt) + (2.0f * textStrokeSize));
        int maxTextHeight = fontAbove + fontBelow;
        if (maxTextWidth == 0 || maxTextHeight == 0) {
            maxTextWidth = 1;
            maxTextHeight = 1;
        }
        Bitmap b = Bitmap.createBitmap(maxTextWidth, maxTextHeight, Bitmap.Config.ARGB_8888);
        Canvas c = new Canvas(b);
        c.drawText(txt, textStrokeSize, fontAbove, strokePaint);
        c.drawText(txt, textStrokeSize, fontAbove, textPaint);
        return b;
    }
}
