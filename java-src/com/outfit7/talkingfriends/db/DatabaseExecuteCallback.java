package com.outfit7.talkingfriends.db;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: classes2.dex */
public interface DatabaseExecuteCallback<T> {
    T doInDatabase(SQLiteDatabase sQLiteDatabase);
}
