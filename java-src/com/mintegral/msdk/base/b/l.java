package com.mintegral.msdk.base.b;

import android.content.ContentValues;
import android.database.Cursor;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.outfit7.funnetworks.grid.GridManager;

/* JADX INFO: compiled from: FrequenceDao.java */
/* JADX INFO: loaded from: classes2.dex */
public final class l extends a<com.mintegral.msdk.base.entity.d> {
    private static l b;

    private l(h hVar) {
        super(hVar);
    }

    public static l a(h hVar) {
        if (b == null) {
            b = new l(hVar);
        }
        return b;
    }

    public final synchronized long[] c() {
        Cursor cursorRawQuery;
        Cursor cursor;
        long[] jArr;
        try {
            try {
                cursorRawQuery = a().rawQuery("SELECT id FROM frequence WHERE fc_a<impression_count", null);
                if (cursorRawQuery != null) {
                    try {
                        if (cursorRawQuery.getCount() > 0) {
                            jArr = new long[cursorRawQuery.getCount()];
                            int i = 0;
                            while (cursorRawQuery.moveToNext()) {
                                jArr[i] = cursorRawQuery.getLong(cursorRawQuery.getColumnIndexOrThrow("id"));
                                i++;
                            }
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                        }
                    } catch (Exception e) {
                        cursor = cursorRawQuery;
                        if (cursor != null) {
                            cursor.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        throw th;
                    }
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        } catch (Exception e2) {
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            cursorRawQuery = null;
        }
        jArr = null;
        return jArr;
    }

    public final synchronized void d() {
        try {
            String str = "ts<" + (System.currentTimeMillis() - GridManager.GRID_CHECK_INTERVAL_MILLIS);
            if (b() != null) {
                b().delete("frequence", str, null);
            }
        } catch (Exception e) {
        }
    }

    public final synchronized boolean a(String str) {
        Cursor cursorRawQuery = null;
        boolean z = false;
        synchronized (this) {
            try {
                synchronized (str) {
                    cursorRawQuery = a().rawQuery("SELECT id FROM frequence WHERE id='" + str + "'", null);
                    if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        z = true;
                    } else if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                }
            } catch (Exception e) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Throwable th) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                throw th;
            }
        }
        return z;
    }

    public final synchronized void b(String str) {
        if (a(str)) {
            String str2 = "UPDATE frequence Set impression_count=impression_count+1 WHERE id=" + str;
            if (a() != null) {
                a().execSQL(str2);
            }
        }
    }

    private synchronized long b(com.mintegral.msdk.base.entity.d dVar) {
        long jInsert = -1;
        synchronized (this) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("id", dVar.a());
                contentValues.put("fc_a", Integer.valueOf(dVar.b()));
                contentValues.put("fc_b", Integer.valueOf(dVar.c()));
                contentValues.put(CampaignEx.JSON_KEY_ST_TS, Long.valueOf(dVar.h()));
                contentValues.put("impression_count", Integer.valueOf(dVar.d()));
                contentValues.put("click_count", Integer.valueOf(dVar.f()));
                contentValues.put(CampaignEx.JSON_KEY_ST_TS, Long.valueOf(dVar.h()));
                if (b() != null) {
                    jInsert = b().insert("frequence", null, contentValues);
                }
            } catch (Exception e) {
            }
        }
        return jInsert;
    }

    public final synchronized void a(com.mintegral.msdk.base.entity.d dVar) {
        if (!a(dVar.a())) {
            b(dVar);
        }
    }
}
