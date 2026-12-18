package com.facebook.ads.internal.adapters.b;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class e implements Serializable {
    private static final long serialVersionUID = 5306126965868117466L;
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;
    private final a g;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class a {
        public static final a a = null;
        public static final a b = null;
        private static final /* synthetic */ a[] d = null;
        private final String c;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/adapters/b/e$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/adapters/b/e$a;-><clinit>()V");
            safedk_e$a_clinit_0f78df8611384f26f828fc9a80157fce();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/adapters/b/e$a;-><clinit>()V");
        }

        private a(String str, int i, String str2) {
            super(str, i);
            this.c = str2;
        }

        public static a a(String str) {
            switch (str) {
                case "contextual_app":
                    return a;
                case "page_post":
                default:
                    return b;
            }
        }

        static void safedk_e$a_clinit_0f78df8611384f26f828fc9a80157fce() {
            a = new a("CONTEXTUAL_APP", 0, "contextual_app");
            b = new a("PAGE_POST", 1, "page_post");
            d = new a[]{a, b};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) d.clone();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class b {
        private String a;
        private String b;
        private String c;
        private String d;
        private String e;
        private String f;
        private a g;

        b a(String str) {
            this.a = str;
            return this;
        }

        e a() {
            return new e(this);
        }

        b b(String str) {
            this.b = str;
            return this;
        }

        b c(String str) {
            this.c = str;
            return this;
        }

        b d(String str) {
            this.d = str;
            return this;
        }

        b e(String str) {
            this.e = str;
            return this;
        }

        b f(String str) {
            this.f = str;
            return this;
        }

        b g(String str) {
            this.g = a.a(str);
            return this;
        }
    }

    private e(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = bVar.e;
        this.f = bVar.f;
        this.g = bVar.g;
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }

    public String d() {
        return this.d;
    }

    public String e() {
        return this.e;
    }

    public a f() {
        return this.g;
    }

    public String g() {
        return this.f;
    }
}
