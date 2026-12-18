package com.avocarrot.sdk.nativead;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class NativeExpressAdSize {
    public final int height;
    public final int width;

    public NativeExpressAdSize(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class Builder {

        @Nullable
        private Integer height;

        @Nullable
        private Integer width;

        @NonNull
        public Builder setWidth(@Nullable Integer width) {
            this.width = width;
            return this;
        }

        @NonNull
        public Builder setHeight(@Nullable Integer height) {
            this.height = height;
            return this;
        }

        @Nullable
        public NativeExpressAdSize build() {
            if (this.width == null || this.height == null) {
                return null;
            }
            return new NativeExpressAdSize(this.width.intValue(), this.height.intValue());
        }
    }
}
