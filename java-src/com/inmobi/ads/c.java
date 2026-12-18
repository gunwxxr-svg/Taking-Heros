package com.inmobi.ads;

import android.content.ContentValues;
import com.ironsource.sdk.constants.Constants;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.outfit7.funnetworks.AppleConstantsExtended;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: AdDao.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {
    private static final String a = null;
    private static c b;
    private static Object c;
    private static final String[] d = null;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/c;-><clinit>()V");
            safedk_c_clinit_3ecdf0f5cb67de778621f583cc7914cd();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/c;-><clinit>()V");
        }
    }

    static void safedk_c_clinit_3ecdf0f5cb67de778621f583cc7914cd() {
        a = c.class.getSimpleName();
        c = new Object();
        d = new String[]{"id", "ad_content", "video_url", "video_track_duration", "click_url", "video_trackers", "companion_ads", "web_vast", "preload_webView", "asset_urls", "ad_type", "ad_size", "placement_id", "tp_key", "insertion_ts", "expiry_duration", "imp_id", "m10_context", "client_request_id"};
    }

    public static c a() {
        c cVar = b;
        if (cVar == null) {
            synchronized (c) {
                cVar = b;
                if (cVar == null) {
                    cVar = new c();
                    b = cVar;
                }
            }
        }
        return cVar;
    }

    private c() {
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        bVarA.a(AppleConstantsExtended.kEventSmsOpenedAd, "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, placement_id INTEGER NOT NULL, ad_content TEXT NOT NULL, ad_type TEXT NOT NULL, ad_size TEXT, asset_urls TEXT, video_url TEXT, video_track_duration TEXT, click_url TEXT, video_trackers TEXT, companion_ads TEXT, web_vast TEXT, preload_webView INTEGER DEFAULT 0, insertion_ts INTEGER NOT NULL, imp_id TEXT NOT NULL, m10_context TEXT NOT NULL, tp_key TEXT, expiry_duration INTEGER NOT NULL, client_request_id TEXT NOT NULL)");
        bVarA.b();
    }

    static int a(String str, long j) {
        long jB;
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        List<ContentValues> listA = bVarA.a(AppleConstantsExtended.kEventSmsOpenedAd, d, "ad_type=?", new String[]{str}, null, null, null, null);
        if (listA.size() == 0) {
            bVarA.b();
            return 0;
        }
        Iterator<ContentValues> it = listA.iterator();
        int iA = 0;
        while (it.hasNext()) {
            a aVarA = a.C0091a.a(it.next());
            if (aVarA.b() == -1) {
                jB = (aVarA.d + TimeUnit.SECONDS.toMillis(j)) - System.currentTimeMillis();
            } else {
                jB = aVarA.b() - System.currentTimeMillis();
            }
            iA = jB < 0 ? a(aVarA.e) + iA : iA;
        }
        new StringBuilder("Deleted ").append(iA).append(" expired ads from cache of type: ").append(str);
        bVarA.b();
        return iA;
    }

    static int a(long j, String str, InMobiAdRequest.MonetizationContext monetizationContext, String str2) {
        int iB;
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        if (str != null && str.trim().length() != 0) {
            iB = bVarA.b(AppleConstantsExtended.kEventSmsOpenedAd, "placement_id=? AND ad_size=? AND m10_context=? AND tp_key=?", new String[]{String.valueOf(j), str, monetizationContext.getValue(), str2});
        } else {
            iB = bVarA.b(AppleConstantsExtended.kEventSmsOpenedAd, "placement_id=? AND m10_context=? AND tp_key=?", new String[]{String.valueOf(j), monetizationContext.getValue(), str2});
        }
        bVarA.b();
        return iB;
    }

    final synchronized a b(long j, String str, InMobiAdRequest.MonetizationContext monetizationContext, String str2) {
        a aVarD;
        aVarD = d(j, str, monetizationContext, str2);
        if (aVarD != null) {
            com.inmobi.commons.core.d.b.a().a(AppleConstantsExtended.kEventSmsOpenedAd, "id=?", new String[]{String.valueOf(aVarD.a)});
        }
        return aVarD;
    }

    private synchronized a d(long j, String str, InMobiAdRequest.MonetizationContext monetizationContext, String str2) {
        List<ContentValues> listA;
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        if (str != null && str.trim().length() != 0) {
            listA = bVarA.a(AppleConstantsExtended.kEventSmsOpenedAd, d, "placement_id=? AND ad_size=? AND m10_context=? AND tp_key=?", new String[]{String.valueOf(j), str, monetizationContext.getValue(), str2}, null, null, "insertion_ts", "1");
        } else {
            listA = bVarA.a(AppleConstantsExtended.kEventSmsOpenedAd, d, "placement_id=? AND m10_context=? AND tp_key=?", new String[]{String.valueOf(j), monetizationContext.getValue(), str2}, null, null, "insertion_ts", "1");
        }
        return listA.size() == 0 ? null : a.C0091a.a(listA.get(0));
    }

    public final synchronized List<a> c(long j, String str, InMobiAdRequest.MonetizationContext monetizationContext, String str2) {
        ArrayList arrayList;
        List<ContentValues> listA;
        arrayList = new ArrayList();
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        if (str != null && str.trim().length() != 0) {
            listA = bVarA.a(AppleConstantsExtended.kEventSmsOpenedAd, d, "placement_id=? AND ad_size=? AND m10_context=? AND tp_key=?", new String[]{String.valueOf(j), str, monetizationContext.getValue(), str2}, null, null, "insertion_ts", null);
        } else {
            listA = bVarA.a(AppleConstantsExtended.kEventSmsOpenedAd, d, "placement_id=? AND m10_context=? AND tp_key=?", new String[]{String.valueOf(j), monetizationContext.getValue(), str2}, null, null, "insertion_ts", null);
        }
        Iterator<ContentValues> it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(a.C0091a.a(it.next()));
        }
        return arrayList;
    }

    final synchronized List<a> a(String str, String str2) {
        ArrayList arrayList;
        List<ContentValues> listA;
        arrayList = new ArrayList();
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        if (str2 != null && str2.trim().length() != 0) {
            listA = bVarA.a(AppleConstantsExtended.kEventSmsOpenedAd, d, "video_url=? AND ad_size=?", new String[]{str, str2}, null, null, "insertion_ts", null);
        } else {
            listA = bVarA.a(AppleConstantsExtended.kEventSmsOpenedAd, d, "video_url=?", new String[]{str}, null, null, "insertion_ts", null);
        }
        Iterator<ContentValues> it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(a.C0091a.a(it.next()));
        }
        return arrayList;
    }

    final synchronized List<a> b(String str, String str2) {
        ArrayList arrayList;
        List<ContentValues> listA;
        arrayList = new ArrayList();
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        if (str2 != null && str2.trim().length() != 0) {
            listA = bVarA.a(AppleConstantsExtended.kEventSmsOpenedAd, d, "video_url=? AND ad_size=?", new String[]{str, str2}, null, null, "insertion_ts", null);
        } else {
            listA = bVarA.a(AppleConstantsExtended.kEventSmsOpenedAd, d, "video_url=?", new String[]{str}, null, null, "insertion_ts", null);
        }
        for (ContentValues contentValues : listA) {
            bVarA.a(AppleConstantsExtended.kEventSmsOpenedAd, "id=?", new String[]{String.valueOf(contentValues.getAsInteger("id").intValue())});
            arrayList.add(a.C0091a.a(contentValues));
        }
        return arrayList;
    }

    public static int a(String str) {
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        int iA = bVarA.a(AppleConstantsExtended.kEventSmsOpenedAd, "imp_id = ?", new String[]{String.valueOf(str)});
        bVarA.b();
        return iA;
    }

    public static a b(String str) {
        List<ContentValues> listA = com.inmobi.commons.core.d.b.a().a(AppleConstantsExtended.kEventSmsOpenedAd, d, "imp_id=?", new String[]{str}, null, null, null, "1");
        if (listA.size() == 0) {
            return null;
        }
        return a.C0091a.a(listA.get(0));
    }

    public final synchronized void a(List<a> list, long j, int i, String str, InMobiAdRequest.MonetizationContext monetizationContext, String str2) {
        if (i != 0) {
            if (list.size() != 0) {
                com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
                for (a aVar : list) {
                    aVar.d = System.currentTimeMillis();
                    ContentValues contentValuesA = aVar.a();
                    contentValuesA.put("tp_key", str2);
                    bVarA.a(AppleConstantsExtended.kEventSmsOpenedAd, contentValuesA);
                }
                int iA = a(j, null, monetizationContext, str2) - i;
                if (iA > 0) {
                    HashMap map = new HashMap();
                    map.put("type", str);
                    map.put("count", Integer.valueOf(iA));
                    com.inmobi.commons.core.e.b.a();
                    com.inmobi.commons.core.e.b.a(CampaignUnit.JSON_KEY_ADS, "DbSpaceOverflow", map);
                    List<ContentValues> listA = bVarA.a(AppleConstantsExtended.kEventSmsOpenedAd, new String[]{"id"}, "placement_id=? AND m10_context=? AND tp_key=?", new String[]{String.valueOf(j), monetizationContext.getValue(), str2}, null, null, "insertion_ts ASC", String.valueOf(iA));
                    String[] strArr = new String[listA.size()];
                    for (int i2 = 0; i2 < listA.size(); i2++) {
                        strArr[i2] = String.valueOf(listA.get(i2).getAsInteger("id"));
                    }
                    bVarA.a(AppleConstantsExtended.kEventSmsOpenedAd, "id IN " + Arrays.toString(strArr).replace(Constants.RequestParameters.LEFT_BRACKETS, "(").replace(Constants.RequestParameters.RIGHT_BRACKETS, ")"), null);
                }
                bVarA.b();
            }
        }
    }

    public static void b() {
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        bVarA.a(AppleConstantsExtended.kEventSmsOpenedAd, null, null);
        bVarA.b();
    }

    public static int a(a aVar) {
        return a(aVar.e);
    }
}
