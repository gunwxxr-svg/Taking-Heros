package com.facebook.ads.internal.v.b;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import com.safedk.android.internal.partials.FacebookAudienceNetworkNetworkBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkThreadBridge;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    private final Object a;
    private final ExecutorService b;
    private final Map<String, g> c;
    private final ServerSocket d;
    private final int e;
    private final Thread f;
    private final com.facebook.ads.internal.v.b.c g;
    private boolean h;

    /* JADX INFO: loaded from: classes3.dex */
    public static final class a {
        private File a;
        private com.facebook.ads.internal.v.b.a.a c = new com.facebook.ads.internal.v.b.a.g(67108864);
        private com.facebook.ads.internal.v.b.a.c b = new com.facebook.ads.internal.v.b.a.f();

        public a(Context context) {
            this.a = o.a(context);
        }

        static /* synthetic */ com.facebook.ads.internal.v.b.c a(a aVar) {
            return new com.facebook.ads.internal.v.b.c(aVar.a, aVar.b, aVar.c);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class b implements Callable<Boolean> {
        private b() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() {
            return Boolean.valueOf(f.this.c());
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class c implements Callable<Boolean> {
        private final String b;

        public c(String str) {
            this.b = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() {
            return Boolean.valueOf(f.this.c(this.b));
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private final class d implements Runnable {
        private final Socket b;

        public d(Socket socket) {
            this.b = socket;
        }

        @Override // java.lang.Runnable
        public void run() {
            f.a(f.this, this.b);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private final class e implements Runnable {
        private final CountDownLatch b;

        public e(CountDownLatch countDownLatch) {
            this.b = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.countDown();
            f.a(f.this);
        }
    }

    public f(Context context) {
        this(a.a(new a(context)));
    }

    private f(com.facebook.ads.internal.v.b.c cVar) {
        this.a = new Object();
        this.b = Executors.newFixedThreadPool(8);
        this.c = new ConcurrentHashMap();
        this.g = (com.facebook.ads.internal.v.b.c) j.a(cVar);
        try {
            this.d = FacebookAudienceNetworkNetworkBridge.serverSocketCtor(0, 8, FacebookAudienceNetworkNetworkBridge.getByName("127.0.0.1"));
            this.e = this.d.getLocalPort();
            CountDownLatch countDownLatch = new CountDownLatch(1);
            this.f = new Thread(new e(countDownLatch));
            FacebookAudienceNetworkThreadBridge.threadStart(this.f);
            countDownLatch.await();
            Log.i("ProxyCache", "Proxy cache server started. Ping it...");
            b();
        } catch (IOException | InterruptedException e2) {
            this.b.shutdown();
            throw new IllegalStateException("Error starting local proxy server", e2);
        }
    }

    static /* synthetic */ void a(f fVar) {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                Socket socketServerSocketAccept = FacebookAudienceNetworkNetworkBridge.serverSocketAccept(fVar.d);
                Log.d("ProxyCache", "Accept new socket " + socketServerSocketAccept);
                fVar.b.submit(fVar.new d(socketServerSocketAccept));
            } catch (IOException e2) {
                fVar.a(new l("Error during waiting connection", e2));
                return;
            }
        }
    }

    static /* synthetic */ void a(f fVar, Socket socket) {
        try {
            try {
                com.facebook.ads.internal.v.b.d dVarA = com.facebook.ads.internal.v.b.d.a(FacebookAudienceNetworkNetworkBridge.socketGetInputStream(socket));
                Log.i("ProxyCache", "Request to cache proxy:" + dVarA);
                String strB = m.b(dVarA.a);
                if ("ping".equals(strB)) {
                    OutputStream outputStreamSocketGetOutputStream = FacebookAudienceNetworkNetworkBridge.socketGetOutputStream(socket);
                    outputStreamSocketGetOutputStream.write("HTTP/1.1 200 OK\n\n".getBytes());
                    outputStreamSocketGetOutputStream.write("ping ok".getBytes());
                } else {
                    fVar.e(strB).a(dVarA, socket);
                }
                fVar.a(socket);
                Log.d("ProxyCache", "Opened connections: " + fVar.d());
            } catch (l e2) {
                e = e2;
                fVar.a(new l("Error processing request", e));
                fVar.a(socket);
                Log.d("ProxyCache", "Opened connections: " + fVar.d());
            } catch (SocketException e3) {
                Log.d("ProxyCache", "Closing socket... Socket is closed by client.");
                fVar.a(socket);
                Log.d("ProxyCache", "Opened connections: " + fVar.d());
            } catch (IOException e4) {
                e = e4;
                fVar.a(new l("Error processing request", e));
                fVar.a(socket);
                Log.d("ProxyCache", "Opened connections: " + fVar.d());
            }
        } catch (Throwable th) {
            fVar.a(socket);
            Log.d("ProxyCache", "Opened connections: " + fVar.d());
            throw th;
        }
    }

    private void a(Throwable th) {
        Log.e("ProxyCache", "HttpProxyCacheServer error", th);
    }

    private void a(Socket socket) {
        try {
            if (!socket.isInputShutdown()) {
                socket.shutdownInput();
            }
        } catch (SocketException e2) {
            Log.d("ProxyCache", "Releasing input stream... Socket is closed by client.");
        } catch (IOException e3) {
            a(new l("Error closing socket input stream", e3));
        }
        try {
            if (socket.isOutputShutdown()) {
                socket.shutdownOutput();
            }
        } catch (IOException e4) {
            a(new l("Error closing socket output stream", e4));
        }
        try {
            if (socket.isClosed()) {
                return;
            }
            socket.close();
        } catch (IOException e5) {
            a(new l("Error closing socket", e5));
        }
    }

    private void b() {
        int i = com.safedk.android.internal.c.a;
        int i2 = 0;
        while (i2 < 3) {
            try {
                this.h = ((Boolean) this.b.submit(new b()).get(i, TimeUnit.MILLISECONDS)).booleanValue();
                if (this.h) {
                    return;
                } else {
                    SystemClock.sleep(i);
                }
            } catch (InterruptedException | ExecutionException | TimeoutException e2) {
                Log.e("ProxyCache", "Error pinging server [attempt: " + i2 + ", timeout: " + i + "]. ", e2);
            }
            i *= 2;
            i2++;
        }
        Log.e("ProxyCache", "Shutdown server... Error pinging server [attempts: " + i2 + ", max timeout: " + (i / 2) + "].");
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c() throws l {
        h hVar = new h(d("ping"));
        try {
            byte[] bytes = "ping ok".getBytes();
            hVar.a(0);
            byte[] bArr = new byte[bytes.length];
            hVar.a(bArr);
            boolean zEquals = Arrays.equals(bytes, bArr);
            Log.d("ProxyCache", "Ping response: `" + new String(bArr) + "`, pinged? " + zEquals);
            return zEquals;
        } catch (l e2) {
            Log.e("ProxyCache", "Error reading ping response", e2);
            return false;
        } finally {
            hVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c(String str) throws l {
        boolean z = false;
        h hVar = new h(d(str));
        try {
            try {
                hVar.a(0);
                do {
                } while (hVar.a(new byte[8192]) != -1);
                hVar.b();
                z = true;
            } catch (l e2) {
                Log.e("ProxyCache", "Error reading url", e2);
                hVar.b();
            }
            return z;
        } catch (Throwable th) {
            hVar.b();
            throw th;
        }
    }

    private int d() {
        int iB;
        synchronized (this.a) {
            Iterator<g> it = this.c.values().iterator();
            iB = 0;
            while (it.hasNext()) {
                iB = it.next().b() + iB;
            }
        }
        return iB;
    }

    private String d(String str) {
        return String.format(Locale.US, "http://%s:%d/%s", "127.0.0.1", Integer.valueOf(this.e), m.a(str));
    }

    private g e(String str) {
        g gVar;
        synchronized (this.a) {
            gVar = this.c.get(str);
            if (gVar == null) {
                gVar = new g(str, this.g);
                this.c.put(str, gVar);
            }
        }
        return gVar;
    }

    public void a() {
        Log.i("ProxyCache", "Shutdown proxy server");
        synchronized (this.a) {
            Iterator<g> it = this.c.values().iterator();
            while (it.hasNext()) {
                it.next().a();
            }
            this.c.clear();
        }
        this.f.interrupt();
        try {
            if (this.d.isClosed()) {
                return;
            }
            this.d.close();
        } catch (IOException e2) {
            a(new l("Error shutting down proxy server", e2));
        }
    }

    public boolean a(String str) {
        int i = 0;
        int i2 = 300;
        while (i < 3) {
            try {
                if (((Boolean) this.b.submit(new c(str)).get()).booleanValue()) {
                    return true;
                }
                SystemClock.sleep(i2);
            } catch (InterruptedException | ExecutionException e2) {
                Log.e("ProxyCache", "Error precaching url [attempt: " + i + ", url: " + str + "]. ", e2);
            }
            i2 *= 2;
            i++;
        }
        Log.e("ProxyCache", "Shutdown server... Error precaching url [attempts: " + i + ", url: " + str + "].");
        a();
        return false;
    }

    public String b(String str) {
        if (!this.h) {
            Log.e("ProxyCache", "Proxy server isn't pinged. Caching doesn't work.");
        }
        return this.h ? d(str) : str;
    }
}
