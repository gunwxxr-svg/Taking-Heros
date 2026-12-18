package com.outfit7.funnetworks.analytics.bigquery.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryEvent;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.funnetworks.util.Logger;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class BigQueryEventTable {
    private static final String COLUMN_EVENT_DATA = "data";
    private static final String TABLE_NAME = "event";
    private static final String TAG = "BigQueryEventTable";
    private static final String COLUMN_SEQ_NUM = "seqnum";
    private static final String[] COLUMNS = {COLUMN_SEQ_NUM, "data"};
    private static int MAX_LOAD_EVENTS = 500;

    public void add(SQLiteDatabase db, BigQueryEvent event) {
        Preconditions.checkNotNull(event, "event must not be null");
        Preconditions.checkArgument(event.sequenceNumber == null, "event.sequenceNumber must be null");
        ContentValues values = new ContentValues();
        values.put("data", event.data);
        long id = db.insert("event", null, values);
        if (id == -1) {
            Logger.error(TAG, "New event cannot be added; %s", (Object) event);
        } else {
            event.sequenceNumber = Long.valueOf(id);
            Logger.verbose(TAG, "New event added; %s", (Object) event);
        }
    }

    public List<BigQueryEvent> load(SQLiteDatabase db) {
        return load(MAX_LOAD_EVENTS, db);
    }

    public List<BigQueryEvent> load(int maxLoadEvents, SQLiteDatabase db) {
        Cursor cursor = db.query("event", COLUMNS, null, null, null, null, "seqnum ASC", maxLoadEvents + "");
        if (cursor == null) {
            return null;
        }
        try {
            boolean empty = !cursor.moveToFirst();
            if (!empty) {
                int idCol = cursor.getColumnIndexOrThrow(COLUMN_SEQ_NUM);
                int eventDataCol = cursor.getColumnIndexOrThrow("data");
                List<BigQueryEvent> events = new LinkedList<>();
                do {
                    long id = cursor.getLong(idCol);
                    String eventData = cursor.getString(eventDataCol);
                    BigQueryEvent event = new BigQueryEvent(Long.valueOf(id), eventData);
                    events.add(event);
                } while (cursor.moveToNext());
                return events;
            }
            return null;
        } finally {
            cursor.close();
        }
    }

    public void delete(List<BigQueryEvent> list, SQLiteDatabase db) {
        Logger.debug(TAG, "Deleting events: count = %s", (Object) Integer.valueOf(list.size()));
        int deleteCount = 0;
        for (BigQueryEvent event : list) {
            deleteCount += db.delete("event", "seqnum = " + event.sequenceNumber, null);
        }
        Logger.debug(TAG, "Events deleted: not deleted events count = %s", (Object) Integer.valueOf(list.size() - deleteCount));
    }

    public void createTable(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE event (seqnum INTEGER PRIMARY KEY AUTOINCREMENT, data TEXT NOT NULL)");
    }

    public long countAll(SQLiteDatabase db) {
        return DatabaseUtils.queryNumEntries(db, "event");
    }
}
