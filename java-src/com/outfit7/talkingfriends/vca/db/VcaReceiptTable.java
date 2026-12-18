package com.outfit7.talkingfriends.vca.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.talkingfriends.vca.VcaReceipt;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class VcaReceiptTable {
    private static final String TABLE_NAME = "receipt";
    private static final String TAG = VcaReceiptTable.class.getName();
    private static final String COLUMN_RECEIPT_DATA = "receiptData";
    private static final String[] COLUMNS = {"_id", COLUMN_RECEIPT_DATA};

    public void add(SQLiteDatabase db, VcaReceipt receipt) {
        Preconditions.checkNotNull(receipt, "receipt must not be null");
        Preconditions.checkArgument(receipt.getId() == null, "receipt.id must be null");
        ContentValues values = new ContentValues();
        values.put(COLUMN_RECEIPT_DATA, receipt.getReceiptData());
        long id = db.insert("receipt", null, values);
        if (id == -1) {
            Logger.error(TAG, "New receipt cannot be added; " + receipt);
        } else {
            receipt.setId(Long.valueOf(id));
            Logger.debug(TAG, "New receipt added; " + receipt);
        }
    }

    public List<VcaReceipt> loadAll(SQLiteDatabase db) {
        Cursor cursor = db.query("receipt", COLUMNS, null, null, null, null, null);
        if (cursor == null) {
            return null;
        }
        try {
            boolean empty = !cursor.moveToFirst();
            if (!empty) {
                int idCol = cursor.getColumnIndexOrThrow("_id");
                int receiptDataCol = cursor.getColumnIndexOrThrow(COLUMN_RECEIPT_DATA);
                List<VcaReceipt> receipts = new LinkedList<>();
                do {
                    long id = cursor.getLong(idCol);
                    String receiptData = cursor.getString(receiptDataCol);
                    VcaReceipt receipt = new VcaReceipt(Long.valueOf(id), receiptData);
                    receipts.add(receipt);
                } while (cursor.moveToNext());
                return receipts;
            }
            return null;
        } finally {
            cursor.close();
        }
    }

    public void deleteAll(SQLiteDatabase db) {
        db.delete("receipt", null, null);
    }

    public void createTable(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE receipt (_id INTEGER PRIMARY KEY AUTOINCREMENT, receiptData TEXT NOT NULL)");
    }
}
