package com.bee7.sdk.common.event;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.bee7.sdk.common.util.Assert;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class TrackingEventTable {
    private static final String[] COLUMNS = null;
    private static final String COLUMN_ADUNITID = "adUnitId";
    private static final String COLUMN_ADVERTISER_ID = "advertiserId";
    private static final String COLUMN_ADVERTISING_ID = "advertisingId";
    private static final String COLUMN_APP_ID = "appId";
    private static final String COLUMN_APP_VERSION = "appV";
    private static final String COLUMN_CAMPAIGN_ID = "campaignId";
    private static final String COLUMN_DATA = "data";
    private static final String COLUMN_DM = "dm";
    private static final String COLUMN_GROUP_ID = "gid";
    private static final String COLUMN_LO = "lo";
    private static final String COLUMN_LU = "lu";
    private static final String COLUMN_LV = "lv";
    private static final String COLUMN_LX = "lx";
    private static final String COLUMN_LY = "ly";
    private static final String COLUMN_NETWORK = "network";
    private static final String COLUMN_OSV = "osv";
    private static final String COLUMN_PARAM_1 = "p1";
    private static final String COLUMN_PARAM_2 = "p2";
    private static final String COLUMN_PARAM_3 = "p3";
    private static final String COLUMN_PARAM_4 = "p4";
    private static final String COLUMN_PARAM_5 = "p5";
    private static final String COLUMN_PARAM_6 = "p6";
    private static final String COLUMN_PLATFORM = "platform";
    private static final String COLUMN_PT = "pt";
    private static final String COLUMN_PUBLISHER_ID = "publisherId";
    private static final String COLUMN_REPORTING_ID = "reportingId";
    private static final String COLUMN_ROOTED = "rooted";
    private static final String COLUMN_SEQUENCE_NUMBER = "seqnum";
    private static final String COLUMN_SERVING_ID = "servingId";
    private static final String COLUMN_TIMESTAMP = "ts";
    private static final String COLUMN_TYPE = "type";
    private static final String TABLE_NAME = "trackingevent";
    private static final String TAG = null;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/event/TrackingEventTable;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/common/event/TrackingEventTable;-><clinit>()V");
            safedk_TrackingEventTable_clinit_eace4cd2ed2823b59d85e3ddeefbdad7();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/common/event/TrackingEventTable;-><clinit>()V");
        }
    }

    static void safedk_TrackingEventTable_clinit_eace4cd2ed2823b59d85e3ddeefbdad7() {
        TAG = TrackingEventTable.class.getName();
        COLUMNS = new String[]{COLUMN_SEQUENCE_NUMBER, COLUMN_NETWORK, COLUMN_ROOTED, "ts", "gid", "type", "platform", "advertisingId", COLUMN_PUBLISHER_ID, COLUMN_ADVERTISER_ID, "p5", "data", "reportingId", "appId", COLUMN_APP_VERSION, COLUMN_LV, COLUMN_OSV, COLUMN_DM, "p1", "p2", "p3", "p4", COLUMN_PARAM_6, COLUMN_SERVING_ID, COLUMN_CAMPAIGN_ID, COLUMN_LO, COLUMN_LU, COLUMN_LX, COLUMN_LY, COLUMN_ADUNITID, COLUMN_PT};
    }

    public void add(SQLiteDatabase db, TrackingEvent event) {
        Assert.notNull(event, "event must not be null");
        Assert.isTrue(event.getSequenceNumber() == null, "event.sequenceNumber must be null");
        long id = insert(db, event);
        if (id == -1) {
            com.bee7.sdk.common.util.Logger.debug(TAG, "New event cannot be added; {0}", event);
        } else {
            event.setSequenceNumber(Long.valueOf(id));
            com.bee7.sdk.common.util.Logger.debug(TAG, "New event added; {0}", event);
        }
    }

    private long insert(SQLiteDatabase db, TrackingEvent event) {
        ContentValues values = new ContentValues();
        values.put(COLUMN_NETWORK, Integer.valueOf(event.getNetwork()));
        values.put(COLUMN_ROOTED, Integer.valueOf(event.isRooted() ? 1 : 0));
        values.put("ts", Long.valueOf(event.getTimestamp()));
        values.put("gid", event.getGroupId());
        values.put("type", event.getType());
        if (event.getPlatform() != null) {
            values.put("platform", event.getPlatform());
        }
        if (event.getAdvertisingId() != null) {
            values.put("advertisingId", event.getAdvertisingId());
        }
        if (event.getPublisherId() != null) {
            values.put(COLUMN_PUBLISHER_ID, event.getPublisherId());
        }
        if (event.getAdvertiserId() != null) {
            values.put(COLUMN_ADVERTISER_ID, event.getAdvertiserId());
        }
        if (event.getParameter5() != null) {
            values.put("p5", event.getParameter5());
        }
        if (event.getData() != null) {
            values.put("data", event.getData());
        }
        if (event.getReportingId() != null) {
            values.put("reportingId", event.getReportingId());
        }
        if (event.getAppId() != null) {
            values.put("appId", event.getAppId());
        }
        if (event.getAppVersion() != null) {
            values.put(COLUMN_APP_VERSION, event.getAppVersion());
        }
        if (event.getLv() != null) {
            values.put(COLUMN_LV, event.getLv());
        }
        if (event.getOsv() != null) {
            values.put(COLUMN_OSV, event.getOsv());
        }
        if (event.getDm() != null) {
            values.put(COLUMN_DM, event.getDm());
        }
        if (event.getParameter1() != null) {
            values.put("p1", event.getParameter1());
        }
        if (event.getParameter2() != null) {
            values.put("p2", event.getParameter2());
        }
        values.put("p3", Long.valueOf(event.getParameter3()));
        values.put("p4", Long.valueOf(event.getParameter4()));
        if (event.getParameter6() != null) {
            values.put(COLUMN_PARAM_6, event.getParameter6());
        }
        if (event.getServingId() != null) {
            values.put(COLUMN_SERVING_ID, event.getServingId());
        }
        values.put(COLUMN_CAMPAIGN_ID, Long.valueOf(event.getCampaignId()));
        values.put(COLUMN_LO, Integer.valueOf(event.getLo()));
        values.put(COLUMN_LU, Integer.valueOf(event.getLu()));
        values.put(COLUMN_LX, Integer.valueOf(event.getLx()));
        values.put(COLUMN_LY, Integer.valueOf(event.getLy()));
        if (event.getAdunitId() != null) {
            values.put(COLUMN_ADUNITID, event.getAdunitId());
        }
        if (event.getPt() != null) {
            values.put(COLUMN_PT, event.getPt());
        }
        return db.insert(TABLE_NAME, null, values);
    }

    public List<TrackingEvent> loadAll(SQLiteDatabase db, int limit) {
        Cursor cursor = db.query(TABLE_NAME, COLUMNS, null, null, null, null, null, String.valueOf(limit));
        if (cursor == null) {
            return null;
        }
        try {
            boolean empty = !cursor.moveToFirst();
            if (!empty) {
                int seqNumCol = cursor.getColumnIndexOrThrow(COLUMN_SEQUENCE_NUMBER);
                int networkCol = cursor.getColumnIndexOrThrow(COLUMN_NETWORK);
                int rootedCol = cursor.getColumnIndexOrThrow(COLUMN_ROOTED);
                int timestampCol = cursor.getColumnIndexOrThrow("ts");
                int groupdIdCol = cursor.getColumnIndexOrThrow("gid");
                int typeCol = cursor.getColumnIndexOrThrow("type");
                int platformCol = cursor.getColumnIndexOrThrow("platform");
                int advertisingIdCol = cursor.getColumnIndexOrThrow("advertisingId");
                int publisherIdCol = cursor.getColumnIndexOrThrow(COLUMN_PUBLISHER_ID);
                int advertiserIdCol = cursor.getColumnIndexOrThrow(COLUMN_ADVERTISER_ID);
                int param5Col = cursor.getColumnIndexOrThrow("p5");
                int dataCol = cursor.getColumnIndexOrThrow("data");
                int reportingIdCol = cursor.getColumnIndexOrThrow("reportingId");
                int appIdCol = cursor.getColumnIndexOrThrow("appId");
                int appVCol = cursor.getColumnIndexOrThrow(COLUMN_APP_VERSION);
                int lvCol = cursor.getColumnIndexOrThrow(COLUMN_LV);
                int osvCol = cursor.getColumnIndexOrThrow(COLUMN_OSV);
                int dmCol = cursor.getColumnIndexOrThrow(COLUMN_DM);
                int param1Col = cursor.getColumnIndexOrThrow("p1");
                int param2Col = cursor.getColumnIndexOrThrow("p2");
                int param3Col = cursor.getColumnIndexOrThrow("p3");
                int param4Col = cursor.getColumnIndexOrThrow("p4");
                int param6Col = cursor.getColumnIndexOrThrow(COLUMN_PARAM_6);
                int servingIdCol = cursor.getColumnIndexOrThrow(COLUMN_SERVING_ID);
                int campaignIdCol = cursor.getColumnIndexOrThrow(COLUMN_CAMPAIGN_ID);
                int loCol = cursor.getColumnIndexOrThrow(COLUMN_LO);
                int luCol = cursor.getColumnIndexOrThrow(COLUMN_LU);
                int lxCol = cursor.getColumnIndexOrThrow(COLUMN_LX);
                int lyCol = cursor.getColumnIndexOrThrow(COLUMN_LY);
                int adUnitIdCol = cursor.getColumnIndexOrThrow(COLUMN_ADUNITID);
                int ptCol = cursor.getColumnIndexOrThrow(COLUMN_PT);
                List<TrackingEvent> events = new LinkedList<>();
                do {
                    long seqNum = cursor.getLong(seqNumCol);
                    int network = cursor.getInt(networkCol);
                    boolean rooted = cursor.getInt(rootedCol) == 1;
                    long timestamp = cursor.getLong(timestampCol);
                    String groupdId = cursor.getString(groupdIdCol);
                    String type = cursor.getString(typeCol);
                    String platform = null;
                    if (!cursor.isNull(platformCol)) {
                        platform = cursor.getString(platformCol);
                    }
                    String advertisingId = null;
                    if (!cursor.isNull(advertisingIdCol)) {
                        advertisingId = cursor.getString(advertisingIdCol);
                    }
                    String publisherId = null;
                    if (!cursor.isNull(publisherIdCol)) {
                        publisherId = cursor.getString(publisherIdCol);
                    }
                    String advertiserId = null;
                    if (!cursor.isNull(advertiserIdCol)) {
                        advertiserId = cursor.getString(advertiserIdCol);
                    }
                    String param5 = null;
                    if (!cursor.isNull(param5Col)) {
                        param5 = cursor.getString(param5Col);
                    }
                    String data = null;
                    if (!cursor.isNull(dataCol)) {
                        data = cursor.getString(dataCol);
                    }
                    String reportingId = "";
                    if (!cursor.isNull(reportingIdCol)) {
                        reportingId = cursor.getString(reportingIdCol);
                    }
                    String appId = "";
                    if (!cursor.isNull(appIdCol)) {
                        appId = cursor.getString(appIdCol);
                    }
                    String appV = "";
                    if (!cursor.isNull(appVCol)) {
                        appV = cursor.getString(appVCol);
                    }
                    String lv = "";
                    if (!cursor.isNull(lvCol)) {
                        lv = cursor.getString(lvCol);
                    }
                    String osv = "";
                    if (!cursor.isNull(osvCol)) {
                        osv = cursor.getString(osvCol);
                    }
                    String dm = "";
                    if (!cursor.isNull(dmCol)) {
                        dm = cursor.getString(dmCol);
                    }
                    String param1 = "";
                    if (!cursor.isNull(param1Col)) {
                        param1 = cursor.getString(param1Col);
                    }
                    String param2 = "";
                    if (!cursor.isNull(param2Col)) {
                        param2 = cursor.getString(param2Col);
                    }
                    long param3 = 0;
                    if (!cursor.isNull(param3Col)) {
                        param3 = cursor.getLong(param3Col);
                    }
                    long param4 = 0;
                    if (!cursor.isNull(param4Col)) {
                        param4 = cursor.getLong(param4Col);
                    }
                    String param6 = "";
                    if (!cursor.isNull(param6Col)) {
                        param6 = cursor.getString(param6Col);
                    }
                    String servingId = "";
                    if (!cursor.isNull(servingIdCol)) {
                        servingId = cursor.getString(servingIdCol);
                    }
                    long campaignId = 0;
                    if (!cursor.isNull(campaignIdCol)) {
                        campaignId = cursor.getLong(campaignIdCol);
                    }
                    int lo = -1;
                    if (!cursor.isNull(loCol)) {
                        lo = cursor.getInt(loCol);
                    }
                    int lu = -1;
                    if (!cursor.isNull(luCol)) {
                        lu = cursor.getInt(luCol);
                    }
                    int lx = -1;
                    if (!cursor.isNull(lxCol)) {
                        lx = cursor.getInt(lxCol);
                    }
                    int ly = -1;
                    if (!cursor.isNull(lyCol)) {
                        ly = cursor.getInt(lyCol);
                    }
                    String adUnitId = "";
                    if (!cursor.isNull(adUnitIdCol)) {
                        adUnitId = cursor.getString(adUnitIdCol);
                    }
                    String pt = "";
                    if (!cursor.isNull(ptCol)) {
                        pt = cursor.getString(ptCol);
                    }
                    TrackingEvent event = new TrackingEvent(network, rooted, timestamp, groupdId, type, platform, advertisingId, publisherId, advertiserId, param5, data, reportingId, appId, appV, lv, osv, dm, param1, param2, param3, param4, param6, servingId, campaignId, lo, lu, lx, ly, adUnitId, pt);
                    event.setSequenceNumber(Long.valueOf(seqNum));
                    events.add(event);
                } while (cursor.moveToNext());
                return events;
            }
            return null;
        } catch (Throwable th) {
            return null;
        } finally {
            cursor.close();
        }
    }

    public void deleteAll(SQLiteDatabase db) {
        db.delete(TABLE_NAME, null, null);
    }

    public void deleteEvents(SQLiteDatabase db, List<TrackingEvent> events) {
        if (events != null && events.size() != 0) {
            StringBuffer whereArgs = new StringBuffer();
            int i = 0;
            while (i < events.size()) {
                whereArgs.append((i == 0 ? "" : ",") + events.get(i).getSequenceNumber());
                i++;
            }
            db.delete(TABLE_NAME, "seqnum IN (" + whereArgs.toString() + ")", null);
        }
    }

    public void createTable(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE trackingevent (seqnum INTEGER PRIMARY KEY AUTOINCREMENT, network INTEGER NOT NULL, rooted INTEGER NOT NULL, ts INTEGER NOT NULL, gid TEXT, type TEXT NOT NULL, platform TEXT, advertisingId TEXT, publisherId TEXT, advertiserId TEXT, p5 TEXT, data TEXT,reportingId TEXT,appId TEXT,appV TEXT,lv TEXT,osv TEXT,dm TEXT,p1 TEXT,p2 TEXT,p3 INTEGER,p4 INTEGER,p6 TEXT,servingId TEXT,campaignId INTEGER,lo INTEGER,lu INTEGER,lx INTEGER,ly INTEGER, adUnitId TEXT, pt TEXT)");
    }

    public void updateTable(SQLiteDatabase db) {
        String[] columns = "reportingId TEXT,appId TEXT,appV TEXT,lv TEXT,osv TEXT,dm TEXT,p1 TEXT,p2 TEXT,p3 INTEGER,p4 INTEGER,p6 TEXT,servingId TEXT,campaignId INTEGER".split(",");
        for (String column : columns) {
            db.execSQL("ALTER TABLE trackingevent ADD " + column);
        }
    }

    public void updateTable1(SQLiteDatabase db) {
        String[] columns = "lo INTEGER,lu INTEGER,lx INTEGER,ly INTEGER".split(",");
        for (String column : columns) {
            db.execSQL("ALTER TABLE trackingevent ADD " + column);
        }
    }

    public void updateTable2(SQLiteDatabase db) {
        db.execSQL("ALTER TABLE trackingevent ADD adUnitId TEXT");
    }

    public void updateTable3(SQLiteDatabase db) {
        db.execSQL("ALTER TABLE trackingevent ADD pt TEXT");
    }
}
