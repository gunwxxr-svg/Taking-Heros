package com.outfit7.funnetworks.analytics.bigquery.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.talkingfriends.db.DatabaseSupport;

/* JADX INFO: loaded from: classes3.dex */
public class BigQueryEventDatabase extends DatabaseSupport {
    private static final String DATABASE_NAME = "bqevent.db";
    private static final int DATABASE_VERSION = 1;
    private static final String TAG = "BigQueryEventDatabase";
    private final BigQueryEventTable bigQueryEventTable;

    public BigQueryEventDatabase(Context context) {
        super(context, DATABASE_NAME, 1);
        this.bigQueryEventTable = new BigQueryEventTable();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase db) {
        Logger.debug(TAG, "Creating database version = %s", (Object) 1);
        this.bigQueryEventTable.createTable(db);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
    }

    public BigQueryEventTable getBigQueryEventTable() {
        return this.bigQueryEventTable;
    }
}
