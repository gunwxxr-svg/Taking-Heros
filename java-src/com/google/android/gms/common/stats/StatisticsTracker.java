package com.google.android.gms.common.stats;

/* JADX INFO: loaded from: classes4.dex */
public interface StatisticsTracker {
    void registerEvent(ConnectionEvent connectionEvent);

    void registerEvent(WakeLockEvent wakeLockEvent);
}
