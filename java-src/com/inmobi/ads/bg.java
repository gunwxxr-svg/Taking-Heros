package com.inmobi.ads;

import android.content.ContentValues;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.vungle.warren.ui.VungleActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: PlacementDao.java */
/* JADX INFO: loaded from: classes.dex */
public class bg {
    public static final String[] a = null;
    private static final String b = null;
    private static bg c;
    private static Object d;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/bg;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/bg;-><clinit>()V");
            safedk_bg_clinit_978edd29a0d4b07b3c4c6135f0cf5be6();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/bg;-><clinit>()V");
        }
    }

    static void safedk_bg_clinit_978edd29a0d4b07b3c4c6135f0cf5be6() {
        b = bg.class.getSimpleName();
        d = new Object();
        a = new String[]{"id", "placement_id", "tp_key", "last_accessed_ts", "ad_type", "m10_context"};
    }

    public static bg a() {
        bg bgVar = c;
        if (bgVar == null) {
            synchronized (d) {
                bgVar = c;
                if (bgVar == null) {
                    bgVar = new bg();
                    c = bgVar;
                }
            }
        }
        return bgVar;
    }

    private bg() {
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        bVarA.a(VungleActivity.PLACEMENT_EXTRA, "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, placement_id INTEGER NOT NULL,tp_key TEXT,last_accessed_ts INTEGER NOT NULL,ad_type TEXT NOT NULL,m10_context TEXT NOT NULL,UNIQUE(placement_id,m10_context,tp_key))");
        bVarA.b();
    }

    public static int a(long j, String str) {
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        int iA = bVarA.a(VungleActivity.PLACEMENT_EXTRA, "ad_type=? AND last_accessed_ts<?", new String[]{str, String.valueOf(System.currentTimeMillis() - (1000 * j))});
        new StringBuilder("Deleted ").append(iA).append(" expired pids from cache");
        bVarA.b();
        return iA;
    }

    public final synchronized int a(List<bf> list, int i) {
        int i2;
        synchronized (this) {
            if (list.size() == 0) {
                i2 = 0;
            } else {
                com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
                for (int i3 = 0; i3 < list.size(); i3++) {
                    bf bfVar = list.get(i3);
                    String[] strArr = {String.valueOf(bfVar.a), bfVar.f.toString(), bfVar.b};
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("placement_id", Long.valueOf(bfVar.a));
                    contentValues.put("last_accessed_ts", Long.valueOf(System.currentTimeMillis()));
                    contentValues.put("tp_key", bfVar.b);
                    contentValues.put("ad_type", bfVar.e);
                    contentValues.put("m10_context", bfVar.f.toString());
                    bVarA.a(VungleActivity.PLACEMENT_EXTRA, contentValues, "placement_id = ? AND m10_context = ? AND tp_key=?", strArr);
                }
                int iA = bVarA.a(VungleActivity.PLACEMENT_EXTRA) - i;
                if (iA > 0) {
                    List<ContentValues> listA = bVarA.a(VungleActivity.PLACEMENT_EXTRA, new String[]{"id"}, null, null, null, null, "last_accessed_ts ASC", String.valueOf(iA));
                    String[] strArr2 = new String[listA.size()];
                    for (int i4 = 0; i4 < listA.size(); i4++) {
                        strArr2[i4] = String.valueOf(listA.get(i4).getAsInteger("id"));
                    }
                    bVarA.a(VungleActivity.PLACEMENT_EXTRA, "id IN " + Arrays.toString(strArr2).replace(Constants.RequestParameters.LEFT_BRACKETS, "(").replace(Constants.RequestParameters.RIGHT_BRACKETS, ")"), null);
                }
                bVarA.b();
                i2 = iA;
            }
        }
        return i2;
    }

    public static List<bf> a(String str) {
        ArrayList arrayList = new ArrayList();
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        List<ContentValues> listA = bVarA.a(VungleActivity.PLACEMENT_EXTRA, a, "ad_type=? ", new String[]{str}, null, null, null, null);
        bVarA.b();
        Iterator<ContentValues> it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(new bf(it.next()));
        }
        return arrayList;
    }
}
