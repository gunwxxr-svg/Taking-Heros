package com.outfit7.talkingfriends.vca.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.talkingfriends.db.DatabaseSupport;

/* JADX INFO: loaded from: classes2.dex */
public class VcaDatabase extends DatabaseSupport {
    private static final String DATABASE_NAME = "vca.db";
    private static final int DATABASE_VERSION = 2;
    private static final String TAG = VcaDatabase.class.getName();
    private final VcaProcessedPurchaseTable processedPurchaseTable;
    private final VcaReceiptTable receiptTable;
    private final VcaStateTable stateTable;
    private final VcaTransactionTable transactionTable;

    public VcaDatabase(Context context, String hashSuffix) {
        super(context, DATABASE_NAME, 2);
        this.transactionTable = new VcaTransactionTable();
        this.receiptTable = new VcaReceiptTable();
        this.stateTable = new VcaStateTable(hashSuffix);
        this.processedPurchaseTable = new VcaProcessedPurchaseTable();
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

    public VcaStateTable getStateTable() {
        return this.stateTable;
    }

    public VcaProcessedPurchaseTable getProcessedPurchaseTable() {
        return this.processedPurchaseTable;
    }
}
