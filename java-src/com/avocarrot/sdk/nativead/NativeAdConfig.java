package com.avocarrot.sdk.nativead;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class NativeAdConfig {

    @Nullable
    public final NativeExpressAdSize size;

    private NativeAdConfig(@Nullable NativeExpressAdSize size) {
        this.size = size;
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class Builder {

        @Nullable
        private NativeExpressAdSize nativeExpressAdSize;

        @NonNull
        public Builder setNativeExpressAdSize(@Nullable NativeExpressAdSize nativeExpressAdSize) {
            this.nativeExpressAdSize = nativeExpressAdSize;
            return this;
        }

        @NonNull
        public NativeAdConfig build() {
            return new NativeAdConfig(this.nativeExpressAdSize);
        }
    }
}
