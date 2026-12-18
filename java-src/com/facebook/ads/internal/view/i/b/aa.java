package com.facebook.ads.internal.view.i.b;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class aa {
    public static final aa a = null;
    public static final aa b = null;
    public static final aa c = null;
    public static final aa d = null;
    public static final aa e = null;
    public static final aa f = null;
    public static final aa g = null;
    public static final aa h = null;
    public static final aa i = null;
    public static final aa j = null;
    public static final aa k = null;
    private static final /* synthetic */ aa[] m = null;
    private String l;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/b/aa;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/b/aa;-><clinit>()V");
        safedk_aa_clinit_f262243d8c538aae5579da9d7f25227e();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/b/aa;-><clinit>()V");
    }

    private aa(String str, int i2, String str2) {
        super(str, i2);
        this.l = str2;
    }

    static void safedk_aa_clinit_f262243d8c538aae5579da9d7f25227e() {
        a = new aa("REWARDED_VIDEO_COMPLETE", 0, "com.facebook.ads.rewarded_video.completed");
        b = new aa("REWARDED_VIDEO_COMPLETE_WITHOUT_REWARD", 1, "com.facebook.ads.rewarded_video.completed.without.reward");
        c = new aa("REWARDED_VIDEO_END_ACTIVITY", 2, "com.facebook.ads.rewarded_video.end_activity");
        d = new aa("REWARDED_VIDEO_ERROR", 3, "com.facebook.ads.rewarded_video.error");
        e = new aa("REWARDED_VIDEO_AD_CLICK", 4, "com.facebook.ads.rewarded_video.ad_click");
        f = new aa("REWARDED_VIDEO_IMPRESSION", 5, "com.facebook.ads.rewarded_video.ad_impression");
        g = new aa("REWARDED_VIDEO_CLOSED", 6, "com.facebook.ads.rewarded_video.closed");
        h = new aa("REWARD_SERVER_SUCCESS", 7, "com.facebook.ads.rewarded_video.server_reward_success");
        i = new aa("REWARD_SERVER_FAILED", 8, "com.facebook.ads.rewarded_video.server_reward_failed");
        j = new aa("REWARDED_VIDEO_ACTIVITY_DESTROYED", 9, "com.facebook.ads.rewarded_video.activity_destroyed");
        k = new aa("REWARDED_VIDEO_CHOOSE_YOUR_OWN_AD", 10, "com.facebook.ads.rewarded_video.choose_your_own_ad");
        m = new aa[]{a, b, c, d, e, f, g, h, i, j, k};
    }

    public static aa valueOf(String str) {
        return (aa) Enum.valueOf(aa.class, str);
    }

    public static aa[] values() {
        return (aa[]) m.clone();
    }

    public String a() {
        return this.l;
    }

    public String a(String str) {
        return this.l + ":" + str;
    }
}
