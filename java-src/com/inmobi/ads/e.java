package com.inmobi.ads;

import android.net.Uri;
import com.mopub.common.AdType;
import com.mopub.common.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import o7.org.nexage.sourcekit.mraid.MRAIDBrowser;

/* JADX INFO: compiled from: AdNetworkRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends com.inmobi.commons.core.network.c {
    private static final String y = null;
    long a;
    String b;
    String c;
    int d;
    String e;
    String f;
    Map<String, String> g;
    Map<String, String> h;
    final String i;
    InMobiAdRequest.MonetizationContext j;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/e;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/e;-><clinit>()V");
            safedk_e_clinit_0a8314d46fb53388774536adbbf28792();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/e;-><clinit>()V");
        }
    }

    static void safedk_e_clinit_0a8314d46fb53388774536adbbf28792() {
        y = e.class.getSimpleName();
    }

    public e(String str, long j, com.inmobi.commons.core.utilities.uid.d dVar, String str2) {
        super(Values.POST, str, a(str), dVar, a(str), 0);
        this.b = AdType.STATIC_NATIVE;
        this.d = 1;
        this.a = j;
        this.m.put("im-plid", String.valueOf(this.a));
        this.m.putAll(com.inmobi.commons.core.utilities.b.g.d());
        this.m.putAll(com.inmobi.commons.core.utilities.b.c.c());
        this.m.put("u-appIS", com.inmobi.commons.core.utilities.b.a.a().a);
        this.m.putAll(com.inmobi.signals.n.a().e());
        this.m.putAll(com.inmobi.signals.n.a().d());
        Map<String, String> map = this.m;
        com.inmobi.signals.b.a aVarA = com.inmobi.signals.b.b.a();
        HashMap map2 = new HashMap();
        if (aVarA != null) {
            map2.put("c-ap-bssid", String.valueOf(aVarA.a));
        }
        map.putAll(map2);
        Map<String, String> map3 = this.m;
        ArrayList arrayList = (ArrayList) com.inmobi.signals.b.c.a();
        HashMap map4 = new HashMap();
        if (arrayList != null && arrayList.size() > 0) {
            map4.put("v-ap-bssid", String.valueOf(((com.inmobi.signals.b.a) arrayList.get(arrayList.size() - 1)).a));
        }
        map3.putAll(map4);
        this.m.putAll(com.inmobi.signals.a.c.b());
        this.m.putAll(com.inmobi.signals.a.c.c());
        this.m.putAll(com.inmobi.signals.a.c.a());
        this.i = UUID.randomUUID().toString();
        this.m.put("client-request-id", this.i);
        if (str2 != null) {
            this.m.put("u-appcache", str2);
        }
        this.m.put("sdk-flavor", "row");
    }

    private static boolean a(String str) {
        if (str == null) {
            return true;
        }
        Uri uri = Uri.parse(str);
        return Constants.HTTP.equals(uri.getScheme()) || !"https".equals(uri.getScheme());
    }

    @Override // com.inmobi.commons.core.network.c
    public final void a() {
        String str;
        super.a();
        this.m.put("format", this.b);
        this.m.put("mk-ads", String.valueOf(this.d));
        this.m.put(MRAIDBrowser.ADTYPE, this.e);
        if (this.f != null) {
            this.m.put("p-keywords", this.f);
        }
        if (this.j != null && this.j == InMobiAdRequest.MonetizationContext.MONETIZATION_CONTEXT_OTHER) {
            str = "M10N_CONTEXT_OTHER";
        } else {
            str = "M10N_CONTEXT_ACTIVITY";
        }
        this.m.put("m10n_context", str);
        if (this.g != null) {
            for (Map.Entry<String, String> entry : this.g.entrySet()) {
                if (!this.m.containsKey(entry.getKey())) {
                    this.m.put(entry.getKey(), entry.getValue());
                }
            }
        }
        if (this.h != null) {
            this.m.putAll(this.h);
        }
    }
}
