package com.bee7.sdk.publisher;

import android.database.sqlite.SQLiteDatabase;
import android.util.Pair;
import com.bee7.sdk.common.AbstractStateStore;
import com.bee7.sdk.common.TamperedStoreException;
import com.bee7.sdk.common.db.DatabaseExecuteCallback;
import com.bee7.sdk.common.util.Assert;
import com.bee7.sdk.common.util.Utils;
import com.google.android.gms.stats.CodePackage;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
final class PublisherStateStore extends AbstractStateStore {
    private static final String KEY_PENDING_INSTALL_APP_IDS = "pendingInstallAppIds";
    private static final String KEY_PROMO_CONFIG = "promoConfig";
    private static final String KEY_REWARDING_CLICK_APPS = "rewardingClickApps";
    private static final String KEY_REWARDING_CLICK_SVC_APPS = "rewardingClickSvcApps";
    private final PublisherDatabase database;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class RewardingClickSource {
        private static final /* synthetic */ RewardingClickSource[] $VALUES = null;
        public static final RewardingClickSource COMMON = null;
        public static final RewardingClickSource SVC = null;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/PublisherStateStore$RewardingClickSource;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/PublisherStateStore$RewardingClickSource;-><clinit>()V");
            safedk_PublisherStateStore$RewardingClickSource_clinit_de233dd7265a04b7762cad031b96a777();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/PublisherStateStore$RewardingClickSource;-><clinit>()V");
        }

        private RewardingClickSource(String str, int i) {
            super(str, i);
        }

        public static RewardingClickSource valueOf(String name) {
            return (RewardingClickSource) Enum.valueOf(RewardingClickSource.class, name);
        }

        public static RewardingClickSource[] values() {
            return (RewardingClickSource[]) $VALUES.clone();
        }

