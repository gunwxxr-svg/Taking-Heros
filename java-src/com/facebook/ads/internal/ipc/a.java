package com.facebook.ads.internal.ipc;

import android.content.Context;
import android.os.Message;
import android.support.v4.view.PointerIconCompat;
import com.facebook.ads.AdError;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.RewardData;
import com.facebook.ads.internal.c.c;
import com.facebook.ads.internal.c.d;
import com.facebook.ads.internal.c.e;
import com.facebook.ads.internal.c.g;
import com.facebook.ads.internal.c.j;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.facebook.ads.internal.w.h.b;
import com.google.android.gms.dynamite.ProviderConstants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.Serializable;
import java.util.EnumSet;

/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static final String a = null;
    private final Context b;
    private final com.facebook.ads.internal.e.a c = com.facebook.ads.internal.e.a.a();

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/ipc/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/ipc/a;-><clinit>()V");
            safedk_a_clinit_2d4dc5a4a341edeee611b2c41c191fcb();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/ipc/a;-><clinit>()V");
        }
    }

    a(Context context) {
        this.b = context;
    }

    static void safedk_a_clinit_2d4dc5a4a341edeee611b2c41c191fcb() {
        a = a.class.getSimpleName();
    }

    public boolean a(Message message) {
        String string = message.getData().getString("STR_AD_ID_KEY");
        switch (message.what) {
            case PointerIconCompat.TYPE_ALIAS /* 1010 */:
                String string2 = message.getData().getString("STR_PLACEMENT_KEY");
                String string3 = message.getData().getString("STR_BID_PAYLOAD_KEY");
                EnumSet<CacheFlag> enumSet = (EnumSet) message.getData().getSerializable("SRL_INT_CACHE_FLAGS_KEY");
                String string4 = message.getData().getString("STR_EXTRA_HINTS_KEY");
                AdInternalSettings.a = message.getData().getBundle("BUNDLE_SETTINGS_KEY");
                g gVar = new g(this.b, null, string2);
                gVar.d = string4;
                gVar.f = string3;
                gVar.e = enumSet;
                com.facebook.ads.internal.e.a.C0045a c0045aE = com.facebook.ads.internal.e.a.a().e(string);
                if (c0045aE != null) {
                    if (c0045aE.c == null) {
                        d dVar = new d(gVar, this.c, string);
                        dVar.a(gVar.e, gVar.f);
                        c0045aE.c = dVar;
                    } else if (c0045aE.c instanceof d) {
                        ((d) c0045aE.c).a(gVar.e, gVar.f);
                    }
                    this.c.a(PointerIconCompat.TYPE_VERTICAL_DOUBLE_ARROW, string);
                } else {
                    com.facebook.ads.internal.w.h.a.b(this.b, ProviderConstants.API_PATH, b.m, new Exception("Missing ad: " + string));
                }
                return true;
            case PointerIconCompat.TYPE_COPY /* 1011 */:
                c cVarA = com.facebook.ads.internal.e.a.a().a(string);
                if (cVarA == null || !(cVarA instanceof d)) {
                    com.facebook.ads.internal.w.h.a.b(this.b, ProviderConstants.API_PATH, b.m, new Exception("Missing bundle for message: " + message));
                } else {
                    ((d) cVarA).e();
                    this.c.a(PointerIconCompat.TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW, string);
                }
                return true;
            case PointerIconCompat.TYPE_NO_DROP /* 1012 */:
                com.facebook.ads.internal.e.a.a().b(string);
                this.c.a(PointerIconCompat.TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW, string);
                return true;
            case 2000:
                String string5 = message.getData().getString("STR_PLACEMENT_KEY");
                String string6 = message.getData().getString("STR_BID_PAYLOAD_KEY");
                Boolean boolValueOf = Boolean.valueOf(message.getData().getBoolean("BOOL_RV_FAIL_ON_CACHE_FAILURE_KEY"));
                String string7 = message.getData().getString("STR_EXTRA_HINTS_KEY");
                AdInternalSettings.a = message.getData().getBundle("BUNDLE_SETTINGS_KEY");
                j jVar = new j(this.b, string5, null);
                jVar.d = string7;
                jVar.f = string6;
                jVar.g = boolValueOf.booleanValue();
                Serializable serializable = message.getData().getSerializable("SRL_RV_REWARD_DATA_KEY");
                if (serializable instanceof RewardData) {
                    jVar.e = (RewardData) serializable;
                }
                com.facebook.ads.internal.e.a.C0045a c0045aE2 = com.facebook.ads.internal.e.a.a().e(string);
                if (c0045aE2 != null) {
                    if (c0045aE2.c == null) {
                        e eVar = new e(jVar, this.c, string);
                        eVar.a(jVar.f, jVar.g);
                        c0045aE2.c = eVar;
                    } else if (c0045aE2.c instanceof e) {
                        ((e) c0045aE2.c).a(jVar.f, jVar.g);
                    }
                    this.c.a(2010, string);
                } else {
                    com.facebook.ads.internal.w.h.a.b(this.b, ProviderConstants.API_PATH, b.m, new Exception("Missing ad: " + string));
                }
                return true;
            case 2001:
                c cVarA2 = com.facebook.ads.internal.e.a.a().a(string);
                if (cVarA2 == null || !(cVarA2 instanceof e)) {
                    com.facebook.ads.internal.w.h.a.b(this.b, ProviderConstants.API_PATH, b.m, new Exception("Missing ad: " + string));
                } else {
                    ((e) cVarA2).a(message.getData().getInt("INT_RV_APP_ORIENTATION_KEY", 0));
                    this.c.a(2011, string);
                }
                return true;
            case 2002:
                com.facebook.ads.internal.e.a.a().b(string);
                this.c.a(2012, string);
                return true;
            case AdError.INTERNAL_ERROR_2003 /* 2003 */:
                c cVarA3 = com.facebook.ads.internal.e.a.a().a(string);
                if (cVarA3 == null || !(cVarA3 instanceof e)) {
                    com.facebook.ads.internal.w.h.a.b(this.b, ProviderConstants.API_PATH, b.m, new Exception("Missing ad: " + string));
                } else {
                    e eVar2 = (e) cVarA3;
                    Serializable serializable2 = message.getData().getSerializable("SRL_RV_REWARD_DATA_KEY");
                    if (serializable2 instanceof RewardData) {
                        eVar2.a((RewardData) serializable2);
                    }
                }
                return true;
            default:
                return false;
        }
    }
}
