package okhttp3;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.net.InetAddress;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
abstract class EventListener {
    public static final EventListener NONE = null;

    /* JADX INFO: loaded from: classes4.dex */
    public interface Factory {
        EventListener create(Call call);
    }

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/EventListener;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/EventListener;-><clinit>()V");
            safedk_EventListener_clinit_b35cc14173fca6d0dcc7c14ea4c68a44();
            startTimeStats.stopMeasure("Lokhttp3/EventListener;-><clinit>()V");
        }
    }

    EventListener() {
    }

    static void safedk_EventListener_clinit_b35cc14173fca6d0dcc7c14ea4c68a44() {
        NONE = new EventListener() { // from class: okhttp3.EventListener.1
        };
    }

    static Factory factory(EventListener listener) {
        return new Factory() { // from class: okhttp3.EventListener.2
            @Override // okhttp3.EventListener.Factory
            public EventListener create(Call call) {
                return EventListener.this;
            }
        };
    }

    public void fetchStart(Call call) {
    }

    public void dnsStart(Call call, String domainName) {
    }

    public void dnsEnd(Call call, String domainName, List<InetAddress> inetAddressList, Throwable throwable) {
    }

    public void connectStart(Call call, InetAddress address, int port) {
    }

    public void secureConnectStart(Call call) {
    }

    public void secureConnectEnd(Call call, Handshake handshake, Throwable throwable) {
    }

    public void connectEnd(Call call, InetAddress address, int port, String protocol, Throwable throwable) {
    }

    public void requestHeadersStart(Call call) {
    }

    public void requestHeadersEnd(Call call, Throwable throwable) {
    }

    public void requestBodyStart(Call call) {
    }

    public void requestBodyEnd(Call call, Throwable throwable) {
    }

    public void responseHeadersStart(Call call) {
    }

    public void responseHeadersEnd(Call call, Throwable throwable) {
    }

    public void responseBodyStart(Call call) {
    }

    public void responseBodyEnd(Call call, Throwable throwable) {
    }

    public void fetchEnd(Call call, Throwable throwable) {
    }
}
