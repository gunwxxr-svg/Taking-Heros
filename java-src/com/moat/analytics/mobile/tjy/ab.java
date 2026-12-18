package com.moat.analytics.mobile.tjy;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.partials.MoatAnalyticsNetworkBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
final class ab implements aa {
    public static final ab a = null;
    private static final /* synthetic */ ab[] b = null;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/tjy/ab;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/ab;-><clinit>()V");
        safedk_ab_clinit_4394f3488bf42179644878602c567b22();
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/ab;-><clinit>()V");
    }

    private ab(String str, int i) {
        super(str, i);
    }

    private String a(InputStream inputStream) throws IOException {
        char[] cArr = new char[256];
        StringBuilder sb = new StringBuilder();
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream, "UTF-8");
        int i = 0;
        do {
            int i2 = inputStreamReader.read(cArr, 0, 256);
            if (i2 <= 0) {
                break;
            }
            i += i2;
            sb.append(cArr, 0, i2);
        } while (i < 1024);
        return sb.toString();
    }

    static void safedk_ab_clinit_4394f3488bf42179644878602c567b22() {
        a = new ab("instance", 0);
        b = new ab[]{a};
    }

    public static ab valueOf(String str) {
        return (ab) Enum.valueOf(ab.class, str);
    }

    public static ab[] values() {
        return (ab[]) b.clone();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.io.IOException] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.moat.analytics.mobile.tjy.ab] */
    @Override // com.moat.analytics.mobile.tjy.aa
    public final com.moat.analytics.mobile.tjy.base.functional.a a(String str) {
        com.moat.analytics.mobile.tjy.base.functional.a aVarA;
        ?? e = 0;
        e = 0;
        e = 0;
        try {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) MoatAnalyticsNetworkBridge.urlOpenConnection(new URL(str));
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setReadTimeout(10000);
                httpURLConnection.setConnectTimeout(15000);
                httpURLConnection.setRequestMethod(Values.GET);
                httpURLConnection.setDoInput(true);
                MoatAnalyticsNetworkBridge.urlConnectionConnect(httpURLConnection);
                if (MoatAnalyticsNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection) >= 400) {
                    aVarA = com.moat.analytics.mobile.tjy.base.functional.a.a();
                } else {
                    e = MoatAnalyticsNetworkBridge.urlConnectionGetInputStream(httpURLConnection);
                    aVarA = com.moat.analytics.mobile.tjy.base.functional.a.a(a(e));
                    if (e != 0) {
                        try {
                            e.close();
                        } catch (IOException e2) {
                            e = e2;
                        }
                    }
                }
            } catch (IOException e3) {
                aVarA = com.moat.analytics.mobile.tjy.base.functional.a.a();
                if (e != 0) {
                    try {
                        e.close();
                    } catch (IOException e4) {
                    }
                }
            }
            return aVarA;
        } catch (Throwable th) {
            if (e != 0) {
                try {
                    e.close();
                } catch (IOException e5) {
                }
            }
            throw th;
        }
    }
}
