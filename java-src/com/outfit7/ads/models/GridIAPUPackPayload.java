package com.outfit7.ads.models;

import android.app.Activity;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.funnetworks.util.Util;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class GridIAPUPackPayload implements NonObfuscatable {
    public List<IAPPack> iapuPacks;

    public static int getProviderIAPURewardAmount(Activity activity, String iapUid) {
        try {
            GridIAPUPackPayload grid = (GridIAPUPackPayload) Util.JSONToObj(activity, GridManager.FILE_JSON_RESPONSE, GridIAPUPackPayload.class);
            if (grid.iapuPacks == null) {
                return 0;
            }
            for (IAPPack pack : grid.iapuPacks) {
                if (iapUid.equals(pack.id) && pack.items != null && !pack.items.isEmpty()) {
                    int amount = pack.items.get(0).amount;
                    return amount;
                }
            }
            return 0;
        } catch (Exception e) {
            return 0;
        }
    }
}
