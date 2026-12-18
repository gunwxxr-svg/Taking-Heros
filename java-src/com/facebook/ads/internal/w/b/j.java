package com.facebook.ads.internal.w.b;

import android.os.Build;
import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class j {
    public static final j a = null;
    public static final j b = null;
    public static final j c = null;
    public static final j d = null;
    public static final j e = null;
    public static final j f = null;
    public static final j g = null;
    public static final j h = null;
    public static final j i = null;
    public static final j j = null;
    public static final j k = null;
    public static final j l = null;
    public static final j m = null;
    public static final j n = null;
    public static final j o = null;
    public static int p;
    private static final /* synthetic */ j[] r = null;
    private final int q;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/b/j;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/w/b/j;-><clinit>()V");
        safedk_j_clinit_020f5b4f94af0690e2ab97cdb7d450cc();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/b/j;-><clinit>()V");
    }

    private j(String str, int i2, int i3) {
        super(str, i2);
        this.q = i3;
    }

    public static void a(View view, j jVar) {
        if (view == null || jVar == null || Build.VERSION.SDK_INT <= 4) {
            return;
        }
        view.setTag(p, jVar);
    }

    static void safedk_j_clinit_020f5b4f94af0690e2ab97cdb7d450cc() {
        a = new j("INTERNAL_NO_TAG", 0, 0);
        b = new j("INTERNAL_NO_CLICK", 1, 1);
        c = new j("INTERNAL_API_TOO_LOW", 2, 2);
        d = new j("INTERNAL_WRONG_TAG_CLASS", 3, 3);
        e = new j("INTERNAL_NULL_VIEW", 4, 4);
        f = new j("INTERNAL_AD_ICON", 5, 5);
        g = new j("INTERNAL_AD_TITLE", 6, 6);
        h = new j("INTERNAL_AD_COVER_IMAGE", 7, 7);
        i = new j("INTERNAL_AD_SUBTITLE", 8, 8);
        j = new j("INTERNAL_AD_BODY", 9, 9);
        k = new j("INTERNAL_AD_CALL_TO_ACTION", 10, 10);
        l = new j("INTERNAL_AD_SOCIAL_CONTEXT", 11, 11);
        m = new j("INTERNAL_AD_CHOICES_ICON", 12, 12);
        n = new j("INTERNAL_AD_MEDIA", 13, 13);
        o = new j("INTERNAL_AD_OPTIONS_VIEW", 14, 12);
        r = new j[]{a, b, c, d, e, f, g, h, i, j, k, l, m, n, o};
        p = -1593835521;
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) r.clone();
    }

    public int a() {
        return this.q;
    }
}
