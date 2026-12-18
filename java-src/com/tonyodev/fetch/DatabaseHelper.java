package com.tonyodev.fetch;

import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import com.tonyodev.fetch.exception.EnqueueException;

/* JADX INFO: loaded from: classes2.dex */
final class DatabaseHelper extends SQLiteOpenHelper {
    private static final String COLUMN_DOWNLOADED_BYTES = "_written_bytes";
    private static final String COLUMN_ERROR = "_error";
    private static final String COLUMN_FILEPATH = "_file_path";
    private static final String COLUMN_FILE_SIZE = "_file_size";
    private static final String COLUMN_HEADERS = "_headers";
    private static final String COLUMN_ID = "_id";
    private static final String COLUMN_PRIORITY = "_priority";
    private static final String COLUMN_STATUS = "_status";
    private static final String COLUMN_URL = "_url";
    private static final String DB_NAME = "com_tonyodev_fetch.db";
    static final int EMPTY_COLUMN_VALUE = -1;
    static final int INDEX_COLUMN_DOWNLOADED_BYTES = 5;
    static final int INDEX_COLUMN_ERROR = 7;
    static final int INDEX_COLUMN_FILEPATH = 2;
    static final int INDEX_COLUMN_FILE_SIZE = 6;
    static final int INDEX_COLUMN_HEADERS = 4;
    static final int INDEX_COLUMN_ID = 0;
    static final int INDEX_COLUMN_PRIORITY = 8;
    static final int INDEX_COLUMN_STATUS = 3;
    static final int INDEX_COLUMN_URL = 1;
    private static final String TABLE_NAME = "requests";
    private static final int VERSION = 2;
    private static DatabaseHelper databaseHelper;
    private final SQLiteDatabase db;
    private boolean loggingEnabled;

