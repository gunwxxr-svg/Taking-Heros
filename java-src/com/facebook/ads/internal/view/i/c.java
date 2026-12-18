package com.facebook.ads.internal.view.i;

import android.content.Context;
import android.graphics.Rect;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.support.annotation.Nullable;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import com.facebook.ads.internal.w.b.r;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class c implements r<Bundle> {
    private final String a;
    private boolean b;
    private final Context c;
    private final com.facebook.ads.internal.s.c d;
    private final a e;
    private final com.facebook.ads.internal.d.a f;
    private int g;
    private int h;

    @Nullable
    private String i;

    @Nullable
    private String j;
    private final e k;

    @Nullable
    private final Map<String, String> l;

    public interface a {
        int getCurrentPositionInMillis();

        boolean getGlobalVisibleRect(Rect rect);

        long getInitialBufferTime();

        int getMeasuredHeight();

        int getMeasuredWidth();

        com.facebook.ads.internal.view.i.a.a getVideoStartReason();

        @Nullable
        View getView();

        float getVolume();

        boolean h();

        boolean i();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    protected static final class b {
        public static final b a = null;
        public static final b b = null;
        public static final b c = null;
        public static final b d = null;
        public static final b e = null;
        public static final b f = null;
        public static final b g = null;
        public static final b h = null;
        public static final b i = null;
        private static final /* synthetic */ b[] k = null;
        public final int j;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c$b;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c$b;-><clinit>()V");
            safedk_c$b_clinit_8152f6957a37450f137e0281e010030a();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c$b;-><clinit>()V");
        }

        private b(String str, int i2, int i3) {
            super(str, i2);
            this.j = i3;
        }

        static void safedk_c$b_clinit_8152f6957a37450f137e0281e010030a() {
            a = new b("PLAY", 0, 0);
            b = new b("SKIP", 1, 1);
            c = new b("TIME", 2, 2);
            d = new b("MRC", 3, 3);
            e = new b("PAUSE", 4, 4);
            f = new b("RESUME", 5, 5);
            g = new b("MUTE", 6, 6);
            h = new b("UNMUTE", 7, 7);
            i = new b("VIEWABLE_IMPRESSION", 8, 10);
            k = new b[]{a, b, c, d, e, f, g, h, i};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) k.clone();
        }
    }

    public c(Context context, com.facebook.ads.internal.s.c cVar, a aVar, List<com.facebook.ads.internal.d.b> list, String str) {
        this(context, cVar, aVar, list, str, null);
    }

    public c(Context context, com.facebook.ads.internal.s.c cVar, a aVar, List<com.facebook.ads.internal.d.b> list, String str, @Nullable Bundle bundle) {
        this(context, cVar, aVar, list, str, bundle, null);
    }

    public c(Context context, com.facebook.ads.internal.s.c cVar, a aVar, List<com.facebook.ads.internal.d.b> list, String str, @Nullable Bundle bundle, @Nullable Map<String, String> map) {
        this.b = true;
        this.g = 0;
        this.h = 0;
        this.i = null;
        this.j = null;
        this.c = context;
        this.d = cVar;
        this.e = aVar;
        this.a = str;
        this.l = map;
        list.add(new com.facebook.ads.internal.d.b(0.5d, -1.0d, 2.0d, true) { // from class: com.facebook.ads.internal.view.i.c.1
            @Override // com.facebook.ads.internal.d.b
            protected void a(boolean z, boolean z2, com.facebook.ads.internal.d.c cVar2) {
                if (z2) {
                    c.this.d.e(c.this.a, c.this.a(b.d));
                }
            }
        });
        list.add(new com.facebook.ads.internal.d.b(1.0E-7d, -1.0d, 0.001d, false) { // from class: com.facebook.ads.internal.view.i.c.2
            @Override // com.facebook.ads.internal.d.b
            protected void a(boolean z, boolean z2, com.facebook.ads.internal.d.c cVar2) {
                if (z2) {
                    c.this.d.e(c.this.a, c.this.a(b.i));
                }
            }
        });
        if (bundle != null) {
            this.f = new com.facebook.ads.internal.d.a(aVar.getView(), list, bundle.getBundle("adQualityManager"));
            this.g = bundle.getInt("lastProgressTimeMS");
            this.h = bundle.getInt("lastBoundaryTimeMS");
        } else {
            this.f = new com.facebook.ads.internal.d.a(aVar.getView(), list);
        }
        this.k = new e(new Handler(), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> a(b bVar) {
        return a(bVar, this.e.getCurrentPositionInMillis());
    }

    private Map<String, String> a(b bVar, int i) {
        HashMap map = new HashMap();
        boolean z = this.e.getVideoStartReason() == com.facebook.ads.internal.view.i.a.a.c;
        boolean z2 = this.e.i() ? false : true;
        map.put("autoplay", z ? "1" : "0");
        map.put("inline", z2 ? "1" : "0");
        map.put("exoplayer", String.valueOf(this.e.h()));
        map.put("prep", Long.toString(this.e.getInitialBufferTime()));
        com.facebook.ads.internal.d.c cVarC = this.f.c();
        com.facebook.ads.internal.d.c.a aVarC = cVarC.c();
        map.put("vwa", String.valueOf(aVarC.d()));
        map.put("vwm", String.valueOf(aVarC.c()));
        map.put("vwmax", String.valueOf(aVarC.e()));
        map.put("vtime_ms", String.valueOf(aVarC.g() * 1000.0d));
        map.put("mcvt_ms", String.valueOf(aVarC.h() * 1000.0d));
        if (this.i != null) {
            map.put("vw_d", this.i);
        }
        if (this.j != null) {
            map.put("vw_rsn", this.j);
        }
        com.facebook.ads.internal.d.c.a aVarD = cVarC.d();
        map.put("vla", String.valueOf(aVarD.d()));
        map.put("vlm", String.valueOf(aVarD.c()));
        map.put("vlmax", String.valueOf(aVarD.e()));
        map.put("atime_ms", String.valueOf(aVarD.g() * 1000.0d));
        map.put("mcat_ms", String.valueOf(aVarD.h() * 1000.0d));
        map.put("ptime", String.valueOf(this.h / 1000.0f));
        map.put("time", String.valueOf(i / 1000.0f));
        Rect rect = new Rect();
        this.e.getGlobalVisibleRect(rect);
        map.put("pt", String.valueOf(rect.top));
        map.put("pl", String.valueOf(rect.left));
        map.put("ph", String.valueOf(this.e.getMeasuredHeight()));
        map.put("pw", String.valueOf(this.e.getMeasuredWidth()));
        WindowManager windowManager = (WindowManager) this.c.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        map.put("vph", String.valueOf(displayMetrics.heightPixels));
        map.put("vpw", String.valueOf(displayMetrics.widthPixels));
        if (this.l != null) {
            map.putAll(this.l);
        }
        map.put("action", String.valueOf(bVar.j));
        return map;
    }

    void a(int i) {
        a(i, false, false);
    }

    void a(int i, int i2) {
        a(i, true, false);
        this.h = i2;
        this.g = i2;
        this.f.a();
        this.f.b();
    }

    void a(int i, boolean z, boolean z2) {
        if (i <= 0.0d || i < this.g) {
            return;
        }
        if (i > this.g) {
            this.f.a((i - this.g) / 1000.0f, d());
            this.g = i;
            if (z2 || i - this.h >= 5000) {
                this.d.e(this.a, a(b.c, i));
                this.h = this.g;
                this.f.a();
                return;
            }
        }
        if (z) {
            this.d.e(this.a, a(b.c, i));
        }
    }

    public void b() {
        this.c.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this.k);
    }

    public void b(int i) {
        a(i, true, false);
        this.h = 0;
        this.g = 0;
        this.f.a();
        this.f.b();
    }

    public void c() {
        this.c.getContentResolver().unregisterContentObserver(this.k);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    protected float d() {
        float f;
        AudioManager audioManager = (AudioManager) this.c.getSystemService("audio");
        if (audioManager != null) {
            int streamVolume = audioManager.getStreamVolume(3);
            int streamMaxVolume = audioManager.getStreamMaxVolume(3);
            if (streamMaxVolume > 0) {
                f = (streamVolume * 1.0f) / streamMaxVolume;
            } else {
                f = 0.0f;
            }
        } else {
            f = 0.0f;
        }
        return f * this.e.getVolume();
    }

    void e() {
        if (d() < 0.05d) {
            if (this.b) {
                this.d.e(this.a, a(b.g));
                this.b = false;
                return;
            }
            return;
        }
        if (this.b) {
            return;
        }
        this.d.e(this.a, a(b.h));
        this.b = true;
    }

    void f() {
        this.d.e(this.a, a(b.b));
    }

    @Override // com.facebook.ads.internal.w.b.r
    public Bundle g() {
        a(j(), j());
        Bundle bundle = new Bundle();
        bundle.putInt("lastProgressTimeMS", this.g);
        bundle.putInt("lastBoundaryTimeMS", this.h);
        bundle.putBundle("adQualityManager", this.f.g());
        return bundle;
    }

    void h() {
        this.d.e(this.a, a(b.e));
    }

    void i() {
        this.d.e(this.a, a(b.f));
    }

    public int j() {
        return this.g;
    }
}
