package com.inmobi.commons.core.network;

import com.safedk.android.internal.partials.inMobiNetworkBridge;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.HashMap;

/* JADX INFO: compiled from: VastBitRateNetworkConnection.java */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends b {
    @Override // com.inmobi.commons.core.network.b
    public final /* bridge */ /* synthetic */ d a() {
        return super.a();
    }

    public f(c cVar) {
        super(cVar);
    }

    @Override // com.inmobi.commons.core.network.b
    protected final d b() {
        d dVar = new d(this.b);
        try {
            new StringBuilder().append(this.b.o).append("Response code: ").append(inMobiNetworkBridge.httpUrlConnectionGetResponseCode(this.c));
            try {
                dVar.c = this.c.getContentLength();
            } finally {
                inMobiNetworkBridge.httpUrlConnectionDisconnect(this.c);
            }
        } catch (IOException e) {
            dVar.b = new NetworkError(NetworkError.ErrorCode.NETWORK_IO_ERROR, NetworkError.ErrorCode.NETWORK_IO_ERROR.toString());
        } catch (Exception e2) {
            dVar.b = new NetworkError(NetworkError.ErrorCode.UNKNOWN_ERROR, NetworkError.ErrorCode.UNKNOWN_ERROR.toString());
            try {
                HashMap map = new HashMap();
                map.put("type", "GenericException");
                map.put("message", e2.getMessage());
                com.inmobi.commons.core.e.b.a();
                com.inmobi.commons.core.e.b.a("root", "ExceptionCaught", map);
            } catch (Exception e3) {
                new StringBuilder("Error in submitting telemetry event : (").append(e2.getMessage()).append(")");
            }
        } catch (OutOfMemoryError e4) {
            dVar.b = new NetworkError(NetworkError.ErrorCode.OUT_OF_MEMORY_ERROR, NetworkError.ErrorCode.OUT_OF_MEMORY_ERROR.toString());
        } catch (SocketTimeoutException e5) {
            dVar.b = new NetworkError(NetworkError.ErrorCode.HTTP_GATEWAY_TIMEOUT, NetworkError.ErrorCode.HTTP_GATEWAY_TIMEOUT.toString());
        }
        return dVar;
    }
}