    private DatabaseHelper(Context context) {
        super(context, DB_NAME, (SQLiteDatabase.CursorFactory) null, 2);
        this.loggingEnabled = true;
        this.db = getWritableDatabase();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE requests ( _id INTEGER PRIMARY KEY NOT NULL, _url TEXT NOT NULL, _file_path TEXT NOT NULL, _status INTEGER NOT NULL, _headers TEXT NOT NULL, _written_bytes INTEGER NOT NULL, _file_size INTEGER NOT NULL, _error INTEGER NOT NULL, _priority INTEGER NOT NULL, unique( _file_path ) )");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        switch (oldVersion) {
            case 1:
                db.execSQL("CREATE UNIQUE INDEX table_unique ON requests ( _file_path)");
                break;
        }
    }

    static synchronized DatabaseHelper getInstance(Context context) {
        DatabaseHelper databaseHelper2;
        if (databaseHelper != null) {
            databaseHelper2 = databaseHelper;
        } else {
            if (context == null) {
                throw new NullPointerException("Context cannot be null");
            }
            databaseHelper = new DatabaseHelper(context.getApplicationContext());
            databaseHelper2 = databaseHelper;
        }
        return databaseHelper2;
    }

    synchronized boolean insert(long id, String url, String filePath, int status, String headers, long downloadedBytes, long fileSize, int priority, int error) {
        String statement;
        statement = getInsertStatementOpen() + getRowInsertStatement(id, url, filePath, status, headers, downloadedBytes, fileSize, priority, error) + getInsertStatementClose();
        return insert(statement);
    }

    String getInsertStatementOpen() {
        return "INSERT INTO requests ( _id, _url, _file_path, _status, _headers, _written_bytes, _file_size, _error, _priority ) VALUES ";
    }

    String getRowInsertStatement(long id, String url, String filePath, int status, String headers, long downloadedBytes, long fileSize, int priority, int error) {
        return "( " + id + ", " + DatabaseUtils.sqlEscapeString(url) + ", " + DatabaseUtils.sqlEscapeString(filePath) + ", " + status + ", " + DatabaseUtils.sqlEscapeString(headers) + ", " + downloadedBytes + ", " + fileSize + ", " + error + ", " + priority + " )";
    }

    String getInsertStatementClose() {
        return ";";
    }

    synchronized boolean insert(String insertStatement) {
        boolean z;
        if (insertStatement == null) {
            z = false;
        } else {
            try {
                try {
                    this.db.beginTransaction();
                    this.db.execSQL(insertStatement);
                    this.db.setTransactionSuccessful();
                    try {
                        this.db.endTransaction();
                        z = true;
                    } catch (SQLiteException e) {
                        if (this.loggingEnabled) {
                            e.printStackTrace();
                        }
                        throw new EnqueueException(e.getMessage(), ErrorUtils.getCode(e.getMessage()));
                    }
                } catch (Exception e2) {
                    if (this.loggingEnabled) {
                        e2.printStackTrace();
                    }
                    throw new EnqueueException(e2.getMessage(), ErrorUtils.getCode(e2.getMessage()));
                }
            } catch (Throwable th) {
                try {
                    this.db.endTransaction();
                    throw th;
                } catch (SQLiteException e3) {
                    if (this.loggingEnabled) {
                        e3.printStackTrace();
                    }
                    throw new EnqueueException(e3.getMessage(), ErrorUtils.getCode(e3.getMessage()));
                }
            }
        }
        return z;
    }

    synchronized boolean pause(long id) {
        boolean paused;
        paused = false;
        try {
            this.db.beginTransaction();
            this.db.execSQL("UPDATE requests SET _status = 902 WHERE _id = " + id + " AND " + COLUMN_STATUS + " != " + FetchConst.STATUS_DONE + " AND " + COLUMN_STATUS + " != " + FetchConst.STATUS_ERROR);
            this.db.setTransactionSuccessful();
        } catch (SQLiteException e) {
            if (this.loggingEnabled) {
                e.printStackTrace();
            }
        }
        Cursor cursor = null;
        try {
            try {
                this.db.endTransaction();
                cursor = this.db.rawQuery("SELECT _id FROM requests WHERE _id = " + id + " AND " + COLUMN_STATUS + " = " + FetchConst.STATUS_PAUSED, null);
                if (cursor != null && cursor.getCount() > 0) {
                    paused = true;
                }
                if (cursor != null) {
                    cursor.close();
                }
            } catch (SQLiteException e2) {
                if (this.loggingEnabled) {
                    e2.printStackTrace();
                }
                if (cursor != null) {
                    cursor.close();
                }
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        return paused;
    }

    synchronized boolean resume(long id) {
        boolean resumed;
        resumed = false;
        try {
            this.db.beginTransaction();
            this.db.execSQL("UPDATE requests SET _status = 900 WHERE _id = " + id + " AND " + COLUMN_STATUS + " != " + FetchConst.STATUS_DONE + " AND " + COLUMN_STATUS + " != " + FetchConst.STATUS_ERROR);
            this.db.setTransactionSuccessful();
        } catch (SQLiteException e) {
            if (this.loggingEnabled) {
                e.printStackTrace();
            }
        }
        Cursor cursor = null;
        try {
            try {
                this.db.endTransaction();
                cursor = this.db.rawQuery("SELECT _id FROM requests WHERE _id = " + id + " AND " + COLUMN_STATUS + " = " + FetchConst.STATUS_QUEUED, null);
                if (cursor != null && cursor.getCount() > 0) {
                    resumed = true;
                }
                if (cursor != null) {
                    cursor.close();
                }
            } catch (SQLiteException e2) {
                if (this.loggingEnabled) {
                    e2.printStackTrace();
                }
                if (cursor != null) {
                    cursor.close();
                }
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        return resumed;
    }

    synchronized boolean updateStatus(long id, int status, int error) {
        boolean updated;
        updated = false;
        try {
            this.db.beginTransaction();
            this.db.execSQL("UPDATE requests SET _status = " + status + ", " + COLUMN_ERROR + " = " + error + " WHERE _id = " + id);
            this.db.setTransactionSuccessful();
        } catch (SQLiteException e) {
            if (this.loggingEnabled) {
                e.printStackTrace();
            }
        }
        try {
            this.db.endTransaction();
            updated = true;
        } catch (SQLiteException e2) {
            if (this.loggingEnabled) {
                e2.printStackTrace();
            }
        }
        return updated;
    }

    synchronized boolean updateFileBytes(long id, long downloadedBytes, long fileSize) {
        boolean updated;
        updated = false;
        try {
            this.db.beginTransaction();
            this.db.execSQL("UPDATE requests SET _file_size = " + fileSize + ", " + COLUMN_DOWNLOADED_BYTES + " = " + downloadedBytes + " WHERE _id = " + id);
            this.db.setTransactionSuccessful();
        } catch (SQLiteException e) {
            if (this.loggingEnabled) {
                e.printStackTrace();
            }
        }
        try {
            this.db.endTransaction();
            updated = true;
        } catch (SQLiteException e2) {
            if (this.loggingEnabled) {
                e2.printStackTrace();
            }
        }
        return updated;
    }

    synchronized boolean delete(long id) {
        boolean removed;
        removed = false;
        try {
            this.db.beginTransaction();
            this.db.execSQL("DELETE FROM requests WHERE _id = " + id);
            this.db.setTransactionSuccessful();
        } catch (SQLiteException e) {
            if (this.loggingEnabled) {
                e.printStackTrace();
            }
        }
        try {
            this.db.endTransaction();
            removed = true;
        } catch (SQLiteException e2) {
            if (this.loggingEnabled) {
                e2.printStackTrace();
            }
        }
        return removed;
    }

    synchronized boolean deleteAll() {
        boolean removed;
        removed = false;
        try {
            this.db.beginTransaction();
            this.db.execSQL("DELETE FROM requests");
            this.db.setTransactionSuccessful();
        } catch (SQLiteException e) {
            if (this.loggingEnabled) {
                e.printStackTrace();
            }
        }
        try {
            this.db.endTransaction();
            removed = true;
        } catch (SQLiteException e2) {
            if (this.loggingEnabled) {
                e2.printStackTrace();
            }
        }
        return removed;
    }

    synchronized boolean setPriority(long id, int priority) {
        boolean updated;
        updated = false;
        try {
            this.db.beginTransaction();
            this.db.execSQL("UPDATE requests SET _priority = " + priority + " WHERE _id = " + id);
            this.db.setTransactionSuccessful();
        } catch (SQLiteException e) {
            if (this.loggingEnabled) {
                e.printStackTrace();
            }
        }
        try {
            this.db.endTransaction();
            updated = true;
        } catch (SQLiteException e2) {
            if (this.loggingEnabled) {
                e2.printStackTrace();
            }
        }
        return updated;
    }

    synchronized boolean retry(long id) {
        boolean updated;
        updated = false;
        try {
            this.db.beginTransaction();
            this.db.execSQL("UPDATE requests SET _status = 900, _error = -1 WHERE _id = " + id + " AND " + COLUMN_STATUS + " = " + FetchConst.STATUS_ERROR);
            this.db.setTransactionSuccessful();
        } catch (SQLiteException e) {
            if (this.loggingEnabled) {
                e.printStackTrace();
            }
        }
        Cursor cursor = null;
        try {
            try {
                this.db.endTransaction();
                cursor = this.db.rawQuery("SELECT _id FROM requests WHERE _id = " + id + " AND " + COLUMN_STATUS + " = " + FetchConst.STATUS_QUEUED, null);
                if (cursor != null && cursor.getCount() > 0) {
                    updated = true;
                }
                if (cursor != null) {
                    cursor.close();
                }
            } catch (SQLiteException e2) {
                if (this.loggingEnabled) {
                    e2.printStackTrace();
                }
                if (cursor != null) {
                    cursor.close();
                }
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        return updated;
    }

    synchronized boolean updateUrl(long id, String url) {
        boolean updated;
        updated = false;
        try {
            try {
                this.db.beginTransaction();
                this.db.execSQL("UPDATE requests SET _url = " + DatabaseUtils.sqlEscapeString(url) + " WHERE _id = " + id);
                this.db.setTransactionSuccessful();
            } catch (SQLiteException e) {
                if (this.loggingEnabled) {
                    e.printStackTrace();
                }
            }
            Cursor cursor = null;
            try {
                try {
                    this.db.endTransaction();
                    cursor = this.db.rawQuery("SELECT _id FROM requests WHERE _id = " + id + " AND " + COLUMN_URL + " = " + DatabaseUtils.sqlEscapeString(url), null);
                    if (cursor != null && cursor.getCount() > 0) {
                        updated = true;
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                } catch (Throwable th) {
                    if (0 != 0) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e2) {
                if (this.loggingEnabled) {
                    e2.printStackTrace();
                }
                if (cursor != null) {
                    cursor.close();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return updated;
    }

    synchronized Cursor get(long id) {
        Cursor cursorRawQuery = null;
        synchronized (this) {
            try {
                cursorRawQuery = this.db.rawQuery("SELECT * FROM requests WHERE _id = " + id, null);
            } catch (SQLiteException e) {
                if (this.loggingEnabled) {
                    e.printStackTrace();
                }
            }
        }
        return cursorRawQuery;
    }

    synchronized Cursor get() {
        Cursor cursorRawQuery = null;
        synchronized (this) {
            try {
                cursorRawQuery = this.db.rawQuery("SELECT * FROM requests", null);
            } catch (SQLiteException e) {
                if (this.loggingEnabled) {
                    e.printStackTrace();
                }
            }
        }
        return cursorRawQuery;
    }

    synchronized Cursor get(long[] ids) {
        Cursor cursorRawQuery = null;
        synchronized (this) {
            try {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append('(');
                if (ids.length > 0) {
                    for (long id : ids) {
                        stringBuilder.append(id).append(',');
                    }
                    stringBuilder.deleteCharAt(stringBuilder.length() - 1);
                }
                stringBuilder.append(')');
                cursorRawQuery = this.db.rawQuery("SELECT * FROM requests WHERE _id IN " + stringBuilder.toString(), null);
            } catch (SQLiteException e) {
                if (this.loggingEnabled) {
                    e.printStackTrace();
                }
            }
        }
        return cursorRawQuery;
    }

    synchronized Cursor getByStatus(int status) {
        Cursor cursorRawQuery = null;
        synchronized (this) {
            try {
                cursorRawQuery = this.db.rawQuery("SELECT * FROM requests WHERE _status = " + status, null);
            } catch (SQLiteException e) {
                if (this.loggingEnabled) {
                    e.printStackTrace();
                }
            }
        }
        return cursorRawQuery;
    }

    synchronized Cursor getByUrlAndFilePath(String url, String filePath) {
        Cursor cursorRawQuery = null;
        synchronized (this) {
            try {
                cursorRawQuery = this.db.rawQuery("SELECT * FROM requests WHERE _url = " + DatabaseUtils.sqlEscapeString(url) + " AND " + COLUMN_FILEPATH + " = " + DatabaseUtils.sqlEscapeString(filePath) + " LIMIT 1", null);
            } catch (SQLiteException e) {
                if (this.loggingEnabled) {
                    e.printStackTrace();
                }
            }
        }
        return cursorRawQuery;
    }

    synchronized Cursor getNextPendingRequest() {
        Cursor cursor;
        cursor = this.db.rawQuery("SELECT * FROM requests WHERE _status = 900 AND _priority = 601 LIMIT 1", null);
        if (cursor == null || cursor.getCount() <= 0) {
            if (cursor != null) {
                cursor.close();
            }
            cursor = this.db.rawQuery("SELECT * FROM requests WHERE _status = 900 LIMIT 1", null);
        }
        return cursor;
    }

    synchronized boolean hasPendingRequests() {
        boolean hasPending;
        Cursor cursor = this.db.rawQuery("SELECT _id FROM requests WHERE _status = 900 LIMIT 1", null);
        hasPending = false;
        if (cursor != null && cursor.getCount() > 0) {
            hasPending = true;
        }
        if (cursor != null) {
            cursor.close();
        }
        return hasPending;
    }

    synchronized void verifyOK() {
        try {
            this.db.beginTransaction();
            this.db.execSQL("UPDATE requests SET _status = 900 WHERE _status = 901");
            this.db.setTransactionSuccessful();
        } catch (SQLiteException e) {
            if (this.loggingEnabled) {
                e.printStackTrace();
            }
        }
        try {
            this.db.endTransaction();
        } catch (SQLiteException e2) {
            if (this.loggingEnabled) {
                e2.printStackTrace();
            }
        }
    }

    synchronized void clean() {
        Cursor cursor = this.db.rawQuery("SELECT _id, _file_path FROM requests WHERE _status = 903", null);
        if (cursor != null) {
            if (cursor.getCount() < 1) {
                cursor.close();
            } else {
                try {
                    this.db.beginTransaction();
                    cursor.moveToFirst();
                    while (!cursor.isAfterLast()) {
                        String destinationUri = cursor.getString(cursor.getColumnIndex(COLUMN_FILEPATH));
                        if (destinationUri != null && !Utils.fileExist(destinationUri)) {
                            long id = cursor.getLong(cursor.getColumnIndex("_id"));
                            this.db.execSQL("UPDATE requests SET _status = 904, _error = -111 WHERE _id = " + id);
                        }
                        cursor.moveToNext();
                    }
                    this.db.setTransactionSuccessful();
                } catch (SQLiteException e) {
                    if (this.loggingEnabled) {
                        e.printStackTrace();
                    }
                }
                try {
                    try {
                        this.db.endTransaction();
                        cursor.close();
                    } catch (SQLiteException e2) {
                        if (this.loggingEnabled) {
                            e2.printStackTrace();
                        }
                        cursor.close();
                    }
                } catch (Throwable th) {
                    cursor.close();
                    throw th;
                }
            }
        }
    }

    synchronized void setLoggingEnabled(boolean enabled) {
        this.loggingEnabled = enabled;
    }
}
