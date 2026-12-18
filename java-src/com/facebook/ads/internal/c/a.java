package com.facebook.ads.internal.c;

import android.content.Context;
import android.support.annotation.UiThread;
import android.util.Log;
import com.facebook.ads.AdSettings;
import com.facebook.ads.AudienceNetworkAds;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.google.android.gms.dynamite.ProviderConstants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@UiThread
public final class a {
    private static final HashMap<EnumC0044a, EnumC0044a> d = null;
    EnumC0044a a = EnumC0044a.a;
    private final b b;
    private final Context c;

    /* JADX INFO: renamed from: com.facebook.ads.internal.c.a$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/c/a$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/c/a$1;-><clinit>()V");
                safedk_a$1_clinit_a235e3b99cd74968c06bdaacf3d5f7af();
                startTimeStats.stopMeasure("Lcom/facebook/ads/internal/c/a$1;-><clinit>()V");
            }
        }

        static void safedk_a$1_clinit_a235e3b99cd74968c06bdaacf3d5f7af() {
            a = new int[AdSettings.IntegrationErrorMode.values().length];
            try {
                a[AdSettings.IntegrationErrorMode.INTEGRATION_ERROR_CRASH_DEBUG_MODE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[AdSettings.IntegrationErrorMode.INTEGRATION_ERROR_CALLBACK_MODE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: com.facebook.ads.internal.c.a$a, reason: collision with other inner class name */
    public static final class EnumC0044a {
        public static final EnumC0044a a = null;
        public static final EnumC0044a b = null;
        public static final EnumC0044a c = null;
        public static final EnumC0044a d = null;
        public static final EnumC0044a e = null;
        public static final EnumC0044a f = null;
        public static final EnumC0044a g = null;
        private static final /* synthetic */ EnumC0044a[] h = null;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/c/a$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/c/a$a;-><clinit>()V");
            safedk_a$a_clinit_fa85f078ab7c0870ee973c7d5060db2e();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/c/a$a;-><clinit>()V");
        }

        private EnumC0044a(String str, int i) {
            super(str, i);
        }

        static void safedk_a$a_clinit_fa85f078ab7c0870ee973c7d5060db2e() {
            a = new EnumC0044a("CREATED", 0);
            b = new EnumC0044a("LOADING", 1);
            c = new EnumC0044a("LOADED", 2);
            d = new EnumC0044a("SHOWING", 3);
            e = new EnumC0044a("SHOWN", 4);
            f = new EnumC0044a("DESTROYED", 5);
            g = new EnumC0044a("ERROR", 6);
            h = new EnumC0044a[]{a, b, c, d, e, f, g};
        }

        public static EnumC0044a valueOf(String str) {
            return (EnumC0044a) Enum.valueOf(EnumC0044a.class, str);
        }

        public static EnumC0044a[] values() {
            return (EnumC0044a[]) h.clone();
        }
    }

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/c/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/c/a;-><clinit>()V");
            safedk_a_clinit_c2387cd52b2b9bb37591afd4170e5177();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/c/a;-><clinit>()V");
        }
    }

    a(Context context, b bVar) {
        this.c = context;
        this.b = bVar;
    }

    static void safedk_a_clinit_c2387cd52b2b9bb37591afd4170e5177() {
        d = new HashMap<>();
        d.put(EnumC0044a.a, EnumC0044a.b);
        d.put(EnumC0044a.b, EnumC0044a.c);
        d.put(EnumC0044a.c, EnumC0044a.d);
        d.put(EnumC0044a.d, EnumC0044a.e);
        d.put(EnumC0044a.e, EnumC0044a.b);
        d.put(EnumC0044a.f, EnumC0044a.b);
        d.put(EnumC0044a.g, EnumC0044a.b);
    }

    public void a(EnumC0044a enumC0044a) {
        if (!com.facebook.ads.internal.r.a.ab(this.c)) {
            this.a = enumC0044a;
            return;
        }
        if (enumC0044a.equals(EnumC0044a.f) || enumC0044a.equals(EnumC0044a.g)) {
            this.a = enumC0044a;
            return;
        }
        if (!enumC0044a.equals(d.get(this.a))) {
            com.facebook.ads.internal.w.h.a.b(this.c, ProviderConstants.API_PATH, com.facebook.ads.internal.w.h.b.k, new Exception("Wrong internal transition form " + this.a + " to " + enumC0044a));
        }
        this.a = enumC0044a;
    }

    public boolean a(EnumC0044a enumC0044a, String str) {
        if (enumC0044a.equals(d.get(this.a))) {
            this.a = enumC0044a;
            return false;
        }
        if (!com.facebook.ads.internal.r.a.ab(this.c)) {
            return false;
        }
        AdSettings.IntegrationErrorMode integrationErrorModeA = com.facebook.ads.internal.b.e.a(this.c);
        String str2 = String.format(Locale.US, AdErrorType.INCORRECT_STATE_ERROR.getDefaultErrorMessage(), str, this.a);
        switch (AnonymousClass1.a[integrationErrorModeA.ordinal()]) {
            case 1:
                throw new IllegalStateException(str2 + ". You can change Integration Error mode by setting AdSettings.setIntegrationErrorMode()");
            case 2:
                this.b.d();
                this.b.a(10, AdErrorType.INCORRECT_STATE_ERROR, str2);
                Log.e(AudienceNetworkAds.TAG, str2);
                com.facebook.ads.internal.w.h.a.b(this.c, ProviderConstants.API_PATH, com.facebook.ads.internal.w.h.b.l, new Exception(str2));
                return true;
            default:
                Log.e(AudienceNetworkAds.TAG, str2);
                return true;
        }
    }
}
