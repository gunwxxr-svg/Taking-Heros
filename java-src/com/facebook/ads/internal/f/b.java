package com.facebook.ads.internal.f;

import com.google.android.bee7.repackaged.exoplayer.hls.HlsMediaPlaylist;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.StatsReporter;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    private final List<String> a = new ArrayList();
    private final List<String> b = new ArrayList();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class a {
        public static final a a = null;
        public static final a b = null;
        public static final a c = null;
        private static final /* synthetic */ a[] e = null;
        private final String d;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/f/b$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/f/b$a;-><clinit>()V");
            safedk_b$a_clinit_c4300a5b8c59e9b560f785110865bec3();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/f/b$a;-><clinit>()V");
        }

        private a(String str, int i, String str2) {
            super(str, i);
            this.d = str2;
        }

        static void safedk_b$a_clinit_c4300a5b8c59e9b560f785110865bec3() {
            a = new a("REPORT", 0, StatsReporter.k);
            b = new a("HIDE", 1, "hide");
            c = new a(HlsMediaPlaylist.ENCRYPTION_METHOD_NONE, 2, "none");
            e = new a[]{a, b, c};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) e.clone();
        }

        String a() {
            return this.d;
        }
    }

    public void a() {
        this.a.add("start");
    }

    public void a(int i) {
        this.b.add(String.valueOf(i));
    }

    public void a(a aVar) {
        this.a.add(aVar.a() + "_end");
    }

    public void a(a aVar, int i) {
        this.a.add(aVar.a() + "_" + i);
    }

    public void b() {
        this.a.add("why_am_i_seeing_this");
    }

    public void c() {
        this.a.add("manage_ad_preferences");
    }

    public Map<String, String> d() {
        HashMap map = new HashMap();
        map.put("user_journey", new JSONArray((Collection) this.a).toString());
        map.put("options_selected", new JSONArray((Collection) this.b).toString());
        return map;
    }

    public boolean e() {
        return (this.a.isEmpty() && this.b.isEmpty()) ? false : true;
    }

    public void f() {
        this.a.clear();
        this.b.clear();
    }
}
