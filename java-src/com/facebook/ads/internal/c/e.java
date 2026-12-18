package com.facebook.ads.internal.c;

import android.util.Log;
import com.facebook.ads.AdError;
import com.facebook.ads.RewardData;
import com.facebook.ads.S2SRewardedVideoAdExtendedListener;
import com.facebook.ads.internal.adapters.AdAdapter;
import com.facebook.ads.internal.adapters.s;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.google.android.gms.dynamite.ProviderConstants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class e implements c {
    private static final String a = null;
    private final j b;
    private com.facebook.ads.internal.b.h c;
    private boolean d = false;
    private final S2SRewardedVideoAdExtendedListener e;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/c/e;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/c/e;-><clinit>()V");
            safedk_e_clinit_5a06d421d2a3c18b67d2c7c971ef4d6b();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/c/e;-><clinit>()V");
        }
    }

    public e(j jVar, com.facebook.ads.internal.c.a.c cVar, String str) {
        this.b = jVar;
        this.e = new com.facebook.ads.internal.c.a.d(str, cVar, this, jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        if (this.c != null) {
            this.c.a(new com.facebook.ads.internal.adapters.a() { // from class: com.facebook.ads.internal.c.e.2
            });
            this.c.a(z);
            this.c = null;
        }
    }

    static void safedk_e_clinit_5a06d421d2a3c18b67d2c7c971ef4d6b() {
        a = e.class.getSimpleName();
    }

    @Override // com.facebook.ads.internal.c.c
    public void a() {
        a(true);
    }

    public void a(RewardData rewardData) {
        this.b.e = rewardData;
        if (this.d) {
            this.c.a(rewardData);
        }
    }

    public void a(String str, boolean z) {
        try {
            if (!this.d && this.c != null) {
                Log.w(a, "An ad load is already in progress. You should wait for adLoaded() to be called");
            }
            a(false);
            this.d = false;
            com.facebook.ads.internal.b.a aVar = new com.facebook.ads.internal.b.a(this.b.b, com.facebook.ads.internal.protocol.e.m, AdPlacementType.REWARDED_VIDEO, com.facebook.ads.internal.protocol.d.b, 1);
            aVar.a(z);
            aVar.a(this.b.d);
            this.c = new com.facebook.ads.internal.b.h(this.b.a, aVar);
            this.c.a(new com.facebook.ads.internal.adapters.a() { // from class: com.facebook.ads.internal.c.e.1
                @Override // com.facebook.ads.internal.adapters.a
                public void a() {
                    e.this.e.onAdClicked(e.this.b.a());
                }

                @Override // com.facebook.ads.internal.adapters.a
                public void a(AdAdapter adAdapter) {
                    s sVar = (s) adAdapter;
                    if (e.this.b.e != null) {
                        sVar.a(e.this.b.e);
                    }
                    e.this.b.h = sVar.a();
                    e.this.d = true;
                    e.this.e.onAdLoaded(e.this.b.a());
                }

                @Override // com.facebook.ads.internal.adapters.a
                public void a(com.facebook.ads.internal.protocol.a aVar2) {
                    e.this.a(true);
                    e.this.e.onError(e.this.b.a(), AdError.getAdErrorFromWrapper(aVar2));
                }

                @Override // com.facebook.ads.internal.adapters.a
                public void b() {
                    e.this.e.onLoggingImpression(e.this.b.a());
                }

                @Override // com.facebook.ads.internal.adapters.a
                public void g() {
                    e.this.e.onRewardedVideoCompleted();
                }

                @Override // com.facebook.ads.internal.adapters.a
                public void h() {
                    e.this.e.onRewardedVideoClosed();
                }

                @Override // com.facebook.ads.internal.adapters.a
                public void i() {
                    e.this.e.onRewardServerFailed();
                }

                @Override // com.facebook.ads.internal.adapters.a
                public void j() {
                    e.this.e.onRewardServerSuccess();
                }

                @Override // com.facebook.ads.internal.adapters.a
                public void k() {
                    e.this.e.onRewardedVideoActivityDestroyed();
                }
            });
            this.c.b(str);
        } catch (Exception e) {
            Log.e(a, "Error loading rewarded video ad", e);
            com.facebook.ads.internal.w.h.a.b(this.b.a, ProviderConstants.API_PATH, com.facebook.ads.internal.w.h.b.i, e);
            this.e.onError(this.b.a(), AdError.internalError(AdError.INTERNAL_ERROR_2004));
        }
    }

    public boolean a(int i) {
        if (!this.d) {
            this.e.onError(this.b.a(), AdError.SHOW_CALLED_BEFORE_LOAD_ERROR);
            return false;
        }
        if (this.c == null) {
            this.d = false;
            return false;
        }
        this.c.h.a(i);
        this.c.e();
        this.d = false;
        return true;
    }

    public long b() {
        if (this.c != null) {
            return this.c.h();
        }
        return -1L;
    }

    public boolean c() {
        return this.c == null || this.c.g();
    }

    public boolean d() {
        return this.d;
    }
}
