package com.facebook.ads.internal.h;

import android.content.Context;
import android.support.annotation.Nullable;
import android.util.Log;
import com.facebook.ads.internal.v.b.a.f;
import com.facebook.ads.internal.v.b.a.g;
import com.facebook.ads.internal.v.b.l;
import com.facebook.ads.internal.v.b.o;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkFilesBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkNetworkBridge;
import com.safedk.android.utils.Logger;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
public class c {
    private static final String a = null;
    private static c b;
    private final Future<a> c;

    private static class a {
        private static final Map<String, File> a = null;
        private final Context b;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/h/c$a;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/h/c$a;-><clinit>()V");
                safedk_c$a_clinit_d6f495dbee143325043cf9fa09387f7b();
                startTimeStats.stopMeasure("Lcom/facebook/ads/internal/h/c$a;-><clinit>()V");
            }
        }

        a(Context context) {
            this.b = context;
        }

        static void safedk_c$a_clinit_d6f495dbee143325043cf9fa09387f7b() {
            a = new HashMap();
        }

        @Nullable
        String a(String str) {
            File file = a.get(str);
            if (file == null) {
                return null;
            }
            return "file://" + FacebookAudienceNetworkFilesBridge.fileGetPath(file);
        }

        /* JADX WARN: Code duplicated, block: B:49:0x0074 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [java.io.InputStream] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v17 */
        /* JADX WARN: Type inference failed for: r1v18 */
        /* JADX WARN: Type inference failed for: r1v19 */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v20 */
        /* JADX WARN: Type inference failed for: r1v21 */
        /* JADX WARN: Type inference failed for: r1v22 */
        /* JADX WARN: Type inference failed for: r1v23 */
        /* JADX WARN: Type inference failed for: r1v24 */
        /* JADX WARN: Type inference failed for: r1v25 */
        /* JADX WARN: Type inference failed for: r1v26 */
        /* JADX WARN: Type inference failed for: r1v27 */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4, types: [java.io.InputStream] */
        /* JADX WARN: Type inference failed for: r1v6, types: [java.io.InputStream] */
        /* JADX WARN: Type inference failed for: r1v8 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0072 -> B:55:0x0036). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0074 -> B:55:0x0036). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0079 -> B:55:0x0036). Please report as a decompilation issue!!! */
        boolean b(String str) throws Throwable {
            boolean z = true;
            ?? r1 = 0;
            r1 = 0;
            r1 = 0;
            r1 = 0;
            r1 = 0;
            try {
                try {
                    File file = new File(o.a(this.b), new f().a(str));
                    com.facebook.ads.internal.v.b.a.b bVar = new com.facebook.ads.internal.v.b.a.b(file, new g(67108864L));
                    if (bVar.d()) {
                        a.put(str, file);
                        bVar.b();
                        if (0 != 0) {
                            try {
                                r1.close();
                            } catch (IOException e) {
                                Log.e(c.a, "Error closing the file", e);
                                r1 = e;
                            }
                        }
                    } else {
                        URLConnection uRLConnectionUrlOpenConnection = FacebookAudienceNetworkNetworkBridge.urlOpenConnection(new URL(str));
                        FacebookAudienceNetworkNetworkBridge.urlConnectionConnect(uRLConnectionUrlOpenConnection);
                        BufferedInputStream bufferedInputStream = new BufferedInputStream(FacebookAudienceNetworkNetworkBridge.urlConnectionGetInputStream(uRLConnectionUrlOpenConnection));
                        try {
                            byte[] bArr = new byte[8192];
                            while (true) {
                                int i = bufferedInputStream.read(bArr);
                                if (i == -1) {
                                    break;
                                }
                                bVar.a(bArr, i);
                            }
                            bVar.c();
                            Map<String, File> map = a;
                            map.put(str, file);
                            r1 = map;
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                    r1 = map;
                                } catch (IOException e2) {
                                    Log.e(c.a, "Error closing the file", e2);
                                    r1 = e2;
                                }
                            }
                        } catch (l e3) {
                            e = e3;
                            r1 = bufferedInputStream;
                            Log.e(c.a, "Error caching the file", e);
                            z = false;
                            r1 = r1;
                            if (r1 != 0) {
                                try {
                                    r1.close();
                                    r1 = r1;
                                } catch (IOException e4) {
                                    Log.e(c.a, "Error closing the file", e4);
                                    r1 = e4;
                                }
                            }
                        } catch (IOException e5) {
                            e = e5;
                            r1 = bufferedInputStream;
                            Log.e(c.a, "Error caching the file", e);
                            z = false;
                            r1 = r1;
                            if (r1 != 0) {
                                r1.close();
                                r1 = r1;
                            }
                        } catch (Throwable th) {
                            th = th;
                            r1 = bufferedInputStream;
                            if (r1 != 0) {
                                try {
                                    r1.close();
                                } catch (IOException e6) {
                                    Log.e(c.a, "Error closing the file", e6);
                                }
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (l e7) {
                e = e7;
            } catch (IOException e8) {
                e = e8;
            }
            return z;
        }
    }

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/h/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/h/c;-><clinit>()V");
            safedk_c_clinit_1d81a732d9247d74d36b94ada5fc4eb3();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/h/c;-><clinit>()V");
        }
    }

    private c(final Context context) {
        this.c = Executors.newSingleThreadExecutor().submit(new Callable<a>() { // from class: com.facebook.ads.internal.h.c.1
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public a call() {
                return new a(context);
            }
        });
    }

    public static c a(Context context) {
        if (b == null) {
            synchronized (e.class) {
                if (b == null) {
                    b = new c(context.getApplicationContext());
                }
            }
        }
        return b;
    }

    @Nullable
    private a b() {
        try {
            return this.c.get(500L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            Log.e(a, "Timed out waiting for cache server.", e);
            return null;
        }
    }

    static void safedk_c_clinit_1d81a732d9247d74d36b94ada5fc4eb3() {
        a = c.class.getSimpleName();
    }

    public boolean a(String str) {
        a aVarB = b();
        return aVarB != null && aVarB.b(str);
    }

    @Nullable
    public String b(String str) {
        a aVarB = b();
        if (aVarB == null) {
            return null;
        }
        return aVarB.a(str);
    }
}
