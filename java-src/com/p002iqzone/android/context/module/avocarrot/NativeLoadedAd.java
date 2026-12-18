package com.p002iqzone.android.context.module.avocarrot;

import com.avocarrot.sdk.nativeassets.NativeAssetsAd;
import com.avocarrot.sdk.nativeassets.model.NativeAssets;

/* JADX INFO: loaded from: classes2.dex */
public class NativeLoadedAd {
    private final NativeAssets nativeAssets;
    private final NativeAssetsAd nativeAssetsAd;

    public NativeLoadedAd(NativeAssetsAd nativeAssetsAd, NativeAssets nativeAssets) {
        this.nativeAssetsAd = nativeAssetsAd;
        this.nativeAssets = nativeAssets;
    }

    public NativeAssets getNativeAssets() {
        return this.nativeAssets;
    }

    public NativeAssetsAd getNativeAssetsAd() {
        return this.nativeAssetsAd;
    }
}
