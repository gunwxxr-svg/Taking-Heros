package com.tapjoy.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class eb implements dq {
    public static final dn ADAPTER = null;
    public static final eb APP = null;
    public static final eb CAMPAIGN = null;
    public static final eb CUSTOM = null;
    public static final eb USAGES = null;
    private static final /* synthetic */ eb[] b = null;
    private final int a;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/eb;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/eb;-><clinit>()V");
        safedk_eb_clinit_0af096bd8448f0fc21a088b8b9297113();
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/eb;-><clinit>()V");
    }

    public static eb valueOf(String name) {
        return (eb) Enum.valueOf(eb.class, name);
    }

    public static eb[] values() {
        return (eb[]) b.clone();
    }

    static void safedk_eb_clinit_0af096bd8448f0fc21a088b8b9297113() {
        APP = new eb("APP", 0, 0);
        CAMPAIGN = new eb("CAMPAIGN", 1, 1);
        CUSTOM = new eb("CUSTOM", 2, 2);
        USAGES = new eb("USAGES", 3, 3);
        b = new eb[]{APP, CAMPAIGN, CUSTOM, USAGES};
        ADAPTER = new a();
    }

    private eb(String str, int i, int i2) {
        super(str, i);
        this.a = i2;
    }

    public static eb a(int i) {
        switch (i) {
            case 0:
                return APP;
            case 1:
                return CAMPAIGN;
            case 2:
                return CUSTOM;
            case 3:
                return USAGES;
            default:
                return null;
        }
    }

    @Override // com.tapjoy.internal.dq
    public final int a() {
        return this.a;
    }

    static final class a extends dj {
        a() {
            super(eb.class);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.tapjoy.internal.dj
        public final /* bridge */ /* synthetic */ dq a(int i) {
            return eb.a(i);
        }
    }
}
