package com.soomla.keeva;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class KeevaDatabase {
    private static final String[] KEYVAL_COLUMNS = null;
    public static final String KEYVAL_COLUMN_KEY = "key";
    public static final String KEYVAL_COLUMN_VAL = "val";
    private static final String KEYVAL_TABLE_NAME = "kv_store";
    private static final String TAG = "KeevaDatabase";
    private DatabaseHelper mDatabaseHelper;
    private SQLiteDatabase mStoreDB;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/keeva/KeevaDatabase;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/keeva/KeevaDatabase;-><clinit>()V");
            safedk_KeevaDatabase_clinit_247618f26ef278176a346687dcc375b0();
            startTimeStats.stopMeasure("Lcom/soomla/keeva/KeevaDatabase;-><clinit>()V");
        }
    }

    public KeevaDatabase(Context context, String dbName) {
        this.mDatabaseHelper = new DatabaseHelper(context, dbName);
        this.mStoreDB = this.mDatabaseHelper.getWritableDatabase();
    }

    public synchronized void close() {
        this.mDatabaseHelper.close();
    }

    public void purgeDatabase(Context context, String dbName) {
        context.deleteDatabase(dbName);
    }

    public void purgeDatabaseEntries(Context context) {
        this.mStoreDB.delete(KEYVAL_TABLE_NAME, null, null);
    }

    public synchronized void setKeyVal(String key, String val) {
        ContentValues values = new ContentValues();
        values.put(KEYVAL_COLUMN_VAL, val);
        int affected = this.mStoreDB.update(KEYVAL_TABLE_NAME, values, "key='" + key + "'", null);
        if (affected == 0) {
            values.put("key", key);
            this.mStoreDB.replace(KEYVAL_TABLE_NAME, null, values);
        }
    }

    public synchronized String getKeyVal(String key) {
        String string;
        Cursor cursor = null;
        try {
            cursor = this.mStoreDB.query(KEYVAL_TABLE_NAME, KEYVAL_COLUMNS, "key='" + key + "'", null, null, null, null);
            if (cursor != null && cursor.moveToNext()) {
                int valColIdx = cursor.getColumnIndexOrThrow(KEYVAL_COLUMN_VAL);
                string = cursor.getString(valColIdx);
                if (cursor != null) {
                    cursor.close();
                }
            } else {
                if (cursor != null) {
                    cursor.close();
                }
                string = null;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        return string;
    }

    public synchronized void deleteKeyVal(String key) {
        this.mStoreDB.delete(KEYVAL_TABLE_NAME, "key=?", new String[]{key});
    }

    public synchronized HashMap<String, String> getQueryVals(String query) {
        return getQueryVals(query, 0);
    }

    public synchronized HashMap<String, String> getQueryVals(String query, int limit) {
        HashMap<String, String> ret;
        synchronized (this) {
            Cursor cursor = null;
            try {
                cursor = this.mStoreDB.query(KEYVAL_TABLE_NAME, KEYVAL_COLUMNS, "key LIKE '" + query.replace('*', '%') + "'", null, null, null, null, limit > 0 ? Integer.toString(limit) : null);
                ret = new HashMap<>();
                while (cursor != null && cursor.moveToNext()) {
                    try {
                        int valColIdx = cursor.getColumnIndexOrThrow(KEYVAL_COLUMN_VAL);
                        int keyColIdx = cursor.getColumnIndexOrThrow("key");
                        ret.put(cursor.getString(keyColIdx), cursor.getString(valColIdx));
                    } catch (IllegalArgumentException e) {
                    }
                }
                if (cursor != null) {
                    cursor.close();
                }
            } catch (Throwable th) {
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        }
        return ret;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0050 A[Catch: all -> 0x005c, TRY_ENTER, TryCatch #1 {, blocks: (B:11:0x0049, B:15:0x0050, B:19:0x0058, B:20:0x005b, B:5:0x0007, B:7:0x0036, B:9:0x003c), top: B:24:0x0007, inners: #0 }] */
    public synchronized String getQueryOne(String query) {
        String string;
        Cursor cursor = null;
        try {
            cursor = this.mStoreDB.query(KEYVAL_TABLE_NAME, KEYVAL_COLUMNS, "key LIKE '" + query.replace('*', '%') + "'", null, null, null, null, "1");
            if (cursor != null) {
                boolean moved = cursor.moveToFirst();
                if (moved) {
                    int valColIdx = cursor.getColumnIndexOrThrow(KEYVAL_COLUMN_VAL);
                    string = cursor.getString(valColIdx);
                    if (cursor != null) {
                        cursor.close();
                    }
                } else {
                    if (cursor != null) {
                        cursor.close();
                    }
                    string = null;
                }
            } else {
                if (cursor != null) {
                    cursor.close();
                }
                string = null;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0041 A[Catch: all -> 0x0045, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:11:0x003a, B:15:0x0041, B:22:0x004b, B:23:0x004e, B:5:0x0007, B:7:0x002d, B:9:0x0033), top: B:24:0x0007, inners: #1 }] */
    public synchronized int getQueryCount(String query) {
        int i = 0;
        synchronized (this) {
            Cursor cursor = null;
            try {
                cursor = this.mStoreDB.rawQuery("SELECT COUNT(val) from kv_store WHERE key LIKE '" + query.replace('*', '%') + "'", null);
                if (cursor != null) {
                    boolean moved = cursor.moveToFirst();
                    if (moved) {
                        i = cursor.getInt(0);
                        if (cursor != null) {
                            cursor.close();
                        }
                    } else if (cursor != null) {
                        cursor.close();
                    }
                } else if (cursor != null) {
                    cursor.close();
                }
            } catch (Throwable th) {
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        }
        return i;
    }

    public synchronized List<String> getAllKeys() {
        List<String> ret;
        Cursor cursor = null;
        try {
            cursor = this.mStoreDB.query(KEYVAL_TABLE_NAME, new String[]{"key"}, null, null, null, null, null);
            ret = new ArrayList<>();
            while (cursor != null && cursor.moveToNext()) {
                try {
                    int keyColIdx = cursor.getColumnIndexOrThrow("key");
                    ret.add(cursor.getString(keyColIdx));
                } catch (IllegalArgumentException e) {
                }
            }
            if (cursor != null) {
                cursor.close();
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        return ret;
    }

    private class DatabaseHelper extends SQLiteOpenHelper {
        public DatabaseHelper(Context context, String dbName) {
            super(context, dbName, (SQLiteDatabase.CursorFactory) null, 1);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sqLiteDatabase) {
            if (!sqLiteDatabase.isReadOnly()) {
                sqLiteDatabase.execSQL("PRAGMA foreign_key=ON");
            }
            sqLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS kv_store(key TEXT PRIMARY KEY, val TEXT)");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        }
    }

    static void safedk_KeevaDatabase_clinit_247618f26ef278176a346687dcc375b0() {
        KEYVAL_COLUMNS = new String[]{"key", KEYVAL_COLUMN_VAL};
    }
}
