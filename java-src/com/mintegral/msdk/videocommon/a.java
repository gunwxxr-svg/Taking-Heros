package com.mintegral.msdk.videocommon;

import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.mtgjscommon.windvane.WindVaneWebView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: TemplateWebviewCache.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static ConcurrentHashMap<String, C0131a> a;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/videocommon/a;-><clinit>()V");
            safedk_a_clinit_1bf773a74fae7e19193192427eab3c3c();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/videocommon/a;-><clinit>()V");
        }
    }

    static void safedk_a_clinit_1bf773a74fae7e19193192427eab3c3c() {
        a = new ConcurrentHashMap<>();
    }

    /* JADX INFO: renamed from: com.mintegral.msdk.videocommon.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TemplateWebviewCache.java */
    /* JADX INFO: loaded from: classes4.dex */
    public static class C0131a {
        private WindVaneWebView a;
        private boolean b;

        public final WindVaneWebView a() {
            return this.a;
        }

        public final void a(WindVaneWebView windVaneWebView) {
            this.a = windVaneWebView;
        }

        public final boolean b() {
            return this.b;
        }

        public final void c() {
            this.b = true;
        }
    }

    public static C0131a a(CampaignEx campaignEx) {
        if (campaignEx == null || a == null || a.size() <= 0) {
            return null;
        }
        return a.get(campaignEx.getRequestIdNotice());
    }

    public static ConcurrentHashMap<String, C0131a> a() {
        return a;
    }

    public static void b(CampaignEx campaignEx) {
        if (campaignEx != null && a != null) {
            a.remove(campaignEx.getNoticeUrl());
        }
    }

    public static void b() {
        try {
            if (a != null) {
                a.clear();
            }
        } catch (Exception e) {
            MIntegralConstans.DEBUG = true;
            e.printStackTrace();
        }
    }

    public static void a(String str, C0131a c0131a) {
        try {
            if (a == null) {
                a = new ConcurrentHashMap<>();
            }
            a.put(str, c0131a);
        } catch (Exception e) {
            MIntegralConstans.DEBUG = true;
            e.printStackTrace();
        }
    }
}
