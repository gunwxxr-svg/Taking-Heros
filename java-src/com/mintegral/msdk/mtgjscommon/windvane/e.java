package com.mintegral.msdk.mtgjscommon.windvane;

import com.facebook.ads.AudienceNetworkActivity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: MimeTypeEnum.java */
/* JADX INFO: loaded from: classes2.dex */
public final class e {
    public static final e a = null;
    public static final e b = null;
    public static final e c = null;
    public static final e d = null;
    public static final e e = null;
    public static final e f = null;
    public static final e g = null;
    public static final e h = null;
    public static final e i = null;
    private static final /* synthetic */ e[] l = null;
    private String j;
    private String k;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/windvane/e;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/windvane/e;-><clinit>()V");
        safedk_e_clinit_962eff8c5b439c03661c2bfdc6cdf68c();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/windvane/e;-><clinit>()V");
    }

    public static e[] a() {
        return (e[]) l.clone();
    }

    static void safedk_e_clinit_962eff8c5b439c03661c2bfdc6cdf68c() {
        a = new e("JS", 0, "js", "application/x-javascript");
        b = new e("CSS", 1, "css", "text/css");
        c = new e("JPG", 2, "jpg", "image/jpeg");
        d = new e("JPEG", 3, "jpep", "image/jpeg");
        e = new e("PNG", 4, "png", "image/png");
        f = new e("WEBP", 5, "webp", "image/webp");
        g = new e("GIF", 6, "gif", "image/gif");
        h = new e("HTM", 7, "htm", AudienceNetworkActivity.WEBVIEW_MIME_TYPE);
        i = new e("HTML", 8, "html", AudienceNetworkActivity.WEBVIEW_MIME_TYPE);
        l = new e[]{a, b, c, d, e, f, g, h, i};
    }

    private e(String str, int i2, String str2, String str3) {
        super(str, i2);
        this.j = str2;
        this.k = str3;
    }

    public final String b() {
        return this.j;
    }

    public final String c() {
        return this.k;
    }
}
