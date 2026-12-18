package com.bee7.sdk.common;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.bee7.sdk.common.db.DatabaseSupport;
import com.bee7.sdk.common.db.KeyValueHashTable;
import com.bee7.sdk.common.event.TrackingEventTable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractDatabase extends DatabaseSupport {
    private static final String TAG = null;
    private final KeyValueHashTable stateTable;
    private final TrackingEventTable trackingEventTable;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/AbstractDatabase;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/common/AbstractDatabase;-><clinit>()V");
            safedk_AbstractDatabase_clinit_2044bca5616ae31b9571addf7d0a2295();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/common/AbstractDatabase;-><clinit>()V");
        }
    }

    static void safedk_AbstractDatabase_clinit_2044bca5616ae31b9571addf7d0a2295() {
        TAG = AbstractDatabase.class.getName();
    }

    public AbstractDatabase(Context context, String name, int version, String hash) {
        super(context, name, version);
        this.trackingEventTable = new TrackingEventTable();
        this.stateTable = new KeyValueHashTable("state", hash);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase db) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "Creating DB named {0} version={1}...", getName(), Integer.valueOf(getDesiredVersion()));
        this.trackingEventTable.createTable(db);
        this.stateTable.createTable(db);
        com.bee7.sdk.common.util.Logger.debug(TAG, "Created DB", new Object[0]);
    }

    public TrackingEventTable getTrackingEventTable() {
        return this.trackingEventTable;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion == 1 && newVersion >= 2) {
            this.trackingEventTable.createTable(db);
        }
        if (oldVersion == 2 && newVersion >= 3) {
            this.trackingEventTable.updateTable(db);
            this.trackingEventTable.updateTable1(db);
            this.trackingEventTable.updateTable2(db);
            this.trackingEventTable.updateTable3(db);
        }
        if (oldVersion == 3 && newVersion >= 4) {
            this.trackingEventTable.updateTable1(db);
            this.trackingEventTable.updateTable2(db);
            this.trackingEventTable.updateTable3(db);
        }
        if (oldVersion == 4 && newVersion >= 5) {
            this.trackingEventTable.updateTable2(db);
            this.trackingEventTable.updateTable3(db);
        }
        if (oldVersion == 5 && newVersion >= 6) {
            this.trackingEventTable.updateTable3(db);
        }
    }

    public KeyValueHashTable getStateTable() {
        return this.stateTable;
    }
}
