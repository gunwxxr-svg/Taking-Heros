package com.mintegral.msdk.base.b;

import android.content.ContentValues;
import android.database.Cursor;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.out.Campaign;
import com.outfit7.funnetworks.grid.GridManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: DailyPlayCapDao.java */
/* JADX INFO: loaded from: classes2.dex */
public class j extends a<Campaign> {
    private static final String b = null;
    private static j c;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/b/j;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/b/j;-><clinit>()V");
            safedk_j_clinit_1386da93e0622fe56e13060defbac814();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/b/j;-><clinit>()V");
        }
    }

    static void safedk_j_clinit_1386da93e0622fe56e13060defbac814() {
        b = j.class.getName();
    }

    private j(h hVar) {
        super(hVar);
    }

    public static j a(h hVar) {
        if (c == null) {
            c = new j(hVar);
        }
        return c;
    }

    public final synchronized boolean a(String str, int i) {
        boolean z;
        Cursor cursorRawQuery = null;
        synchronized (this) {
            z = false;
            try {
                try {
                    cursorRawQuery = a().rawQuery("SELECT * FROM dailyplaycap where unit_id ='" + str + "'", null);
                    if (cursorRawQuery != null && cursorRawQuery.getCount() > 0 && cursorRawQuery.moveToFirst()) {
                        long j = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("first_insert_timestamp"));
                        long j2 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("play_time"));
                        if (j != 0) {
                            if (System.currentTimeMillis() - GridManager.GRID_CHECK_INTERVAL_MILLIS > j) {
                                b(str);
                            } else if (i > 0 && j2 >= i) {
                                z = true;
                            }
                        }
                    }
                    if (cursorRawQuery != null) {
                        try {
                            cursorRawQuery.close();
                        } catch (Throwable th) {
                        }
                    }
                } catch (Throwable th2) {
                    if (cursorRawQuery != null) {
                        try {
                            cursorRawQuery.close();
                        } catch (Throwable th3) {
                        }
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                com.mintegral.msdk.base.utils.h.b(b, "isOverCap is error" + th4);
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Throwable th5) {
                    }
                }
            }
        }
        return z;
    }

    private synchronized void b(String str) {
        try {
            if (b() != null) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("first_insert_timestamp", (Integer) 0);
                contentValues.put("play_time", (Integer) 0);
                b().update("dailyplaycap", contentValues, "unit_id = '" + str + "'", null);
            }
        } catch (Throwable th) {
            com.mintegral.msdk.base.utils.h.b(b, "resetTimeAndTimestamp error");
        }
    }

    public final synchronized void a(String str) {
        long j;
        long j2;
        Cursor cursorRawQuery = null;
        synchronized (this) {
            try {
                try {
                    if (b() != null) {
                        ContentValues contentValues = new ContentValues();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (c(str)) {
                            cursorRawQuery = a().rawQuery("SELECT * FROM dailyplaycap where unit_id ='" + str + "'", null);
                            if (cursorRawQuery == null || cursorRawQuery.getCount() <= 0) {
                                j = 0;
                                j2 = 0;
                            } else {
                                cursorRawQuery.moveToFirst();
                                j2 = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("first_insert_timestamp"));
                                j = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("play_time"));
                                if (jCurrentTimeMillis - GridManager.GRID_CHECK_INTERVAL_MILLIS > j2) {
                                    b(str);
                                    j = 0;
                                }
                            }
                            if (j2 == 0) {
                                contentValues.put("first_insert_timestamp", Long.valueOf(jCurrentTimeMillis));
                            }
                            contentValues.put("play_time", Long.valueOf(j + 1));
                            b().update("dailyplaycap", contentValues, "unit_id = '" + str + "'", null);
                        } else {
                            contentValues.put("first_insert_timestamp", Long.valueOf(jCurrentTimeMillis));
                            contentValues.put("play_time", (Long) 1L);
                            contentValues.put(MIntegralConstans.PROPERTIES_UNIT_ID, str);
                            b().insert("dailyplaycap", null, contentValues);
                        }
                        if (cursorRawQuery != null) {
                            try {
                                cursorRawQuery.close();
                            } catch (Throwable th) {
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    if (0 != 0) {
                        try {
                            cursorRawQuery.close();
                        } catch (Throwable th2) {
                        }
                    }
                }
            } catch (Throwable th3) {
                if (0 != 0) {
                    try {
                        cursorRawQuery.close();
                    } catch (Throwable th4) {
                    }
                }
                throw th3;
            }
        }
    }

    private synchronized boolean c(String str) {
        boolean z = false;
        synchronized (this) {
            try {
                Cursor cursorRawQuery = a().rawQuery("SELECT play_time FROM dailyplaycap WHERE unit_id='" + str + "'", null);
                if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
                    cursorRawQuery.close();
                    z = true;
                } else if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Throwable th) {
            }
        }
        return z;
    }
}
