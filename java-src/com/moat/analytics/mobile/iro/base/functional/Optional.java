package com.moat.analytics.mobile.iro.base.functional;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public final class Optional<T> {

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static final Optional<?> f255 = null;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private final T f256;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/base/functional/Optional;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/iro/base/functional/Optional;-><clinit>()V");
            safedk_Optional_clinit_739116533e5f081f93e8b3ae61e6d93b();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/base/functional/Optional;-><clinit>()V");
        }
    }

    static void safedk_Optional_clinit_739116533e5f081f93e8b3ae61e6d93b() {
        f255 = new Optional<>();
    }

    private Optional() {
        this.f256 = null;
    }

    public static <T> Optional<T> empty() {
        return (Optional<T>) f255;
    }

    private Optional(T t) {
        if (t == null) {
            throw new NullPointerException("Optional of null value.");
        }
        this.f256 = t;
    }

    public static <T> Optional<T> of(T t) {
        return new Optional<>(t);
    }

    public static <T> Optional<T> ofNullable(T t) {
        return t == null ? empty() : of(t);
    }

    public final T get() {
        if (this.f256 == null) {
            throw new NoSuchElementException("No value present");
        }
        return this.f256;
    }

    public final boolean isPresent() {
        return this.f256 != null;
    }

    public final T orElse(T t) {
        return this.f256 != null ? this.f256 : t;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Optional)) {
            return false;
        }
        Optional optional = (Optional) obj;
        if (this.f256 != optional.f256) {
            return (this.f256 == null || optional.f256 == null || !this.f256.equals(optional.f256)) ? false : true;
        }
        return true;
    }

    public final int hashCode() {
        if (this.f256 == null) {
            return 0;
        }
        return this.f256.hashCode();
    }

    public final String toString() {
        return this.f256 != null ? String.format("Optional[%s]", this.f256) : "Optional.empty";
    }
}
