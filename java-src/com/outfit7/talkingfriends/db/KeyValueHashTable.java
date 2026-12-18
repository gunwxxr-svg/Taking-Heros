package com.outfit7.talkingfriends.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Pair;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.funnetworks.util.Util;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.springframework.util.StringUtils;

/* JADX INFO: loaded from: classes4.dex */
public class KeyValueHashTable {
    private static final String COLUMN_KEY = "key";
    private static final String COLUMN_VALUE = "value";
    private final String hashSuffix;
    private final String tableName;
    private static final String COLUMN_HASH = "redherring";
    private static final String[] COLUMNS = {"key", "value", COLUMN_HASH};

    public static boolean safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(String p0) {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/StringUtils;->hasText(Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/StringUtils;->hasText(Ljava/lang/String;)Z");
        boolean zHasText = StringUtils.hasText(p0);
        startTimeStats.stopMeasure("Lorg/springframework/util/StringUtils;->hasText(Ljava/lang/String;)Z");
        return zHasText;
    }

    public KeyValueHashTable(String tableName, String hashSuffix) {
        this.tableName = tableName;
        this.hashSuffix = hashSuffix;
    }

    protected void put(SQLiteDatabase db, String key, String value) {
        String hash = safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(value) ? Util.SHA1(value + this.hashSuffix) : null;
        ContentValues values = new ContentValues();
        values.put("key", key);
        values.put("value", value);
        values.put(COLUMN_HASH, hash);
        db.replaceOrThrow(this.tableName, null, values);
    }

    protected Pair<String, Boolean> get(SQLiteDatabase db, String key, boolean checkHash) {
        Cursor cursor = db.query(this.tableName, COLUMNS, "key=?", new String[]{key}, null, null, null);
        if (cursor == null) {
            return null;
        }
        try {
            boolean empty = !cursor.moveToFirst();
            if (!empty) {
                Preconditions.checkState(cursor.isLast(), "More than one row found");
                int valueCol = cursor.getColumnIndexOrThrow("value");
                String value = cursor.getString(valueCol);
                Boolean hashOk = null;
                if (checkHash) {
                    if (!safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(value)) {
                        hashOk = true;
                    } else {
                        int hashCol = cursor.getColumnIndexOrThrow(COLUMN_HASH);
                        String hash = cursor.getString(hashCol);
                        String valueH = Util.SHA1(value + this.hashSuffix);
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

    public void createTable(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + this.tableName + " (key STRING PRIMARY KEY, value TEXT, " + COLUMN_HASH + " TEXT)");
    }
}
