package com.inmobi.ads.cache;

import android.content.ContentValues;
import android.support.annotation.Nullable;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: compiled from: AssetDao.java */
/* JADX INFO: loaded from: classes.dex */
public class d {
    public static final String[] a = null;
    private static final String b = null;
    private static d c;
    private static final Object d = null;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/cache/d;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/cache/d;-><clinit>()V");
            safedk_d_clinit_bc3ea6ade8c4bec2bc1ab4ad9dd4e2f7();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/cache/d;-><clinit>()V");
        }
    }

    static void safedk_d_clinit_bc3ea6ade8c4bec2bc1ab4ad9dd4e2f7() {
        b = d.class.getSimpleName();
        d = new Object();
        a = new String[]{"id", "pending_attempts", "url", "disk_uri", CampaignEx.JSON_KEY_ST_TS, "created_ts", "ttl", "soft_ttl"};
    }

    public static d a() {
        d dVar = c;
        if (dVar == null) {
            synchronized (d) {
                dVar = c;
                if (dVar == null) {
                    dVar = new d();
                    c = dVar;
                }
            }
        }
        return dVar;
    }

    private d() {
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        bVarA.a("asset", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, pending_attempts INTEGER NOT NULL, url TEXT NOT NULL, disk_uri TEXT, ts TEXT NOT NULL, created_ts TEXT NOT NULL, ttl TEXT NOT NULL, soft_ttl TEXT NOT NULL)");
        bVarA.b();
    }

    public final synchronized void a(a aVar) {
        if (b(aVar) <= 0) {
            ContentValues contentValuesD = d(aVar);
            com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
            bVarA.a("asset", contentValuesD);
            bVarA.b();
        }
    }

    static List<a> a(int i) {
        ArrayList arrayList = new ArrayList();
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        if (bVarA.a("asset") == 0) {
            return arrayList;
        }
        List<ContentValues> listA = bVarA.a("asset", a, null, null, CampaignEx.JSON_KEY_ST_TS, "ts < " + (System.currentTimeMillis() - ((long) i)), "ts ASC ", null);
        bVarA.b();
        Iterator<ContentValues> it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next()));
        }
        return arrayList;
    }

    public static List<a> b() {
        ArrayList arrayList = new ArrayList();
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        if (bVarA.a("asset") == 0) {
            return arrayList;
        }
        List<ContentValues> listA = bVarA.a("asset", a, "disk_uri IS NOT NULL", null, null, null, "created_ts DESC ", null);
        bVarA.b();
        Iterator<ContentValues> it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next()));
        }
        return arrayList;
    }

    public static String c() {
        List<a> listB = b();
        if (listB.size() == 0) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<a> it = listB.iterator();
        while (it.hasNext()) {
            try {
                jSONArray.put(URLEncoder.encode(it.next().d, "UTF-8"));
            } catch (UnsupportedEncodingException e) {
            }
        }
        return jSONArray.toString();
    }

    @Nullable
    static a a(String str) {
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        List<ContentValues> listA = bVarA.a("asset", a, "url=? ", new String[]{str}, null, null, "created_ts DESC ", "1");
        bVarA.b();
        if (listA.isEmpty()) {
            return null;
        }
        return a(listA.get(0));
    }

    public static List<String> d() {
        ArrayList arrayList = new ArrayList();
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        if (bVarA.a("asset") == 0) {
            return arrayList;
        }
        List<ContentValues> listA = bVarA.a("asset", new String[]{"url"}, null, null, null, null, "created_ts DESC ", null);
        bVarA.b();
        Iterator<ContentValues> it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getAsString("url"));
        }
        return arrayList;
    }

    public static a b(String str) {
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        List<ContentValues> listA = bVarA.a("asset", a, "url=? ", new String[]{str}, null, null, "created_ts DESC ", "1");
        bVarA.b();
        if (listA.isEmpty()) {
            return null;
        }
        return a(listA.get(0));
    }

    public static int b(a aVar) {
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        int iB = bVarA.b("asset", d(aVar), "url = ?", new String[]{String.valueOf(aVar.d)});
        bVarA.b();
        return iB;
    }

    public static void c(a aVar) {
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        bVarA.a("asset", "id = ?", new String[]{String.valueOf(aVar.b)});
        bVarA.b();
    }

    public static a a(ContentValues contentValues) {
        return new a(contentValues.getAsInteger("id").intValue(), contentValues.getAsString("url"), contentValues.getAsString("disk_uri"), contentValues.getAsInteger("pending_attempts").intValue(), Long.valueOf(contentValues.getAsString(CampaignEx.JSON_KEY_ST_TS)).longValue(), Long.valueOf(contentValues.getAsString("created_ts")).longValue(), Long.valueOf(contentValues.getAsString("ttl")).longValue(), Long.valueOf(contentValues.getAsString("soft_ttl")).longValue());
    }

    private static ContentValues d(a aVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(aVar.b));
        contentValues.put("url", aVar.d);
        contentValues.put("disk_uri", aVar.e);
        contentValues.put("pending_attempts", Integer.valueOf(aVar.c));
        contentValues.put(CampaignEx.JSON_KEY_ST_TS, Long.toString(aVar.f));
        contentValues.put("created_ts", Long.toString(aVar.g));
        contentValues.put("ttl", Long.toString(aVar.h));
        contentValues.put("soft_ttl", Long.toString(aVar.i));
        return contentValues;
    }
}
