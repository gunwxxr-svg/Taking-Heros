package com.outfit7.talkingfriends.gui;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.support.v4.internal.view.SupportMenu;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.funnetworks.util.Util;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public class RoundedBitmapDrawable extends BitmapDrawable {
    private float cornerRadius;
    private Resources resources;

    public RoundedBitmapDrawable(Resources res) {
        super(res);
        this.cornerRadius = 18.0f;
        this.resources = res;
    }

    public RoundedBitmapDrawable(Resources res, Bitmap bitmap) {
        super(res, bitmap);
        this.cornerRadius = 18.0f;
    }

    public RoundedBitmapDrawable(Resources res, InputStream is) {
        super(res, is);
        this.cornerRadius = 18.0f;
    }

    public RoundedBitmapDrawable(Resources res, String filepath) {
        super(res, filepath);
        this.cornerRadius = 18.0f;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (getBitmap() != null) {
            Rect bounds = getBounds();
            RectF outerRect = new RectF(bounds);
            int state1 = canvas.saveLayer(outerRect, null, 31);
            Paint paint = new Paint(1);
            paint.setColor(SupportMenu.CATEGORY_MASK);
            canvas.drawRoundRect(outerRect, getCornerRadius(), getCornerRadius(), paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            int state2 = canvas.saveLayer(outerRect, paint, 31);
            super.draw(canvas);
            canvas.restoreToCount(state2);
            canvas.restoreToCount(state1);
        }
    }

    public float getCornerRadius() {
        return this.cornerRadius;
    }

    public void setCornerRadius(float cornerRadius) {
        Preconditions.checkArgument(cornerRadius >= 0.0f, "cornderRadius must be >= 0");
        if (cornerRadius != this.cornerRadius) {
            this.cornerRadius = cornerRadius;
            invalidateSelf();
        }
    }

    public void setCornerRadiusInDP(float cornerRadius) {
        setCornerRadius(Util.convertDpToPx(this.resources.getDisplayMetrics(), cornerRadius));
    }

    public void setCornerRadiusInSWPercent(float percent) {
        int size = Math.min(getIntrinsicWidth(), getIntrinsicHeight());
        setCornerRadius((size * percent) / 2.0f);
    }

    public void destroyDrawable() {
        setCallback(null);
        this.resources = null;
    }
}
