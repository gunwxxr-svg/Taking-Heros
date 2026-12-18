package com.facebook.ads.internal.w.b;

import android.os.Handler;
import android.support.annotation.Nullable;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.google.android.bee7.repackaged.exoplayer.C;
import com.google.android.gms.stats.netstats.NetstatsParserPatterns;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class t implements View.OnSystemUiVisibilityChangeListener {
    private final View a;
    private int b;

    @Nullable
    private Window c;
    private a d = a.a;
    private final Runnable e = new Runnable() { // from class: com.facebook.ads.internal.w.b.t.1
        @Override // java.lang.Runnable
        public void run() {
            t.this.a(false);
        }
    };

    /* JADX INFO: renamed from: com.facebook.ads.internal.w.b.t$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/b/t$2;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/w/b/t$2;-><clinit>()V");
                safedk_t$2_clinit_96576f48226d881c44e4a1baeaf08b7a();
                startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/b/t$2;-><clinit>()V");
            }
        }

        static void safedk_t$2_clinit_96576f48226d881c44e4a1baeaf08b7a() {
            a = new int[a.values().length];
            try {
                a[a.b.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class a {
        public static final a a = null;
        public static final a b = null;
        private static final /* synthetic */ a[] c = null;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/b/t$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/w/b/t$a;-><clinit>()V");
            safedk_t$a_clinit_de5581bcfcff89533dfbd9888734311c();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/b/t$a;-><clinit>()V");
        }

        private a(String str, int i) {
            super(str, i);
        }

        static void safedk_t$a_clinit_de5581bcfcff89533dfbd9888734311c() {
            a = new a(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0);
            b = new a("FULL_SCREEN", 1);
            c = new a[]{a, b};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) c.clone();
        }
    }

    public t(View view) {
        this.a = view;
        this.a.setOnSystemUiVisibilityChangeListener(this);
    }

    private void a(int i, boolean z) {
        if (this.c == null) {
            return;
        }
        WindowManager.LayoutParams attributes = this.c.getAttributes();
        if (z) {
            attributes.flags |= i;
        } else {
            attributes.flags &= i ^ (-1);
        }
        this.c.setAttributes(attributes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        if (a.a.equals(this.d)) {
            return;
        }
        int i = z ? 3840 : 3847;
        Handler handler = this.a.getHandler();
        if (handler != null && z) {
            handler.removeCallbacks(this.e);
            handler.postDelayed(this.e, 2000L);
        }
        this.a.setSystemUiVisibility(i);
    }

    public void a() {
        this.c = null;
    }

    public void a(Window window) {
        this.c = window;
    }

    public void a(a aVar) {
        this.d = aVar;
        switch (AnonymousClass2.a[this.d.ordinal()]) {
            case 1:
                a(67108864, true);
                a(C.SAMPLE_FLAG_DECODE_ONLY, true);
                a(false);
                break;
            default:
                a(67108864, false);
                a(C.SAMPLE_FLAG_DECODE_ONLY, false);
                this.a.setSystemUiVisibility(0);
                break;
        }
    }

    @Override // android.view.View.OnSystemUiVisibilityChangeListener
    public void onSystemUiVisibilityChange(int i) {
        int i2 = this.b ^ i;
        this.b = i;
        if ((i2 & 2) == 0 || (i & 2) != 0) {
            return;
        }
        a(true);
    }
}
