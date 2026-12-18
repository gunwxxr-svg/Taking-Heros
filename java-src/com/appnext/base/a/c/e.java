package com.appnext.base.a.c;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteFullException;
import com.appnext.base.a.b.d;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e<MODEL extends com.appnext.base.a.b.d> {
    private static final int gI = -1;
    private static final String gJ = " DESC";

    protected abstract MODEL b(Cursor cursor);

    protected abstract String[] bn();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    protected static final class a {
        private static final /* synthetic */ a[] $VALUES = null;
        public static final a Equals = null;
        public static final a GreaterThan = null;
        public static final a LessThan = null;
        private String mOperator;

        static {
            Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/a/c/e$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/a/c/e$a;-><clinit>()V");
            safedk_e$a_clinit_e4d25c2e60aefe22705a71278709528b();
            startTimeStats.stopMeasure("Lcom/appnext/base/a/c/e$a;-><clinit>()V");
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        static void safedk_e$a_clinit_e4d25c2e60aefe22705a71278709528b() {
            Equals = new a("Equals", 0, " = ? ");
            GreaterThan = new a("GreaterThan", 1, " >= ? ");
            LessThan = new a("LessThan", 2, " <= ? ");
            $VALUES = new a[]{Equals, GreaterThan, LessThan};
        }

        private a(String str, int i, String str2) {
            super(str, i);
            this.mOperator = str2;
        }

        public String bo() {
            return this.mOperator;
        }
    }

    protected long a(String str, ContentValues contentValues) {
        try {
            long jInsert = com.appnext.base.a.a.a.aT().aU().insert(str, null, contentValues);
            com.appnext.base.a.a.a.aT().aV();
            return jInsert;
        } catch (SQLiteFullException e) {
            com.appnext.base.a.a.a.aT().a(com.appnext.base.a.a.a.EnumC0012a.DatabaseOrDiskFull, new Exception(e.getMessage()));
            return -1L;
        } catch (Throwable th) {
            com.appnext.base.a.a.a.aT().a(com.appnext.base.a.a.a.EnumC0012a.Global, th);
            return -1L;
        }
    }

    protected long b(String str, ContentValues contentValues) {
        try {
            long jInsertWithOnConflict = com.appnext.base.a.a.a.aT().aU().insertWithOnConflict(str, null, contentValues, 5);
            com.appnext.base.a.a.a.aT().aV();
            return jInsertWithOnConflict;
        } catch (SQLiteFullException e) {
            com.appnext.base.a.a.a.aT().a(com.appnext.base.a.a.a.EnumC0012a.DatabaseOrDiskFull, new Exception(e.getMessage()));
            return -1L;
        } catch (Throwable th) {
            com.appnext.base.a.a.a.aT().a(com.appnext.base.a.a.a.EnumC0012a.Global, th);
            return -1L;
        }
    }

    protected long a(SQLiteDatabase sQLiteDatabase, String str, ContentValues contentValues) {
        try {
            return sQLiteDatabase.insertWithOnConflict(str, null, contentValues, 5);
        } catch (SQLiteFullException e) {
            com.appnext.base.a.a.a.aT().a(com.appnext.base.a.a.a.EnumC0012a.DatabaseOrDiskFull, new Exception(e.getMessage()));
            return -1L;
        } catch (Throwable th) {
            com.appnext.base.a.a.a.aT().a(com.appnext.base.a.a.a.EnumC0012a.Global, th);
            return -1L;
        }
    }

    protected long b(SQLiteDatabase sQLiteDatabase, String str, ContentValues contentValues) {
        try {
            return sQLiteDatabase.insert(str, null, contentValues);
        } catch (SQLiteFullException e) {
            com.appnext.base.a.a.a.aT().a(com.appnext.base.a.a.a.EnumC0012a.DatabaseOrDiskFull, new Exception(e.getMessage()));
            return -1L;
        } catch (Throwable th) {
            com.appnext.base.a.a.a.aT().a(com.appnext.base.a.a.a.EnumC0012a.Global, th);
            return -1L;
        }
    }

    private ContentValues b(JSONObject jSONObject) {
        try {
            ContentValues contentValues = new ContentValues();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                contentValues.put(next, jSONObject.getString(next));
            }
            return contentValues;
        } catch (Throwable th) {
            com.appnext.base.b.a(th);
            return null;
        }
    }

    protected long a(String str, JSONObject jSONObject) {
        try {
            long jInsertWithOnConflict = com.appnext.base.a.a.a.aT().aU().insertWithOnConflict(str, null, b(jSONObject), 5);
            com.appnext.base.a.a.a.aT().aV();
            return jInsertWithOnConflict;
        } catch (SQLiteFullException e) {
            com.appnext.base.a.a.a.aT().a(com.appnext.base.a.a.a.EnumC0012a.DatabaseOrDiskFull, new Exception(e.getMessage()));
            return -1L;
        } catch (Throwable th) {
            com.appnext.base.a.a.a.aT().a(com.appnext.base.a.a.a.EnumC0012a.Global, th);
            return -1L;
        }
    }

    protected long a(String str, JSONArray jSONArray) {
        long jA = -1;
        if (jSONArray != null) {
            SQLiteDatabase sQLiteDatabaseAU = null;
            try {
                int length = jSONArray.length();
                sQLiteDatabaseAU = com.appnext.base.a.a.a.aT().aU();
                sQLiteDatabaseAU.beginTransaction();
                for (int i = 0; i < length; i++) {
                    jA = a(sQLiteDatabaseAU, str, b(jSONArray.getJSONObject(i)));
                }
                sQLiteDatabaseAU.setTransactionSuccessful();
            } catch (Throwable th) {
                com.appnext.base.b.a(th);
            } finally {
                if (sQLiteDatabaseAU != null) {
                    sQLiteDatabaseAU.endTransaction();
                    com.appnext.base.a.a.a.aT().aV();
                }
            }
        }
        return jA;
    }

    protected long b(String str, JSONArray jSONArray) {
        long jB = -1;
        if (jSONArray != null) {
            SQLiteDatabase sQLiteDatabaseAU = null;
            try {
                int length = jSONArray.length();
                sQLiteDatabaseAU = com.appnext.base.a.a.a.aT().aU();
                sQLiteDatabaseAU.beginTransaction();
                for (int i = 0; i < length; i++) {
                    jB = b(sQLiteDatabaseAU, str, b(jSONArray.getJSONObject(i)));
                }
                sQLiteDatabaseAU.setTransactionSuccessful();
            } catch (Throwable th) {
                com.appnext.base.b.a(th);
            } finally {
                if (sQLiteDatabaseAU != null) {
                    sQLiteDatabaseAU.endTransaction();
                    com.appnext.base.a.a.a.aT().aV();
                }
            }
        }
        return jB;
    }

    protected void delete(String str) {
        a(str, null, null, null);
    }

    protected int a(String str, String[] strArr, String[] strArr2, List<a> list) {
        int iDelete = 0;
        try {
            SQLiteDatabase sQLiteDatabaseAU = com.appnext.base.a.a.a.aT().aU();
            String strA = null;
            if (strArr != null) {
                strA = a(strArr, list);
            }
            iDelete = sQLiteDatabaseAU.delete(str, strA, strArr2);
            com.appnext.base.a.a.a.aT().aV();
            return iDelete;
        } catch (SQLiteFullException e) {
            com.appnext.base.a.a.a.aT().a(com.appnext.base.a.a.a.EnumC0012a.DatabaseOrDiskFull, new Exception(e.getMessage()));
            return iDelete;
        } catch (Throwable th) {
            com.appnext.base.a.a.a.aT().a(com.appnext.base.a.a.a.EnumC0012a.Global, new Exception(th.getMessage()));
            return iDelete;
        }
    }

    protected void f(String str, String str2) {
        try {
            com.appnext.base.a.a.a.aT().aU().delete(str, str2, null);
            com.appnext.base.a.a.a.aT().aV();
        } catch (SQLiteFullException e) {
            com.appnext.base.a.a.a.aT().a(com.appnext.base.a.a.a.EnumC0012a.DatabaseOrDiskFull, new Exception(e.getMessage()));
        } catch (Throwable th) {
            com.appnext.base.a.a.a.aT().a(com.appnext.base.a.a.a.EnumC0012a.Global, new Exception(th.getMessage()));
        }
    }

    protected List<MODEL> ah(String str) {
        try {
            List<MODEL> listE = e(com.appnext.base.a.a.a.aT().aU().query(str, bn(), null, null, null, null, null));
            com.appnext.base.a.a.a.aT().aV();
            return listE;
        } catch (Throwable th) {
            com.appnext.base.b.a(th);
            return null;
        }
    }

    protected List<MODEL> a(String str, String[] strArr, String[] strArr2, String str2, List<a> list) {
        try {
            List<MODEL> listE = e(com.appnext.base.a.a.a.aT().aU().query(str, bn(), a(strArr, list), strArr2, null, null, str2));
            com.appnext.base.a.a.a.aT().aV();
            return listE;
        } catch (Throwable th) {
            com.appnext.base.b.a(th);
            return null;
        }
    }

    protected String ai(String str) {
        return str + gJ;
    }

    private List<MODEL> e(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        cursor.moveToFirst();
        while (!cursor.isAfterLast()) {
            arrayList.add(b(cursor));
            cursor.moveToNext();
        }
        cursor.close();
        return arrayList;
    }

    private String a(String[] strArr, List<a> list) {
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        try {
            int length = strArr.length;
            for (int i = 0; i < length; i++) {
                if (i > 0) {
                    sb.append(" AND ");
                }
                sb.append(strArr[i]);
                sb.append(list.get(i).bo());
            }
        } catch (Throwable th) {
            com.appnext.base.b.a(th);
        }
        return sb.toString();
    }
}
