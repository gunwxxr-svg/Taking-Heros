package com.tapjoy.internal;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public final class v implements bi {
    public static final v a = null;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/v;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/v;-><clinit>()V");
            safedk_v_clinit_dd27bcf0b9bd7ffa39eb53b0bea02008();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/v;-><clinit>()V");
        }
    }

    @Override // com.tapjoy.internal.bk
    public final /* synthetic */ void a(OutputStream outputStream, Object obj) {
        if (((Bitmap) obj).compress(Bitmap.CompressFormat.PNG, 100, outputStream)) {
        } else {
            throw new RuntimeException();
        }
    }

    static void safedk_v_clinit_dd27bcf0b9bd7ffa39eb53b0bea02008() {
        a = new v();
    }

    private v() {
    }

    @Override // com.tapjoy.internal.bj
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Bitmap b(final InputStream inputStream) {
        try {
            return (Bitmap) ad.a(new bg() { // from class: com.tapjoy.internal.v.1
                @Override // com.tapjoy.internal.bg, java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    if (inputStream instanceof bh) {
                        return BitmapFactory.decodeStream(inputStream);
                    }
                    return BitmapFactory.decodeStream(new bh(inputStream));
                }
            });
        } catch (OutOfMemoryError e) {
            return null;
        }
    }
}
