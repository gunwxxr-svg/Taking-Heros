package com.moat.analytics.mobile.sup.base.functional;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public final class Optional<T> {

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static final Optional<?> f474 = null;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private final T f475;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/base/functional/Optional;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/base/functional/Optional;-><clinit>()V");
            safedk_Optional_clinit_feb80f320d556a75ede37909639ee5cc();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/base/functional/Optional;-><clinit>()V");
        }
    }

    static void safedk_Optional_clinit_feb80f320d556a75ede37909639ee5cc() {
        f474 = new Optional<>();
    }

    private Optional() {
        this.f475 = null;
    }

    public static <T> Optional<T> empty() {
        return (Optional<T>) f474;
    }

    private Optional(T t) {
        if (t == null) {
            throw new NullPointerException("Optional of null value.");
        }
        this.f475 = t;
    }

    public static <T> Optional<T> of(T t) {
        return new Optional<>(t);
    }

    public static <T> Optional<T> ofNullable(T t) {
        return t == null ? empty() : of(t);
    }

    public final T get() {
        if (this.f475 == null) {
            throw new NoSuchElementException("No value present");
        }
        return this.f475;
    }

    public final boolean isPresent() {
        return this.f475 != null;
    }

    public final T orElse(T t) {
        return this.f475 != null ? this.f475 : t;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Optional)) {
            return false;
        }
        Optional optional = (Optional) obj;
        if (this.f475 != optional.f475) {
            return (this.f475 == null || optional.f475 == null || !this.f475.equals(optional.f475)) ? false : true;
        }
        return true;
    }

    public final int hashCode() {
        if (this.f475 == null) {
            return 0;
        }
        return this.f475.hashCode();
    }

    public final String toString() {
        return this.f475 != null ? String.format("Optional[%s]", this.f475) : "Optional.empty";
    }
}
