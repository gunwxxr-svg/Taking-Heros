package com.mintegral.msdk.mtgdownload;

import android.content.Context;
import android.content.SharedPreferences;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: NotificationRuntimeCache.java */
/* JADX INFO: loaded from: classes3.dex */
public class i {
    private static final String a = null;
    private final Context b;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgdownload/i;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgdownload/i;-><clinit>()V");
            safedk_i_clinit_b8af641741326f749611c1839cb5d004();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgdownload/i;-><clinit>()V");
        }
    }

    static void safedk_i_clinit_b8af641741326f749611c1839cb5d004() {
        a = i.class.getName();
    }

    public i(Context context) {
        this.b = context;
    }

    public final void a(int i) {
        try {
            SharedPreferences sharedPreferences = this.b.getSharedPreferences("MTG_RUNTIME_CACHE", 0);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            synchronized (sharedPreferences) {
                editorEdit.putString(String.valueOf(i), "");
                editorEdit.apply();
            }
            com.mintegral.msdk.base.utils.h.b(a, "add nid [" + i + "] to runtime cache.");
        } catch (Exception e) {
        }
    }

    public final List<Integer> a() {
        ArrayList arrayList = new ArrayList();
        try {
            SharedPreferences sharedPreferences = this.b.getSharedPreferences("MTG_RUNTIME_CACHE", 0);
            Iterator<String> it = sharedPreferences.getAll().keySet().iterator();
            while (it.hasNext()) {
                try {
                    int i = Integer.parseInt(it.next());
                    arrayList.add(Integer.valueOf(i));
                    com.mintegral.msdk.base.utils.h.b(a, "get nid [" + i + Constants.RequestParameters.RIGHT_BRACKETS);
                } catch (NumberFormatException e) {
                }
            }
            sharedPreferences.edit().clear().apply();
        } catch (Exception e2) {
        }
        return arrayList;
    }

    public final boolean b() {
        return this.b.getSharedPreferences("MTG_RUNTIME_CACHE", 0).getAll().size() > 0;
    }

    public final void b(int i) {
        try {
            SharedPreferences sharedPreferences = this.b.getSharedPreferences("MTG_RUNTIME_CACHE", 0);
            if (sharedPreferences.contains(String.valueOf(i))) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.remove(String.valueOf(i));
                editorEdit.apply();
            }
            com.mintegral.msdk.base.utils.h.b(a, "remove nid [" + i + "] to runtime cache.");
        } catch (Exception e) {
        }
    }
}
