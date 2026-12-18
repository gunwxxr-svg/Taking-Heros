package com.inmobi.rendering.mraid;

import android.view.ViewGroup;
import com.inmobi.rendering.RenderView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: MraidExpandProcessor.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c {
    private static final String e = null;
    public RenderView a;
    public boolean b = false;
    public ViewGroup c;
    public int d;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/c;-><clinit>()V");
            safedk_c_clinit_4b40166cb72573b50445b1482af61bfe();
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/c;-><clinit>()V");
        }
    }

    static void safedk_c_clinit_4b40166cb72573b50445b1482af61bfe() {
        e = c.class.getSimpleName();
    }

    public c(RenderView renderView) {
        this.a = renderView;
    }
}
