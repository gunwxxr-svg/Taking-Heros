package com.outfit7.talkingfriends.vca.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.talkingfriends.vca.VcaTransaction;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class VcaTransactionTable {
    private static final String COLUMN_PRICE = "price";
    private static final String COLUMN_TIMESTAMP = "timestamp";
    private static final String COLUMN_TYPE = "type";
    private static final String TABLE_NAME = "vcatransaction";
    private static final String TAG = VcaTransactionTable.class.getName();
    private static final String COLUMN_VCA_ID = "vcaId";
    private static final String COLUMN_BALANCE = "balance";
    private static final String[] COLUMNS = {"_id", COLUMN_VCA_ID, "type", "price", COLUMN_BALANCE, "timestamp"};

    public void add(SQLiteDatabase db, VcaTransaction transaction) {
        Preconditions.checkNotNull(transaction, "transaction must not be null");
        Preconditions.checkArgument(transaction.getId() == null, "transaction.id must be null");
        long id = insert(db, transaction);
        if (id == -1) {
            Logger.error(TAG, "New transaction cannot be added; " + transaction);
        } else {
            transaction.setId(Long.valueOf(id));
            Logger.debug(TAG, "New transaction added; " + transaction);
        }
    }

    private long insert(SQLiteDatabase db, VcaTransaction transaction) {
        String vcaId = transaction.getVcaId();
        String type = transaction.getType();
        int price = transaction.getPrice();
        int balance = transaction.getBalance().intValue();
        long timestamp = transaction.getTimestamp();
        ContentValues values = new ContentValues();
        values.put(COLUMN_VCA_ID, vcaId);
        values.put("type", type);
        values.put("price", Integer.valueOf(price));
        values.put(COLUMN_BALANCE, Integer.valueOf(balance));
        values.put("timestamp", Long.valueOf(timestamp));
        long id = db.insert(TABLE_NAME, null, values);
        return id;
    }

    public List<VcaTransaction> loadAll(SQLiteDatabase db) {
        Cursor cursor = db.query(TABLE_NAME, COLUMNS, null, null, null, null, null);
        if (cursor == null) {
            return null;
        }
        try {
            boolean empty = !cursor.moveToFirst();
            if (!empty) {
                int idCol = cursor.getColumnIndexOrThrow("_id");
                int vcaIdCol = cursor.getColumnIndexOrThrow(COLUMN_VCA_ID);
                int typeCol = cursor.getColumnIndexOrThrow("type");
                int priceCol = cursor.getColumnIndexOrThrow("price");
                int balanceCol = cursor.getColumnIndexOrThrow(COLUMN_BALANCE);
                int timestampCol = cursor.getColumnIndexOrThrow("timestamp");
                List<VcaTransaction> transactions = new LinkedList<>();
                do {
                    long id = cursor.getLong(idCol);
                    String vcaId = cursor.getString(vcaIdCol);
                    String type = cursor.getString(typeCol);
                    int price = cursor.getInt(priceCol);
                    Integer balance = null;
                    if (!cursor.isNull(balanceCol)) {
                        balance = Integer.valueOf(cursor.getInt(balanceCol));
                    }
                    long timestamp = cursor.getLong(timestampCol);
                    VcaTransaction transaction = new VcaTransaction(Long.valueOf(id), vcaId, type, price, balance, timestamp);
                    transactions.add(transaction);
                } while (cursor.moveToNext());
                return transactions;
            }
            return null;
        } finally {
            cursor.close();
        }
    }

    public void deleteAll(SQLiteDatabase db) {
        db.delete(TABLE_NAME, null, null);
    }

    public void createTable(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE vcatransaction (_id INTEGER PRIMARY KEY AUTOINCREMENT, vcaId TEXT NOT NULL, type TEXT NOT NULL, price INTEGER NOT NULL, balance INTEGER NOT NULL, timestamp LONG NOT NULL)");
    }

    public void upgradeTable(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion == 1 && newVersion > 1) {
            Logger.info(TAG, "Upgrading DB table vcatransaction from version " + oldVersion + " to " + newVersion);
            db.execSQL("ALTER TABLE vcatransaction ADD COLUMN balance INTEGER");
        }
    }
}