        static void safedk_PublisherStateStore$RewardingClickSource_clinit_de233dd7265a04b7762cad031b96a777() {
            COMMON = new RewardingClickSource(CodePackage.COMMON, 0);
            SVC = new RewardingClickSource("SVC", 1);
            $VALUES = new RewardingClickSource[]{COMMON, SVC};
        }
    }

    public PublisherStateStore(PublisherDatabase database) {
        super(database);
        this.database = database;
    }

    public void clearPendingInstallAppIds() {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Clearing pending install app IDs...", new Object[0]);
        this.database.executeInTransaction(new DatabaseExecuteCallback<Void>() { // from class: com.bee7.sdk.publisher.PublisherStateStore.1
            @Override // com.bee7.sdk.common.db.DatabaseExecuteCallback
            public Void doInDatabase(SQLiteDatabase db) {
                PublisherStateStore.this.database.getStateTable().remove(db, PublisherStateStore.KEY_PENDING_INSTALL_APP_IDS);
                return null;
            }
        });
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Cleared pending install app IDs", new Object[0]);
    }

    public List<String> loadPendingInstallAppIds() throws TamperedStoreException, JSONException {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Loading pending install app IDs...", new Object[0]);
        String appIdsS = (String) this.database.executeInTransaction(new DatabaseExecuteCallback<String>() { // from class: com.bee7.sdk.publisher.PublisherStateStore.2
            @Override // com.bee7.sdk.common.db.DatabaseExecuteCallback
            public String doInDatabase(SQLiteDatabase db) {
                Pair<String, Boolean> pair = PublisherStateStore.this.database.getStateTable().get(db, PublisherStateStore.KEY_PENDING_INSTALL_APP_IDS, true);
                if (pair == null) {
                    return null;
                }
                if (((Boolean) pair.second).booleanValue()) {
                    return (String) pair.first;
                }
                throw new TamperedStoreException();
            }
        });
        List<String> appIds = null;
        if (appIdsS != null) {
            appIds = Utils.convertToStrings(new JSONArray(appIdsS));
        }
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Loaded pending install app IDs: {0}", appIds);
        return appIds;
    }

    public void savePendingInstallAppIds(Collection<String> appIds) {
        Assert.notNull(appIds, "appIds must not be null");
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Saving pending install app IDs {0}...", appIds);
        final JSONArray appIdsJ = new JSONArray((Collection) appIds);
        this.database.executeInTransaction(new DatabaseExecuteCallback<Void>() { // from class: com.bee7.sdk.publisher.PublisherStateStore.3
            @Override // com.bee7.sdk.common.db.DatabaseExecuteCallback
            public Void doInDatabase(SQLiteDatabase db) {
                PublisherStateStore.this.database.getStateTable().put(db, PublisherStateStore.KEY_PENDING_INSTALL_APP_IDS, appIdsJ.toString());
                return null;
            }
        });
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Saved pending install app IDs", new Object[0]);
    }

    public Map<String, String> loadRewardingClickApps(final RewardingClickSource source) throws JSONException, TamperedStoreException {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Loading rewarding click apps...", new Object[0]);
        String appsS = (String) this.database.executeInTransaction(new DatabaseExecuteCallback<String>() { // from class: com.bee7.sdk.publisher.PublisherStateStore.4
            @Override // com.bee7.sdk.common.db.DatabaseExecuteCallback
            public String doInDatabase(SQLiteDatabase db) {
                String key = source == RewardingClickSource.COMMON ? PublisherStateStore.KEY_REWARDING_CLICK_APPS : PublisherStateStore.KEY_REWARDING_CLICK_SVC_APPS;
                Pair<String, Boolean> pair = PublisherStateStore.this.database.getStateTable().get(db, key, true);
                if (pair == null) {
                    return null;
                }
                if (((Boolean) pair.second).booleanValue()) {
                    return (String) pair.first;
                }
                throw new TamperedStoreException();
            }
        });
        Map<String, String> apps = new HashMap<>(0);
        if (appsS != null && !appsS.isEmpty()) {
            apps = Utils.convertToStringMap(new JSONObject(appsS));
        }
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Loaded rewarding click apps: {0}", appsS);
        return apps;
    }

    public void saveRewardingClickApp(final String appId, final RewardingClickSource source) throws TamperedStoreException, JSONException {
        Assert.notNull(appId, "appId must not be null");
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Saving rewarding click app {0}...", appId);
        this.database.executeInTransaction(new DatabaseExecuteCallback<Void>() { // from class: com.bee7.sdk.publisher.PublisherStateStore.5
            @Override // com.bee7.sdk.common.db.DatabaseExecuteCallback
            public Void doInDatabase(SQLiteDatabase db) {
                String key = source == RewardingClickSource.COMMON ? PublisherStateStore.KEY_REWARDING_CLICK_APPS : PublisherStateStore.KEY_REWARDING_CLICK_SVC_APPS;
                Pair<String, Boolean> pair = PublisherStateStore.this.database.getStateTable().get(db, key, true);
                Map<String, String> apps = new HashMap<>(1);
                if (pair != null) {
                    if (!((Boolean) pair.second).booleanValue()) {
                        throw new TamperedStoreException();
                    }
                    String appsS = (String) pair.first;
                    if (appsS != null && !appsS.isEmpty()) {
                        try {
                            apps = Utils.convertToStringMap(new JSONObject(appsS));
                        } catch (JSONException e) {
                            com.bee7.sdk.common.util.Logger.debug(PublisherStateStore.this.TAG, e, "failed to parse json: {0}", appsS);
                        }
                    }
                }
                apps.put(appId, String.valueOf(System.currentTimeMillis()));
                JSONObject appsJ = new JSONObject(apps);
                PublisherStateStore.this.database.getStateTable().put(db, key, appsJ.toString());
                return null;
            }
        });
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Saved rewarding click app: {0}", appId);
    }

    public void removeRewardingClickApps(final Collection<String> appIds, final RewardingClickSource source) {
        Assert.notNull(appIds, "appIds must not be null");
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Removing rewarding click apps {0}...", appIds);
        this.database.executeInTransaction(new DatabaseExecuteCallback<Void>() { // from class: com.bee7.sdk.publisher.PublisherStateStore.6
            @Override // com.bee7.sdk.common.db.DatabaseExecuteCallback
            public Void doInDatabase(SQLiteDatabase db) {
                String key = source == RewardingClickSource.COMMON ? PublisherStateStore.KEY_REWARDING_CLICK_APPS : PublisherStateStore.KEY_REWARDING_CLICK_SVC_APPS;
                Pair<String, Boolean> pair = PublisherStateStore.this.database.getStateTable().get(db, key, true);
                new HashMap(1);
                if (pair != null) {
                    if (!((Boolean) pair.second).booleanValue()) {
                        throw new TamperedStoreException();
                    }
                    String appsS = (String) pair.first;
                    if (appsS != null && !appsS.isEmpty()) {
                        try {
                            Map<String, String> apps = Utils.convertToStringMap(new JSONObject(appsS));
                            for (String appId : appIds) {
                                apps.remove(appId);
                            }
                            JSONObject appsJ = new JSONObject(apps);
                            PublisherStateStore.this.database.getStateTable().put(db, key, appsJ.toString());
                        } catch (JSONException e) {
                            com.bee7.sdk.common.util.Logger.debug(PublisherStateStore.this.TAG, e, "failed to parse json: {0}", appsS);
                        }
                    }
                }
                return null;
            }
        });
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Removed rewarding click apps: {0}", appIds);
    }

    public JSONObject loadPromoConfiguration() throws TamperedStoreException, JSONException {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Loading promo configuration...", new Object[0]);
        String configJ = (String) this.database.executeInTransaction(new DatabaseExecuteCallback<String>() { // from class: com.bee7.sdk.publisher.PublisherStateStore.7
            @Override // com.bee7.sdk.common.db.DatabaseExecuteCallback
            public String doInDatabase(SQLiteDatabase db) {
                Pair<String, Boolean> pair = PublisherStateStore.this.database.getStateTable().get(db, PublisherStateStore.KEY_PROMO_CONFIG, true);
                if (pair == null) {
                    return null;
                }
                if (((Boolean) pair.second).booleanValue()) {
                    return (String) pair.first;
                }
                throw new TamperedStoreException();
            }
        });
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Loaded promo configuration: {0}", configJ);
        if (configJ == null) {
            return null;
        }
        return new JSONObject(configJ);
    }

    public void savePromoConfiguration(final JSONObject configJ) {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Saving promo configuration {0}...", configJ);
        this.database.executeInTransaction(new DatabaseExecuteCallback<Void>() { // from class: com.bee7.sdk.publisher.PublisherStateStore.8
            @Override // com.bee7.sdk.common.db.DatabaseExecuteCallback
            public Void doInDatabase(SQLiteDatabase db) {
                String configS = configJ.toString();
                PublisherStateStore.this.database.getStateTable().put(db, PublisherStateStore.KEY_PROMO_CONFIG, configS);
                return null;
            }
        });
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Saved promo configuration", new Object[0]);
    }
}
