package com.bee7.sdk.common.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: loaded from: classes.dex */
public abstract class DatabaseSupport extends SQLiteOpenHelper {
    public static final String COLUMN_ID = "_id";
    private final int desiredVersion;
    private final String name;

    public DatabaseSupport(Context context, String name, int version) {
        super(context, name, (SQLiteDatabase.CursorFactory) null, version);
        this.name = name;
        this.desiredVersion = version;
    }

    public synchronized <T> T executeInTransaction(DatabaseExecuteCallback<T> callback) {
        T result;
        SQLiteDatabase db = getWritableDatabase();
        db.beginTransaction();
        try {
            result = callback.doInDatabase(db);
            db.setTransactionSuccessful();
            db.endTransaction();
        } catch (Throwable th) {
            db.endTransaction();
            throw th;
        }
        return result;
    }

    public String getName() {
        return this.name;
    }

    public int getDesiredVersion() {
        return this.desiredVersion;
    }
}
