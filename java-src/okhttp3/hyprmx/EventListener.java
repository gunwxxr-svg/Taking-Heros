package okhttp3.hyprmx;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class EventListener {
    public static final EventListener NONE = null;

    /* JADX INFO: loaded from: classes4.dex */
    public interface Factory {
        EventListener create(Call call);
    }

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/EventListener;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/EventListener;-><clinit>()V");
            safedk_EventListener_clinit_a100671d2d0074f21c728c604c7d1f9f();
            startTimeStats.stopMeasure("Lokhttp3/hyprmx/EventListener;-><clinit>()V");
        }
    }

    static void safedk_EventListener_clinit_a100671d2d0074f21c728c604c7d1f9f() {
        NONE = new EventListener() { // from class: okhttp3.hyprmx.EventListener.1
        };
    }

    static Factory a(EventListener eventListener) {
        return new Factory() { // from class: okhttp3.hyprmx.EventListener.2
            @Override // okhttp3.hyprmx.EventListener.Factory
            public final EventListener create(Call call) {
                return EventListener.this;
            }
        };
    }

    public void callStart(Call call) {
    }

    public void dnsStart(Call call, String domainName) {
    }

    public void dnsEnd(Call call, String domainName, @Nullable List<InetAddress> inetAddressList) {
    }

    public void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
    }

    public void secureConnectStart(Call call) {
    }

    public void secureConnectEnd(Call call, @Nullable Handshake handshake) {
    }

    public void connectEnd(Call call, InetSocketAddress inetSocketAddress, @Nullable Proxy proxy, @Nullable Protocol protocol) {
    }

    public void connectFailed(Call call, InetSocketAddress inetSocketAddress, @Nullable Proxy proxy, @Nullable Protocol protocol, @Nullable IOException ioe) {
    }

    public void connectionAcquired(Call call, Connection connection) {
    }

    public void connectionReleased(Call call, Connection connection) {
    }

    public void requestHeadersStart(Call call) {
    }

    public void requestHeadersEnd(Call call, Request request) {
    }

    public void requestBodyStart(Call call) {
    }

    public void requestBodyEnd(Call call, long byteCount) {
    }

    public void responseHeadersStart(Call call) {
    }

    public void responseHeadersEnd(Call call, Response response) {
    }

    public void responseBodyStart(Call call) {
    }

    public void responseBodyEnd(Call call, long byteCount) {
    }

    public void callEnd(Call call) {
    }

    public void callFailed(Call call, IOException ioe) {
    }
}
