package iqzone;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.widget.ImageView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: PicassoDrawable.java */
/* JADX INFO: loaded from: classes4.dex */
final class kj extends BitmapDrawable {
    private static final Paint e = null;
    Drawable a;
    long b;
    boolean c;
    int d;
    private final boolean f;
    private final float g;
    private final ki.d h;

    static {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/kj;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/kj;-><clinit>()V");
            safedk_kj_clinit_8ccb9c58af961363e5f91baf2d0069dd();
            startTimeStats.stopMeasure("Liqzone/kj;-><clinit>()V");
        }
    }

    static void safedk_kj_clinit_8ccb9c58af961363e5f91baf2d0069dd() {
        e = new Paint();
    }

    static void a(ImageView target, Context context, Bitmap bitmap, ki.d loadedFrom, boolean noFade, boolean debugging) {
        Drawable placeholder = target.getDrawable();
        if (placeholder instanceof AnimationDrawable) {
            ((AnimationDrawable) placeholder).stop();
        }
        kj drawable = new kj(context, bitmap, placeholder, loadedFrom, noFade, debugging);
        target.setImageDrawable(drawable);
    }

    static void a(ImageView target, Drawable placeholderDrawable) {
        target.setImageDrawable(placeholderDrawable);
        if (target.getDrawable() instanceof AnimationDrawable) {
            ((AnimationDrawable) target.getDrawable()).start();
        }
    }

    kj(Context context, Bitmap bitmap, Drawable placeholder, ki.d loadedFrom, boolean noFade, boolean debugging) {
        super(context.getResources(), bitmap);
        this.d = 255;
        this.f = debugging;
        this.g = context.getResources().getDisplayMetrics().density;
        this.h = loadedFrom;
        boolean fade = (loadedFrom == ki.d.a || noFade) ? false : true;
        if (fade) {
            this.a = placeholder;
            this.c = true;
            this.b = SystemClock.uptimeMillis();
        }
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (!this.c) {
            super.draw(canvas);
        } else {
            float normalized = (SystemClock.uptimeMillis() - this.b) / 200.0f;
            if (normalized >= 1.0f) {
                this.c = false;
                this.a = null;
                super.draw(canvas);
            } else {
                if (this.a != null) {
                    this.a.draw(canvas);
                }
                int partialAlpha = (int) (this.d * normalized);
                super.setAlpha(partialAlpha);
                super.draw(canvas);
                super.setAlpha(this.d);
                if (Build.VERSION.SDK_INT <= 10) {
                    invalidateSelf();
                }
            }
        }
        if (this.f) {
            a(canvas);
        }
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.d = alpha;
        if (this.a != null) {
            this.a.setAlpha(alpha);
        }
        super.setAlpha(alpha);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter cf) {
        if (this.a != null) {
            this.a.setColorFilter(cf);
        }
        super.setColorFilter(cf);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect bounds) {
        if (this.a != null) {
            this.a.setBounds(bounds);
        }
        super.onBoundsChange(bounds);
    }

    private void a(Canvas canvas) {
        e.setColor(-1);
        Path path = a(new Point(0, 0), (int) (16.0f * this.g));
        canvas.drawPath(path, e);
        e.setColor(this.h.d);
        Path path2 = a(new Point(0, 0), (int) (15.0f * this.g));
        canvas.drawPath(path2, e);
    }

    private static Path a(Point p1, int width) {
        Point p2 = new Point(p1.x + width, p1.y);
        Point p3 = new Point(p1.x, p1.y + width);
        Path path = new Path();
        path.moveTo(p1.x, p1.y);
        path.lineTo(p2.x, p2.y);
        path.lineTo(p3.x, p3.y);
        return path;
    }
}
