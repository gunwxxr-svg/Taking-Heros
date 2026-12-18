package com.mintegral.msdk.base.b;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.text.TextUtils;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.events.NetworkStatsEvent;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: OfferWallClickDao.java */
/* JADX INFO: loaded from: classes2.dex */
public class n extends a<com.mintegral.msdk.base.entity.h> {
    private static final String b = null;
    private static n c;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/b/n;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/b/n;-><clinit>()V");
            safedk_n_clinit_1e2f57c941672c1fee23c35057d2777a();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/b/n;-><clinit>()V");
        }
    }

    static void safedk_n_clinit_1e2f57c941672c1fee23c35057d2777a() {
        b = n.class.getName();
    }

    private n(h hVar) {
        super(hVar);
    }

    public static n c() {
        try {
            if (c == null) {
                synchronized (u.class) {
                    if (c == null) {
                        Context contextI = com.mintegral.msdk.base.controller.a.d().i();
                        if (contextI != null) {
                            c = new n(i.a(contextI));
                        } else {
                            com.mintegral.msdk.base.utils.h.d(b, "OfferWallClickDao get Context is null");
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return c;
    }

    private synchronized int c(String str) {
        Cursor cursorRawQuery = null;
        int i = 0;
        synchronized (this) {
            try {
                try {
                    cursorRawQuery = a().rawQuery("select count(*) from offer_wall_click where host='" + str + "'", null);
                    if (cursorRawQuery != null && cursorRawQuery.moveToFirst()) {
                        i = cursorRawQuery.getInt(0);
                    }
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                }
            } catch (Throwable th) {
                if (0 != 0) {
                    cursorRawQuery.close();
                }
                throw th;
            }
        }
        return i;
    }

    public final synchronized void a(long j, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String str2 = "time<" + (System.currentTimeMillis() - j) + " and unitId=? and install_status=0";
                String[] strArr = {str};
                if (b() != null) {
                    b().delete("offer_wall_click", str2, strArr);
                }
            } else {
                com.mintegral.msdk.base.utils.h.d(b, "unitId not for null");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private synchronized boolean d(String str) {
        boolean z;
        Cursor cursorRawQuery = null;
        synchronized (this) {
            try {
                try {
                    cursorRawQuery = a().rawQuery("select * from offer_wall_click where clickId = '" + str + "'", null);
                    if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
                        while (cursorRawQuery.moveToNext()) {
                            if (cursorRawQuery.getString(cursorRawQuery.getColumnIndex("clickId")).equals(str)) {
                                if (cursorRawQuery != null) {
                                    cursorRawQuery.close();
                                }
                                z = true;
                            }
                        }
                    }
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                }
                z = false;
            } catch (Throwable th) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                throw th;
            }
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0053  */
    public final synchronized List<String> a(String str) {
        Cursor cursorRawQuery;
        ArrayList arrayList;
        if (TextUtils.isEmpty(str)) {
            arrayList = null;
        } else {
            try {
                cursorRawQuery = a().rawQuery("SELECT * FROM offer_wall_click where unitId=" + str + " and install_status=1", null);
                if (cursorRawQuery != null) {
                    try {
                        try {
                            if (cursorRawQuery.getCount() > 0) {
                                arrayList = new ArrayList();
                                while (cursorRawQuery.moveToNext()) {
                                    try {
                                        arrayList.add(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("campaignId")));
                                    } catch (Exception e) {
                                        e = e;
                                        e.printStackTrace();
                                        if (cursorRawQuery != null) {
                                            cursorRawQuery.close();
                                        }
                                    }
                                }
                            } else {
                                arrayList = null;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            arrayList = null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        throw th;
                    }
                } else {
                    arrayList = null;
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Exception e3) {
                e = e3;
                cursorRawQuery = null;
                arrayList = null;
            } catch (Throwable th2) {
                th = th2;
                cursorRawQuery = null;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a6 A[Catch: all -> 0x009f, TRY_ENTER, TryCatch #6 {, blocks: (B:4:0x0002, B:24:0x009b, B:19:0x0093, B:32:0x00a6, B:33:0x00a9), top: B:50:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b7  */
    public final synchronized List<com.mintegral.msdk.base.entity.h> b(String str) {
        Cursor cursorRawQuery;
        Cursor cursor;
        ArrayList arrayList;
        if (TextUtils.isEmpty(str)) {
            arrayList = null;
        } else {
            try {
                cursorRawQuery = a().rawQuery("SELECT * FROM offer_wall_click where unitId=" + str + " and install_status=0", null);
                if (cursorRawQuery != null) {
                    try {
                        try {
                            if (cursorRawQuery.getCount() > 0) {
                                ArrayList arrayList2 = new ArrayList();
                                while (cursorRawQuery.moveToNext()) {
                                    try {
                                        String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("unitId"));
                                        arrayList2.add(new com.mintegral.msdk.base.entity.h(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("campaignId")), cursorRawQuery.getString(cursorRawQuery.getColumnIndex("noticeUrl")), cursorRawQuery.getString(cursorRawQuery.getColumnIndex("clickId")), cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("time")), string, cursorRawQuery.getString(cursorRawQuery.getColumnIndex(NetworkStatsEvent.a)), cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("install_status"))));
                                    } catch (Exception e) {
                                        e = e;
                                        cursor = cursorRawQuery;
                                        arrayList = arrayList2;
                                        try {
                                            e.printStackTrace();
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            cursorRawQuery = cursor;
                                            if (cursorRawQuery != null) {
                                                cursorRawQuery.close();
                                            }
                                            throw th;
                                        }
                                    }
                                }
                                arrayList = arrayList2;
                            } else {
                                arrayList = null;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            throw th;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        cursor = cursorRawQuery;
                        arrayList = null;
                    }
                } else {
                    arrayList = null;
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Exception e3) {
                e = e3;
                cursor = null;
                arrayList = null;
            } catch (Throwable th3) {
                th = th3;
                cursorRawQuery = null;
            }
        }
        return arrayList;
    }

    public final synchronized void a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                String str3 = "UPDATE offer_wall_click Set install_status==1 WHERE campaignId=" + str + " AND unitId=" + str2;
                if (a() != null) {
                    a().execSQL(str3);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public final synchronized void a(CampaignEx campaignEx, String str) {
        try {
            if (b() != null && (campaignEx != null || !TextUtils.isEmpty(str))) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("clickId", campaignEx.getRequestId());
                contentValues.put("time", Long.valueOf(System.currentTimeMillis()));
                contentValues.put("noticeUrl", campaignEx.getNoticeUrl());
                contentValues.put("unitId", str);
                contentValues.put(NetworkStatsEvent.a, campaignEx.getHost());
                contentValues.put("campaignId", campaignEx.getId());
                contentValues.put("install_status", (Integer) 0);
                if (!TextUtils.isEmpty(campaignEx.getRequestId()) && d(campaignEx.getRequestId())) {
                    b().update("offer_wall_click", contentValues, "clickId=?", new String[]{String.valueOf(campaignEx.getRequestId())});
                } else {
                    if (c(campaignEx.getHost()) > 99) {
                        b().execSQL("delete from offer_wall_click WHERE id in(select id from offer_wall_click order by time desc limit 1)");
                    }
                    b().insert("offer_wall_click", null, contentValues);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
