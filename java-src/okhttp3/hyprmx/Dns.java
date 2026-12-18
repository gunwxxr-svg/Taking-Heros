package okhttp3.hyprmx;

import com.safedk.android.internal.partials.OkHttpNetworkBridge;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface Dns {
    public static final Dns SYSTEM = new Dns() { // from class: okhttp3.hyprmx.Dns.1
        @Override // okhttp3.hyprmx.Dns
        public final List<InetAddress> lookup(String hostname) throws UnknownHostException {
            if (hostname == null) {
                throw new UnknownHostException("hostname == null");
            }
            return Arrays.asList(OkHttpNetworkBridge.getAllByName(hostname));
        }
    };

    List<InetAddress> lookup(String str) throws UnknownHostException;
}
