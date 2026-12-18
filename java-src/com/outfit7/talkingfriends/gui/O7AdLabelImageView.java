package com.outfit7.talkingfriends.gui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.outfit7.ads.R;
import com.outfit7.talkingfriends.ad.AdManager;

/* JADX INFO: loaded from: classes2.dex */
public class O7AdLabelImageView extends ImageView {
    public int adHeight;

    public O7AdLabelImageView(Context context) {
        super(context);
    }

    public O7AdLabelImageView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public O7AdLabelImageView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    @Override // android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        if (getDrawable() == null && this.adHeight != 0) {
            AdManager adManager = AdManager.getAdManagerCallback().getAdManager();
            Bitmap bmp = BitmapFactory.decodeResource(getResources(), adManager.adsAtBottom ? R.drawable.ad_label_top : R.drawable.ad_label);
            float r = (this.adHeight / 4.0f) / bmp.getHeight();
            Bitmap bmp2 = Bitmap.createScaledBitmap(bmp, (int) (bmp.getWidth() * r), (int) (bmp.getHeight() * r), true);
            setImageBitmap(bmp2);
            adManager.adLabelHeight = bmp2.getHeight();
        }
    }
}
