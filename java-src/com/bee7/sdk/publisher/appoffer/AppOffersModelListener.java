package com.bee7.sdk.publisher.appoffer;

import com.bee7.sdk.common.NonObfuscatable;
import java.util.EventListener;

/* JADX INFO: loaded from: classes3.dex */
public interface AppOffersModelListener extends EventListener, NonObfuscatable {
    void onAppOffersChange(AppOffersModelEvent appOffersModelEvent);

    void onAppOffersRewardActive();
}
