package com.mintegral.msdk.base.b;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.facebook.ads.AudienceNetworkActivity;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJAdUnitConstants;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: VideoReportDataDao.java */
/* JADX INFO: loaded from: classes2.dex */
public class u extends a<com.mintegral.msdk.base.entity.n> {
    private static final String b = null;
    private static u c;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/b/u;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/b/u;-><clinit>()V");
            safedk_u_clinit_d531833e17c3d95a0672b0d0b6340e3d();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/b/u;-><clinit>()V");
        }
    }

    static void safedk_u_clinit_d531833e17c3d95a0672b0d0b6340e3d() {
        b = u.class.getName();
        c = null;
    }

    private u(h hVar) {
        super(hVar);
    }

    public static u a(h hVar) {
        if (c == null) {
            synchronized (u.class) {
                if (c == null) {
                    c = new u(hVar);
                }
            }
        }
        return c;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x01db A[Catch: all -> 0x01df, TRY_ENTER, TryCatch #5 {, blocks: (B:3:0x0001, B:59:0x02b4, B:62:0x02bd, B:24:0x0175, B:40:0x01db, B:41:0x01de), top: B:72:0x0001 }] */
    public final synchronized List<com.mintegral.msdk.base.entity.n> a(String str) {
        ArrayList arrayList;
        Cursor cursorQuery;
        Cursor cursor;
        if (TextUtils.isEmpty(str)) {
            arrayList = null;
        } else {
            try {
                cursorQuery = a().query("reward_report", null, "key=?", new String[]{str}, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.getCount() > 0) {
                            ArrayList arrayList2 = new ArrayList();
                            while (cursorQuery.moveToNext()) {
                                String string = cursorQuery.getString(cursorQuery.getColumnIndex("key"));
                                int i = cursorQuery.getInt(cursorQuery.getColumnIndex("networkType"));
                                String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("network_str"));
                                cursorQuery.getInt(cursorQuery.getColumnIndex("isCompleteView"));
                                cursorQuery.getInt(cursorQuery.getColumnIndex("watchedMillis"));
                                int i2 = cursorQuery.getInt(cursorQuery.getColumnIndex(TJAdUnitConstants.String.VIDEO_LENGTH));
                                String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("offerUrl"));
                                String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("reason"));
                                int i3 = cursorQuery.getInt(cursorQuery.getColumnIndex("result"));
                                String string5 = cursorQuery.getString(cursorQuery.getColumnIndex("duration"));
                                int i4 = cursorQuery.getInt(cursorQuery.getColumnIndex("videoSize"));
                                String string6 = cursorQuery.getString(cursorQuery.getColumnIndex("campaignId"));
                                String string7 = cursorQuery.getString(cursorQuery.getColumnIndex("video_url"));
                                String string8 = cursorQuery.getString(cursorQuery.getColumnIndex("unitId"));
                                String string9 = cursorQuery.getString(cursorQuery.getColumnIndex("rid"));
                                String string10 = cursorQuery.getString(cursorQuery.getColumnIndex("ad_type"));
                                com.mintegral.msdk.base.entity.n nVar = null;
                                if (str.equals("2000021")) {
                                    nVar = new com.mintegral.msdk.base.entity.n(string, i, string3, string4, string2);
                                    nVar.h(string6);
                                    nVar.b(string7);
                                    nVar.f(string9);
                                    nVar.g(string8);
                                } else if (str.equals("2000022")) {
                                    com.mintegral.msdk.base.entity.n nVar2 = new com.mintegral.msdk.base.entity.n(string, i, i2, string3, i3, string5, i4, string2);
                                    nVar2.h(string6);
                                    nVar2.b(string7);
                                    nVar2.f(string9);
                                    nVar2.g(string8);
                                    nVar2.j(string4);
                                    nVar2.f(string9);
                                    nVar2.c(string10);
                                    nVar = nVar2;
                                } else if (str.equals("2000025")) {
                                    nVar = new com.mintegral.msdk.base.entity.n(string, i, i2, string3, i3, string5, i4, string2);
                                } else if (str.equals("2000024")) {
                                    nVar = new com.mintegral.msdk.base.entity.n(string, i, string3, string4, string2);
                                } else if ("2000039".equals(str)) {
                                    nVar = new com.mintegral.msdk.base.entity.n(cursorQuery.getString(cursorQuery.getColumnIndex("h5_click_data")));
                                } else if ("2000043".equals(str)) {
                                    nVar = new com.mintegral.msdk.base.entity.n(str, i3, string5, cursorQuery.getString(cursorQuery.getColumnIndex(CampaignEx.ENDCARD_URL)), string6, string8, string4, cursorQuery.getString(cursorQuery.getColumnIndex("type")));
                                } else if ("2000045".equals(str)) {
                                    nVar = new com.mintegral.msdk.base.entity.n();
                                    nVar.i(str);
                                    nVar.a(i);
                                    nVar.b(i3);
                                    nVar.h(string6);
                                    nVar.d(cursorQuery.getString(cursorQuery.getColumnIndex("template_url")));
                                    nVar.j(string4);
                                    nVar.f(string9);
                                    nVar.g(string8);
                                } else if ("2000044".equals(str)) {
                                    nVar = new com.mintegral.msdk.base.entity.n();
                                    nVar.i(str);
                                    nVar.a(i);
                                    nVar.h(string6);
                                    nVar.a(cursorQuery.getString(cursorQuery.getColumnIndex("image_url")));
                                    nVar.j(string4);
                                    nVar.f(string9);
                                    nVar.g(string8);
                                }
                                if (nVar != null) {
                                    arrayList2.add(nVar);
                                }
                                b().delete("reward_report", "id = ?", new String[]{String.valueOf(cursorQuery.getInt(cursorQuery.getColumnIndex("id")))});
                            }
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            arrayList = arrayList2;
                        }
                    } catch (Exception e) {
                        e = e;
                        cursor = cursorQuery;
                        try {
                            e.printStackTrace();
                            com.mintegral.msdk.base.utils.h.d(b, e.getMessage());
                            if (cursor != null) {
                                cursor.close();
                            }
                        } catch (Throwable th) {
                            th = th;
                            cursorQuery = cursor;
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        throw th;
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Exception e2) {
                e = e2;
                cursor = null;
            } catch (Throwable th3) {
                th = th3;
                cursorQuery = null;
            }
            arrayList = null;
        }
        return arrayList;
    }

    public final synchronized int c() {
        Cursor cursorRawQuery = null;
        int i = 0;
        synchronized (this) {
            try {
                try {
                    cursorRawQuery = a().rawQuery("select count(*) from reward_report", null);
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
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                throw th;
            }
        }
        return i;
    }

    public final synchronized long a(com.mintegral.msdk.base.entity.n nVar) {
        long jInsert;
        if (nVar != null) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("key", nVar.j());
                contentValues.put("networkType", Integer.valueOf(nVar.q()));
                contentValues.put("network_str", nVar.r());
                contentValues.put("isCompleteView", Integer.valueOf(nVar.s()));
                contentValues.put("watchedMillis", Integer.valueOf(nVar.k()));
                contentValues.put(TJAdUnitConstants.String.VIDEO_LENGTH, Integer.valueOf(nVar.l()));
                if (!TextUtils.isEmpty(nVar.m())) {
                    contentValues.put("offerUrl", URLEncoder.encode(nVar.m(), AudienceNetworkActivity.WEBVIEW_ENCODING));
                }
                if (!TextUtils.isEmpty(nVar.n())) {
                    contentValues.put("reason", URLEncoder.encode(nVar.n(), AudienceNetworkActivity.WEBVIEW_ENCODING));
                }
                contentValues.put("result", Integer.valueOf(nVar.t()));
                contentValues.put("duration", nVar.o());
                contentValues.put("videoSize", Integer.valueOf(nVar.p()));
                contentValues.put("type", nVar.d());
                String strC = nVar.c();
                if (!TextUtils.isEmpty(strC)) {
                    contentValues.put(CampaignEx.ENDCARD_URL, URLEncoder.encode(strC, AudienceNetworkActivity.WEBVIEW_ENCODING));
                }
                String strB = nVar.b();
                if (!TextUtils.isEmpty(strB)) {
                    contentValues.put("video_url", URLEncoder.encode(strB, AudienceNetworkActivity.WEBVIEW_ENCODING));
                }
                String strG = nVar.g();
                if (!TextUtils.isEmpty(strG)) {
                    contentValues.put("rid", URLEncoder.encode(strG, AudienceNetworkActivity.WEBVIEW_ENCODING));
                }
                String strF = nVar.f();
                if (!TextUtils.isEmpty(strF)) {
                    contentValues.put("template_url", URLEncoder.encode(strF, AudienceNetworkActivity.WEBVIEW_ENCODING));
                }
                String strA = nVar.a();
                if (!TextUtils.isEmpty(strA)) {
                    contentValues.put("image_url", URLEncoder.encode(strA, AudienceNetworkActivity.WEBVIEW_ENCODING));
                }
                String strE = nVar.e();
                if (!TextUtils.isEmpty(strE)) {
                    contentValues.put("ad_type", URLEncoder.encode(strE, AudienceNetworkActivity.WEBVIEW_ENCODING));
                }
                contentValues.put("unitId", nVar.h());
                contentValues.put("campaignId", nVar.i());
                if ("2000039".equals(nVar.j())) {
                    String strC2 = com.mintegral.msdk.base.entity.n.c(nVar);
                    if (com.mintegral.msdk.base.utils.t.b(strC2)) {
                        contentValues.put("h5_click_data", strC2);
                    }
                }
                jInsert = b().insert("reward_report", null, contentValues);
            } catch (Exception e) {
                e.printStackTrace();
                com.mintegral.msdk.base.utils.h.d(b, e.getMessage());
                jInsert = -1;
            }
        } else {
            jInsert = -1;
        }
        return jInsert;
    }
}
