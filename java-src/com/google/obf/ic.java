package com.google.obf;

import android.annotation.TargetApi;
import android.os.Build;
import android.webkit.WebSettings;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public class ic {
    @TargetApi(17)
    public static void a(WebSettings webSettings) {
        if (Build.VERSION.SDK_INT >= 17) {
            webSettings.setMediaPlaybackRequiresUserGesture(false);
        }
    }
}
