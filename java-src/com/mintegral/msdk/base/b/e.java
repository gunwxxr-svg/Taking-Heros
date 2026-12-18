package com.mintegral.msdk.base.b;

import android.database.Cursor;
import com.applovin.sdk.AppLovinEventTypes;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: CampaignClickTimeDao.java */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends a<com.mintegral.msdk.base.entity.a> {
    private static e b;

    private e(h hVar) {
        super(hVar);
    }

    public static e a(h hVar) {
        if (b == null) {
            b = new e(hVar);
        }
        return b;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0175 A[Catch: all -> 0x016d, TRY_ENTER, TryCatch #5 {, blocks: (B:3:0x0001, B:20:0x0154, B:23:0x015d, B:36:0x0175, B:37:0x0178, B:28:0x0169), top: B:46:0x0001 }] */
    public final synchronized List<com.mintegral.msdk.base.entity.a> c() {
        Cursor cursorRawQuery;
        ArrayList arrayList;
        Cursor cursor = null;
        if (b() == null) {
            arrayList = null;
        } else {
            try {
                cursorRawQuery = b().rawQuery("select * from click_time LIMIT 20", null);
                if (cursorRawQuery != null) {
                    try {
                        if (cursorRawQuery.getCount() > 0) {
                            ArrayList arrayList2 = new ArrayList();
                            int i = 0;
                            while (cursorRawQuery.moveToNext() && i < 20) {
                                int i2 = i + 1;
                                int i3 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("id"));
                                String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("campaignId"));
                                int i4 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("click_type"));
                                String string2 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("click_duration"));
                                String string3 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("last_url"));
                                int i5 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("type"));
                                int i6 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("code"));
                                String string4 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("header"));
                                arrayList2.add(new com.mintegral.msdk.base.entity.a(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("rid")), string, string2, string3, i6, cursorRawQuery.getString(cursorRawQuery.getColumnIndex("exception")), string4, cursorRawQuery.getString(cursorRawQuery.getColumnIndex(AppLovinEventTypes.USER_VIEWED_CONTENT)), i5, i4, cursorRawQuery.getString(cursorRawQuery.getColumnIndex(MIntegralConstans.PROPERTIES_UNIT_ID)), cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_LANDING_TYPE)), cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_LINK_TYPE)), cursorRawQuery.getString(cursorRawQuery.getColumnIndex("click_time")), cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("network_type")), cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("market_result")), cursorRawQuery.getString(cursorRawQuery.getColumnIndex("network_str"))));
                                b().delete("click_time", "id = ?", new String[]{String.valueOf(i3)});
                                i = i2;
                            }
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            arrayList = arrayList2;
                        }
                    } catch (Exception e) {
                        e = e;
                        cursor = cursorRawQuery;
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
                    } catch (Throwable th2) {
                        th = th2;
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        throw th;
                    }
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Exception e2) {
                e = e2;
            } catch (Throwable th3) {
                th = th3;
                cursorRawQuery = null;
            }
            arrayList = null;
        }
        return arrayList;
    }

    public final synchronized int d() {
        Cursor cursorRawQuery = null;
        int i = 0;
        synchronized (this) {
            try {
                try {
                    cursorRawQuery = a().rawQuery("select count(*) from click_time", null);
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
}
