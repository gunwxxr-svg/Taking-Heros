package iqzone;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: AssetRequestHandler.java */
/* JADX INFO: loaded from: classes4.dex */
class jp extends kn {
    private static final int a = 0;
    private final AssetManager b;

    static {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/jp;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/jp;-><clinit>()V");
            safedk_jp_clinit_dd1c7dad1079a7a104427e70f1c087c7();
            startTimeStats.stopMeasure("Liqzone/jp;-><clinit>()V");
        }
    }

    static void safedk_jp_clinit_dd1c7dad1079a7a104427e70f1c087c7() {
        a = "file:///android_asset/".length();
    }

    public jp(Context context) {
        this.b = context.getAssets();
    }

    @Override // iqzone.kn
    public boolean a(kl data) {
        Uri uri = data.d;
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }

    @Override // iqzone.kn
    public kn.a a(kl request, int networkPolicy) throws IOException {
        InputStream is = this.b.open(b(request));
        return new kn.a(is, ki.d.b);
    }

    static String b(kl request) {
        return request.d.toString().substring(a);
    }
}
