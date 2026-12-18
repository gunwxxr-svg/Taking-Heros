package com.bee7.sdk.common.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Pair;
import com.bee7.sdk.common.util.Assert;
import com.bee7.sdk.common.util.Utils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class KeyValueHashTable {
    private static final String[] COLUMNS = null;
    private static final String COLUMN_HASH = "redherring";
    private static final String COLUMN_KEY = "key";
    private static final String COLUMN_VALUE = "value";
    private final String hashSuffix;
    private final String tableName;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/db/KeyValueHashTable;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/common/db/KeyValueHashTable;-><clinit>()V");
            safedk_KeyValueHashTable_clinit_a54da260766fe301c5e52d26ba311f0c();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/common/db/KeyValueHashTable;-><clinit>()V");
        }
    }

    static void safedk_KeyValueHashTable_clinit_a54da260766fe301c5e52d26ba311f0c() {
        COLUMNS = new String[]{"key", "value", COLUMN_HASH};
    }

    public KeyValueHashTable(String tableName, String hashSuffix) {
        this.tableName = tableName;
        this.hashSuffix = hashSuffix;
    }

    public void put(SQLiteDatabase db, String key, String value) {
        String hash = Utils.hasText(value) ? Utils.encodeWithAlgorithm(Utils.EncodingAlgorithm.SHA1, value + this.hashSuffix) : null;
        ContentValues values = new ContentValues();
        values.put("key", key);
        values.put("value", value);
        values.put(COLUMN_HASH, hash);
        db.replaceOrThrow(this.tableName, null, values);
    }

    public Pair<String, Boolean> get(SQLiteDatabase db, String key, boolean checkHash) {
        Cursor cursor = db.query(this.tableName, COLUMNS, "key=?", new String[]{key}, null, null, null);
        if (cursor == null) {
            return null;
        }
        try {
            boolean empty = !cursor.moveToFirst();
            if (!empty) {
                Assert.state(cursor.isLast(), "More than one row found");
                int valueCol = cursor.getColumnIndexOrThrow("value");
                String value = cursor.getString(valueCol);
                Boolean hashOk = null;
                if (checkHash) {
                    if (!Utils.hasText(value)) {
                        hashOk = true;
                    } else {
                        int hashCol = cursor.getColumnIndexOrThrow(COLUMN_HASH);
                        String hash = cursor.getString(hashCol);
                        String valueH = Utils.encodeWithAlgorithm(Utils.EncodingAlgorithm.SHA1, value + this.hashSuffix);
                        hashOk = Boolean.valueOf(valueH.equals(hash));
                    }
                }
                return new Pair<>(value, hashOk);
            }
            return null;
        } finally {
            cursor.close();
        }
    }

    public void remove(SQLiteDatabase db, String key) {
        db.delete(this.tableName, "key = '" + key + "'", null);
    }

    public void createTable(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + this.tableName + " (key STRING PRIMARY KEY, value TEXT, " + COLUMN_HASH + " TEXT)");
    }
}
