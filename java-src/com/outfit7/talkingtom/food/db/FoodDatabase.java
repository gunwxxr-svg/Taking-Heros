package com.outfit7.talkingtom.food.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.talkingfriends.db.DatabaseSupport;
import com.outfit7.talkingfriends.vca.db.VcaReceiptTable;
import com.outfit7.talkingfriends.vca.db.VcaTransactionTable;

/* JADX INFO: loaded from: classes.dex */
public class FoodDatabase extends DatabaseSupport {
    private static final String DATABASE_NAME = "food.db";
    private static final int DATABASE_VERSION = 2;
    private static final String TAG = FoodDatabase.class.getName();
    private final FoodProcessedPurchaseTable processedPurchaseTable;
    private final VcaReceiptTable receiptTable;
    private final FoodPackStateTable stateTable;
    private final VcaTransactionTable transactionTable;

    public FoodDatabase(Context context, String hashSuffix) {
        super(context, DATABASE_NAME, 2);
        this.transactionTable = new VcaTransactionTable();
        this.receiptTable = new VcaReceiptTable();
        this.stateTable = new FoodPackStateTable(hashSuffix);
        this.processedPurchaseTable = new FoodProcessedPurchaseTable();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase db) {
        Logger.debug(TAG, "Creating database version=2");
        this.transactionTable.createTable(db);
        this.receiptTable.createTable(db);
        this.stateTable.createTable(db);
        this.processedPurchaseTable.createTable(db);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        this.transactionTable.upgradeTable(db, oldVersion, newVersion);
    }

    public VcaTransactionTable getTransactionTable() {
        return this.transactionTable;
    }

    public VcaReceiptTable getReceiptTable() {
        return this.receiptTable;
    }

    public FoodPackStateTable getStateTable() {
        return this.stateTable;
    }

    public FoodProcessedPurchaseTable getProcessedPurchaseTable() {
        return this.processedPurchaseTable;
    }
}
