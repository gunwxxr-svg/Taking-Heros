package com.outfit7.funnetworks.analytics.bigquery;

import android.content.Context;
import android.content.SharedPreferences;
import com.my.target.m;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.task.TaskFeedback;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public class BigQueryTracker {
    protected final int MIN_PENDING_EVENTS_TO_SEND;
    protected final String TAG;
    protected HashSet<String> activeGroupIds;
    private final BigQueryWorker bigQueryWorker;
    private final Context context;
    private boolean haveGridData;
    private boolean initialized;
    private final TaskFeedback<Long> onEventAdded;
    private final TaskFeedback<Long> onEventsSent;
    private String pid;

    public BigQueryTracker(Context context) {
        this(context, new BigQueryWorker(context));
    }

    public BigQueryTracker(Context context, BigQueryWorker bigQueryWorker) {
        this.TAG = "BigQueryTracker";
        this.MIN_PENDING_EVENTS_TO_SEND = 10;
        this.initialized = false;
        this.haveGridData = false;
        this.context = context;
        this.bigQueryWorker = bigQueryWorker;
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(bigQueryWorker);
        this.onEventAdded = new TaskFeedback<Long>() { // from class: com.outfit7.funnetworks.analytics.bigquery.BigQueryTracker.1
            @Override // com.outfit7.talkingfriends.task.TaskFeedback
            public void onStart() {
            }

            @Override // com.outfit7.talkingfriends.task.TaskFeedback
            public void onCancel() {
            }

            @Override // com.outfit7.talkingfriends.task.TaskFeedback
            public void onFinish(Long result) {
                Logger.verbose("BigQueryTracker", "Event added; events in queue = %s", (Object) result);
                BigQueryTracker.this.sendEventsToBackend();
            }

            @Override // com.outfit7.talkingfriends.task.TaskFeedback
            public void onError(Exception e) {
            }
        };
        this.onEventsSent = new TaskFeedback<Long>() { // from class: com.outfit7.funnetworks.analytics.bigquery.BigQueryTracker.2
            @Override // com.outfit7.talkingfriends.task.TaskFeedback
            public void onStart() {
            }

            @Override // com.outfit7.talkingfriends.task.TaskFeedback
            public void onCancel() {
            }

            @Override // com.outfit7.talkingfriends.task.TaskFeedback
            public void onFinish(Long result) {
                Logger.debug("BigQueryTracker", "Not all events sent, sending new batch: events in queue = %s", (Object) result);
                BigQueryTracker.this.sendEventsToBackend();
            }

            @Override // com.outfit7.talkingfriends.task.TaskFeedback
            public void onError(Exception e) {
            }
        };
    }

    public void init() {
        Logger.debug("BigQueryTracker", m.at);
        if (this.initialized) {
            Logger.debug("BigQueryTracker", "Already initialized, skipping...");
            return;
        }
        this.bigQueryWorker.init();
        this.activeGroupIds = new HashSet<>();
        this.haveGridData = Util.haveData(this.context, GridManager.FILE_JSON_RESPONSE);
        if (this.haveGridData) {
            onGridLoad();
        }
        this.initialized = true;
    }

    public void onGridLoad() {
        SharedPreferences gridPrefs = Util.getGridSharedPreferences(this.context);
        this.haveGridData = true;
        this.bigQueryWorker.setUrlOverride(FunNetworks.getEventsUrl(this.context));
        this.activeGroupIds.clear();
        String aegJson = gridPrefs.getString(GridManager.JSON_ACTIVE_EVENT_GROUPS, null);
        if (aegJson != null) {
            try {
                JSONArray jsonArray = new JSONArray(aegJson);
                for (int i = 0; i < jsonArray.length(); i++) {
                    this.activeGroupIds.add(jsonArray.getString(i));
                }
            } catch (JSONException e) {
                Logger.error("BigQueryTracker", e.getMessage(), (Throwable) e);
            }
        }
        Logger.verbose("BigQueryTracker", "urlOverride = %s, activeGroupIds = %s", this.bigQueryWorker.getUrlOverride(), aegJson);
        sendEventsToBackend(true, true);
    }

    public void addEvent(BigQueryEvent bqe) {
        addEvent(bqe, false);
    }

    public void addEvent(BigQueryEvent bqe, boolean forceActive) {
        if (!Util.canTrackAnalytics(this.context)) {
            Logger.warning("BigQueryTracker", "User opted out of Analytics. Won't add event: %s", (Object) bqe);
        } else if (forceActive || isGroupActive(bqe.getGroupID())) {
            this.bigQueryWorker.postAddEvent(bqe, this.onEventAdded);
            Logger.debug("BigQueryTracker", "Added event: %s", (Object) bqe);
        }
    }

    public HashSet<String> getActiveGroupIds() {
        return this.activeGroupIds;
    }

    public boolean isGroupActive(String groupId) {
        return this.activeGroupIds.contains(groupId);
    }

    public boolean sendEventsToBackend() {
        return sendEventsToBackend(false);
    }

    public boolean sendEventsToBackend(boolean forceNotEnough) {
        return sendEventsToBackend(forceNotEnough, true);
    }

    public boolean sendEventsToBackend(boolean forceNotEnough, boolean forceNoGrid) {
        if (!Util.isOnline(this.context)) {
            Logger.warning("BigQueryTracker", "Won't send events to backend. Not online");
            return false;
        }
        if (!Util.canTrackAnalytics(this.context)) {
            Logger.warning("BigQueryTracker", "Won't send events to backend. User opted out of Analytics");
            return false;
        }
        if (!forceNoGrid && !this.haveGridData) {
            Logger.warning("BigQueryTracker", "Won't send events to backend. No GRID data");
            return false;
        }
        if (!forceNotEnough) {
            long count = this.bigQueryWorker.getPendingEventCount();
            if (count < 10) {
                Logger.debug("BigQueryTracker", "Won't send events to backend. Not enough events: %s/%s", Long.valueOf(count), 10);
                return false;
            }
        }
        this.bigQueryWorker.postSendEvents(this.onEventsSent);
        return true;
    }

    public String getPid() {
        return this.pid;
    }

    public void setPid(String pid) {
        this.pid = pid;
    }
}
