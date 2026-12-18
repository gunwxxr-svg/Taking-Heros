package com.bee7.sdk.common.db;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: classes4.dex */
public interface DatabaseExecuteCallback<T> {
    T doInDatabase(SQLiteDatabase sQLiteDatabase);
}
