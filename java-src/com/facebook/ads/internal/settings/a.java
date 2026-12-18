package com.facebook.ads.internal.settings;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: com.facebook.ads.internal.settings.a$a, reason: collision with other inner class name */
    public static final class EnumC0051a {
        public static final EnumC0051a a = null;
        public static final EnumC0051a b = null;
        public static final EnumC0051a c = null;
        public static final EnumC0051a d = null;
        public static final EnumC0051a e = null;
        public static final EnumC0051a f = null;
        public static final EnumC0051a g = null;
        public static final EnumC0051a h = null;
        public static final EnumC0051a i = null;
        public static final EnumC0051a j = null;
        public static final EnumC0051a k = null;
        private static final /* synthetic */ EnumC0051a[] l = null;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/settings/a$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/settings/a$a;-><clinit>()V");
            safedk_a$a_clinit_e668b432472789c3a33c67b7d4def996();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/settings/a$a;-><clinit>()V");
        }

        private EnumC0051a(String str, int i2) {
            super(str, i2);
        }

        static void safedk_a$a_clinit_e668b432472789c3a33c67b7d4def996() {
            a = new EnumC0051a("INTERSTITIAL_WEB_VIEW", 0);
            b = new EnumC0051a("INTERSTITIAL_OLD_NATIVE_VIDEO", 1);
            c = new EnumC0051a("INTERSTITIAL_NATIVE_VIDEO", 2);
            d = new EnumC0051a("INTERSTITIAL_NATIVE_IMAGE", 3);
            e = new EnumC0051a("INTERSTITIAL_NATIVE_CAROUSEL", 4);
            f = new EnumC0051a("INTERSTITIAL_NATIVE_PLAYABLE", 5);
            g = new EnumC0051a("FULL_SCREEN_VIDEO", 6);
            h = new EnumC0051a("REWARDED_VIDEO", 7);
            i = new EnumC0051a("REWARDED_PLAYABLE", 8);
            j = new EnumC0051a("REWARDED_VIDEO_CHOOSE_YOUR_OWN_AD", 9);
            k = new EnumC0051a("BROWSER", 10);
            l = new EnumC0051a[]{a, b, c, d, e, f, g, h, i, j, k};
        }

        public static EnumC0051a valueOf(String str) {
            return (EnumC0051a) Enum.valueOf(EnumC0051a.class, str);
        }

        public static EnumC0051a[] values() {
            return (EnumC0051a[]) l.clone();
        }
    }
}
