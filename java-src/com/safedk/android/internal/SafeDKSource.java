package com.safedk.android.internal;

import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.NetworkBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.annotations.SDKDependancy;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
@SDKDependancy(packageName = "okio")
public class SafeDKSource extends ForwardingSource {
    private static final String TAG = "SafeDKSource";
    private int bodyId;

    public static BufferedSource create(BufferedSource delegate, int bodyId) {
        return Okio.buffer(new SafeDKSource(delegate, bodyId));
    }

    private SafeDKSource(BufferedSource delegate, int bodyId) {
        super(delegate);
        this.bodyId = bodyId;
    }

    @Override // okio.ForwardingSource, okio.Source
    public long read(Buffer sink, long byteCount) throws IOException {
        NetworkBridge.RequestInfo requestInfo;
        try {
            long j = super.read(sink, byteCount);
            if (j > 0 && (requestInfo = NetworkBridge.c.get(Integer.valueOf(this.bodyId))) != null) {
                requestInfo.a(sink.snapshot().utf8());
            }
            return j;
        } catch (IOException e) {
            Logger.e(TAG, "retrofit SafeDKSource :" + e.getMessage());
            throw e;
        }
    }

    @Override // okio.ForwardingSource, okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        NetworkBridge.RequestInfo requestInfoRemove = NetworkBridge.c.remove(Integer.valueOf(this.bodyId));
        Logger.d(TAG, "retrofit closing. package: " + requestInfoRemove.a() + ", url: " + requestInfoRemove.b() + ", value: " + requestInfoRemove.c());
        CreativeInfoManager.a(requestInfoRemove.a(), requestInfoRemove.b(), requestInfoRemove.c(), (Map<String, List<String>>) null);
    }
}
