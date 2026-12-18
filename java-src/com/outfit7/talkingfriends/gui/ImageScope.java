package com.outfit7.talkingfriends.gui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ImageScope {
    private Map<ImageView, Bitmap> activeImages = new HashMap();
    private Context ctx;

    public ImageScope(Context ctx) {
        this.ctx = ctx;
    }

    public synchronized void setBitmap(ImageView iv, Bitmap bm) {
        iv.setImageBitmap(bm);
        Bitmap prevbm = this.activeImages.put(iv, bm);
        if (prevbm != null) {
            prevbm.recycle();
        }
    }

    public synchronized void setBitmapResource(ImageView iv, int resource) {
        Bitmap bm = ((BitmapDrawable) this.ctx.getResources().getDrawable(resource)).getBitmap();
        iv.setImageBitmap(bm);
        this.activeImages.put(iv, null);
    }

    public synchronized void clear() {
        for (ImageView iv : this.activeImages.keySet()) {
            Bitmap prevbm = this.activeImages.get(iv);
            iv.setImageDrawable(null);
            if (prevbm != null) {
                prevbm.recycle();
            }
        }
        this.activeImages.clear();
    }
}
