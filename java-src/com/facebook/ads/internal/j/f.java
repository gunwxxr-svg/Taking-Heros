package com.facebook.ads.internal.j;

import android.support.annotation.Nullable;
import android.support.annotation.VisibleForTesting;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
public abstract class f<T> {
    private a a;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class a {
        public static final a a = null;
        public static final a b = null;
        public static final a c = null;
        public static final a d = null;
        public static final a e = null;
        private static final /* synthetic */ a[] h = null;
        private final int f;
        private final String g;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/j/f$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/j/f$a;-><clinit>()V");
            safedk_f$a_clinit_ab02a4b9d8cdde5e1c19312a49ccaa32();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/j/f$a;-><clinit>()V");
        }

        private a(String str, int i, int i2, String str2) {
            super(str, i);
            this.f = i2;
            this.g = str2;
        }

        static void safedk_f$a_clinit_ab02a4b9d8cdde5e1c19312a49ccaa32() {
            a = new a("UNKNOWN", 0, 9000, "An unknown error has occurred.");
            b = new a("DATABASE_SELECT", 1, 3001, "Failed to read from database.");
            c = new a("DATABASE_INSERT", 2, 3002, "Failed to insert row into database.");
            d = new a("DATABASE_UPDATE", 3, 3003, "Failed to update row in database.");
            e = new a("DATABASE_DELETE", 4, AuthApiStatusCodes.AUTH_TOKEN_ERROR, "Failed to delete row from database.");
            h = new a[]{a, b, c, d, e};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) h.clone();
        }

        public int a() {
            return this.f;
        }

        public String b() {
            return this.g;
        }
    }

    protected void a(a aVar) {
        this.a = aVar;
    }

    @Nullable
    abstract T b();

    public a c() {
        return this.a;
    }
}
