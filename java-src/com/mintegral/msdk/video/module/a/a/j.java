package com.mintegral.msdk.video.module.a.a;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.mintegral.msdk.MIntegralConstans;

/* JADX INFO: compiled from: RoundedImageLoaderListener.java */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends e {
    private int a;

    public j(ImageView imageView, int i) {
        super(imageView);
        this.a = i;
    }

    @Override // com.mintegral.msdk.video.module.a.a.e, com.mintegral.msdk.base.common.c.c
    public final void onSuccessLoad(Bitmap bitmap, String str) {
        Bitmap bitmapA;
        try {
            if (bitmap == null) {
                com.mintegral.msdk.base.utils.h.d("ImageLoaderListener", "bitmap=null");
            } else if (this.b != null && this.b.get() != null && (bitmapA = com.mintegral.msdk.base.utils.f.a(bitmap, this.a)) != null) {
                this.b.get().setImageBitmap(bitmapA);
            }
        } catch (Throwable th) {
            if (MIntegralConstans.DEBUG) {
                th.printStackTrace();
            }
        }
    }
}
