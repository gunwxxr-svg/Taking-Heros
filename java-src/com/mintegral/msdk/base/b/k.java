package com.mintegral.msdk.base.b;

import android.content.ContentValues;
import android.database.Cursor;
import com.outfit7.funnetworks.grid.GridManager;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ExcludeInfoDao.java */
/* JADX INFO: loaded from: classes2.dex */
public final class k extends a<com.mintegral.msdk.base.entity.c> {
    private static k b;

    private k(h hVar) {
        super(hVar);
    }

    public static k a(h hVar) {
        if (b == null) {
            b = new k(hVar);
        }
        return b;
    }

    public final synchronized void a(com.mintegral.msdk.base.entity.c cVar) {
        try {
            if (b() != null) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("id", cVar.a());
                contentValues.put("time", Long.valueOf(cVar.d()));
                contentValues.put("unitId", cVar.b());
                contentValues.put("type", Integer.valueOf(cVar.c()));
                if (a(cVar.b(), cVar.a())) {
                    b().update("exclude_info", contentValues, "id = " + cVar.a() + " AND unitId = " + cVar.b(), null);
                } else {
                    b().insert("exclude_info", null, contentValues);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private synchronized boolean a(String str, String str2) {
        boolean z = false;
        synchronized (this) {
            try {
                Cursor cursorRawQuery = a().rawQuery("select id from exclude_info where unitId='" + str + "' and id='" + str2 + "'", null);
                if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
                    cursorRawQuery.close();
                    z = true;
                } else if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0056 A[Catch: all -> 0x0048, TryCatch #4 {all -> 0x0048, blocks: (B:29:0x004e, B:22:0x0044, B:33:0x0056, B:34:0x0059), top: B:45:0x0002 }] */
    public final synchronized List<String> a(String str) {
        Cursor cursorRawQuery;
        ArrayList arrayList;
        try {
            try {
                if (a() == null) {
                    arrayList = null;
                } else {
                    cursorRawQuery = a().rawQuery("select id from exclude_info where unitId=?", new String[]{str});
                    if (cursorRawQuery != null) {
                        try {
                            try {
                                if (cursorRawQuery.getCount() > 0) {
                                    arrayList = new ArrayList();
                                    while (cursorRawQuery.moveToNext()) {
                                        try {
                                            arrayList.add(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")));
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
                }
            } catch (Throwable th2) {
                throw th2;
            }
        } catch (Exception e3) {
            e = e3;
            arrayList = null;
            cursorRawQuery = null;
        } catch (Throwable th3) {
            th = th3;
            cursorRawQuery = null;
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
        return arrayList;
    }

    public final synchronized void b(String str) {
        try {
            String str2 = "time<" + (System.currentTimeMillis() - GridManager.GRID_CHECK_INTERVAL_MILLIS) + " and unitId=?";
            String[] strArr = {str};
            if (b() != null) {
                b().delete("exclude_info", str2, strArr);
            }
        } catch (Exception e) {
        }
    }
}
