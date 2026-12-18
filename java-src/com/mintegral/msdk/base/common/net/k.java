package com.mintegral.msdk.base.common.net;

import android.os.SystemClock;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLKeyException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import org.apache.http.NoHttpResponseException;

/* JADX INFO: compiled from: CommonRequestExceptionManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class k {
    private static HashSet<Class<? extends Exception>> a;
    private static HashSet<Class<? extends Exception>> b;
    private static HashMap<Class<? extends Exception>, Integer> c;
    private int d;
    private int e;
    private int f;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/common/net/k;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/net/k;-><clinit>()V");
            safedk_k_clinit_f3cd620da3bccadfbb67fd06d08401b9();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/net/k;-><clinit>()V");
        }
    }

    static void safedk_k_clinit_f3cd620da3bccadfbb67fd06d08401b9() {
        a = new HashSet<>();
        b = new HashSet<>();
        c = new HashMap<>();
        a.add(NoHttpResponseException.class);
        a.add(UnknownHostException.class);
        a.add(SocketTimeoutException.class);
        a.add(SocketException.class);
        a.add(ConnectException.class);
        b.add(InterruptedException.class);
        b.add(SSLHandshakeException.class);
        b.add(SSLKeyException.class);
        b.add(SSLPeerUnverifiedException.class);
        b.add(SSLProtocolException.class);
        b.add(SSLException.class);
        b.add(NullPointerException.class);
        c.put(SSLException.class, 6);
        c.put(SocketTimeoutException.class, 3);
        c.put(SocketException.class, 2);
        c.put(NoHttpResponseException.class, 8);
        c.put(SSLHandshakeException.class, 6);
        c.put(SSLKeyException.class, 6);
        c.put(SSLPeerUnverifiedException.class, 6);
        c.put(SSLProtocolException.class, 6);
        c.put(SSLException.class, 6);
        c.put(InterruptedException.class, -2);
        c.put(IOException.class, 2);
        c.put(NullPointerException.class, 4);
        c.put(Exception.class, 5);
    }

    k(int i, int i2) {
        this.d = i;
        this.e = i2;
    }

    final a a(Exception exc) {
        a aVar = new a();
        if (this.f < this.d) {
            if (a(a, exc)) {
                aVar.b = true;
            } else {
                a(b, exc);
                aVar.b = false;
            }
        } else {
            aVar.b = false;
        }
        if (aVar.b) {
            com.mintegral.msdk.base.utils.h.a("CommonRequestExceptionManager", exc);
            SystemClock.sleep(this.e);
            int i = this.f + 1;
            this.f = i;
            aVar.c = i;
        } else {
            com.mintegral.msdk.base.utils.h.b("CommonRequestExceptionManager", "httprequest exception stop retry " + exc.getClass().getSimpleName(), exc);
        }
        Integer num = c.get(exc.getClass());
        if (num == null) {
            num = 5;
        }
        aVar.a = num.intValue();
        return aVar;
    }

    final void a() {
        this.f = 0;
    }

    private static boolean a(HashSet<Class<? extends Exception>> hashSet, Throwable th) {
        Iterator<Class<? extends Exception>> it = hashSet.iterator();
        while (it.hasNext()) {
            if (it.next().isInstance(th)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: compiled from: CommonRequestExceptionManager.java */
    static class a {
        int a;
        boolean b;
        int c;

        a() {
        }
    }
}
