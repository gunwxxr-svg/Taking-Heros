package com.google.android.gms.tagmanager;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.HashSet;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;

/* JADX INFO: loaded from: classes2.dex */
@VisibleForTesting
final class zzax extends SQLiteOpenHelper {
    private final /* synthetic */ zzat zzbbf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzax(zzat zzatVar, Context context, String str) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
        this.zzbbf = zzatVar;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    /* JADX WARN: Code duplicated, block: B:38:? A[SYNTHETIC] */
    private static boolean zza(String str, SQLiteDatabase sQLiteDatabase) throws Throwable {
        Throwable th;
        Cursor cursor;
        Cursor cursor2 = null;
        try {
            Cursor cursorQuery = sQLiteDatabase.query("SQLITE_MASTER", new String[]{"name"}, "name=?", new String[]{str}, null, null, null);
            try {
                boolean zMoveToFirst = cursorQuery.moveToFirst();
                if (cursorQuery != null) {
                    cursorQuery.close();
                    return zMoveToFirst;
                }
                return zMoveToFirst;
            } catch (SQLiteException e) {
                cursor = cursorQuery;
                try {
                    String strValueOf = String.valueOf(str);
                    zzdi.zzab(strValueOf.length() != 0 ? "Error querying for table ".concat(strValueOf) : new String("Error querying for table "));
                    if (cursor != null) {
                        cursor.close();
                    }
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = cursor;
                    if (cursor2 != null) {
                        throw th;
                    }
                    cursor2.close();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                cursor2 = cursorQuery;
                if (cursor2 != null) {
                    throw th;
                }
                cursor2.close();
                throw th;
            }
        } catch (SQLiteException e2) {
            cursor = null;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final SQLiteDatabase getWritableDatabase() {
        SQLiteDatabase writableDatabase = null;
        try {
            writableDatabase = super.getWritableDatabase();
        } catch (SQLiteException e) {
            this.zzbbf.zzri.getDatabasePath("google_tagmanager.db").delete();
        }
        if (writableDatabase == null) {
            return super.getWritableDatabase();
        }
        return writableDatabase;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        if (Build.VERSION.SDK_INT < 15) {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("PRAGMA journal_mode=memory", null);
            try {
                cursorRawQuery.moveToFirst();
                cursorRawQuery.close();
            } catch (Throwable th) {
                cursorRawQuery.close();
                throw th;
            }
        }
        if (zza("datalayer", sQLiteDatabase)) {
            Cursor cursorRawQuery2 = sQLiteDatabase.rawQuery("SELECT * FROM datalayer WHERE 0", null);
            HashSet hashSet = new HashSet();
            try {
                for (String str : cursorRawQuery2.getColumnNames()) {
                    hashSet.add(str);
                }
                cursorRawQuery2.close();
                if (!hashSet.remove("key") || !hashSet.remove("value") || !hashSet.remove(SchemaSymbols.ATTVAL_ID) || !hashSet.remove("expires")) {
                    throw new SQLiteException("Database column missing");
                }
                if (!hashSet.isEmpty()) {
                    throw new SQLiteException("Database has extra columns");
                }
                return;
            } catch (Throwable th2) {
                cursorRawQuery2.close();
                throw th2;
            }
        }
        sQLiteDatabase.execSQL(zzat.zzbaz);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        zzbr.zzdn(sQLiteDatabase.getPath());
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
