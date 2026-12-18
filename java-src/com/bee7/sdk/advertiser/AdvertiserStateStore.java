package com.bee7.sdk.advertiser;

import android.database.sqlite.SQLiteDatabase;
import android.util.Pair;
import com.bee7.sdk.common.AbstractStateStore;
import com.bee7.sdk.common.TamperedStoreException;
import com.bee7.sdk.common.db.DatabaseExecuteCallback;
import com.bee7.sdk.common.util.Assert;
import com.bee7.sdk.common.util.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class AdvertiserStateStore extends AbstractStateStore {
    private static final String KEY_REJECTED_ID = "rejected";
    private static final String KEY_SESSION = "session";
    private final AdvertiserDatabase database;

    public AdvertiserStateStore(AdvertiserDatabase database) {
        super(database);
        this.database = database;
    }

    public boolean loadRejectedStatus() throws TamperedStoreException {
        Logger.debug(this.TAG, "Loading rejected status...", new Object[0]);
        String rejectedS = (String) this.database.executeInTransaction(new DatabaseExecuteCallback<String>() { // from class: com.bee7.sdk.advertiser.AdvertiserStateStore.1
            @Override // com.bee7.sdk.common.db.DatabaseExecuteCallback
            public String doInDatabase(SQLiteDatabase db) {
                Pair<String, Boolean> pair = AdvertiserStateStore.this.database.getStateTable().get(db, AdvertiserStateStore.KEY_REJECTED_ID, true);
                if (pair == null) {
                    return null;
                }
                if (((Boolean) pair.second).booleanValue()) {
                    return (String) pair.first;
                }
                throw new TamperedStoreException();
            }
        });
        Logger.debug(this.TAG, "Loaded rejected status: {0}", rejectedS);
        return Boolean.parseBoolean(rejectedS);
    }

    public void saveRejectedStatus(final boolean rejected) {
        Logger.debug(this.TAG, "Saving rejected status {0}...", Boolean.valueOf(rejected));
        this.database.executeInTransaction(new DatabaseExecuteCallback<Void>() { // from class: com.bee7.sdk.advertiser.AdvertiserStateStore.2
            @Override // com.bee7.sdk.common.db.DatabaseExecuteCallback
            public Void doInDatabase(SQLiteDatabase db) {
                AdvertiserStateStore.this.database.getStateTable().put(db, AdvertiserStateStore.KEY_REJECTED_ID, Boolean.toString(rejected));
                return null;
            }
        });
        Logger.debug(this.TAG, "Saved rejected status", new Object[0]);
    }

    public RewardedSession loadSession() throws JSONException, TamperedStoreException {
        Logger.debug(this.TAG, "Loading session...", new Object[0]);
        String sessionS = (String) this.database.executeInTransaction(new DatabaseExecuteCallback<String>() { // from class: com.bee7.sdk.advertiser.AdvertiserStateStore.3
            @Override // com.bee7.sdk.common.db.DatabaseExecuteCallback
            public String doInDatabase(SQLiteDatabase db) {
                Pair<String, Boolean> pair = AdvertiserStateStore.this.database.getStateTable().get(db, "session", true);
                if (pair == null) {
                    return null;
                }
                if (((Boolean) pair.second).booleanValue()) {
                    return (String) pair.first;
                }
                throw new TamperedStoreException();
            }
        });
        RewardedSession session = null;
        if (sessionS != null) {
            JSONObject sessionJ = new JSONObject(sessionS);
            int totalPoints = sessionJ.getInt("totalPoints");
            long sessionTime = sessionJ.getLong("sessionTime");
            boolean firstRun = false;
            try {
                firstRun = sessionJ.getBoolean("firstRun");
            } catch (JSONException e) {
                Logger.debug(this.TAG, "missing firstRun in reward session", new Object[0]);
            }
            session = new RewardedSession(totalPoints, sessionTime, firstRun);
        }
        Logger.debug(this.TAG, "Loaded session: {0}", session);
        return session;
    }

    public void saveSession(RewardedSession session) throws JSONException {
        Assert.notNull(session, "session must not be null");
        Logger.debug(this.TAG, "Saving session {0}...", session);
        final JSONObject sessionJ = new JSONObject();
        sessionJ.put("totalPoints", session.getTotalPoints());
        sessionJ.put("sessionTime", session.getSessionTime());
        sessionJ.put("firstRun", session.inFirstRun());
        this.database.executeInTransaction(new DatabaseExecuteCallback<Void>() { // from class: com.bee7.sdk.advertiser.AdvertiserStateStore.4
            @Override // com.bee7.sdk.common.db.DatabaseExecuteCallback
            public Void doInDatabase(SQLiteDatabase db) {
                AdvertiserStateStore.this.database.getStateTable().put(db, "session", sessionJ.toString());
                return null;
            }
        });
        Logger.debug(this.TAG, "Saved session", new Object[0]);
    }
}
