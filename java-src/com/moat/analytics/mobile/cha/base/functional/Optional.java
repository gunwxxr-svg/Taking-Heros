package com.moat.analytics.mobile.cha.base.functional;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
public final class Optional<T> {

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static final Optional<?> f37 = null;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private final T f38;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/base/functional/Optional;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/base/functional/Optional;-><clinit>()V");
            safedk_Optional_clinit_5111d37d92a2f543a21a0aa150afe448();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/base/functional/Optional;-><clinit>()V");
        }
    }

    static void safedk_Optional_clinit_5111d37d92a2f543a21a0aa150afe448() {
        f37 = new Optional<>();
    }

    private Optional() {
        this.f38 = null;
    }

    public static <T> Optional<T> empty() {
        return (Optional<T>) f37;
    }

    private Optional(T t) {
        if (t == null) {
            throw new NullPointerException("Optional of null value.");
        }
        this.f38 = t;
    }

    public static <T> Optional<T> of(T t) {
        return new Optional<>(t);
    }

    public static <T> Optional<T> ofNullable(T t) {
        return t == null ? empty() : of(t);
    }

    public final T get() {
        if (this.f38 == null) {
            throw new NoSuchElementException("No value present");
        }
        return this.f38;
    }

    public final boolean isPresent() {
        return this.f38 != null;
    }

    public final T orElse(T t) {
        return this.f38 != null ? this.f38 : t;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Optional)) {
            return false;
        }
        Optional optional = (Optional) obj;
        if (this.f38 != optional.f38) {
            return (this.f38 == null || optional.f38 == null || !this.f38.equals(optional.f38)) ? false : true;
        }
        return true;
    }

    public final int hashCode() {
        if (this.f38 == null) {
            return 0;
        }
        return this.f38.hashCode();
    }

    public final String toString() {
        return this.f38 != null ? String.format("Optional[%s]", this.f38) : "Optional.empty";
    }
}
