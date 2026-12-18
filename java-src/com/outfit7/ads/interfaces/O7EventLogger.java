package com.outfit7.ads.interfaces;

import com.outfit7.ads.events.enums.O7EventType;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryTracker;

/* JADX INFO: loaded from: classes4.dex */
public interface O7EventLogger {
    BigQueryTracker getBQTracker();

    void logEvent(O7EventType o7EventType, boolean z, String... strArr);
}
