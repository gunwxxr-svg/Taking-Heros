package com.my.target.core.resources;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.RectF;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.mopub.mobileads.resource.DrawableConstants;
import com.my.target.g;

/* JADX INFO: compiled from: InterstitialAdResources.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b {
    @Nullable
    public static Bitmap getVolumeOnIcon(int diameter) {
        Bitmap bitmapCreateBitmap;
        try {
            bitmapCreateBitmap = Bitmap.createBitmap(diameter, diameter, Bitmap.Config.ARGB_8888);
        } catch (OutOfMemoryError e) {
            g.a("cannot build icon: OOME");
            bitmapCreateBitmap = null;
        }
        if (bitmapCreateBitmap == null) {
            return null;
        }
        float f = diameter / 100.0f;
        Paint paint = new Paint();
        paint.setColor(0);
        paint.setStyle(Paint.Style.STROKE);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        a(f, diameter, paint, canvas);
        canvas.drawArc(new RectF(57.0f * f, 45.0f * f, 67.0f * f, 55.0f * f), 90.0f, -180.0f, false, paint);
        canvas.drawArc(new RectF(52.0f * f, 40.0f * f, 72.0f * f, f * 60.0f), 90.0f, -180.0f, false, paint);
        return bitmapCreateBitmap;
    }

    @Nullable
    public static Bitmap getVolumeOffIcon(int diameter) {
        Bitmap bitmapCreateBitmap;
        try {
            bitmapCreateBitmap = Bitmap.createBitmap(diameter, diameter, Bitmap.Config.ARGB_8888);
        } catch (OutOfMemoryError e) {
            g.a("cannot build icon: OOME");
            bitmapCreateBitmap = null;
        }
        if (bitmapCreateBitmap == null) {
            return null;
        }
        float f = diameter / 100.0f;
        Paint paint = new Paint();
        paint.setColor(0);
        paint.setStyle(Paint.Style.STROKE);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        a(f, diameter, paint, canvas);
        Path path = new Path();
        path.setFillType(Path.FillType.EVEN_ODD);
        path.moveTo(62.0f * f, 40.0f * f);
        path.lineTo(82.0f * f, 60.0f * f);
        path.moveTo(62.0f * f, 60.0f * f);
        path.lineTo(82.0f * f, f * 40.0f);
        canvas.drawPath(path, paint);
        return bitmapCreateBitmap;
    }

    @Nullable
    public static Bitmap getPlayIcon(int d) {
        Bitmap bitmapCreateBitmap;
        int i = (d / 32) + (d / 4);
        int i2 = d / 8;
        try {
            bitmapCreateBitmap = Bitmap.createBitmap(d, d, Bitmap.Config.ARGB_8888);
        } catch (OutOfMemoryError e) {
            g.a("cannot build play icon: OOME");
            bitmapCreateBitmap = null;
        }
        if (bitmapCreateBitmap == null) {
            return null;
        }
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(DrawableConstants.TRANSPARENT_GRAY);
        canvas.drawOval(new RectF(0.0f, 0.0f, d, d), paint);
        Paint paint2 = new Paint();
        paint2.setColor(0);
        canvas.drawPaint(paint2);
        paint2.setStrokeWidth(4.0f);
        paint2.setColor(-16733198);
        paint2.setStyle(Paint.Style.FILL_AND_STROKE);
        paint2.setAntiAlias(true);
        Point point = new Point(i2 * 3, i);
        Point point2 = new Point(i2 * 3, d - i);
        Point point3 = new Point(d - (i2 * 2), d / 2);
        Path path = new Path();
        path.setFillType(Path.FillType.EVEN_ODD);
        path.moveTo(point.x, point.y);
        path.lineTo(point2.x, point2.y);
        path.lineTo(point3.x, point3.y);
        path.lineTo(point.x, point.y);
        path.close();
        canvas.drawPath(path, paint2);
        return bitmapCreateBitmap;
    }

    @Nullable
    public static Bitmap b(int i, int i2) {
        Bitmap bitmapCreateBitmap;
        try {
            bitmapCreateBitmap = Bitmap.createBitmap((int) (i + (i / 10.0f)), (int) (i + (i / 10.0f)), Bitmap.Config.ARGB_8888);
        } catch (OutOfMemoryError e) {
            g.a("cannot build play icon: OOME");
            bitmapCreateBitmap = null;
        }
        if (bitmapCreateBitmap == null) {
            return null;
        }
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setShadowLayer(2.0f, 0.0f, 2.0f, -3355444);
        paint.setAntiAlias(true);
        paint.setColor(i2);
        canvas.drawOval(new RectF(i / 10.0f, i / 10.0f, i, i), paint);
        return bitmapCreateBitmap;
    }

    @Nullable
    public static Bitmap d(int i) {
        Bitmap bitmapCreateBitmap;
        try {
            bitmapCreateBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
        } catch (OutOfMemoryError e) {
            g.a("cannot build icon: OOME");
            bitmapCreateBitmap = null;
        }
        if (bitmapCreateBitmap == null) {
            return null;
        }
        float f = i / 100.0f;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        paint.setStrokeWidth(3.0f * f);
        paint.setColor(-1);
        paint.setAntiAlias(true);
        Path path = new Path();
        path.setFillType(Path.FillType.EVEN_ODD);
        path.moveTo(48.0f * f, 18.0f * f);
        path.lineTo(7.0f * f, 50.0f * f);
        path.lineTo(48.0f * f, 82.0f * f);
        path.lineTo(48.0f * f, 65.0f * f);
        path.lineTo(92.0f * f, 65.0f * f);
        path.lineTo(92.0f * f, 35.0f * f);
        path.lineTo(48.0f * f, f * 35.0f);
        path.close();
        canvas.drawPath(path, paint);
        return bitmapCreateBitmap;
    }

    @NonNull
    private static Canvas a(float f, int i, @NonNull Paint paint, @NonNull Canvas canvas) {
        float f2 = 3.0f * f;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(DrawableConstants.TRANSPARENT_GRAY);
        canvas.drawOval(new RectF(0.0f, 0.0f, i, i), paint2);
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(f2);
        paint3.setColor(-1);
        canvas.drawCircle(i / 2, i / 2, (i / 2) - (f2 / 2.0f), paint3);
        paint.setStrokeWidth(f2);
        paint.setColor(-1);
        paint.setAntiAlias(true);
        Path path = new Path();
        path.setFillType(Path.FillType.EVEN_ODD);
        path.moveTo(23.0f * f, 38.0f * f);
        path.lineTo(23.0f * f, 60.0f * f);
        path.lineTo(38.0f * f, 60.0f * f);
        path.lineTo(38.0f * f, 38.0f * f);
        path.lineTo(56.0f * f, 27.0f * f);
        path.lineTo(56.0f * f, 71.0f * f);
        path.lineTo(38.0f * f, 60.0f * f);
        path.moveTo(38.0f * f, 38.0f * f);
        path.lineTo(23.0f * f, 38.0f * f);
        path.close();
        canvas.drawPath(path, paint);
        return canvas;
    }
}
