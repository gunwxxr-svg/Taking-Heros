package com.soomla.traceback;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface UserAdActionsCallback {
    void onAdActionsFailed(String str);

    void onAdActionsReceived(List<AdAction> list);
}
