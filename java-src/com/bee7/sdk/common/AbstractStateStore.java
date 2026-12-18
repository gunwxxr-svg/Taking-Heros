package com.bee7.sdk.common;

import android.database.sqlite.SQLiteDatabase;
import android.util.Pair;
import com.bee7.sdk.common.db.DatabaseExecuteCallback;
import com.bee7.sdk.common.util.Assert;
import com.bee7.sdk.common.util.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractStateStore {
    private static final String KEY_ADVERTISING_ID = "advertisingId";
    private static final String KEY_ADVERTISING_OPTOUT = "advertisingOptOut";
    private static final String KEY_CONFIG = "config";
    private static final String KEY_CONFIG_FETCH_TIMESTAMP = "configFetchTimestamp";
    private static final String KEY_EVENTS_SEND_TIMESTAMP = "eventsSendTimestamp";
    protected final String TAG = getClass().getName();
    private final AbstractDatabase database;

    public AbstractStateStore(AbstractDatabase database) {
        this.database = database;
    }

    protected void clearConfiguration() {
        Logger.debug(this.TAG, "Clearing configuration...", new Object[0]);
        this.database.executeInTransaction(new DatabaseExecuteCallback<Void>() { // from class: com.bee7.sdk.common.AbstractStateStore.1
            @Override // com.bee7.sdk.common.db.DatabaseExecuteCallback
            public Void doInDatabase(SQLiteDatabase db) {
                AbstractStateStore.this.database.getStateTable().remove(db, AbstractStateStore.KEY_CONFIG);
                return null;
            }
        });
        Logger.debug(this.TAG, "Cleared configuration", new Object[0]);
    }

    public JSONObject loadConfiguration() throws TamperedStoreException, JSONException {
        Logger.debug(this.TAG, "Loading configuration...", new Object[0]);
        String configJ = (String) this.database.executeInTransaction(new DatabaseExecuteCallback<String>() { // from class: com.bee7.sdk.common.AbstractStateStore.2
            @Override // com.bee7.sdk.common.db.DatabaseExecuteCallback
            public String doInDatabase(SQLiteDatabase db) {
                Pair<String, Boolean> pair = AbstractStateStore.this.database.getStateTable().get(db, AbstractStateStore.KEY_CONFIG, true);
                if (pair == null) {
                    return null;
                }
                if (((Boolean) pair.second).booleanValue()) {
                    return (String) pair.first;
                }
                throw new TamperedStoreException();
            }
        });
        Logger.debug(this.TAG, "Loaded configuration: {0}", configJ);
        if (configJ == null) {
            return null;
        }
        return new JSONObject(configJ);
    }

    public void saveConfiguration(final JSONObject configJ) {
        Logger.debug(this.TAG, "Saving configuration {0}...", configJ);
        this.database.executeInTransaction(new DatabaseExecuteCallback<Void>() { // from class: com.bee7.sdk.common.AbstractStateStore.3
            @Override // com.bee7.sdk.common.db.DatabaseExecuteCallback
            public Void doInDatabase(SQLiteDatabase db) {
                String configS = configJ.toString();
                AbstractStateStore.this.database.getStateTable().put(db, AbstractStateStore.KEY_CONFIG, configS);
                return null;
            }
        });
        Logger.debug(this.TAG, "Saved configuration", new Object[0]);
    }

    public long loadConfigurationFetchTimestamp() throws TamperedStoreException {
        Logger.debug(this.TAG, "Loading configuration fetch timestamp...", new Object[0]);
        String tsS = (String) this.database.executeInTransaction(new DatabaseExecuteCallback<String>() { // from class: com.bee7.sdk.common.AbstractStateStore.4
            @Override // com.bee7.sdk.common.db.DatabaseExecuteCallback
            public String doInDatabase(SQLiteDatabase db) {
                Pair<String, Boolean> pair = AbstractStateStore.this.database.getStateTable().get(db, AbstractStateStore.KEY_CONFIG_FETCH_TIMESTAMP, true);
                if (pair == null) {
                    return null;
                }
                if (((Boolean) pair.second).booleanValue()) {
                    return (String) pair.first;
                }
                throw new TamperedStoreException();
            }
        });
        Logger.debug(this.TAG, "Loaded configuration fetch timestamp: {0}", tsS);
        if (tsS == null) {
            return 0L;
        }
        return Long.parseLong(tsS);
    }

    public void saveConfigurationFetchTimestamp(final long ts) {
        Logger.debug(this.TAG, "Saving configuration fetch timestamp {0}...", Long.valueOf(ts));
        this.database.executeInTransaction(new DatabaseExecuteCallback<Void>() { // from class: com.bee7.sdk.common.AbstractStateStore.5
            @Override // com.bee7.sdk.common.db.DatabaseExecuteCallback
            public Void doInDatabase(SQLiteDatabase db) {
                AbstractStateStore.this.database.getStateTable().put(db, AbstractStateStore.KEY_CONFIG_FETCH_TIMESTAMP, Long.toString(ts));
                return null;
            }
        });
        Logger.debug(this.TAG, "Saved configuration fetch timestamp", new Object[0]);
    }

    public long loadTrackingEventsSendTimestamp() throws TamperedStoreException {
        Logger.debug(this.TAG, "Loading tracking events send timestamp...", new Object[0]);
        String tsS = (String) this.database.executeInTransaction(new DatabaseExecuteCallback<String>() { // from class: com.bee7.sdk.common.AbstractStateStore.6
            @Override // com.bee7.sdk.common.db.DatabaseExecuteCallback
            public String doInDatabase(SQLiteDatabase db) {
                Pair<String, Boolean> pair = AbstractStateStore.this.database.getStateTable().get(db, AbstractStateStore.KEY_EVENTS_SEND_TIMESTAMP, true);
                if (pair == null) {
                    return null;
                }
                if (((Boolean) pair.second).booleanValue()) {
                    return (String) pair.first;
                }
                throw new TamperedStoreException();
            }
        });
        Logger.debug(this.TAG, "Loaded tracking events send timestamp: {0}", tsS);
        if (tsS == null) {
            return 0L;
        }
        return Long.parseLong(tsS);
    }

    public void saveTrackingEventsSendTimestamp(final long ts) {
        Logger.debug(this.TAG, "Saving tracking events send timestamp {0}...", Long.valueOf(ts));
        this.database.executeInTransaction(new DatabaseExecuteCallback<Void>() { // from class: com.bee7.sdk.common.AbstractStateStore.7
            @Override // com.bee7.sdk.common.db.DatabaseExecuteCallback
            public Void doInDatabase(SQLiteDatabase db) {
                AbstractStateStore.this.database.getStateTable().put(db, AbstractStateStore.KEY_EVENTS_SEND_TIMESTAMP, Long.toString(ts));
                return null;
            }
        });
        Logger.debug(this.TAG, "Saved tracking events send timestamp", new Object[0]);
    }

    public String loadAdvertisingId() throws TamperedStoreException {
        Logger.debug(this.TAG, "Loading advertising ID...", new Object[0]);
        String advertisingId = (String) this.database.executeInTransaction(new DatabaseExecuteCallback<String>() { // from class: com.bee7.sdk.common.AbstractStateStore.8
            @Override // com.bee7.sdk.common.db.DatabaseExecuteCallback
            public String doInDatabase(SQLiteDatabase db) {
                Pair<String, Boolean> pair = AbstractStateStore.this.database.getStateTable().get(db, "advertisingId", true);
                if (pair == null) {
                    return null;
                }
                if (((Boolean) pair.second).booleanValue()) {
                    return (String) pair.first;
                }
                throw new TamperedStoreException();
            }
        });
        Logger.debug(this.TAG, "Loaded advertising ID: {0}", advertisingId);
        return advertisingId;
    }

    public void saveAdvertisingId(final String advertisingId) {
        Assert.hasText(advertisingId, "advertisingId must not be empty");
        Logger.debug(this.TAG, "Saving advertising ID {0}...", advertisingId);
        this.database.executeInTransaction(new DatabaseExecuteCallback<Void>() { // from class: com.bee7.sdk.common.AbstractStateStore.9
            @Override // com.bee7.sdk.common.db.DatabaseExecuteCallback
            public Void doInDatabase(SQLiteDatabase db) {
                AbstractStateStore.this.database.getStateTable().put(db, "advertisingId", advertisingId);
                return null;
            }
        });
        Logger.debug(this.TAG, "Saved advertising ID", new Object[0]);
    }

    public boolean loadAdvertisingOptOut() throws TamperedStoreException {
        Logger.debug(this.TAG, "Loading advertising optout...", new Object[0]);
        String advertisingOptOut = (String) this.database.executeInTransaction(new DatabaseExecuteCallback<String>() { // from class: com.bee7.sdk.common.AbstractStateStore.10
            @Override // com.bee7.sdk.common.db.DatabaseExecuteCallback
            public String doInDatabase(SQLiteDatabase db) {
                Pair<String, Boolean> pair = AbstractStateStore.this.database.getStateTable().get(db, AbstractStateStore.KEY_ADVERTISING_OPTOUT, true);
                if (pair == null) {
                    return null;
                }
                if (((Boolean) pair.second).booleanValue()) {
                    return (String) pair.first;
                }
                throw new TamperedStoreException();
            }
        });
        Logger.debug(this.TAG, "Loaded advertising optOut: {0}", advertisingOptOut);
        if (advertisingOptOut == null) {
            return false;
        }
        return Boolean.parseBoolean(advertisingOptOut);
    }

    public void saveAdvertisingOptOut(final boolean advertisingOptOut) {
        Logger.debug(this.TAG, "Saving advertising optOut {0}...", Boolean.valueOf(advertisingOptOut));
        this.database.executeInTransaction(new DatabaseExecuteCallback<Void>() { // from class: com.bee7.sdk.common.AbstractStateStore.11
            @Override // com.bee7.sdk.common.db.DatabaseExecuteCallback
            public Void doInDatabase(SQLiteDatabase db) {
                AbstractStateStore.this.database.getStateTable().put(db, AbstractStateStore.KEY_ADVERTISING_OPTOUT, Boolean.toString(advertisingOptOut));
                return null;
            }
        });
        Logger.debug(this.TAG, "Saved advertising optOut", new Object[0]);
    }
}
