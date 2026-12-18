package okhttp3.hyprmx.internal.connection;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.List;
import okhttp3.hyprmx.Address;
import okhttp3.hyprmx.Call;
import okhttp3.hyprmx.ConnectionPool;
import okhttp3.hyprmx.EventListener;
import okhttp3.hyprmx.Interceptor;
import okhttp3.hyprmx.OkHttpClient;
import okhttp3.hyprmx.Route;
import okhttp3.hyprmx.internal.Internal;
import okhttp3.hyprmx.internal.Util;
import okhttp3.hyprmx.internal.http.HttpCodec;
import okhttp3.hyprmx.internal.http2.ConnectionShutdownException;
import okhttp3.hyprmx.internal.http2.ErrorCode;
import okhttp3.hyprmx.internal.http2.StreamResetException;

/* JADX INFO: loaded from: classes3.dex */
public final class StreamAllocation {
    static final /* synthetic */ boolean a = false;
    public final Address address;
    private RouteSelector.Selection b;
    private Route c;
    public final Call call;
    private final ConnectionPool d;
    private final Object e;
    public final EventListener eventListener;
    private final RouteSelector f;
    private int g;
    private RealConnection h;
    private boolean i;
    private boolean j;
    private boolean k;
    private HttpCodec l;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/internal/connection/StreamAllocation;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/internal/connection/StreamAllocation;-><clinit>()V");
            safedk_StreamAllocation_clinit_8a870d0d2cc8cfcee1064dab508c7875();
            startTimeStats.stopMeasure("Lokhttp3/hyprmx/internal/connection/StreamAllocation;-><clinit>()V");
        }
    }

    static void safedk_StreamAllocation_clinit_8a870d0d2cc8cfcee1064dab508c7875() {
        a = !StreamAllocation.class.desiredAssertionStatus();
    }

    public StreamAllocation(ConnectionPool connectionPool, Address address, Call call, EventListener eventListener, Object callStackTrace) {
        this.d = connectionPool;
        this.address = address;
        this.call = call;
        this.eventListener = eventListener;
        this.f = new RouteSelector(address, a(), call, eventListener);
        this.e = callStackTrace;
    }

    public final HttpCodec newStream(OkHttpClient client, Interceptor.Chain chain, boolean doExtensiveHealthChecks) {
        try {
            HttpCodec httpCodecNewCodec = a(chain.connectTimeoutMillis(), chain.readTimeoutMillis(), chain.writeTimeoutMillis(), client.retryOnConnectionFailure(), doExtensiveHealthChecks).newCodec(client, chain, this);
            synchronized (this.d) {
                this.l = httpCodecNewCodec;
            }
            return httpCodecNewCodec;
        } catch (IOException e) {
            throw new RouteException(e);
        }
    }

    private RealConnection a(int i, int i2, int i3, boolean z, boolean z2) throws Throwable {
        RealConnection realConnectionA;
        while (true) {
            realConnectionA = a(i, i2, i3, z);
            synchronized (this.d) {
                if (realConnectionA.successCount != 0) {
                    if (realConnectionA.isHealthy(z2)) {
                        break;
                    }
                    noNewStreams();
                } else {
                    break;
                }
            }
        }
        return realConnectionA;
    }

    private RealConnection a(int i, int i2, int i3, boolean z) throws Throwable {
        RealConnection realConnection;
        Socket socketA;
        RealConnection realConnection2;
        boolean z2 = false;
        RealConnection realConnection3 = null;
        Route route = null;
        synchronized (this.d) {
            if (this.j) {
                throw new IllegalStateException("released");
            }
            if (this.l != null) {
                throw new IllegalStateException("codec != null");
            }
            if (this.k) {
                throw new IOException("Canceled");
            }
            realConnection = this.h;
            if (!a && !Thread.holdsLock(this.d)) {
                throw new AssertionError();
            }
            RealConnection realConnection4 = this.h;
            if (realConnection4 != null && realConnection4.noNewStreams) {
                socketA = a(false, false, true);
            } else {
                socketA = null;
            }
            if (this.h != null) {
                realConnection3 = this.h;
                realConnection = null;
            }
            if (!this.i) {
                realConnection = null;
            }
            if (realConnection3 == null) {
                Internal.instance.get(this.d, this.address, this, null);
                if (this.h != null) {
                    z2 = true;
                    realConnection3 = this.h;
                } else {
                    route = this.c;
                }
            }
        }
        Util.closeQuietly(socketA);
        if (realConnection != null) {
            this.eventListener.connectionReleased(this.call, realConnection);
        }
        if (z2) {
            this.eventListener.connectionAcquired(this.call, realConnection3);
        }
        if (realConnection3 != null) {
            return realConnection3;
        }
        boolean z3 = false;
        if (route == null && (this.b == null || !this.b.hasNext())) {
            z3 = true;
            this.b = this.f.next();
        }
        synchronized (this.d) {
            if (this.k) {
                throw new IOException("Canceled");
            }
            if (!z3) {
                realConnection2 = realConnection3;
                break;
            }
            List<Route> all = this.b.getAll();
            int size = all.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    realConnection2 = realConnection3;
                    break;
                }
                Route route2 = all.get(i4);
                Internal.instance.get(this.d, this.address, this, route2);
                if (this.h == null) {
                    i4++;
                } else {
                    z2 = true;
                    RealConnection realConnection5 = this.h;
                    this.c = route2;
                    realConnection2 = realConnection5;
                    break;
                }
            }
            if (!z2) {
                Route next = route == null ? this.b.next() : route;
                this.c = next;
                this.g = 0;
                realConnection2 = new RealConnection(this.d, next);
                acquire(realConnection2, false);
            }
        }
        if (z2) {
            this.eventListener.connectionAcquired(this.call, realConnection2);
            return realConnection2;
        }
        realConnection2.connect(i, i2, i3, z, this.call, this.eventListener);
        a().connected(realConnection2.route());
        Socket socketDeduplicate = null;
        synchronized (this.d) {
            this.i = true;
            Internal.instance.put(this.d, realConnection2);
            if (realConnection2.isMultiplexed()) {
                socketDeduplicate = Internal.instance.deduplicate(this.d, this.address, this);
                realConnection2 = this.h;
            }
        }
        Util.closeQuietly(socketDeduplicate);
        this.eventListener.connectionAcquired(this.call, realConnection2);
        return realConnection2;
    }

    public final void streamFinished(boolean noNewStreams, HttpCodec codec, long bytesRead, IOException e) {
        RealConnection realConnection;
        Socket socketA;
        boolean z;
        this.eventListener.responseBodyEnd(this.call, bytesRead);
        synchronized (this.d) {
            if (codec != null) {
                if (codec == this.l) {
                    if (!noNewStreams) {
                        this.h.successCount++;
                    }
                    realConnection = this.h;
                    socketA = a(noNewStreams, false, true);
                    if (this.h != null) {
                        realConnection = null;
                    }
                    z = this.j;
                }
            }
            throw new IllegalStateException("expected " + this.l + " but was " + codec);
        }
        Util.closeQuietly(socketA);
        if (realConnection != null) {
            this.eventListener.connectionReleased(this.call, realConnection);
        }
        if (e != null) {
            this.eventListener.callFailed(this.call, e);
        } else if (z) {
            this.eventListener.callEnd(this.call);
        }
    }

    public final HttpCodec codec() {
        HttpCodec httpCodec;
        synchronized (this.d) {
            httpCodec = this.l;
        }
        return httpCodec;
    }

    private RouteDatabase a() {
        return Internal.instance.routeDatabase(this.d);
    }

    public final synchronized RealConnection connection() {
        return this.h;
    }

    public final void release() {
        RealConnection realConnection;
        Socket socketA;
        synchronized (this.d) {
            realConnection = this.h;
            socketA = a(false, true, false);
            if (this.h != null) {
                realConnection = null;
            }
        }
        Util.closeQuietly(socketA);
        if (realConnection != null) {
            this.eventListener.connectionReleased(this.call, realConnection);
        }
    }

    public final void noNewStreams() {
        RealConnection realConnection;
        Socket socketA;
        synchronized (this.d) {
            realConnection = this.h;
            socketA = a(true, false, false);
            if (this.h != null) {
                realConnection = null;
            }
        }
        Util.closeQuietly(socketA);
        if (realConnection != null) {
            this.eventListener.connectionReleased(this.call, realConnection);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0061  */
    private Socket a(boolean z, boolean z2, boolean z3) {
        Socket socket;
        if (!a && !Thread.holdsLock(this.d)) {
            throw new AssertionError();
        }
        if (z3) {
            this.l = null;
        }
        if (z2) {
            this.j = true;
        }
        if (this.h == null) {
            return null;
        }
        if (z) {
            this.h.noNewStreams = true;
        }
        if (this.l != null) {
            return null;
        }
        if (!this.j && !this.h.noNewStreams) {
            return null;
        }
        a(this.h);
        if (this.h.allocations.isEmpty()) {
            this.h.idleAtNanos = System.nanoTime();
            if (Internal.instance.connectionBecameIdle(this.d, this.h)) {
                socket = this.h.socket();
            } else {
                socket = null;
            }
        } else {
            socket = null;
        }
        this.h = null;
        return socket;
    }

    public final void cancel() {
        HttpCodec httpCodec;
        RealConnection realConnection;
        synchronized (this.d) {
            this.k = true;
            httpCodec = this.l;
            realConnection = this.h;
        }
        if (httpCodec != null) {
            httpCodec.cancel();
        } else if (realConnection != null) {
            realConnection.cancel();
        }
    }

    public final void streamFailed(IOException e) {
        RealConnection realConnection;
        Socket socketA;
        boolean z = false;
        boolean z2 = true;
        synchronized (this.d) {
            if (e instanceof StreamResetException) {
                StreamResetException streamResetException = (StreamResetException) e;
                if (streamResetException.errorCode == ErrorCode.REFUSED_STREAM) {
                    this.g++;
                }
                if (streamResetException.errorCode != ErrorCode.REFUSED_STREAM || this.g > 1) {
                    this.c = null;
                    z = true;
                }
                z2 = z;
            } else if (this.h == null || (this.h.isMultiplexed() && !(e instanceof ConnectionShutdownException))) {
                z2 = false;
            } else if (this.h.successCount == 0) {
                if (this.c != null && e != null) {
                    this.f.connectFailed(this.c, e);
                }
                this.c = null;
            }
            realConnection = this.h;
            socketA = a(z2, false, true);
            if (this.h != null || !this.i) {
                realConnection = null;
            }
        }
        Util.closeQuietly(socketA);
        if (realConnection != null) {
            this.eventListener.connectionReleased(this.call, realConnection);
        }
    }

    public final void acquire(RealConnection connection, boolean reportedAcquired) {
        if (!a && !Thread.holdsLock(this.d)) {
            throw new AssertionError();
        }
        if (this.h != null) {
            throw new IllegalStateException();
        }
        this.h = connection;
        this.i = reportedAcquired;
        connection.allocations.add(new StreamAllocationReference(this, this.e));
    }

    private void a(RealConnection realConnection) {
        int size = realConnection.allocations.size();
        for (int i = 0; i < size; i++) {
            if (realConnection.allocations.get(i).get() == this) {
                realConnection.allocations.remove(i);
                return;
            }
        }
        throw new IllegalStateException();
    }

    public final Socket releaseAndAcquire(RealConnection newConnection) {
        if (!a && !Thread.holdsLock(this.d)) {
            throw new AssertionError();
        }
        if (this.l != null || this.h.allocations.size() != 1) {
            throw new IllegalStateException();
        }
        Reference<StreamAllocation> reference = this.h.allocations.get(0);
        Socket socketA = a(true, false, false);
        this.h = newConnection;
        newConnection.allocations.add(reference);
        return socketA;
    }

    public final boolean hasMoreRoutes() {
        return this.c != null || (this.b != null && this.b.hasNext()) || this.f.hasNext();
    }

    public final String toString() {
        RealConnection realConnectionConnection = connection();
        return realConnectionConnection != null ? realConnectionConnection.toString() : this.address.toString();
    }

    /* JADX INFO: loaded from: classes.dex */
    public static final class StreamAllocationReference extends WeakReference<StreamAllocation> {
        public final Object callStackTrace;

        StreamAllocationReference(StreamAllocation referent, Object callStackTrace) {
            super(referent);
            this.callStackTrace = callStackTrace;
        }
    }
}
