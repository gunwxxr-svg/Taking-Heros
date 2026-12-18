package com.hyprmx.android.sdk.graphics;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LightingColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.hyprmx.android.sdk.utility.HyprMXLog;

/* JADX INFO: loaded from: classes5.dex */
public class HyprMXSpriteSheetDrawable extends Drawable {
    final Bitmap a;
    final Paint b;
    private final boolean c;

    public HyprMXSpriteSheetDrawable(Bitmap bitmap, int left, int top, int width, int height, int overlayColor, boolean tile) {
        HyprMXLog.v("Bitmap Size: " + bitmap.getWidth() + "," + bitmap.getHeight());
        HyprMXLog.v("rect: " + left + "," + top + "," + width + "," + height);
        this.c = tile;
        this.a = Bitmap.createBitmap(bitmap, left, top, width, height);
        this.b = new Paint();
        this.b.setAntiAlias(true);
        this.b.setDither(true);
        this.b.setFilterBitmap(true);
        if (tile) {
            this.b.setShader(new BitmapShader(this.a, Shader.TileMode.REPEAT, Shader.TileMode.REPEAT));
        }
        if (overlayColor != -1) {
            this.b.setColorFilter(new LightingColorFilter(overlayColor, 1));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.a.getHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.a.getWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.a != null) {
            if (this.c) {
                canvas.drawRect(getBounds(), this.b);
                return;
            }
            Rect bounds = getBounds();
            canvas.drawBitmap(this.a, ((bounds.width() - this.a.getWidth()) / 2) + bounds.left, bounds.top + ((bounds.height() - this.a.getHeight()) / 2), this.b);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int arg0) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter arg0) {
    }
}
