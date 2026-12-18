package com.mintegral.msdk.base.b;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ReportErrorDao.java */
/* JADX INFO: loaded from: classes2.dex */
public final class q extends a {
    private static q b;

    private q(h hVar) {
        super(hVar);
    }

    public static q a(h hVar) {
        if (b == null) {
            b = new q(hVar);
        }
        return b;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x004c  */
    public final synchronized int c() {
        Cursor cursorQuery;
        int i;
        Cursor cursor = null;
        synchronized (this) {
            try {
                try {
                    cursorQuery = a().query("reporterror", new String[]{" count(*) "}, null, null, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                i = cursorQuery.getInt(0);
                            } else {
                                i = 0;
                            }
                        } catch (Exception e) {
                            e = e;
                            e.printStackTrace();
                            if (cursorQuery != null) {
                                cursorQuery.close();
                                i = 0;
                            } else {
                                i = 0;
                            }
                        }
                    } else {
                        i = 0;
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                } catch (Exception e2) {
                    e = e2;
                    cursorQuery = null;
                } catch (Throwable th) {
                    th = th;
                    if (0 != 0) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return i;
    }

    public final synchronized int a(String str) {
        int iDelete = -1;
        synchronized (this) {
            try {
                String[] strArr = {str};
                if (b() != null) {
                    iDelete = b().delete("reporterror", "url=?", strArr);
                }
            } catch (Exception e) {
            }
        }
        return iDelete;
    }

    public final synchronized int a(String str, String str2) {
        int iDelete = -1;
        synchronized (this) {
            if (str == null) {
                str = "";
            }
            try {
                String[] strArr = {str2, str};
                if (b() != null) {
                    iDelete = b().delete("reporterror", "url=? and data=?", strArr);
                }
            } catch (Exception e) {
            }
        }
        return iDelete;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0035 A[Catch: all -> 0x0039, TryCatch #2 {, blocks: (B:5:0x0004, B:9:0x0021, B:19:0x0035, B:20:0x0038, B:16:0x002d), top: B:31:0x0004 }] */
    public final synchronized int d() {
        Cursor cursorQuery;
        int count;
        Cursor cursor = null;
        synchronized (this) {
            try {
                cursorQuery = a().query("reporterror", new String[]{" count(*) "}, null, null, null, null, null, null);
                try {
                    try {
                        count = cursorQuery.getCount();
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    } catch (Exception e) {
                        e = e;
                        e.printStackTrace();
                        if (cursorQuery != null) {
                            cursorQuery.close();
                            count = 0;
                        } else {
                            count = 0;
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                cursorQuery = null;
            } catch (Throwable th2) {
                th = th2;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        }
        return count;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0065  */
    /* JADX WARN: Code duplicated, block: B:29:0x0073 A[Catch: all -> 0x006c, TRY_ENTER, TryCatch #4 {all -> 0x006c, blocks: (B:21:0x0068, B:16:0x0060, B:29:0x0073, B:30:0x0076), top: B:42:0x0002 }] */
    public final synchronized List<com.mintegral.msdk.base.entity.l> e() {
        Cursor cursorQuery;
        ArrayList arrayList;
        try {
            try {
                cursorQuery = a().query("reporterror", null, null, null, null, null, null, "20");
                if (cursorQuery != null) {
                    try {
                        try {
                            if (cursorQuery.getCount() > 0) {
                                arrayList = new ArrayList();
                                while (cursorQuery.moveToNext()) {
                                    try {
                                        arrayList.add(new com.mintegral.msdk.base.entity.l(cursorQuery.getString(cursorQuery.getColumnIndex("url")), cursorQuery.getString(cursorQuery.getColumnIndex("method")), cursorQuery.getString(cursorQuery.getColumnIndex("data")), cursorQuery.getString(cursorQuery.getColumnIndex("unitId"))));
                                    } catch (Exception e) {
                                        e = e;
                                        e.printStackTrace();
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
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
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        throw th;
                    }
                } else {
                    arrayList = null;
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        } catch (Exception e3) {
            e = e3;
            arrayList = null;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            cursorQuery = null;
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
        return arrayList;
    }
}
