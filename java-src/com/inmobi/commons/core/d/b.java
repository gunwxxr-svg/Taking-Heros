package com.inmobi.commons.core.d;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: DbStore.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    private static final String a = null;
    private static volatile b b;
    private static final Object c = null;
    private static final Object d = null;
    private static int e;
    private SQLiteDatabase f;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/d/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/d/b;-><clinit>()V");
            safedk_b_clinit_6706bb1feafbb0ee9bd63a9a05eeb6f6();
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/d/b;-><clinit>()V");
        }
    }

    static void safedk_b_clinit_6706bb1feafbb0ee9bd63a9a05eeb6f6() {
        a = b.class.getSimpleName();
        c = new Object();
        d = new Object();
        e = 0;
    }

    private b() {
        try {
            this.f = new a(com.inmobi.commons.a.a.b()).getWritableDatabase();
            b = this;
        } catch (Exception e2) {
        }
    }

    public static synchronized b a() {
        b bVar;
        synchronized (d) {
            e++;
        }
        bVar = b;
        if (bVar == null) {
            synchronized (c) {
                bVar = b;
                if (bVar == null) {
                    bVar = new b();
                    b = bVar;
                }
            }
        }
        return bVar;
    }

    public final synchronized void a(String str, ContentValues contentValues, String str2, String[] strArr) {
        try {
            if (!a(str, contentValues)) {
                b(str, contentValues, str2, strArr);
            }
        } catch (Exception e2) {
            new StringBuilder("SDK encountered unexpected error in DbStore.insertOrUpdate() method; ").append(e2.getMessage());
        }
    }

    public final synchronized boolean a(String str, ContentValues contentValues) {
        boolean z = false;
        synchronized (this) {
            try {
                if (this.f.insertWithOnConflict(str, null, contentValues, 4) != -1) {
                    z = true;
                }
            } catch (Exception e2) {
                new StringBuilder("SDK encountered unexpected error in DbStore.insert() method; ").append(e2.getMessage());
            }
        }
        return z;
    }

    public final synchronized int a(String str, String str2, String[] strArr) {
        int iDelete;
        try {
            iDelete = this.f.delete(str, str2, strArr);
        } catch (Exception e2) {
            new StringBuilder("SDK encountered an unexpected error in DbStore.delete() method; ").append(e2.getMessage());
            iDelete = -1;
        }
        return iDelete;
    }

    public final synchronized int b(String str, ContentValues contentValues, String str2, String[] strArr) {
        int iUpdateWithOnConflict;
        try {
            iUpdateWithOnConflict = this.f.updateWithOnConflict(str, contentValues, str2, strArr, 4);
        } catch (Exception e2) {
            new StringBuilder("SDK encountered an unexpected error in DbStore.delete() method; ").append(e2.getMessage());
            iUpdateWithOnConflict = -1;
        }
        return iUpdateWithOnConflict;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0057 A[Catch: all -> 0x0050, TRY_ENTER, TryCatch #0 {, blocks: (B:3:0x0001, B:12:0x0035, B:27:0x0057, B:28:0x005a, B:19:0x004c), top: B:33:0x0001 }] */
    public final synchronized List<ContentValues> a(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6) {
        ArrayList arrayList;
        Cursor cursorQuery;
        arrayList = new ArrayList();
        try {
            cursorQuery = this.f.query(str, strArr, str2, strArr2, str3, str4, str5, str6);
            try {
                try {
                    if (cursorQuery.moveToFirst()) {
                        do {
                            ContentValues contentValues = new ContentValues();
                            DatabaseUtils.cursorRowToContentValues(cursorQuery, contentValues);
                            arrayList.add(contentValues);
                        } while (cursorQuery.moveToNext());
                    }
                    cursorQuery.close();
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                } catch (Exception e2) {
                    e = e2;
                    new StringBuilder("SDK encountered unexpected error in DbStore.getRows() method; ").append(e.getMessage());
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                }
            } catch (Throwable th) {
                th = th;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            cursorQuery = null;
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
        return arrayList;
    }

    public final synchronized int a(String str) {
        int i;
        try {
            Cursor cursorRawQuery = this.f.rawQuery("SELECT COUNT(*) FROM " + str + " ; ", null);
            cursorRawQuery.moveToFirst();
            i = cursorRawQuery.getInt(0);
            cursorRawQuery.close();
        } catch (Exception e2) {
            new StringBuilder("SDK encountered unexpected error in DbStore.getCount() method; ").append(e2.getMessage());
            i = -1;
        }
        return i;
    }

    public final synchronized int b(String str, String str2, String[] strArr) {
        int i;
        try {
            Cursor cursorRawQuery = this.f.rawQuery("SELECT COUNT(*) FROM " + str + " WHERE " + str2 + " ; ", strArr);
            cursorRawQuery.moveToFirst();
            i = cursorRawQuery.getInt(0);
            cursorRawQuery.close();
        } catch (Exception e2) {
            new StringBuilder("SDK encountered unexpected error in DbStore.getCount() method; ").append(e2.getMessage());
            i = -1;
        }
        return i;
    }

    public final synchronized void a(String str, String str2) {
        try {
            this.f.execSQL("CREATE TABLE IF NOT EXISTS " + str + str2 + ";");
        } catch (Exception e2) {
            new StringBuilder("SDK encountered unexpected error in DbStore.createTableIfNotExists() method; ").append(e2.getMessage());
        }
    }

    public final synchronized void b() {
        try {
            synchronized (d) {
                int i = e - 1;
                e = i;
                if (i == 0) {
                    this.f.close();
                    b = null;
                }
            }
        } catch (Exception e2) {
            new StringBuilder("SDK encountered unexpected error in DbStore.close() method; ").append(e2.getMessage());
        }
    }
}
