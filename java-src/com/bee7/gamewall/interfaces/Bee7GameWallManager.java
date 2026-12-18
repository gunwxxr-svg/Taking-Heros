package com.bee7.gamewall.interfaces;

import com.bee7.sdk.common.Reward;

/* JADX INFO: loaded from: classes.dex */
public interface Bee7GameWallManager {
    void onAvailableChange(boolean z);

    boolean onGameWallWillClose();

    void onGiveReward(Reward reward);

    void onReportingId(String str, long j);

    void onVisibleChange(boolean z, boolean z2);
}
