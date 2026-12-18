package com.outfit7.promo.news;

import android.content.Context;
import com.my.target.m;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryCommonEventParams;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryEvent;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryTracker;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.util.Logger;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public class GridDataEventReporter {
    protected static final String BQ_EVENT_GID_PROMO_DATA = "promo-data";
    protected static final String BQ_EVENT_GID_PROMO_MAIN = "promo-main";
    protected static final String BQ_EVENT_GID_PROMO_UNITY = "promo-unity";
    protected final String TAG = getClass().getSimpleName();
    private BigQueryTracker bigQueryTracker;
    private Context context;

    public void init() {
        Logger.debug(this.TAG, m.at);
        onAppInit();
    }

    protected Long getDataTimestamp() {
        return GridManager.getGts(this.context);
    }

    protected BigQueryEvent.Builder createPromoBuilder(String eventId, String groupId) {
        BigQueryEvent.Builder builder = new BigQueryEvent.Builder(groupId, eventId);
        if (getDataTimestamp() != null) {
            builder.setElapsedTime(getDataTimestamp());
        }
        return builder;
    }

    protected boolean areNewsEventsActive(String groupId) {
        return this.bigQueryTracker.isGroupActive(groupId);
    }

    protected void onAppInit() {
        Logger.debug(this.TAG, "onAppInit()");
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_UNITY)) {
            BigQueryEvent event = createPromoBuilder("app-main", BQ_EVENT_GID_PROMO_UNITY).build(this.context);
            this.bigQueryTracker.addEvent(event, false);
        }
    }

    public void onAppUpdate(String appVersionCode) {
        Logger.debug(this.TAG, "onAppUpdate: '%s'", (Object) appVersionCode);
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_UNITY)) {
            BigQueryEvent event = createPromoBuilder("app-update", BQ_EVENT_GID_PROMO_UNITY).setP2(appVersionCode).build(this.context);
            this.bigQueryTracker.addEvent(event, false);
        }
    }

    public void onFirstSceneInit() {
        Logger.debug(this.TAG, "onFirstSceneInit()");
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_UNITY)) {
            BigQueryEvent event = createPromoBuilder("app-scene", BQ_EVENT_GID_PROMO_UNITY).build(this.context);
            this.bigQueryTracker.addEvent(event, false);
        }
    }

    public void onAppResume() {
        Logger.debug(this.TAG, "onAppResume()");
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_UNITY)) {
            BigQueryEvent event = createPromoBuilder("app-resume", BQ_EVENT_GID_PROMO_UNITY).build(this.context);
            this.bigQueryTracker.addEvent(event, false);
        }
    }

    public void onAppPause(boolean quitting) {
        Logger.debug(this.TAG, "onAppPause()");
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_UNITY)) {
            BigQueryEvent event = createPromoBuilder("app-pause", BQ_EVENT_GID_PROMO_UNITY).setP3(Long.valueOf(quitting ? 1L : 0L)).build(this.context);
            this.bigQueryTracker.addEvent(event, false);
        }
    }

    public void onNewSession() {
        Logger.debug(this.TAG, "onNewSession()");
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_MAIN)) {
            BigQueryEvent event = createPromoBuilder(BigQueryCommonEventParams.EventId.NewSession, BQ_EVENT_GID_PROMO_MAIN).build(this.context);
            this.bigQueryTracker.addEvent(event, false);
        }
    }

    public void onMissingDataTimestampError() {
        Logger.warning(this.TAG, "onMissingDataTimestampError()");
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_DATA)) {
            BigQueryEvent event = createPromoBuilder("data-ts-missing", BQ_EVENT_GID_PROMO_DATA).build(this.context);
            this.bigQueryTracker.addEvent(event, false);
        }
    }

    public void onOlderDataError(Date oldDataTimestamp) {
        Logger.warning(this.TAG, "OnOlderDataError: '%s'", (Object) oldDataTimestamp);
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_DATA)) {
            long oldTsMs = oldDataTimestamp.getTime();
            BigQueryEvent event = createPromoBuilder("data-older", BQ_EVENT_GID_PROMO_DATA).setP3(Long.valueOf(oldTsMs)).build(this.context);
            this.bigQueryTracker.addEvent(event, false);
        }
    }

    public void onDataOk(boolean freshData) {
        Logger.debug(this.TAG, "OnDataOk: '%s'", (Object) Boolean.valueOf(freshData));
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_MAIN)) {
            BigQueryEvent event = createPromoBuilder("data-ok", BQ_EVENT_GID_PROMO_MAIN).setP3(Long.valueOf(freshData ? 1L : 0L)).build(this.context);
            this.bigQueryTracker.addEvent(event, false);
        }
    }

    public void setBigQueryTracker(BigQueryTracker bigQueryTracker) {
        this.bigQueryTracker = bigQueryTracker;
    }

    public void setContext(Context context) {
        this.context = context;
    }
}
