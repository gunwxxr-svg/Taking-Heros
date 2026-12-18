package com.mintegral.msdk.base.b;

import android.content.ContentValues;
import android.database.Cursor;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.my.target.be;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: LoadTimeDao.java */
/* JADX INFO: loaded from: classes2.dex */
public class m extends a<com.mintegral.msdk.base.entity.f> {
    private static m b;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/b/m;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/b/m;-><clinit>()V");
            safedk_m_clinit_503de3909ab79b4757fb962f554e31e6();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/b/m;-><clinit>()V");
        }
    }

    static void safedk_m_clinit_503de3909ab79b4757fb962f554e31e6() {
        b = null;
    }

    private m(h hVar) {
        super(hVar);
    }

    public static m a(h hVar) {
        if (b == null) {
            synchronized (m.class) {
                if (b == null) {
                    b = new m(hVar);
                }
            }
        }
        return b;
    }

    public final synchronized int c() {
        Cursor cursorRawQuery = null;
        int i = 0;
        synchronized (this) {
            try {
                try {
                    cursorRawQuery = a().rawQuery("select count(*) from load_stat", null);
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

    /* JADX WARN: Code duplicated, block: B:35:0x00bc A[Catch: all -> 0x00b5, TRY_ENTER, TryCatch #2 {all -> 0x00b5, blocks: (B:20:0x00a4, B:27:0x00b1, B:35:0x00bc, B:36:0x00bf), top: B:50:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00cd  */
    public final synchronized List<com.mintegral.msdk.base.entity.f> d() {
        Cursor cursorRawQuery;
        Cursor cursor;
        ArrayList arrayList;
        int i = 0;
        synchronized (this) {
            try {
                try {
                    cursorRawQuery = a().rawQuery("select * from load_stat LIMIT 20", null);
                    if (cursorRawQuery != null) {
                        try {
                            try {
                                if (cursorRawQuery.getCount() > 0) {
                                    ArrayList arrayList2 = new ArrayList();
                                    while (cursorRawQuery.moveToNext() && i < 20) {
                                        try {
                                            int i2 = i + 1;
                                            arrayList2.add(new com.mintegral.msdk.base.entity.f(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_AD_SOURCE_ID)), cursorRawQuery.getString(cursorRawQuery.getColumnIndex("time")), cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("adNum")), cursorRawQuery.getString(cursorRawQuery.getColumnIndex("unitId")), cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("fb")), cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(be.a.eD)), cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("network_type"))));
                                            int i3 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("id"));
                                            if (b() != null) {
                                                b().delete("load_stat", "id = ?", new String[]{String.valueOf(i3)});
                                            }
                                            i = i2;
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
                } catch (Throwable th3) {
                    throw th3;
                }
            } catch (Exception e3) {
                e = e3;
                cursor = null;
                arrayList = null;
            } catch (Throwable th4) {
                th = th4;
                cursorRawQuery = null;
            }
        }
        return arrayList;
    }

    public final synchronized void a(com.mintegral.msdk.base.entity.f fVar) {
        if (b() != null) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("time", fVar.b());
            contentValues.put(CampaignEx.JSON_KEY_AD_SOURCE_ID, Integer.valueOf(fVar.a()));
            contentValues.put("adNum", Integer.valueOf(fVar.c()));
            contentValues.put("unitId", fVar.d());
            contentValues.put("fb", Integer.valueOf(fVar.e()));
            contentValues.put(be.a.eD, Integer.valueOf(fVar.f()));
            contentValues.put("network_type", Integer.valueOf(fVar.g()));
            b().insert("load_stat", null, contentValues);
        }
    }
}
