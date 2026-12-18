package com.outfit7.promo.news;

import android.content.Context;
import android.content.SharedPreferences;
import com.my.target.m;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class NewsGridDataProxy {
    private Context context;
    private JSONObject data;
    private Date dataTime;
    private GridDataEventReporter gridDataEventReporter;
    private boolean isAppUpdate;
    private boolean isFreshData;
    private SharedPreferences prefs;
    protected final String TAG = getClass().getSimpleName();
    protected final String LAST_APP_VERSION_PREF_KEY = "NewsGridDataProxy.App.LastVersion";
    protected final String LAST_GRID_TIME_PREF_KEY = "NewsGridDataProxy.Grid.LastTime";
    private final List<OnDataLoad> callbacks = new ArrayList();

    public void init() {
        Logger.debug(this.TAG, m.at);
        this.prefs = this.context.getSharedPreferences("prefs", 0);
        this.isAppUpdate = checkAndHandleAppUpdate();
    }

    protected boolean checkAndHandleAppUpdate() {
        int lastVersionCode = this.prefs.getInt("NewsGridDataProxy.App.LastVersion", -1);
        if (lastVersionCode == 1) {
            return false;
        }
        SharedPreferences.Editor editor = this.prefs.edit();
        editor.remove("NewsGridDataProxy.Grid.LastTime");
        editor.putInt("NewsGridDataProxy.App.LastVersion", 1);
        editor.apply();
        if (lastVersionCode == -1) {
            return false;
        }
        Logger.debug(this.TAG, "App updated from version: '%d' to '%d'", Integer.valueOf(lastVersionCode), 1);
        this.gridDataEventReporter.onAppUpdate(String.valueOf(1));
        return true;
    }

    protected void onGridLoad(JSONObject gridJ) {
        long gts = gridJ.optLong(GridManager.PREFS_JSON_GTS, 0L);
        if (gts == 0) {
            Logger.warning(this.TAG, "Grid timestamp (gts) is missing");
            this.gridDataEventReporter.onMissingDataTimestampError();
            clearData();
            return;
        }
        try {
            Date gridTime = new Date(gts);
            Date lastGridTime = new Date(this.prefs.getLong("NewsGridDataProxy.Grid.LastTime", 0L));
            if (lastGridTime.after(gridTime)) {
                Logger.warning(this.TAG, "New grid is older than old: '%s' > '%s'", lastGridTime, gridTime);
                this.gridDataEventReporter.onOlderDataError(lastGridTime);
            }
            SharedPreferences.Editor editor = this.prefs.edit();
            editor.putLong("NewsGridDataProxy.Grid.LastTime", gridTime.getTime());
            editor.apply();
            this.data = gridJ;
            this.dataTime = gridTime;
            this.isFreshData = gridTime.after(lastGridTime);
            this.gridDataEventReporter.onDataOk(this.isFreshData);
            callOnDataLoad();
        } catch (Exception e) {
            Logger.warning(this.TAG, "Grid timestamp (gts) is not valid: '%s'", Long.valueOf(gts), e);
            this.gridDataEventReporter.onMissingDataTimestampError();
            clearData();
        }
    }

    public JSONObject loadGridJson() {
        try {
            String json = Util.retrieveData(this.context, GridManager.FILE_JSON_RESPONSE);
            if (json != null) {
                return new JSONObject(json);
            }
        } catch (IOException | JSONException e) {
            Logger.warning(this.TAG, "loadGridJson exception", (Throwable) e);
        }
        return null;
    }

    public void onGridReady() {
        JSONObject jsonObject = loadGridJson();
        if (jsonObject != null) {
            onGridLoad(jsonObject);
        }
    }

    public void updateNewsTimestamp(Date newsTs) {
        this.prefs.edit().putLong("timestamp", newsTs.getTime()).apply();
    }

    protected void clearData() {
        this.data = null;
        this.dataTime = new Date(0L);
        this.isFreshData = false;
    }

    public void clearPrefs() {
        SharedPreferences.Editor editor = this.prefs.edit();
        editor.remove("NewsGridDataProxy.App.LastVersion");
        editor.remove("NewsGridDataProxy.Grid.LastTime");
        editor.apply();
    }

    public boolean isAppUpdate() {
        return this.isAppUpdate;
    }

    public JSONObject getData() {
        return this.data;
    }

    public void setData(JSONObject data) {
        this.data = data;
    }

    public Date getDataTime() {
        return this.dataTime;
    }

    public boolean isFreshData() {
        return this.isFreshData;
    }

    public void setGridDataEventReporter(GridDataEventReporter gridDataEventReporter) {
        this.gridDataEventReporter = gridDataEventReporter;
    }

    public void setContext(Context context) {
        this.context = context;
    }

    public void addOnDataLoadCallback(OnDataLoad callback) {
        synchronized (this.callbacks) {
            this.callbacks.add(callback);
        }
    }

    public void removeNewsDataParserCallback(OnDataLoad callback) {
        synchronized (this.callbacks) {
            this.callbacks.remove(callback);
        }
    }

    private void callOnDataLoad() {
        ArrayList<OnDataLoad> callbacksCopy = new ArrayList<>();
        synchronized (this.callbacks) {
            callbacksCopy.addAll(this.callbacks);
        }
        for (OnDataLoad callback : callbacksCopy) {
            callback.onDataLoad(this.data, this.dataTime, this.isFreshData);
        }
    }
}
