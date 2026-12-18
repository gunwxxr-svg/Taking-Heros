package com.hyprmx.android.sdk.graphics;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes3.dex */
public class HyprMXStretchableSpriteSheetDrawable extends HyprMXSpriteSheetDrawable {
    private final Rect c;

    public HyprMXStretchableSpriteSheetDrawable(Bitmap bitmap, int top, int left, int bottom, int right, int overlayColor) {
        super(bitmap, top, left, bottom, right, overlayColor, false);
        this.c = new Rect(left, top, right, bottom);
    }

    @Override // com.hyprmx.android.sdk.graphics.HyprMXSpriteSheetDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.a;
        if (bitmap != null) {
            Rect rect = new Rect(this.c);
            int i = rect.right - rect.left;
            Rect rect2 = new Rect(getBounds());
            Rect rect3 = new Rect(rect);
            Rect rect4 = new Rect(getBounds());
            rect3.right -= i / 2;
            rect4.right = rect4.left + (i / 2);
            Paint paint = this.b;
            canvas.drawBitmap(bitmap, rect3, rect4, paint);
            rect3.left = rect3.right;
            rect3.right = rect3.left + 1;
            rect4.left = rect4.right;
            rect4.right = rect2.right - (i / 2);
            canvas.drawBitmap(bitmap, rect3, rect4, paint);
            rect3.left = rect3.right;
            rect3.right = rect.right;
            rect4.right = rect2.right;
            rect4.left = rect4.right - (i / 2);
            canvas.drawBitmap(bitmap, rect3, rect4, paint);
        }
    }
}
