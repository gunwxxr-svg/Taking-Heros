package com.inmobi.commons.core.e;

import android.content.ContentValues;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: TelemetryDao.java */
/* JADX INFO: loaded from: classes2.dex */
public class e extends com.inmobi.commons.core.b.b {
    private static final String a = null;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/e/e;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/e/e;-><clinit>()V");
            safedk_e_clinit_4a9d2ed87cf48d6434b84f4a596d7821();
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/e/e;-><clinit>()V");
        }
    }

    static void safedk_e_clinit_4a9d2ed87cf48d6434b84f4a596d7821() {
        a = e.class.getSimpleName();
    }

    public e() {
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        bVarA.a("telemetry", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, componentType TEXT NOT NULL, eventId TEXT NOT NULL, eventType TEXT NOT NULL, payload TEXT NOT NULL, ts TEXT NOT NULL)");
        bVarA.b();
    }

    public static void a(f fVar) {
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        ContentValues contentValues = new ContentValues();
        contentValues.put("eventId", fVar.b);
        contentValues.put("componentType", fVar.d);
        contentValues.put("eventType", fVar.c);
        contentValues.put("payload", fVar.a());
        contentValues.put(CampaignEx.JSON_KEY_ST_TS, String.valueOf(fVar.e));
        bVarA.a("telemetry", contentValues);
        bVarA.b();
    }

    public static List<f> a(int i) {
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        List<ContentValues> listA = bVarA.a("telemetry", null, null, null, null, null, "ts ASC", String.valueOf(i));
        ArrayList arrayList = new ArrayList();
        bVarA.b();
        Iterator<ContentValues> it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(f.a(it.next()));
        }
        return arrayList;
    }

    @Override // com.inmobi.commons.core.b.b
    public final boolean a(long j, String str) {
        List<f> listA = a(1);
        return listA.size() > 0 && TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - listA.get(0).e) > j;
    }

    @Override // com.inmobi.commons.core.b.b
    public final int a(String str) {
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        int iA = bVarA.a("telemetry");
        bVarA.b();
        return iA;
    }

    @Override // com.inmobi.commons.core.b.b
    public final int b(long j, String str) {
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        int iA = bVarA.a("telemetry", "ts<?", new String[]{String.valueOf(System.currentTimeMillis() - (1000 * j))});
        new StringBuilder("Deleted ").append(iA).append(" expired events from telemetry DB");
        bVarA.b();
        return iA;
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
            bVarA.a("telemetry", "id IN (" + ((Object) stringBuffer) + ")", null);
            bVarA.b();
        }
    }

    public static void a() {
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        List<ContentValues> listA = bVarA.a("telemetry", null, null, null, null, null, "ts ASC", "1");
        if (!listA.isEmpty()) {
            bVarA.a("telemetry", "id IN (" + listA.get(0).getAsString("id") + ")", null);
        }
        bVarA.b();
    }

    @Override // com.inmobi.commons.core.b.b
    public final void c(long j, String str) {
        if (com.inmobi.commons.a.a.a()) {
            com.inmobi.commons.core.d.c.b("batch_processing_info").a("telemetry_last_batch_process", j);
        }
    }

    @Override // com.inmobi.commons.core.b.b
    public final long b(String str) {
        if (com.inmobi.commons.a.a.a()) {
            return com.inmobi.commons.core.d.c.b("batch_processing_info").b("telemetry_last_batch_process", -1L);
        }
        return -1L;
    }
}
