package com.inmobi.ads;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.inmobi.commons.core.utilities.Logger;
import com.outfit7.talkingfriends.ad.BaseAdManager;

/* JADX INFO: compiled from: NativeScrollableDataSourceFactory.java */
/* JADX INFO: loaded from: classes.dex */
final class av {
    @Nullable
    public static au a(int i, @NonNull ak akVar, @NonNull aq aqVar) {
        switch (i) {
            case 0:
                return new al(akVar, aqVar);
            case 1:
                try {
                    return new NativeRecyclerViewAdapter(akVar, aqVar);
                } catch (NoClassDefFoundError e) {
                    Logger.a(Logger.InternalLogLevel.ERROR, BaseAdManager.AD_PROVIDER_INMOBI, "Error rendering ad! RecyclerView not found. Please check if the recyclerview support library was included");
                    com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
                    return null;
                }
            default:
                return null;
        }
    }
}
