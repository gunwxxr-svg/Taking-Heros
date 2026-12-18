package com.mintegral.msdk.base.b;

import android.content.ContentValues;
import android.database.Cursor;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.out.Campaign;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralThreadBridge;
import com.safedk.android.utils.Logger;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: SCDao.java */
/* JADX INFO: loaded from: classes2.dex */
public class r extends a<Campaign> {
    private static final String b = null;
    private static r c;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/b/r;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/b/r;-><clinit>()V");
            safedk_r_clinit_b50e2708c97be0a18d73ec8b33ca70b6();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/b/r;-><clinit>()V");
        }
    }

    static void safedk_r_clinit_b50e2708c97be0a18d73ec8b33ca70b6() {
        b = r.class.getName();
    }

    private r(h hVar) {
        super(hVar);
    }

    public static r a(h hVar) {
        if (c == null) {
            c = new r(hVar);
        }
        return c;
    }

    public final synchronized void a(Long l) {
        try {
            String str = "get_time<" + (System.currentTimeMillis() - (l.longValue() * 1000));
            if (b() != null) {
                b().delete("sc", str, null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final synchronized long a(CampaignEx campaignEx) {
        long jInsert = -1;
        synchronized (this) {
            if (campaignEx == null) {
                jInsert = 0;
            } else {
                try {
                    if (b() != null) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put(CampaignEx.JSON_KEY_PACKAGE_NAME, campaignEx.getPackageName());
                        contentValues.put("download_url", campaignEx.getClickURL());
                        contentValues.put(CampaignEx.JSON_KEY_CLICK_MODE, campaignEx.getClick_mode());
                        contentValues.put(CampaignEx.JSON_KEY_PRE_CLICK, Boolean.valueOf(campaignEx.isPreClick()));
                        contentValues.put("get_time", Long.valueOf(System.currentTimeMillis()));
                        if (a(campaignEx.getPackageName())) {
                            jInsert = b().update("sc", contentValues, "package_name = '" + campaignEx.getPackageName() + "'", null);
                        } else {
                            jInsert = b().insert("sc", null, contentValues);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return jInsert;
    }

    public final synchronized void a(final List<CampaignEx> list) {
        if (list.size() != 0) {
            MintegralThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.mintegral.msdk.base.b.r.1
                @Override // java.lang.Runnable
                public final void run() {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        r.this.a((CampaignEx) it.next());
                    }
                }
            }));
        }
    }

    private synchronized boolean a(String str) {
        boolean z;
        Cursor cursorRawQuery = a().rawQuery("SELECT get_time FROM sc WHERE package_name='" + str + "'", null);
        if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
            cursorRawQuery.close();
            z = true;
        } else {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            z = false;
        }
        return z;
    }
}
