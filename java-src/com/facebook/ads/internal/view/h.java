package com.facebook.ads.internal.view;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.RelativeLayout;
import com.facebook.ads.AudienceNetworkActivity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkNetworkBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class h implements a {
    private static final String a = null;
    private final a.InterfaceC0055a b;
    private final com.facebook.ads.internal.view.c.a c;
    private final com.facebook.ads.internal.view.c.a.b d;
    private final com.facebook.ads.internal.adapters.m e;
    private final com.facebook.ads.internal.s.c f;
    private com.facebook.ads.internal.adapters.l g;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/h;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/h;-><clinit>()V");
            safedk_h_clinit_ab447dfe039a12a1004732d4ef376b2d();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/h;-><clinit>()V");
        }
    }

    public h(final AudienceNetworkActivity audienceNetworkActivity, final com.facebook.ads.internal.s.c cVar, a.InterfaceC0055a interfaceC0055a) {
        this.b = interfaceC0055a;
        this.f = cVar;
        this.d = new com.facebook.ads.internal.view.c.a.c() { // from class: com.facebook.ads.internal.view.h.1
            private long d = 0;

            @Override // com.facebook.ads.internal.view.c.a.c, com.facebook.ads.internal.view.c.a.b
            public void a() {
                h.this.e.b();
            }

            @Override // com.facebook.ads.internal.view.c.a.c, com.facebook.ads.internal.view.c.a.b
            public void a(String str, Map<String, String> map) {
                Uri uri = Uri.parse(str);
                if ("fbad".equals(uri.getScheme()) && "close".equals(uri.getAuthority())) {
                    audienceNetworkActivity.finish();
                    return;
                }
                long j = this.d;
                this.d = System.currentTimeMillis();
                if (this.d - j >= 1000) {
                    if ("fbad".equals(uri.getScheme()) && com.facebook.ads.internal.a.c.a(uri.getAuthority())) {
                        h.this.b.a("com.facebook.ads.interstitial.clicked");
                    }
                    com.facebook.ads.internal.a.b bVarA = com.facebook.ads.internal.a.c.a(audienceNetworkActivity, cVar, h.this.g.getClientToken(), uri, map);
                    if (bVarA != null) {
                        try {
                            bVarA.a();
                        } catch (Exception e) {
                            Log.e(h.a, "Error executing action", e);
                        }
                    }
                }
            }

            @Override // com.facebook.ads.internal.view.c.a.c, com.facebook.ads.internal.view.c.a.b
            public void b() {
                h.this.e.a();
            }
        };
        this.c = new com.facebook.ads.internal.view.c.a(audienceNetworkActivity, new WeakReference(this.d), 1);
        this.c.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.e = new com.facebook.ads.internal.adapters.m(audienceNetworkActivity, cVar, this.c, this.c.getViewabilityChecker(), new com.facebook.ads.internal.adapters.c() { // from class: com.facebook.ads.internal.view.h.2
            @Override // com.facebook.ads.internal.adapters.c
            public void a() {
                h.this.b.a("com.facebook.ads.interstitial.impression.logged");
            }
        });
        interfaceC0055a.a(this.c);
    }

    static void safedk_h_clinit_ab447dfe039a12a1004732d4ef376b2d() {
        a = h.class.getSimpleName();
    }

    @Override // com.facebook.ads.internal.view.a
    public void a(Intent intent, Bundle bundle, AudienceNetworkActivity audienceNetworkActivity) {
        if (bundle != null && bundle.containsKey("dataModel")) {
            this.g = com.facebook.ads.internal.adapters.l.a(bundle.getBundle("dataModel"));
            if (this.g != null) {
                FacebookAudienceNetworkNetworkBridge.webviewLoadDataWithBaseURL(this.c, com.facebook.ads.internal.w.e.b.a(), this.g.c(), AudienceNetworkActivity.WEBVIEW_MIME_TYPE, AudienceNetworkActivity.WEBVIEW_ENCODING, null);
                this.c.a(this.g.f(), this.g.g());
                return;
            }
            return;
        }
        this.g = com.facebook.ads.internal.adapters.l.b(intent);
        if (this.g != null) {
            this.e.a(this.g);
            FacebookAudienceNetworkNetworkBridge.webviewLoadDataWithBaseURL(this.c, com.facebook.ads.internal.w.e.b.a(), this.g.c(), AudienceNetworkActivity.WEBVIEW_MIME_TYPE, AudienceNetworkActivity.WEBVIEW_ENCODING, null);
            this.c.a(this.g.f(), this.g.g());
        }
    }

    @Override // com.facebook.ads.internal.view.a
    public void a(Bundle bundle) {
        if (this.g != null) {
            bundle.putBundle("dataModel", this.g.h());
        }
    }

    @Override // com.facebook.ads.internal.view.a
    public void a_(boolean z) {
        this.c.onPause();
    }

    @Override // com.facebook.ads.internal.view.a
    public void b(boolean z) {
        this.c.onResume();
    }

    @Override // com.facebook.ads.internal.view.a
    public void onDestroy() {
        if (this.g != null && !TextUtils.isEmpty(this.g.getClientToken())) {
            HashMap map = new HashMap();
            this.c.getViewabilityChecker().a(map);
            map.put("touch", com.facebook.ads.internal.w.b.k.a(this.c.getTouchData()));
            this.f.l(this.g.getClientToken(), map);
        }
        com.facebook.ads.internal.w.e.b.a(this.c);
        this.c.destroy();
    }

    @Override // com.facebook.ads.internal.view.a
    public void setListener(a.InterfaceC0055a interfaceC0055a) {
    }
}
