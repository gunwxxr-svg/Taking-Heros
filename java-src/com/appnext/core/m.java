package com.appnext.core;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import com.safedk.android.internal.partials.AppNextThreadBridge;

/* JADX INFO: loaded from: classes2.dex */
public class m {
    public static void a(final Context context, final ImageView imageView) {
        AppNextThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.appnext.core.m.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    final Bitmap bitmapAN = g.aN("https://cdn.appnext.com/tools/sdk/adchoices/adchoices_big.png");
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.appnext.core.m.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                if (bitmapAN != null) {
                                    imageView.setImageDrawable(new BitmapDrawable(context.getResources(), bitmapAN));
                                } else {
                                    imageView.setImageResource(R.drawable.apnxt_adchoices);
                                }
                            } catch (Throwable th) {
                            }
                        }
                    });
                } catch (Throwable th) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.appnext.core.m.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            imageView.setImageResource(R.drawable.apnxt_adchoices);
                        }
                    });
                }
            }
        }));
    }

    public static boolean a(AppnextAd appnextAd, AbstractC0332r abstractC0332r) {
        return appnextAd.isGdpr() && Boolean.parseBoolean(abstractC0332r.get("gdpr"));
    }
}
