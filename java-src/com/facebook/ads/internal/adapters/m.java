package com.facebook.ads.internal.adapters;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkNetworkBridge;
import com.safedk.android.utils.Logger;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class m extends b {
    private static final String c = null;
    private final com.facebook.ads.internal.w.e.a d;
    private final com.facebook.ads.internal.s.c e;
    private l f;
    private boolean g;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/adapters/m;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/adapters/m;-><clinit>()V");
            safedk_m_clinit_bd67e38526c6c6c2eedbc1dee9851588();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/adapters/m;-><clinit>()V");
        }
    }

    public m(Context context, com.facebook.ads.internal.s.c cVar, com.facebook.ads.internal.w.e.a aVar, com.facebook.ads.internal.x.a aVar2, c cVar2) {
        super(context, cVar2, aVar2);
        this.e = cVar;
        this.d = aVar;
    }

    static void safedk_m_clinit_bd67e38526c6c6c2eedbc1dee9851588() {
        c = m.class.getSimpleName();
    }

    public void a(l lVar) {
        this.f = lVar;
    }

    @Override // com.facebook.ads.internal.adapters.b
    protected void a(Map<String, String> map) {
        if (this.f == null || TextUtils.isEmpty(this.f.getClientToken())) {
            return;
        }
        this.e.a(this.f.getClientToken(), map);
    }

    public synchronized void b() {
        if (!this.g && this.f != null) {
            this.g = true;
            if (this.d != null && !TextUtils.isEmpty(this.f.d())) {
                this.d.post(new Runnable() { // from class: com.facebook.ads.internal.adapters.m.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (m.this.d.c()) {
                            Log.w(m.c, "Webview already destroyed, cannot activate");
                        } else {
                            FacebookAudienceNetworkNetworkBridge.webviewLoadUrl(m.this.d, "javascript:" + m.this.f.d());
                        }
                    }
                });
            }
        }
    }
}
