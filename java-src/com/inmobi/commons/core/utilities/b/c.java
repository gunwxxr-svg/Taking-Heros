package com.inmobi.commons.core.utilities.b;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.widget.TextView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: DisplayInfo.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {
    private static final String a = null;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/utilities/b/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/utilities/b/c;-><clinit>()V");
            safedk_c_clinit_979dd6df1d7e13fb4786e7bdef4c14f4();
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/utilities/b/c;-><clinit>()V");
        }
    }

    static void safedk_c_clinit_979dd6df1d7e13fb4786e7bdef4c14f4() {
        a = c.class.getSimpleName();
    }

    public static int a(int i) {
        return Math.round(a().c * i);
    }

    public static d a() {
        Context contextB = com.inmobi.commons.a.a.b();
        if (contextB == null) {
            return new d(0, 0, 2.0f);
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) contextB.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        float f = displayMetrics.density;
        return new d(Math.round(displayMetrics.widthPixels / f), Math.round(displayMetrics.heightPixels / f), f);
    }

    public static int b(int i) {
        return Math.round(i / a().c);
    }

    public static int b() {
        Context contextB = com.inmobi.commons.a.a.b();
        if (contextB == null) {
            return 1;
        }
        int rotation = ((WindowManager) contextB.getSystemService("window")).getDefaultDisplay().getRotation();
        switch (contextB.getResources().getConfiguration().orientation) {
            case 1:
                return (rotation == 1 || rotation == 2) ? 2 : 1;
            case 2:
                if (rotation == 0 || rotation == 1) {
                    return 3;
                }
                return 4;
            default:
                return 1;
        }
    }

    public static Map<String, String> c() {
        String str;
        HashMap map = new HashMap();
        try {
            map.put("d-device-screen-density", String.valueOf(a().c));
            d dVarA = a();
            map.put("d-device-screen-size", dVarA.a + "X" + dVarA.b);
            Context contextB = com.inmobi.commons.a.a.b();
            if (contextB == null) {
                str = "0x0";
            } else {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                ((WindowManager) contextB.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
                str = displayMetrics.widthPixels + "x" + displayMetrics.heightPixels;
            }
            map.put("d-density-dependent-screen-size", str);
            map.put("d-orientation", String.valueOf(b()));
            map.put("d-textsize", String.valueOf(new TextView(com.inmobi.commons.a.a.b()).getTextSize()));
        } catch (Exception e) {
            new StringBuilder("SDK encountered unexpected error in getting display info; ").append(e.getMessage());
        }
        return map;
    }
}
