package com.tapjoy.internal;

import android.view.animation.Animation;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class ai {
    protected final Animation a;

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class a {
        public static final int a = 0;
        public static final int b = 0;
        public static final int c = 0;
        public static final int d = 0;
        private static final /* synthetic */ int[] e = null;

        static {
            Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/ai$a;-><clinit>()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/ai$a;-><clinit>()V");
                safedk_ai$a_clinit_0913311978a69e529ccd23b4215c64aa();
                startTimeStats.stopMeasure("Lcom/tapjoy/internal/ai$a;-><clinit>()V");
            }
        }

        public static int[] a() {
            return (int[]) e.clone();
        }

        static void safedk_ai$a_clinit_0913311978a69e529ccd23b4215c64aa() {
            a = 1;
            b = 2;
            c = 3;
            d = 4;
            e = new int[]{a, b, c, d};
        }
    }

    /* JADX INFO: renamed from: com.tapjoy.internal.ai$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a = null;

        static {
            Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/ai$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/ai$1;-><clinit>()V");
                safedk_ai$1_clinit_c9d8eb3512e6d4e48f87ef038f0667f7();
                startTimeStats.stopMeasure("Lcom/tapjoy/internal/ai$1;-><clinit>()V");
            }
        }

        static void safedk_ai$1_clinit_c9d8eb3512e6d4e48f87ef038f0667f7() {
            a = new int[a.a().length];
            try {
                a[a.a - 1] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[a.b - 1] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[a.c - 1] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                a[a.d - 1] = 4;
            } catch (NoSuchFieldError e4) {
            }
        }
    }

    public ai(Animation animation) {
        this.a = animation;
        animation.setDuration(400L);
    }

    public Animation a() {
        return this.a;
    }

    public final ai b() {
        this.a.setDuration(600L);
        return this;
    }
}
