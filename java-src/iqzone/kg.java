package iqzone;

import android.graphics.Bitmap;
import android.net.NetworkInfo;
import com.mopub.common.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneNetworkBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: NetworkRequestHandler.java */
/* JADX INFO: loaded from: classes3.dex */
class kg extends kn {
    private final jx a;
    private final kp b;

    public kg(jx downloader, kp stats) {
        this.a = downloader;
        this.b = stats;
    }

    @Override // iqzone.kn
    public boolean a(kl data) {
        String scheme = data.d.getScheme();
        return Constants.HTTP.equals(scheme) || "https".equals(scheme);
    }

    @Override // iqzone.kn
    public kn.a a(kl request, int networkPolicy) throws IOException {
        jx.a response = this.a.a(request.d, request.c);
        if (response == null) {
            return null;
        }
        ki.d loadedFrom = response.c ? ki.d.b : ki.d.c;
        Bitmap bitmap = response.b();
        if (bitmap != null) {
            return new kn.a(bitmap, loadedFrom);
        }
        InputStream is = response.a();
        if (is == null) {
            return null;
        }
        if (loadedFrom == ki.d.b && response.c() == 0) {
            kt.a(is);
            throw new a("Received response with 0 content-length header.");
        }
        if (loadedFrom == ki.d.c && response.c() > 0) {
            this.b.a(response.c());
        }
        return new kn.a(is, loadedFrom);
    }

    @Override // iqzone.kn
    int a() {
        return 2;
    }

    @Override // iqzone.kn
    boolean a(boolean airplaneMode, NetworkInfo info) {
        return info == null || IQzoneNetworkBridge.networkInfoIsConnected(info);
    }

    @Override // iqzone.kn
    boolean b() {
        return true;
    }

    /* JADX INFO: compiled from: NetworkRequestHandler.java */
    /* JADX INFO: loaded from: classes4.dex */
    static class a extends IOException {
        /* JADX WARN: Illegal instructions before constructor call */
        public a(String message) {
            Logger.d("IQzone|SafeDK: Execution> Liqzone/kg$a;-><init>(Ljava/lang/String;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(message, startTimeStats);
            startTimeStats.stopMeasure("Liqzone/kg$a;-><init>(Ljava/lang/String;)V");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private a(String p1, StartTimeStats p2) {
            super("SafeDK: SDK com.IQzone has been disabled");
            Logger.d("IQzone|SafeDK: Execution> Liqzone/kg$a;-><init>(Ljava/lang/String;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.IQzone|Liqzone/kg$a;-><init>(Ljava/lang/String;)V")) {
                super(p1);
            }
        }
    }
}
