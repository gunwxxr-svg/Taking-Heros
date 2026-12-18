package com.avocarrot.sdk.nativead.internal.listeners;

import android.support.annotation.NonNull;
import com.avocarrot.sdk.nativead.model.AdData;

/* JADX INFO: loaded from: classes3.dex */
public interface CacheListener {
    void onCacheFailed(@NonNull AdData adData);

    void onCacheLoaded(@NonNull AdData adData);
}
