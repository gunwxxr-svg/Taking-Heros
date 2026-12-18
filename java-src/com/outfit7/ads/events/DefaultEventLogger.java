package com.outfit7.ads.events;

import android.app.Activity;
import com.outfit7.ads.events.enums.O7EventType;
import com.outfit7.ads.interfaces.O7EventLogger;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryTracker;
import com.outfit7.funnetworks.tracker.EventTracker;

/* JADX INFO: loaded from: classes4.dex */
public class DefaultEventLogger extends EventTracker implements O7EventLogger {
    public DefaultEventLogger(Activity activity) {
        super(activity);
    }

    public DefaultEventLogger(Activity activity, BigQueryTracker tracker) {
        super(activity, tracker);
    }

    @Override // com.outfit7.ads.interfaces.O7EventLogger
    public void logEvent(O7EventType eventType, boolean force, String... params) {
        super.logEvent(eventType.getID().toString(), eventType.getGID().toString(), force, params);
    }
}
