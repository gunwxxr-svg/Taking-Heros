package com.mintegral.msdk.base.a.a;

import android.content.Context;
import android.content.SharedPreferences;
import com.mintegral.msdk.base.utils.h;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: SharedPerferenceManager.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {
    public static final String a = null;
    private static a c;
    SharedPreferences b;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/a/a/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/a/a/a;-><clinit>()V");
            safedk_a_clinit_ad46d0c598ae3daeb2bb6e090fdfa80f();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/a/a/a;-><clinit>()V");
        }
    }

    static void safedk_a_clinit_ad46d0c598ae3daeb2bb6e090fdfa80f() {
        a = a.class.getSimpleName();
    }

    private a() {
    }

    public static a a() {
        if (c == null) {
            synchronized (a.class) {
                if (c == null) {
                    c = new a();
                }
            }
        }
        return c;
    }

    public final void a(String str, String str2) {
        try {
            Context contextI = com.mintegral.msdk.base.controller.a.d().i();
            if (contextI == null) {
                h.d(a, "context is null in put");
                return;
            }
            if (this.b == null && contextI != null) {
                this.b = contextI.getSharedPreferences("mintegral", 0);
            }
            SharedPreferences.Editor editorEdit = this.b.edit();
            editorEdit.putString(str, str2);
            editorEdit.apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final String a(String str) {
        try {
            Context contextI = com.mintegral.msdk.base.controller.a.d().i();
            if (contextI == null) {
                h.d(a, "context is null in get");
                return null;
            }
            if (this.b == null && contextI != null) {
                this.b = contextI.getSharedPreferences("mintegral", 0);
            }
            return this.b.getString(str, "");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final List<String> b() {
        ArrayList arrayList = new ArrayList();
        Context contextI = com.mintegral.msdk.base.controller.a.d().i();
        if (contextI == null) {
            h.d(a, "context is null in get");
            return null;
        }
        if (this.b == null && contextI != null) {
            this.b = contextI.getSharedPreferences("mintegral", 0);
        }
        Iterator<Map.Entry<String, ?>> it = this.b.getAll().entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getKey());
        }
        return arrayList;
    }
}
