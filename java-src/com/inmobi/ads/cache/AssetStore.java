package com.inmobi.ads.cache;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.support.annotation.NonNull;
import android.webkit.URLUtil;
import com.inmobi.ads.be;
import com.inmobi.commons.core.utilities.g;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.inMobiFilesBridge;
import com.safedk.android.internal.partials.inMobiNetworkBridge;
import com.safedk.android.internal.partials.inMobiThreadBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class AssetStore implements com.inmobi.commons.core.configs.b.c {
    public static final Object e = null;
    private static final String f = null;
    private static AssetStore o;
    private static final Object p = null;
    public d a;
    public com.inmobi.ads.b.C0093b b;
    public ExecutorService c;
    private com.inmobi.ads.b.j g;
    private ExecutorService h;
    private a i;
    private HandlerThread j;
    private ConcurrentHashMap<String, com.inmobi.ads.cache.a> l;
    private g.b m;
    private g.b n;
    private AtomicBoolean k = new AtomicBoolean(false);
    public AtomicBoolean d = new AtomicBoolean(false);
    private List<b> q = new ArrayList();
    private final e r = new e() { // from class: com.inmobi.ads.cache.AssetStore.1
        @Override // com.inmobi.ads.cache.e
        public final void a(@NonNull com.inmobi.commons.core.network.d dVar, @NonNull String str, @NonNull com.inmobi.ads.cache.a aVar) {
            String unused = AssetStore.f;
            new StringBuilder("Asset fetch succeeded for URL ").append(aVar.d).append(" Updating location on disk (file://").append(str).append(")");
            com.inmobi.ads.cache.a aVarA = new com.inmobi.ads.cache.a.C0094a().a(aVar.d, str, dVar, AssetStore.this.b.a, AssetStore.this.b.e).a();
            d unused2 = AssetStore.this.a;
            d.b(aVarA);
            aVarA.k = aVar.k;
            aVarA.a = aVar.a;
            AssetStore.this.a(aVarA, true);
            try {
                AssetStore.c(AssetStore.this);
            } catch (Exception e2) {
                String unused3 = AssetStore.f;
                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e2));
            }
        }

        @Override // com.inmobi.ads.cache.e
        public final void a(@NonNull com.inmobi.ads.cache.a aVar) {
            String unused = AssetStore.f;
            new StringBuilder("Asset fetch failed for remote URL (").append(aVar.d).append(")");
            AssetStore.this.c(aVar.d);
            if (aVar.c <= 0) {
                String unused2 = AssetStore.f;
                AssetStore.this.a(aVar, false);
                d unused3 = AssetStore.this.a;
                d.c(aVar);
            } else {
                String unused4 = AssetStore.f;
                aVar.f = System.currentTimeMillis();
                d unused5 = AssetStore.this.a;
                d.b(aVar);
                if (!com.inmobi.commons.core.utilities.d.a()) {
                    AssetStore.this.a(aVar, false);
                }
            }
            try {
                AssetStore.c(AssetStore.this);
            } catch (Exception e2) {
                String unused6 = AssetStore.f;
                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e2));
            }
        }
    };

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/cache/AssetStore;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/cache/AssetStore;-><clinit>()V");
            safedk_AssetStore_clinit_baf828454632b668f2bf535315726451();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/cache/AssetStore;-><clinit>()V");
        }
    }

    public static RequestCreator safedk_Picasso_load_d97368331abef2da89bcfffedb5e1ffb(Picasso p0, String p1) {
        Logger.d("Picasso|SafeDK: Call> Lcom/squareup/picasso/Picasso;->load(Ljava/lang/String;)Lcom/squareup/picasso/RequestCreator;");
        if (!DexBridge.isSDKEnabled("com.squareup.picasso")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.squareup.picasso", "Lcom/squareup/picasso/Picasso;->load(Ljava/lang/String;)Lcom/squareup/picasso/RequestCreator;");
        RequestCreator requestCreatorLoad = p0.load(p1);
        startTimeStats.stopMeasure("Lcom/squareup/picasso/Picasso;->load(Ljava/lang/String;)Lcom/squareup/picasso/RequestCreator;");
        return requestCreatorLoad;
    }

    public static void safedk_RequestCreator_fetch_9b711bebc029ff8c6fcef79e7e3031bd(RequestCreator p0, Callback p1) {
        Logger.d("Picasso|SafeDK: Call> Lcom/squareup/picasso/RequestCreator;->fetch(Lcom/squareup/picasso/Callback;)V");
        if (DexBridge.isSDKEnabled("com.squareup.picasso")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.squareup.picasso", "Lcom/squareup/picasso/RequestCreator;->fetch(Lcom/squareup/picasso/Callback;)V");
            p0.fetch(p1);
            startTimeStats.stopMeasure("Lcom/squareup/picasso/RequestCreator;->fetch(Lcom/squareup/picasso/Callback;)V");
        }
    }

    static void safedk_AssetStore_clinit_baf828454632b668f2bf535315726451() {
        f = AssetStore.class.getSimpleName();
        p = new Object();
        e = new Object();
    }

    private AssetStore() {
        com.inmobi.ads.b bVar = new com.inmobi.ads.b();
        com.inmobi.commons.core.configs.b.a().a(bVar, this);
        this.b = bVar.r;
        this.g = bVar.q;
        this.a = d.a();
        this.c = Executors.newCachedThreadPool();
        this.h = Executors.newFixedThreadPool(1);
        this.j = new HandlerThread("assetFetcher");
        inMobiThreadBridge.threadStart(this.j);
        this.i = new a(this.j.getLooper(), this);
        this.m = new g.b() { // from class: com.inmobi.ads.cache.AssetStore.2
            @Override // com.inmobi.commons.core.utilities.g.b
            public final void a(boolean z) {
                if (!z) {
                    AssetStore.this.c();
                } else {
                    AssetStore.c(AssetStore.this);
                }
            }
        };
        if (Build.VERSION.SDK_INT >= 23) {
            this.n = new g.b() { // from class: com.inmobi.ads.cache.AssetStore.3
                @Override // com.inmobi.commons.core.utilities.g.b
                public final void a(boolean z) {
                    if (z) {
                        AssetStore.this.c();
                    } else {
                        AssetStore.c(AssetStore.this);
                    }
                }
            };
        }
        this.l = new ConcurrentHashMap<>(2, 0.9f, 2);
    }

    public static AssetStore a() {
        AssetStore assetStore = o;
        if (assetStore == null) {
            synchronized (p) {
                assetStore = o;
                if (assetStore == null) {
                    assetStore = new AssetStore();
                    o = assetStore;
                }
            }
        }
        return assetStore;
    }

    @Override // com.inmobi.commons.core.configs.b.c
    public final void a(com.inmobi.commons.core.configs.a aVar) {
        this.b = ((com.inmobi.ads.b) aVar).r;
        this.g = ((com.inmobi.ads.b) aVar).q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(String str) {
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < this.q.size()) {
                b bVar = this.q.get(i2);
                Set<String> set = bVar.b;
                Set<String> set2 = bVar.c;
                if (set.contains(str) && !set2.contains(str)) {
                    bVar.c.add(str);
                    bVar.d++;
                }
                i = i2 + 1;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void b(String str) {
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < this.q.size()) {
                b bVar = this.q.get(i2);
                if (bVar.b.contains(str)) {
                    bVar.e++;
                }
                i = i2 + 1;
            }
        }
    }

    private synchronized void b(com.inmobi.ads.cache.a aVar) {
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < this.q.size()) {
                b bVar = this.q.get(i2);
                if (bVar.b.contains(aVar.d) && !bVar.a.contains(aVar)) {
                    bVar.a.add(aVar);
                }
                i = i2 + 1;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void b(b bVar) {
        if (!this.q.contains(bVar)) {
            this.q.add(bVar);
        }
    }

    private synchronized void a(List<b> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            this.q.remove(list.get(i));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:30:0x00f3 A[Catch: SocketTimeoutException -> 0x00e1, FileNotFoundException -> 0x0129, MalformedURLException -> 0x0197, ProtocolException -> 0x01b4, IOException -> 0x01c9, Exception -> 0x0213, TRY_ENTER, TryCatch #6 {Exception -> 0x0213, blocks: (B:15:0x007e, B:17:0x00ac, B:19:0x00b5, B:21:0x00b9, B:25:0x00ce, B:30:0x00f3, B:32:0x00fe, B:34:0x0116, B:38:0x0138, B:40:0x0149, B:41:0x014c, B:42:0x015f, B:44:0x0165, B:46:0x016e, B:51:0x0187, B:56:0x01a7, B:61:0x01c5, B:65:0x01d9), top: B:73:0x007e }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00fe A[Catch: SocketTimeoutException -> 0x00e1, FileNotFoundException -> 0x0129, MalformedURLException -> 0x0197, ProtocolException -> 0x01b4, IOException -> 0x01c9, Exception -> 0x0213, TryCatch #6 {Exception -> 0x0213, blocks: (B:15:0x007e, B:17:0x00ac, B:19:0x00b5, B:21:0x00b9, B:25:0x00ce, B:30:0x00f3, B:32:0x00fe, B:34:0x0116, B:38:0x0138, B:40:0x0149, B:41:0x014c, B:42:0x015f, B:44:0x0165, B:46:0x016e, B:51:0x0187, B:56:0x01a7, B:61:0x01c5, B:65:0x01d9), top: B:73:0x007e }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0116 A[Catch: SocketTimeoutException -> 0x00e1, FileNotFoundException -> 0x0129, MalformedURLException -> 0x0197, ProtocolException -> 0x01b4, IOException -> 0x01c9, Exception -> 0x0213, TRY_LEAVE, TryCatch #6 {Exception -> 0x0213, blocks: (B:15:0x007e, B:17:0x00ac, B:19:0x00b5, B:21:0x00b9, B:25:0x00ce, B:30:0x00f3, B:32:0x00fe, B:34:0x0116, B:38:0x0138, B:40:0x0149, B:41:0x014c, B:42:0x015f, B:44:0x0165, B:46:0x016e, B:51:0x0187, B:56:0x01a7, B:61:0x01c5, B:65:0x01d9), top: B:73:0x007e }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0138 A[Catch: SocketTimeoutException -> 0x00e1, FileNotFoundException -> 0x0129, MalformedURLException -> 0x0197, ProtocolException -> 0x01b4, IOException -> 0x01c9, Exception -> 0x0213, TRY_ENTER, TryCatch #6 {Exception -> 0x0213, blocks: (B:15:0x007e, B:17:0x00ac, B:19:0x00b5, B:21:0x00b9, B:25:0x00ce, B:30:0x00f3, B:32:0x00fe, B:34:0x0116, B:38:0x0138, B:40:0x0149, B:41:0x014c, B:42:0x015f, B:44:0x0165, B:46:0x016e, B:51:0x0187, B:56:0x01a7, B:61:0x01c5, B:65:0x01d9), top: B:73:0x007e }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0149 A[Catch: SocketTimeoutException -> 0x00e1, FileNotFoundException -> 0x0129, MalformedURLException -> 0x0197, ProtocolException -> 0x01b4, IOException -> 0x01c9, Exception -> 0x0213, TryCatch #6 {Exception -> 0x0213, blocks: (B:15:0x007e, B:17:0x00ac, B:19:0x00b5, B:21:0x00b9, B:25:0x00ce, B:30:0x00f3, B:32:0x00fe, B:34:0x0116, B:38:0x0138, B:40:0x0149, B:41:0x014c, B:42:0x015f, B:44:0x0165, B:46:0x016e, B:51:0x0187, B:56:0x01a7, B:61:0x01c5, B:65:0x01d9), top: B:73:0x007e }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0165 A[Catch: SocketTimeoutException -> 0x00e1, FileNotFoundException -> 0x0129, MalformedURLException -> 0x0197, ProtocolException -> 0x01b4, IOException -> 0x01c9, Exception -> 0x0213, TryCatch #6 {Exception -> 0x0213, blocks: (B:15:0x007e, B:17:0x00ac, B:19:0x00b5, B:21:0x00b9, B:25:0x00ce, B:30:0x00f3, B:32:0x00fe, B:34:0x0116, B:38:0x0138, B:40:0x0149, B:41:0x014c, B:42:0x015f, B:44:0x0165, B:46:0x016e, B:51:0x0187, B:56:0x01a7, B:61:0x01c5, B:65:0x01d9), top: B:73:0x007e }] */
    /* JADX WARN: Code duplicated, block: B:49:0x017e A[Catch: SocketTimeoutException -> 0x00e1, FileNotFoundException -> 0x0129, MalformedURLException -> 0x0197, Exception -> 0x01a6, ProtocolException -> 0x01b4, IOException -> 0x01c9, TryCatch #5 {Exception -> 0x01a6, blocks: (B:47:0x0178, B:49:0x017e, B:50:0x0181), top: B:71:0x0178 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:78:0x01d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x016e A[SYNTHETIC] */
    public boolean a(com.inmobi.ads.cache.a aVar, e eVar) {
        long contentLength;
        File fileA;
        InputStream inputStreamUrlConnectionGetInputStream;
        BufferedOutputStream bufferedOutputStream;
        byte[] bArr;
        long j;
        int i;
        boolean z;
        if (this.l.putIfAbsent(aVar.d, aVar) == null) {
            c cVar = new c(eVar);
            long j2 = this.g.c;
            ArrayList<String> arrayList = this.g.e;
            new StringBuilder("Fetching asset (").append(aVar.d).append(")");
            if (com.inmobi.commons.core.utilities.d.a()) {
                if (!aVar.d.equals("") && URLUtil.isValidUrl(aVar.d)) {
                    String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
                    try {
                        try {
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            HttpURLConnection httpURLConnection = (HttpURLConnection) inMobiNetworkBridge.urlOpenConnection(new URL(aVar.d));
                            httpURLConnection.setRequestMethod(Values.GET);
                            httpURLConnection.setConnectTimeout(60000);
                            httpURLConnection.setReadTimeout(60000);
                            if (inMobiNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection) < 400) {
                                String contentType = httpURLConnection.getContentType();
                                int length = strArr.length;
                                int i2 = 0;
                                while (true) {
                                    if (i2 >= length) {
                                        z = false;
                                        break;
                                    }
                                    String str = strArr[i2];
                                    if (contentType == null || !str.toLowerCase(Locale.ENGLISH).equals(contentType.toLowerCase(Locale.ENGLISH))) {
                                        i2++;
                                    } else {
                                        z = true;
                                        break;
                                    }
                                }
                                if (z) {
                                    contentLength = httpURLConnection.getContentLength();
                                    if (contentLength >= 0) {
                                        new StringBuilder("ContentSize: ").append(contentLength).append(" max size: ").append(j2);
                                        if (contentLength > j2) {
                                            inMobiNetworkBridge.urlConnectionConnect(httpURLConnection);
                                            fileA = com.inmobi.commons.a.a.a(aVar.d);
                                            if (inMobiFilesBridge.fileExists(fileA)) {
                                                inMobiFilesBridge.fileDelete(fileA);
                                            }
                                            inputStreamUrlConnectionGetInputStream = inMobiNetworkBridge.urlConnectionGetInputStream(httpURLConnection);
                                            bufferedOutputStream = new BufferedOutputStream(inMobiFilesBridge.fileOutputStreamCtor(fileA));
                                            bArr = new byte[1024];
                                            j = 0;
                                            while (true) {
                                                i = inputStreamUrlConnectionGetInputStream.read(bArr);
                                                if (i > 0) {
                                                    j += (long) i;
                                                    if (j > j2) {
                                                        bufferedOutputStream.write(bArr, 0, i);
                                                    } else {
                                                        aVar.l = 7;
                                                        aVar.c = 0;
                                                        try {
                                                            if (inMobiFilesBridge.fileExists(fileA)) {
                                                                inMobiFilesBridge.fileDelete(fileA);
                                                            }
                                                            inMobiNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                                                            com.inmobi.commons.core.utilities.d.a(bufferedOutputStream);
                                                        } catch (Exception e2) {
                                                            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e2));
                                                        }
                                                        c.a(jElapsedRealtime, j, SystemClock.elapsedRealtime());
                                                        cVar.a.a(aVar);
                                                        break;
                                                    }
                                                } else {
                                                    bufferedOutputStream.flush();
                                                    inMobiNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                                                    com.inmobi.commons.core.utilities.d.a(bufferedOutputStream);
                                                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                                                    c.a(jElapsedRealtime, j, jElapsedRealtime2);
                                                    com.inmobi.commons.core.network.d dVar = new com.inmobi.commons.core.network.d();
                                                    dVar.d = httpURLConnection.getHeaderFields();
                                                    aVar.k = c.a(aVar, fileA, jElapsedRealtime, jElapsedRealtime2);
                                                    aVar.a = jElapsedRealtime2 - jElapsedRealtime;
                                                    cVar.a.a(dVar, fileA.getAbsolutePath(), aVar);
                                                    break;
                                                }
                                            }
                                        } else {
                                            aVar.l = 7;
                                            aVar.c = 0;
                                            cVar.a.a(aVar);
                                        }
                                    } else {
                                        inMobiNetworkBridge.urlConnectionConnect(httpURLConnection);
                                        fileA = com.inmobi.commons.a.a.a(aVar.d);
                                        if (inMobiFilesBridge.fileExists(fileA)) {
                                            inMobiFilesBridge.fileDelete(fileA);
                                        }
                                        inputStreamUrlConnectionGetInputStream = inMobiNetworkBridge.urlConnectionGetInputStream(httpURLConnection);
                                        bufferedOutputStream = new BufferedOutputStream(inMobiFilesBridge.fileOutputStreamCtor(fileA));
                                        bArr = new byte[1024];
                                        j = 0;
                                        while (true) {
                                            i = inputStreamUrlConnectionGetInputStream.read(bArr);
                                            if (i > 0) {
                                                j += (long) i;
                                                if (j > j2) {
                                                    bufferedOutputStream.write(bArr, 0, i);
                                                } else {
                                                    aVar.l = 7;
                                                    aVar.c = 0;
                                                    if (inMobiFilesBridge.fileExists(fileA)) {
                                                        inMobiFilesBridge.fileDelete(fileA);
                                                    }
                                                    inMobiNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                                                    com.inmobi.commons.core.utilities.d.a(bufferedOutputStream);
                                                    c.a(jElapsedRealtime, j, SystemClock.elapsedRealtime());
                                                    cVar.a.a(aVar);
                                                    break;
                                                }
                                            } else {
                                                bufferedOutputStream.flush();
                                                inMobiNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                                                com.inmobi.commons.core.utilities.d.a(bufferedOutputStream);
                                                long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                                                c.a(jElapsedRealtime, j, jElapsedRealtime3);
                                                com.inmobi.commons.core.network.d dVar2 = new com.inmobi.commons.core.network.d();
                                                dVar2.d = httpURLConnection.getHeaderFields();
                                                aVar.k = c.a(aVar, fileA, jElapsedRealtime, jElapsedRealtime3);
                                                aVar.a = jElapsedRealtime3 - jElapsedRealtime;
                                                cVar.a.a(dVar2, fileA.getAbsolutePath(), aVar);
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    aVar.l = 6;
                                    aVar.c = 0;
                                    cVar.a.a(aVar);
                                }
                            } else {
                                contentLength = httpURLConnection.getContentLength();
                                if (contentLength >= 0) {
                                    new StringBuilder("ContentSize: ").append(contentLength).append(" max size: ").append(j2);
                                    if (contentLength > j2) {
                                        inMobiNetworkBridge.urlConnectionConnect(httpURLConnection);
                                        fileA = com.inmobi.commons.a.a.a(aVar.d);
                                        if (inMobiFilesBridge.fileExists(fileA)) {
                                            inMobiFilesBridge.fileDelete(fileA);
                                        }
                                        inputStreamUrlConnectionGetInputStream = inMobiNetworkBridge.urlConnectionGetInputStream(httpURLConnection);
                                        bufferedOutputStream = new BufferedOutputStream(inMobiFilesBridge.fileOutputStreamCtor(fileA));
                                        bArr = new byte[1024];
                                        j = 0;
                                        while (true) {
                                            i = inputStreamUrlConnectionGetInputStream.read(bArr);
                                            if (i > 0) {
                                                j += (long) i;
                                                if (j > j2) {
                                                    bufferedOutputStream.write(bArr, 0, i);
                                                } else {
                                                    aVar.l = 7;
                                                    aVar.c = 0;
                                                    if (inMobiFilesBridge.fileExists(fileA)) {
                                                        inMobiFilesBridge.fileDelete(fileA);
                                                    }
                                                    inMobiNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                                                    com.inmobi.commons.core.utilities.d.a(bufferedOutputStream);
                                                    c.a(jElapsedRealtime, j, SystemClock.elapsedRealtime());
                                                    cVar.a.a(aVar);
                                                    break;
                                                }
                                            } else {
                                                bufferedOutputStream.flush();
                                                inMobiNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                                                com.inmobi.commons.core.utilities.d.a(bufferedOutputStream);
                                                long jElapsedRealtime4 = SystemClock.elapsedRealtime();
                                                c.a(jElapsedRealtime, j, jElapsedRealtime4);
                                                com.inmobi.commons.core.network.d dVar3 = new com.inmobi.commons.core.network.d();
                                                dVar3.d = httpURLConnection.getHeaderFields();
                                                aVar.k = c.a(aVar, fileA, jElapsedRealtime, jElapsedRealtime4);
                                                aVar.a = jElapsedRealtime4 - jElapsedRealtime;
                                                cVar.a.a(dVar3, fileA.getAbsolutePath(), aVar);
                                                break;
                                            }
                                        }
                                    } else {
                                        aVar.l = 7;
                                        aVar.c = 0;
                                        cVar.a.a(aVar);
                                    }
                                } else {
                                    inMobiNetworkBridge.urlConnectionConnect(httpURLConnection);
                                    fileA = com.inmobi.commons.a.a.a(aVar.d);
                                    if (inMobiFilesBridge.fileExists(fileA)) {
                                        inMobiFilesBridge.fileDelete(fileA);
                                    }
                                    inputStreamUrlConnectionGetInputStream = inMobiNetworkBridge.urlConnectionGetInputStream(httpURLConnection);
                                    bufferedOutputStream = new BufferedOutputStream(inMobiFilesBridge.fileOutputStreamCtor(fileA));
                                    bArr = new byte[1024];
                                    j = 0;
                                    while (true) {
                                        i = inputStreamUrlConnectionGetInputStream.read(bArr);
                                        if (i > 0) {
                                            j += (long) i;
                                            if (j > j2) {
                                                bufferedOutputStream.write(bArr, 0, i);
                                            } else {
                                                aVar.l = 7;
                                                aVar.c = 0;
                                                if (inMobiFilesBridge.fileExists(fileA)) {
                                                    inMobiFilesBridge.fileDelete(fileA);
                                                }
                                                inMobiNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                                                com.inmobi.commons.core.utilities.d.a(bufferedOutputStream);
                                                c.a(jElapsedRealtime, j, SystemClock.elapsedRealtime());
                                                cVar.a.a(aVar);
                                                break;
                                            }
                                        } else {
                                            bufferedOutputStream.flush();
                                            inMobiNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                                            com.inmobi.commons.core.utilities.d.a(bufferedOutputStream);
                                            long jElapsedRealtime5 = SystemClock.elapsedRealtime();
                                            c.a(jElapsedRealtime, j, jElapsedRealtime5);
                                            com.inmobi.commons.core.network.d dVar4 = new com.inmobi.commons.core.network.d();
                                            dVar4.d = httpURLConnection.getHeaderFields();
                                            aVar.k = c.a(aVar, fileA, jElapsedRealtime, jElapsedRealtime5);
                                            aVar.a = jElapsedRealtime5 - jElapsedRealtime;
                                            cVar.a.a(dVar4, fileA.getAbsolutePath(), aVar);
                                            break;
                                        }
                                    }
                                }
                            }
                        } catch (Exception e3) {
                            aVar.l = 0;
                            cVar.a.a(aVar);
                        }
                    } catch (FileNotFoundException e4) {
                        aVar.l = 4;
                        cVar.a.a(aVar);
                    } catch (MalformedURLException e5) {
                        aVar.l = 3;
                        cVar.a.a(aVar);
                    } catch (ProtocolException e6) {
                        aVar.l = 8;
                        cVar.a.a(aVar);
                    } catch (SocketTimeoutException e7) {
                        aVar.l = 4;
                        cVar.a.a(aVar);
                    } catch (IOException e8) {
                        aVar.l = 8;
                        cVar.a.a(aVar);
                    }
                } else {
                    aVar.l = 3;
                    cVar.a.a(aVar);
                }
            } else {
                aVar.l = 8;
                cVar.a.a(aVar);
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        this.l.remove(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(@NonNull com.inmobi.ads.cache.a aVar, boolean z) {
        b(aVar);
        c(aVar.d);
        if (z) {
            a(aVar.d);
            e();
        } else {
            b(aVar.d);
            f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void e() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < this.q.size()) {
                b bVar = this.q.get(i2);
                if (bVar.d == bVar.b.size()) {
                    try {
                        f fVarA = bVar.a();
                        if (fVarA != null) {
                            fVarA.b(bVar);
                        }
                        arrayList.add(bVar);
                    } catch (Exception e2) {
                        new StringBuilder("Encountered unexpected error in onAssetFetchSucceeded handler: ").append(e2.getMessage());
                        com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e2));
                    }
                }
                i = i2 + 1;
            } else {
                a(arrayList);
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void f() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < this.q.size()) {
                b bVar = this.q.get(i2);
                if (bVar.e > 0) {
                    try {
                        f fVarA = bVar.a();
                        if (fVarA != null) {
                            fVarA.a(bVar);
                        }
                        arrayList.add(bVar);
                    } catch (Exception e2) {
                        new StringBuilder("Encountered unexpected error in onAssetFetchFailed handler: ").append(e2.getMessage());
                        com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e2));
                    }
                }
                i = i2 + 1;
            } else {
                a(arrayList);
            }
            throw th;
        }
    }

    public final void b() {
        this.d.set(false);
        if (!com.inmobi.commons.core.utilities.d.a()) {
            g();
            h();
            return;
        }
        synchronized (e) {
            if (this.k.compareAndSet(false, true)) {
                if (this.j == null) {
                    this.j = new HandlerThread("assetFetcher");
                    inMobiThreadBridge.threadStart(this.j);
                }
                if (this.i == null) {
                    this.i = new a(this.j.getLooper(), this);
                }
                ArrayList arrayList = new ArrayList();
                List<com.inmobi.ads.cache.a> listA = d.a(this.b.b);
                if (listA.isEmpty()) {
                    c();
                    return;
                }
                for (com.inmobi.ads.cache.a aVar : listA) {
                    if (arrayList.indexOf(aVar) == -1 && !aVar.a()) {
                        arrayList.add(aVar);
                        break;
                    }
                }
                if (arrayList.isEmpty()) {
                    c();
                } else {
                    g();
                    h();
                    this.i.sendEmptyMessage(1);
                }
            }
        }
    }

    public static void a(com.inmobi.ads.cache.a aVar) {
        d.c(aVar);
        File file = new File(aVar.e);
        if (inMobiFilesBridge.fileExists(file)) {
            inMobiFilesBridge.fileDelete(file);
        }
    }

    public final void a(final b bVar) {
        inMobiThreadBridge.executorExecute(this.c, new Runnable() { // from class: com.inmobi.ads.cache.AssetStore.5
            @Override // java.lang.Runnable
            public final void run() {
                AssetStore.this.b(bVar);
                String unused = AssetStore.f;
                new StringBuilder("Attempting to cache ").append(bVar.b.size()).append("remote URLs ");
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (String str : bVar.b) {
                    int length = str.trim().length();
                    if (length > 0 && str.contains("mp4")) {
                        arrayList2.add(str);
                    } else if (length > 0 && str.endsWith("gif")) {
                        arrayList3.add(str);
                    } else {
                        arrayList.add(str);
                    }
                }
                AssetStore.a(AssetStore.this, arrayList);
                AssetStore.this.e();
                AssetStore.this.f();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    AssetStore.this.d((String) it.next());
                }
                AssetStore.b(AssetStore.this, arrayList3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(@NonNull final String str) {
        com.inmobi.ads.cache.a aVarA = d.a(str);
        if (aVarA != null && aVarA.a()) {
            new StringBuilder("Cache hit; file exists location on disk (").append(aVarA.e).append(")");
            c(aVarA);
        } else {
            com.inmobi.ads.cache.a aVarA2 = new com.inmobi.ads.cache.a.C0094a().a(str, this.b.a, this.b.e).a();
            if (d.a(str) == null) {
                this.a.a(aVarA2);
            }
            inMobiThreadBridge.executorExecute(this.h, new Runnable() { // from class: com.inmobi.ads.cache.AssetStore.6
                @Override // java.lang.Runnable
                public final void run() {
                    d unused = AssetStore.this.a;
                    com.inmobi.ads.cache.a aVarA3 = d.a(str);
                    if (aVarA3 != null) {
                        if (aVarA3.a()) {
                            AssetStore.this.c(aVarA3);
                        } else if (AssetStore.this.a(aVarA3, AssetStore.this.r)) {
                            String unused2 = AssetStore.f;
                            new StringBuilder("Cache miss; attempting to cache asset: ").append(str);
                        } else {
                            String unused3 = AssetStore.f;
                            new StringBuilder("Cache miss; but already attempting: ").append(str);
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(com.inmobi.ads.cache.a aVar) {
        File file = new File(aVar.e);
        long jMin = Math.min(System.currentTimeMillis() + (aVar.h - aVar.f), System.currentTimeMillis() + (1000 * this.b.e));
        com.inmobi.ads.cache.a.C0094a c0094a = new com.inmobi.ads.cache.a.C0094a();
        String str = aVar.d;
        String str2 = aVar.e;
        int i = this.b.a;
        long j = aVar.i;
        c0094a.c = str;
        c0094a.d = str2;
        c0094a.b = i;
        c0094a.g = jMin;
        c0094a.h = j;
        com.inmobi.ads.cache.a aVarA = c0094a.a();
        aVarA.f = System.currentTimeMillis();
        d.b(aVarA);
        aVarA.k = c.a(aVar, file, aVar.f, aVar.f);
        aVarA.j = true;
        a(aVarA, true);
    }

    /* JADX INFO: loaded from: classes2.dex */
    private class PicassoCallback implements Callback {
        private CountDownLatch b;
        private String c;

        PicassoCallback(CountDownLatch countDownLatch, String str) {
            this.b = countDownLatch;
            this.c = str;
        }

        @Override // com.squareup.picasso.Callback
        public void onSuccess() {
            AssetStore.this.a(this.c);
            this.b.countDown();
        }

        @Override // com.squareup.picasso.Callback
        public void onError() {
            AssetStore.this.b(this.c);
            this.b.countDown();
        }
    }

    @TargetApi(23)
    private void g() {
        g.a();
        g.a(this.m, "android.net.conn.CONNECTIVITY_CHANGE");
        if (Build.VERSION.SDK_INT >= 23) {
            g.a();
            g.a(this.n, "android.os.action.DEVICE_IDLE_MODE_CHANGED");
        }
    }

    @TargetApi(23)
    private void h() {
        g.a();
        g.a("android.net.conn.CONNECTIVITY_CHANGE", this.m);
        if (Build.VERSION.SDK_INT >= 23) {
            g.a();
            g.a("android.os.action.DEVICE_IDLE_MODE_CHANGED", this.n);
        }
    }

    public final void c() {
        synchronized (e) {
            this.k.set(false);
            this.l.clear();
            if (this.j != null) {
                this.j.getLooper().quit();
                this.j.interrupt();
                this.j = null;
                this.i = null;
            }
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static final class a extends Handler {
        private WeakReference<AssetStore> a;
        private final e b;

        a(@NonNull Looper looper, @NonNull AssetStore assetStore) {
            super(looper);
            this.a = new WeakReference<>(assetStore);
            this.b = new e() { // from class: com.inmobi.ads.cache.AssetStore.a.1
                @Override // com.inmobi.ads.cache.e
                public final void a(com.inmobi.commons.core.network.d dVar, String str, com.inmobi.ads.cache.a aVar) {
                    AssetStore assetStore2 = (AssetStore) a.this.a.get();
                    if (assetStore2 != null) {
                        String unused = AssetStore.f;
                        new StringBuilder("Asset fetch succeeded for URL ").append(aVar.d).append(" Updating location on disk (file://").append(str).append(")");
                        com.inmobi.ads.cache.a aVarA = new com.inmobi.ads.cache.a.C0094a().a(aVar.d, str, dVar, assetStore2.b.a, assetStore2.b.e).a();
                        d unused2 = assetStore2.a;
                        d.b(aVarA);
                        aVarA.k = aVar.k;
                        aVarA.a = aVar.a;
                        assetStore2.a(aVarA, true);
                        a.this.a();
                        return;
                    }
                    String unused3 = AssetStore.f;
                }

                @Override // com.inmobi.ads.cache.e
                public final void a(com.inmobi.ads.cache.a aVar) {
                    AssetStore assetStore2 = (AssetStore) a.this.a.get();
                    if (assetStore2 != null) {
                        String unused = AssetStore.f;
                        new StringBuilder("Asset fetch failed for remote URL (").append(aVar.d).append(")");
                        assetStore2.c(aVar.d);
                        if (aVar.c <= 0) {
                            assetStore2.a(aVar, false);
                            a.this.a(aVar);
                            return;
                        }
                        aVar.c--;
                        aVar.f = System.currentTimeMillis();
                        d unused2 = assetStore2.a;
                        d.b(aVar);
                        a.this.b();
                        return;
                    }
                    String unused3 = AssetStore.f;
                }
            };
        }

        /* JADX WARN: Code duplicated, block: B:17:0x004e A[Catch: Exception -> 0x0055, TRY_LEAVE, TryCatch #1 {Exception -> 0x0055, blocks: (B:3:0x0001, B:4:0x0003, B:6:0x0007, B:8:0x000f, B:10:0x001d, B:11:0x002d, B:12:0x003a, B:14:0x0040, B:17:0x004e, B:21:0x0066, B:28:0x0090, B:32:0x00a8, B:34:0x00b0, B:36:0x00c5, B:37:0x00ca, B:39:0x00d0, B:41:0x00df, B:42:0x00ec, B:44:0x00f2, B:45:0x00fb, B:47:0x0103, B:48:0x0133, B:49:0x0147, B:50:0x0153, B:52:0x0161, B:53:0x0167, B:54:0x016a, B:23:0x007b, B:25:0x0084, B:30:0x00a3), top: B:61:0x0001, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:21:0x0066 A[Catch: Exception -> 0x0055, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x0055, blocks: (B:3:0x0001, B:4:0x0003, B:6:0x0007, B:8:0x000f, B:10:0x001d, B:11:0x002d, B:12:0x003a, B:14:0x0040, B:17:0x004e, B:21:0x0066, B:28:0x0090, B:32:0x00a8, B:34:0x00b0, B:36:0x00c5, B:37:0x00ca, B:39:0x00d0, B:41:0x00df, B:42:0x00ec, B:44:0x00f2, B:45:0x00fb, B:47:0x0103, B:48:0x0133, B:49:0x0147, B:50:0x0153, B:52:0x0161, B:53:0x0167, B:54:0x016a, B:23:0x007b, B:25:0x0084, B:30:0x00a3), top: B:61:0x0001, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:25:0x0084 A[Catch: Exception -> 0x008f, TRY_LEAVE, TryCatch #0 {Exception -> 0x008f, blocks: (B:23:0x007b, B:25:0x0084, B:30:0x00a3), top: B:59:0x007b, outer: #1 }] */
        /* JADX WARN: Code duplicated, block: B:30:0x00a3 A[Catch: Exception -> 0x008f, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x008f, blocks: (B:23:0x007b, B:25:0x0084, B:30:0x00a3), top: B:59:0x007b, outer: #1 }] */
        /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v23 com.inmobi.ads.cache.a, still in use, count: 2, list:
              (r1v23 com.inmobi.ads.cache.a) from 0x0046: INVOKE (r1v23 com.inmobi.ads.cache.a) VIRTUAL call: com.inmobi.ads.cache.a.a():boolean A[Catch: Exception -> 0x0055, MD:():boolean (m), WRAPPED] (LINE:774)
              (r1v23 com.inmobi.ads.cache.a) from 0x004c: PHI (r1 I:??) = (r1v14 com.inmobi.ads.cache.a), (r1v23 com.inmobi.ads.cache.a) binds: [B:56:0x016f, B:63:0x004c] A[DONT_GENERATE, DONT_INLINE]
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
            	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
            	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
            	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
            	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
            	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
            	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
            	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
            */
        @Override // android.os.Handler
        public final void handleMessage(android.os.Message r9) {
            /*
                Method dump skipped, instruction units count: 386
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.inmobi.ads.cache.AssetStore.a.handleMessage(android.os.Message):void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(com.inmobi.ads.cache.a aVar) {
            try {
                Message messageObtain = Message.obtain();
                messageObtain.what = 4;
                messageObtain.obj = aVar;
                sendMessage(messageObtain);
            } catch (Exception e) {
                String unused = AssetStore.f;
                new StringBuilder("Encountered unexpected error in Asset fetch handler").append(e.getMessage());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            try {
                sendEmptyMessage(3);
            } catch (Exception e) {
                String unused = AssetStore.f;
                new StringBuilder("Encountered unexpected error in Asset fetch handler").append(e.getMessage());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b() {
            try {
                sendEmptyMessage(1);
            } catch (Exception e) {
                String unused = AssetStore.f;
                new StringBuilder("Encountered unexpected error in Asset fetch handler").append(e.getMessage());
            }
        }
    }

    static /* synthetic */ void c(AssetStore assetStore) {
        if (assetStore.d.get()) {
            return;
        }
        assetStore.b();
    }

    static /* synthetic */ void a(AssetStore assetStore, List list) {
        CountDownLatch countDownLatch = new CountDownLatch(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            try {
                safedk_RequestCreator_fetch_9b711bebc029ff8c6fcef79e7e3031bd(safedk_Picasso_load_d97368331abef2da89bcfffedb5e1ffb(be.a(com.inmobi.commons.a.a.b()), str), assetStore.new PicassoCallback(countDownLatch, str));
            } catch (Exception e2) {
                countDownLatch.countDown();
            }
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException e3) {
        }
    }

    static /* synthetic */ void b(AssetStore assetStore, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            assetStore.d((String) it.next());
        }
    }
}
