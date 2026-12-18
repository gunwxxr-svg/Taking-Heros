package com.outfit7.talkingfriends.vca.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.talkingfriends.billing.PurchaseManager;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class VcaProcessedPurchaseTable {
    private static final String TABLE_NAME = "processedpurchase";
    private static final String TAG = VcaProcessedPurchaseTable.class.getName();
    private static final String COLUMN_ORDER_ID = "orderId";
    private static final String COLUMN_PURCHASE_STATE = "purchaseState";
    private static final String[] COLUMNS = {COLUMN_ORDER_ID, COLUMN_PURCHASE_STATE};

    public void addOrUpdate(SQLiteDatabase db, String orderId, PurchaseManager.PurchaseState state) {
        ContentValues values = new ContentValues();
        values.put(COLUMN_ORDER_ID, orderId);
        values.put(COLUMN_PURCHASE_STATE, Integer.valueOf(state.ordinal()));
        db.replaceOrThrow(TABLE_NAME, null, values);
        Logger.debug(TAG, "Purchase added/updated; " + orderId);
    }

    public Map<String, PurchaseManager.PurchaseState> loadAll(SQLiteDatabase db) {
        Cursor cursor = db.query(TABLE_NAME, COLUMNS, null, null, null, null, null);
        if (cursor == null) {
            return null;
        }
        try {
            boolean empty = !cursor.moveToFirst();
            if (!empty) {
                int orderIdCol = cursor.getColumnIndexOrThrow(COLUMN_ORDER_ID);
                int stateCol = cursor.getColumnIndexOrThrow(COLUMN_PURCHASE_STATE);
                Map<String, PurchaseManager.PurchaseState> purchaseMap = new HashMap<>();
                do {
                    String orderId = cursor.getString(orderIdCol);
                    int stateI = cursor.getInt(stateCol);
                    PurchaseManager.PurchaseState state = PurchaseManager.PurchaseState.valueOf(stateI);
                    purchaseMap.put(orderId, state);
                } while (cursor.moveToNext());
                return purchaseMap;
            }
            return null;
        } finally {
            cursor.close();
        }
    }

    void createTable(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE processedpurchase (orderId TEXT PRIMARY KEY, purchaseState INTEGER NOT NULL)");
    }
}
