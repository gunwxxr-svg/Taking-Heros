package com.facebook.ads.internal.b;

import android.content.Context;
import android.support.annotation.Nullable;
import android.support.v4.content.LocalBroadcastManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import com.facebook.ads.AdSettings;
import com.facebook.ads.AudienceNetworkAds;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.google.android.gms.dynamite.ProviderConstants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: com.facebook.ads.internal.b.e$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/b/e$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/b/e$1;-><clinit>()V");
                safedk_e$1_clinit_300b032537543b2443edff0b0c282e5a();
                startTimeStats.stopMeasure("Lcom/facebook/ads/internal/b/e$1;-><clinit>()V");
            }
        }

        static void safedk_e$1_clinit_300b032537543b2443edff0b0c282e5a() {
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

    public static AdSettings.IntegrationErrorMode a(Context context) {
        AdSettings.IntegrationErrorMode integrationErrorMode = (AdSettings.IntegrationErrorMode) AdInternalSettings.a.getSerializable("SRL_INTEGRATION_ERROR_MODE_KEY");
        if (integrationErrorMode == null) {
            integrationErrorMode = AdSettings.IntegrationErrorMode.INTEGRATION_ERROR_CRASH_DEBUG_MODE;
        }
        if (integrationErrorMode == AdSettings.IntegrationErrorMode.INTEGRATION_ERROR_CRASH_DEBUG_MODE) {
            return !((context.getApplicationInfo().flags & 2) != 0) ? AdSettings.IntegrationErrorMode.INTEGRATION_ERROR_CALLBACK_MODE : integrationErrorMode;
        }
        return integrationErrorMode;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Nullable
    public static com.facebook.ads.internal.protocol.a a(Context context, Integer... numArr) {
        boolean z = true;
        if (com.facebook.ads.internal.r.a.aa(context)) {
            return null;
        }
        AdSettings.IntegrationErrorMode integrationErrorModeA = a(context);
        String str = String.format(Locale.US, AdErrorType.MISSING_DEPENDENCIES_ERROR.getDefaultErrorMessage(), AudienceNetworkAds.TAG);
        switch (AnonymousClass1.a[integrationErrorModeA.ordinal()]) {
            case 1:
            case 2:
                for (Integer num : numArr) {
                    switch (num.intValue()) {
                        case 0:
                            try {
                                Class.forName(LocalBroadcastManager.class.getName());
                            } catch (Throwable th) {
                                Log.e(AudienceNetworkAds.TAG, "Dependency not found: android.support.v4.content.LocalBroadcastManager");
                                com.facebook.ads.internal.w.h.a.a(context, ProviderConstants.API_PATH, com.facebook.ads.internal.w.h.b.r, new Exception("Missing dependency class: android.support.v4.content.LocalBroadcastManager"));
                                z = false;
                            }
                            break;
                        case 1:
                            Class.forName(RecyclerView.class.getName());
                            break;
                    }
                }
                if (z) {
                    return null;
                }
                switch (AnonymousClass1.a[integrationErrorModeA.ordinal()]) {
                    case 1:
                        throw new RuntimeException(str + ". You can change Integration Error mode by setting AdSettings.setIntegrationErrorMode()");
                    case 2:
                        com.facebook.ads.internal.protocol.a aVarA = com.facebook.ads.internal.protocol.a.a(AdErrorType.MISSING_DEPENDENCIES_ERROR, str);
                        Log.e(AudienceNetworkAds.TAG, str);
                        com.facebook.ads.internal.w.h.a.a(context, ProviderConstants.API_PATH, com.facebook.ads.internal.w.h.b.r, new Exception(str));
                        return aVarA;
                    default:
                        return null;
                }
            default:
                Log.e(AudienceNetworkAds.TAG, str);
                return null;
        }
    }
}
