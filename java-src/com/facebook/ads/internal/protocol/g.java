package com.facebook.ads.internal.protocol;

import android.content.Context;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.google.android.bee7.repackaged.exoplayer.hls.HlsMediaPlaylist;
import com.google.android.gms.dynamite.ProviderConstants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class g {
    private final a a;

    @Nullable
    private final Long b;

    @Nullable
    private final String c;

    @Nullable
    private final String d;

    /* JADX INFO: renamed from: com.facebook.ads.internal.protocol.g$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/protocol/g$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/protocol/g$1;-><clinit>()V");
                safedk_g$1_clinit_2d246da3c1523822bf71d8ad6205bc0e();
                startTimeStats.stopMeasure("Lcom/facebook/ads/internal/protocol/g$1;-><clinit>()V");
            }
        }

        static void safedk_g$1_clinit_2d246da3c1523822bf71d8ad6205bc0e() {
            a = new int[a.values().length];
            try {
                a[a.a.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[a.b.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes5.dex */
    private static final class a {
        public static final a a = null;
        public static final a b = null;
        public static final a c = null;
        private static final /* synthetic */ a[] d = null;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/protocol/g$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/protocol/g$a;-><clinit>()V");
            safedk_g$a_clinit_e16cce6637b643b5f41829d066f0c792();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/protocol/g$a;-><clinit>()V");
        }

        private a(String str, int i) {
            super(str, i);
        }

        static void safedk_g$a_clinit_e16cce6637b643b5f41829d066f0c792() {
            a = new a(SchemaSymbols.ATTVAL_ID, 0);
            b = new a("CREATIVE", 1);
            c = new a(HlsMediaPlaylist.ENCRYPTION_METHOD_NONE, 2);
            d = new a[]{a, b, c};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) d.clone();
        }
    }

    public g(Context context, String str, String str2, e eVar) throws b {
        if (TextUtils.isEmpty(str)) {
            this.a = a.c;
            this.b = null;
            this.d = null;
            this.c = null;
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            switch (AnonymousClass1.a[a.valueOf(jSONObject.getString("type").toUpperCase()).ordinal()]) {
                case 1:
                    this.a = a.a;
                    this.b = Long.valueOf(jSONObject.getString("bid_id"));
                    this.d = jSONObject.getString("device_id");
                    this.c = null;
                    break;
                case 2:
                    this.a = a.b;
                    this.b = Long.valueOf(jSONObject.getString("bid_id"));
                    this.d = jSONObject.getString("device_id");
                    this.c = new JSONObject(jSONObject.getString("payload")).toString();
                    break;
                default:
                    throw new b(AdErrorType.BID_PAYLOAD_ERROR, "Unsupported BidPayload type " + jSONObject.getString("type"));
            }
            if (!jSONObject.getString(com.safedk.android.utils.d.g).equals("5.1.0")) {
                throw new b(AdErrorType.BID_IMPRESSION_MISMATCH, String.format(Locale.US, "Bid %d for SDK version %s being used on SDK version %s", this.b, jSONObject.getString(com.safedk.android.utils.d.g), "5.1.0"));
            }
            if (!jSONObject.getString("resolved_placement_id").equals(str2)) {
                throw new b(AdErrorType.BID_IMPRESSION_MISMATCH, String.format(Locale.US, "Bid %d for placement %s being used on placement %s", this.b, jSONObject.getString("resolved_placement_id"), str2));
            }
            HashSet hashSet = new HashSet(Arrays.asList(Integer.valueOf(e.g.a()), Integer.valueOf(e.h.a()), Integer.valueOf(e.i.a()), Integer.valueOf(e.f.a())));
            if (jSONObject.getInt("template") != eVar.a()) {
                if (!hashSet.contains(Integer.valueOf(jSONObject.getInt("template"))) || !hashSet.contains(Integer.valueOf(eVar.a()))) {
                    throw new b(AdErrorType.BID_IMPRESSION_MISMATCH, String.format(Locale.US, "Bid %d for template %s being used on template %s", this.b, Integer.valueOf(jSONObject.getInt("template")), eVar));
                }
            }
        } catch (JSONException e) {
            com.facebook.ads.internal.w.h.a.b(context, ProviderConstants.API_PATH, com.facebook.ads.internal.w.h.b.d, e);
            throw new b(AdErrorType.BID_PAYLOAD_ERROR, "Invalid BidPayload", e);
        }
    }

    public void a(String str) throws b {
        if (!this.d.equals(str)) {
            throw new b(AdErrorType.BID_IMPRESSION_MISMATCH, String.format(Locale.US, "Bid %d for IDFA %s being used on IDFA %s", this.b, this.d, str));
        }
    }

    public boolean a() {
        return this.a == a.b;
    }

    @Nullable
    public String b() {
        return this.c;
    }

    public boolean c() {
        return this.a != a.c;
    }

    @Nullable
    public String d() {
        if (this.b == null) {
            return null;
        }
        return this.b.toString();
    }
}
