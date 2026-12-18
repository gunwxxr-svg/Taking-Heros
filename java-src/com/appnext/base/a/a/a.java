package com.appnext.base.a.a;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.appnext.base.a.b;
import com.appnext.base.b.d;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static a fW;
    private static b fX;
    private Integer fV = 0;
    private SQLiteDatabase fY;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: com.appnext.base.a.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class EnumC0012a {
        private static final /* synthetic */ EnumC0012a[] $VALUES = null;
        public static final EnumC0012a DatabaseOrDiskFull = null;
        public static final EnumC0012a Global = null;

        static {
            Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/a/a/a$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/a/a/a$a;-><clinit>()V");
            safedk_a$a_clinit_b3fa04e09f675e9330f85e1a722cb8e6();
            startTimeStats.stopMeasure("Lcom/appnext/base/a/a/a$a;-><clinit>()V");
        }

        private EnumC0012a(String str, int i) {
            super(str, i);
        }

        public static EnumC0012a valueOf(String str) {
            return (EnumC0012a) Enum.valueOf(EnumC0012a.class, str);
        }

        public static EnumC0012a[] values() {
            return (EnumC0012a[]) $VALUES.clone();
        }

        static void safedk_a$a_clinit_b3fa04e09f675e9330f85e1a722cb8e6() {
            Global = new EnumC0012a("Global", 0);
            DatabaseOrDiskFull = new EnumC0012a("DatabaseOrDiskFull", 1);
            $VALUES = new EnumC0012a[]{Global, DatabaseOrDiskFull};
        }
    }

    private a(Context context) {
        fX = b.f(context);
    }

    public static synchronized void g(Context context) {
        if (fW == null) {
            fW = new a(context.getApplicationContext());
        }
    }

    public static a aT() {
        if (fW == null) {
            synchronized (a.class) {
                if (fW == null) {
                    fW = new a(d.getContext().getApplicationContext());
                }
            }
        }
        return fW;
    }

    public synchronized SQLiteDatabase aU() {
        this.fV = Integer.valueOf(this.fV.intValue() + 1);
        if (this.fV.intValue() == 1) {
            this.fY = fX.getWritableDatabase();
        }
        return this.fY;
    }

    public synchronized void aV() {
        this.fV = Integer.valueOf(this.fV.intValue() - 1);
        if (this.fV.intValue() == 0) {
            this.fY.close();
        }
    }

    /* JADX INFO: renamed from: com.appnext.base.a.a.a$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] fZ = null;

        static {
            Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/a/a/a$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.appnext")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/a/a/a$1;-><clinit>()V");
                safedk_a$1_clinit_530d960ea5bbf0ed138362c554b098ba();
                startTimeStats.stopMeasure("Lcom/appnext/base/a/a/a$1;-><clinit>()V");
            }
        }

        static void safedk_a$1_clinit_530d960ea5bbf0ed138362c554b098ba() {
            fZ = new int[EnumC0012a.values().length];
            try {
                fZ[EnumC0012a.DatabaseOrDiskFull.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                fZ[EnumC0012a.Global.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    public void a(EnumC0012a enumC0012a, Throwable th) {
        switch (AnonymousClass1.fZ[enumC0012a.ordinal()]) {
            case 1:
            case 2:
                com.appnext.base.b.a(th);
                break;
        }
    }
}
