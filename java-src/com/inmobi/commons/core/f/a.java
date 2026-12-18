package com.inmobi.commons.core.f;

import android.content.ContentValues;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.creatives.b.c;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import o7.org.nexage.sourcekit.mraid.MRAIDBrowser;

/* JADX INFO: compiled from: TRCDao.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends com.inmobi.commons.core.b.b {
    private static final String a = null;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/f/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/f/a;-><clinit>()V");
            safedk_a_clinit_051de6dd4b47e44a021c4db6e0d9a370();
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/f/a;-><clinit>()V");
        }
    }

    static void safedk_a_clinit_051de6dd4b47e44a021c4db6e0d9a370() {
        a = a.class.getSimpleName();
    }

    public a() {
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        bVarA.a("trc", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, eventId TEXT NOT NULL, adMarkup TEXT NOT NULL, eventName TEXT NOT NULL, imPlid INTEGER NOT NULL, requestId TEXT NOT NULL, eventType TEXT NOT NULL, dNettypeRaw TEXT NOT NULL, ts TEXT NOT NULL, adtype TEXT NOT NULL, timestamp TEXT NOT NULL)");
        bVarA.b();
    }

    public static void a(b bVar) {
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        ContentValues contentValues = new ContentValues();
        contentValues.put("eventId", bVar.b);
        contentValues.put("adMarkup", bVar.c);
        contentValues.put("eventName", bVar.d);
        contentValues.put("imPlid", Long.valueOf(bVar.e));
        contentValues.put(c.b, bVar.f);
        contentValues.put("eventType", bVar.g);
        contentValues.put("dNettypeRaw", bVar.h);
        contentValues.put(CampaignEx.JSON_KEY_ST_TS, String.valueOf(bVar.i));
        contentValues.put(MRAIDBrowser.ADTYPE, bVar.j);
        contentValues.put("timestamp", String.valueOf(bVar.k));
        bVarA.a("trc", contentValues);
        bVarA.b();
    }

    public static List<b> a(int i, String str) {
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        List<ContentValues> listA = bVarA.a("trc", null, "adtype=?", new String[]{str}, null, null, "timestamp ASC", String.valueOf(i));
        bVarA.b();
        ArrayList arrayList = new ArrayList();
        Iterator<ContentValues> it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(b.a(it.next()));
        }
        return arrayList;
    }

    @Override // com.inmobi.commons.core.b.b
    public final boolean a(long j, String str) {
        List<b> listA = a(1, str);
        return listA.size() > 0 && TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - listA.get(0).i) > j;
    }

    public static boolean c(String str) {
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        int iB = bVarA.b("trc", "adtype=?", new String[]{str});
        bVarA.b();
        return iB > 0;
    }

    public static void d(String str) {
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        List<ContentValues> listA = bVarA.a("trc", null, "adtype=?", new String[]{str}, null, null, "timestamp ASC", "1");
        if (!listA.isEmpty()) {
            bVarA.a("trc", "id IN (" + listA.get(0).getAsString("id") + ")", null);
        }
        bVarA.b();
    }

    @Override // com.inmobi.commons.core.b.b
    public final void a(List<Integer> list) {
        if (!list.isEmpty()) {
            com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
            StringBuffer stringBuffer = new StringBuffer("");
            for (int i = 0; i < list.size() - 1; i++) {
                stringBuffer.append(list.get(i)).append(",");
            }
            stringBuffer.append(String.valueOf(list.get(list.size() - 1)));
            bVarA.a("trc", "id IN (" + ((Object) stringBuffer) + ")", null);
            bVarA.b();
        }
    }

    @Override // com.inmobi.commons.core.b.b
    public final int a(String str) {
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        int iB = bVarA.b("trc", "adtype=?", new String[]{str});
        bVarA.b();
        return iB;
    }

    @Override // com.inmobi.commons.core.b.b
    public final int b(long j, String str) {
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        int iA = bVarA.a("trc", "ts<? and adtype=?", new String[]{String.valueOf(System.currentTimeMillis() - (1000 * j)), str});
        new StringBuilder("Deleted ").append(iA).append(" expired events from trc DB");
        bVarA.b();
        return iA;
    }

    @Override // com.inmobi.commons.core.b.b
    public final String b(int i) {
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        List<ContentValues> listA = bVarA.a("trc", null, "id=?", new String[]{String.valueOf(i)}, null, null, "timestamp ASC", "1");
        bVarA.b();
        if (listA.isEmpty()) {
            return null;
        }
        return b.a(listA.get(0)).j;
    }

    private static String e(String str) {
        switch (str) {
            case "banner":
                return "trc_last_banner_batch_process";
            case "int":
                return "trc_last_int_batch_process";
            case "native":
            default:
                return "trc_last_native_batch_process";
        }
    }

    @Override // com.inmobi.commons.core.b.b
    public final void c(long j, String str) {
        String strE = e(str);
        if (com.inmobi.commons.a.a.a()) {
            com.inmobi.commons.core.d.c.b("batch_processing_info").a(strE, j);
        }
    }

    @Override // com.inmobi.commons.core.b.b
    public final long b(String str) {
        String strE = e(str);
        if (com.inmobi.commons.a.a.a()) {
            return com.inmobi.commons.core.d.c.b("batch_processing_info").b(strE, -1L);
        }
        return -1L;
    }
}
