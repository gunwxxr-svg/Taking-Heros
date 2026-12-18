package com.alphab.i;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.alphab.Alphab;
import com.alphab.a.b.d;
import com.alphab.a.b.f;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.b.i;
import com.mintegral.msdk.base.utils.h;
import com.outfit7.funnetworks.grid.GridManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.events.UserDataEvent;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: AlphabImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements Alphab {
    public static final String a = a.class.getName();
    private static a c = null;
    private Context b;
    private ConcurrentHashMap<String, Long> d;
    private PackageManager e;
    private long h;
    private com.mintegral.msdk.b.a f = null;
    private final int g = 3600000;
    private Handler i = new Handler(Looper.getMainLooper()) { // from class: com.alphab.i.a.1
        public static com.mintegral.msdk.base.controller.a safedk_a_d_5566002ea6d01ba4bf5739ef5aa68ea9() {
            Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/controller/a;->d()Lcom/mintegral/msdk/base/controller/a;");
            if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/controller/a;->d()Lcom/mintegral/msdk/base/controller/a;");
            com.mintegral.msdk.base.controller.a aVarD = com.mintegral.msdk.base.controller.a.d();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/controller/a;->d()Lcom/mintegral/msdk/base/controller/a;");
            return aVarD;
        }

        public static Context safedk_a_i_08937ade25b5ddc9f2cc695863955f3d(com.mintegral.msdk.base.controller.a p0) {
            Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/controller/a;->i()Landroid/content/Context;");
            if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                return (Context) DexBridge.generateEmptyObject("Landroid/content/Context;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/controller/a;->i()Landroid/content/Context;");
            Context contextI = p0.i();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/controller/a;->i()Landroid/content/Context;");
            return contextI;
        }

        public static String safedk_a_k_0dfc4fe555c572f7e06f9600a90869f1(com.mintegral.msdk.base.controller.a p0) {
            Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/controller/a;->k()Ljava/lang/String;");
            if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/controller/a;->k()Ljava/lang/String;");
            String strK = p0.k();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/controller/a;->k()Ljava/lang/String;");
            return strK;
        }

        public static String safedk_a_l_b0dddce49064352e00eca5ff67bb7c50(com.mintegral.msdk.base.controller.a p0) {
            Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/controller/a;->l()Ljava/lang/String;");
            if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/controller/a;->l()Ljava/lang/String;");
            String strL = p0.l();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/controller/a;->l()Ljava/lang/String;");
            return strL;
        }

        public static void safedk_c_a_d430a5171812efa11bec47010ac6e1e3(com.mintegral.msdk.b.c p0, Context p1, String p2, String p3) {
            Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/b/c;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V");
            if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/b/c;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V");
                p0.a(p1, p2, p3);
                startTimeStats.stopMeasure("Lcom/mintegral/msdk/b/c;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V");
            }
        }

        public static com.mintegral.msdk.b.c safedk_c_init_003393e6e64350aada824aeb85a587b0() {
            Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/b/c;-><init>()V");
            if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/b/c;-><init>()V");
            com.mintegral.msdk.b.c cVar = new com.mintegral.msdk.b.c();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/b/c;-><init>()V");
            return cVar;
        }

        public static boolean safedk_getSField_Z_DEBUG_c3e6bf3327bab37995d775732385160b() {
            Logger.d("Mintegral|SafeDK: SField> Lcom/mintegral/msdk/MIntegralConstans;->DEBUG:Z");
            if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                return false;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/MIntegralConstans;->DEBUG:Z");
            boolean z = MIntegralConstans.DEBUG;
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/MIntegralConstans;->DEBUG:Z");
            return z;
        }

        public static void safedk_h_b_a61faf16e2b6db8595ea46a459ef62f6(String p0, String p1) {
            Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/h;->b(Ljava/lang/String;Ljava/lang/String;)V");
            if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/h;->b(Ljava/lang/String;Ljava/lang/String;)V");
                h.b(p0, p1);
                startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/h;->b(Ljava/lang/String;Ljava/lang/String;)V");
            }
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            com.alphab.c.b bVar;
            List list;
            super.handleMessage(message);
            try {
                switch (message.what) {
                    case 101:
                        if (message.obj != null && (message.obj instanceof List) && (list = (List) message.obj) != null) {
                            ArrayList arrayList = new ArrayList();
                            int iB = 0;
                            for (int i = 0; i < list.size(); i++) {
                                com.alphab.a.a.a aVar = (com.alphab.a.a.a) list.get(i);
                                if (i == 0) {
                                    iB = aVar.b();
                                }
                                if (aVar != null) {
                                    arrayList.add(aVar.a());
                                }
                            }
                            if (arrayList.size() > 0) {
                                safedk_h_b_a61faf16e2b6db8595ea46a459ef62f6(a.a, "do load in handler");
                                a.a(a.this, arrayList, iB);
                            }
                            break;
                        }
                        break;
                    case 102:
                        if (a.this.b != null) {
                            safedk_c_a_d430a5171812efa11bec47010ac6e1e3(safedk_c_init_003393e6e64350aada824aeb85a587b0(), a.this.b, safedk_a_k_0dfc4fe555c572f7e06f9600a90869f1(safedk_a_d_5566002ea6d01ba4bf5739ef5aa68ea9()), safedk_a_l_b0dddce49064352e00eca5ff67bb7c50(safedk_a_d_5566002ea6d01ba4bf5739ef5aa68ea9()));
                        }
                        break;
                    case 103:
                        Object obj = message.obj;
                        if (!(obj instanceof com.alphab.c.b)) {
                            bVar = null;
                        } else {
                            bVar = (com.alphab.c.b) obj;
                        }
                        if (bVar != null) {
                            com.alphab.c.a.a(safedk_a_i_08937ade25b5ddc9f2cc695863955f3d(safedk_a_d_5566002ea6d01ba4bf5739ef5aa68ea9()), bVar);
                        }
                        break;
                }
            } catch (Throwable th) {
                if (safedk_getSField_Z_DEBUG_c3e6bf3327bab37995d775732385160b()) {
                    th.printStackTrace();
                }
            }
        }
    };

    /* JADX WARN: Type inference failed for: r2v1, types: [com.alphab.i.a$2] */
    public static AnonymousClass2 safedk_a$2_init_990e8426fed8f76a8fdca9c6bb29f276(a p0, final String p1, final String p2, final String p3) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/alphab/i/a$2;-><init>(Lcom/alphab/i/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/alphab/i/a$2;-><init>(Lcom/alphab/i/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        ?? r2 = new com.mintegral.msdk.base.common.e.a() { // from class: com.alphab.i.a.2
            public static int safedk_a_ag_ec3e85b860b41ce3868212cd0c2a7966(com.mintegral.msdk.b.a p4) {
                Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/b/a;->ag()I");
                if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                    return 0;
                }
                StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                startTimeStats2.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/b/a;->ag()I");
                int iAg = p4.ag();
                startTimeStats2.stopMeasure("Lcom/mintegral/msdk/b/a;->ag()I");
                return iAg;
            }

            @Override // com.mintegral.msdk.base.common.e.a
            public final void a() {
                int iSafedk_a_ag_ec3e85b860b41ce3868212cd0c2a7966 = 3;
                if (a.this.f != null) {
                    iSafedk_a_ag_ec3e85b860b41ce3868212cd0c2a7966 = safedk_a_ag_ec3e85b860b41ce3868212cd0c2a7966(a.this.f);
                }
                com.alphab.b.a aVar = new com.alphab.b.a(p1, iSafedk_a_ag_ec3e85b860b41ce3868212cd0c2a7966);
                aVar.a(new com.alphab.b.b() { // from class: com.alphab.i.a.2.1
                    public static String safedk_getField_String_b_bd60938b9440753f9016d00033590dac(AnonymousClass2 pObj) {
                        Logger.d("Mintegral|SafeDK: Field> Lcom/alphab/i/a$2;->b:Ljava/lang/String;");
                        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                        }
                        StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                        startTimeStats2.startMeasure("com.mintegral.msdk", "Lcom/alphab/i/a$2;->b:Ljava/lang/String;");
                        String str = p2;
                        startTimeStats2.stopMeasure("Lcom/alphab/i/a$2;->b:Ljava/lang/String;");
                        return str;
                    }

                    public static String safedk_getField_String_c_ce71b85ceab08ecafaf7126e33290a69(AnonymousClass2 pObj) {
                        Logger.d("Mintegral|SafeDK: Field> Lcom/alphab/i/a$2;->c:Ljava/lang/String;");
                        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                        }
                        StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                        startTimeStats2.startMeasure("com.mintegral.msdk", "Lcom/alphab/i/a$2;->c:Ljava/lang/String;");
                        String str = p3;
                        startTimeStats2.stopMeasure("Lcom/alphab/i/a$2;->c:Ljava/lang/String;");
                        return str;
                    }

                    public static a safedk_getField_a_d_ee333ab66bce6ccb5efa31167e2bcd9a(AnonymousClass2 pObj) {
                        Logger.d("Mintegral|SafeDK: Field> Lcom/alphab/i/a$2;->d:Lcom/alphab/i/a;");
                        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                            return null;
                        }
                        StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                        startTimeStats2.startMeasure("com.mintegral.msdk", "Lcom/alphab/i/a$2;->d:Lcom/alphab/i/a;");
                        a aVar2 = a.this;
                        startTimeStats2.stopMeasure("Lcom/alphab/i/a$2;->d:Lcom/alphab/i/a;");
                        return aVar2;
                    }

                    public static void safedk_h_a_cf304e6d15baf58d9d6f4473bf40c70c(String p4, String p5) {
                        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/h;->a(Ljava/lang/String;Ljava/lang/String;)V");
                        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                            StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                            startTimeStats2.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/h;->a(Ljava/lang/String;Ljava/lang/String;)V");
                            h.a(p4, p5);
                            startTimeStats2.stopMeasure("Lcom/mintegral/msdk/base/utils/h;->a(Ljava/lang/String;Ljava/lang/String;)V");
                        }
                    }

                    @Override // com.alphab.b.b
                    public final void a(List<String> list, int i) {
                        safedk_h_a_cf304e6d15baf58d9d6f4473bf40c70c(a.a, "doExplore Success");
                        a.a(safedk_getField_a_d_ee333ab66bce6ccb5efa31167e2bcd9a(AnonymousClass2.this), safedk_getField_String_b_bd60938b9440753f9016d00033590dac(AnonymousClass2.this), list, safedk_getField_String_c_ce71b85ceab08ecafaf7126e33290a69(AnonymousClass2.this), i);
                    }
                });
                aVar.a();
            }

            @Override // com.mintegral.msdk.base.common.e.a
            public final void b() {
            }
        };
        startTimeStats.stopMeasure("Lcom/alphab/i/a$2;-><init>(Lcom/alphab/i/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        return r2;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.alphab.i.a$3] */
    public static AnonymousClass3 safedk_a$3_init_7f28da0ff5e7df7f8017714412342f4f(a p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/alphab/i/a$3;-><init>(Lcom/alphab/i/a;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/alphab/i/a$3;-><init>(Lcom/alphab/i/a;)V");
        ?? r2 = new f() { // from class: com.alphab.i.a.3
        };
        startTimeStats.stopMeasure("Lcom/alphab/i/a$3;-><init>(Lcom/alphab/i/a;)V");
        return r2;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.alphab.i.a$4] */
    public static AnonymousClass4 safedk_a$4_init_cba399216a8726411f80de5dae7e5a4f(a p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/alphab/i/a$4;-><init>(Lcom/alphab/i/a;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/alphab/i/a$4;-><init>(Lcom/alphab/i/a;)V");
        ?? r2 = new com.mintegral.msdk.base.common.e.a() { // from class: com.alphab.i.a.4
            public static com.mintegral.msdk.base.controller.a safedk_a_d_5566002ea6d01ba4bf5739ef5aa68ea9() {
                Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/controller/a;->d()Lcom/mintegral/msdk/base/controller/a;");
                if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                    return null;
                }
                StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                startTimeStats2.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/controller/a;->d()Lcom/mintegral/msdk/base/controller/a;");
                com.mintegral.msdk.base.controller.a aVarD = com.mintegral.msdk.base.controller.a.d();
                startTimeStats2.stopMeasure("Lcom/mintegral/msdk/base/controller/a;->d()Lcom/mintegral/msdk/base/controller/a;");
                return aVarD;
            }

            public static String safedk_a_k_0dfc4fe555c572f7e06f9600a90869f1(com.mintegral.msdk.base.controller.a p1) {
                Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/controller/a;->k()Ljava/lang/String;");
                if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                    return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                }
                StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                startTimeStats2.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/controller/a;->k()Ljava/lang/String;");
                String strK = p1.k();
                startTimeStats2.stopMeasure("Lcom/mintegral/msdk/base/controller/a;->k()Ljava/lang/String;");
                return strK;
            }

            public static com.mintegral.msdk.b.b safedk_b_a_a7c824922ec3157dc26db5b4950622cf() {
                Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/b/b;->a()Lcom/mintegral/msdk/b/b;");
                if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                    return null;
                }
                StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                startTimeStats2.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/b/b;->a()Lcom/mintegral/msdk/b/b;");
                com.mintegral.msdk.b.b bVarA = com.mintegral.msdk.b.b.a();
                startTimeStats2.stopMeasure("Lcom/mintegral/msdk/b/b;->a()Lcom/mintegral/msdk/b/b;");
                return bVarA;
            }

            public static boolean safedk_b_a_e97f4f6badbdd59bedb2247a5aefbdf7(String p1, int p2, String p3) {
                Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/b/b;->a(Ljava/lang/String;ILjava/lang/String;)Z");
                if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                    return false;
                }
                StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                startTimeStats2.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/b/b;->a(Ljava/lang/String;ILjava/lang/String;)Z");
                boolean zA = com.mintegral.msdk.b.b.a(p1, p2, p3);
                startTimeStats2.stopMeasure("Lcom/mintegral/msdk/b/b;->a(Ljava/lang/String;ILjava/lang/String;)Z");
                return zA;
            }

            public static boolean safedk_b_a_f1e9b7d31154986e5445465c25c9dfe0(String p1) {
                Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/b/b;->a(Ljava/lang/String;)Z");
                if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                    return false;
                }
                StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                startTimeStats2.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/b/b;->a(Ljava/lang/String;)Z");
                boolean zA = com.mintegral.msdk.b.b.a(p1);
                startTimeStats2.stopMeasure("Lcom/mintegral/msdk/b/b;->a(Ljava/lang/String;)Z");
                return zA;
            }

            public static com.mintegral.msdk.b.a safedk_b_b_da74445ffa56a157c1194437b3b6d419(String p1) {
                Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/b/b;->b(Ljava/lang/String;)Lcom/mintegral/msdk/b/a;");
                if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                    return null;
                }
                StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                startTimeStats2.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/b/b;->b(Ljava/lang/String;)Lcom/mintegral/msdk/b/a;");
                com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b(p1);
                startTimeStats2.stopMeasure("Lcom/mintegral/msdk/b/b;->b(Ljava/lang/String;)Lcom/mintegral/msdk/b/a;");
                return aVarB;
            }

            public static void safedk_h_b_a61faf16e2b6db8595ea46a459ef62f6(String p1, String p2) {
                Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/h;->b(Ljava/lang/String;Ljava/lang/String;)V");
                if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                    StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                    startTimeStats2.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/h;->b(Ljava/lang/String;Ljava/lang/String;)V");
                    h.b(p1, p2);
                    startTimeStats2.stopMeasure("Lcom/mintegral/msdk/base/utils/h;->b(Ljava/lang/String;Ljava/lang/String;)V");
                }
            }

            @Override // com.mintegral.msdk.base.common.e.a
            public final void a() {
                safedk_b_a_a7c824922ec3157dc26db5b4950622cf();
                if (safedk_b_a_f1e9b7d31154986e5445465c25c9dfe0(safedk_a_k_0dfc4fe555c572f7e06f9600a90869f1(safedk_a_d_5566002ea6d01ba4bf5739ef5aa68ea9()))) {
                    safedk_b_a_a7c824922ec3157dc26db5b4950622cf();
                    if (safedk_b_a_e97f4f6badbdd59bedb2247a5aefbdf7(safedk_a_k_0dfc4fe555c572f7e06f9600a90869f1(safedk_a_d_5566002ea6d01ba4bf5739ef5aa68ea9()), 1, null)) {
                        safedk_h_b_a61faf16e2b6db8595ea46a459ef62f6(a.a, "request setting");
                        a.this.i.sendEmptyMessage(102);
                    }
                }
                a aVar = a.this;
                safedk_b_a_a7c824922ec3157dc26db5b4950622cf();
                aVar.f = safedk_b_b_da74445ffa56a157c1194437b3b6d419(safedk_a_k_0dfc4fe555c572f7e06f9600a90869f1(safedk_a_d_5566002ea6d01ba4bf5739ef5aa68ea9()));
            }

            @Override // com.mintegral.msdk.base.common.e.a
            public final void b() {
            }
        };
        startTimeStats.stopMeasure("Lcom/alphab/i/a$4;-><init>(Lcom/alphab/i/a;)V");
        return r2;
    }

    public static b safedk_a$b_init_c5a9c01bee3886147e304e2236d7946b(a p0, long p1, String p2) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/alphab/i/a$b;-><init>(Lcom/alphab/i/a;JLjava/lang/String;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/alphab/i/a$b;-><init>(Lcom/alphab/i/a;JLjava/lang/String;)V");
        b bVar = p0.new b(p1, p2);
        startTimeStats.stopMeasure("Lcom/alphab/i/a$b;-><init>(Lcom/alphab/i/a;JLjava/lang/String;)V");
        return bVar;
    }

    public static int safedk_a_Q_06f56646ac4d16b056fc5fc09955a567(com.mintegral.msdk.b.a p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/b/a;->Q()I");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/b/a;->Q()I");
        int iQ = p0.Q();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/b/a;->Q()I");
        return iQ;
    }

    public static boolean safedk_a_a_0582dccd351b1466370b068abc0cfafd(String p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/controller/authoritycontroller/a;->a(Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/controller/authoritycontroller/a;->a(Ljava/lang/String;)Z");
        boolean zA = com.mintegral.msdk.base.controller.authoritycontroller.a.a(p0);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/controller/authoritycontroller/a;->a(Ljava/lang/String;)Z");
        return zA;
    }

    public static com.mintegral.msdk.base.controller.authoritycontroller.a safedk_a_a_d61edd649ab28a5f77fc4c7ceb2e7469() {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/controller/authoritycontroller/a;->a()Lcom/mintegral/msdk/base/controller/authoritycontroller/a;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/controller/authoritycontroller/a;->a()Lcom/mintegral/msdk/base/controller/authoritycontroller/a;");
        com.mintegral.msdk.base.controller.authoritycontroller.a aVarA = com.mintegral.msdk.base.controller.authoritycontroller.a.a();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/controller/authoritycontroller/a;->a()Lcom/mintegral/msdk/base/controller/authoritycontroller/a;");
        return aVarA;
    }

    public static String safedk_a_b_d273da10546acbc2d6480f49686f2747(String p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/a;->b(Ljava/lang/String;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/a;->b(Ljava/lang/String;)Ljava/lang/String;");
        String strB = com.mintegral.msdk.base.utils.a.b(p0);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/a;->b(Ljava/lang/String;)Ljava/lang/String;");
        return strB;
    }

    public static com.mintegral.msdk.base.controller.a safedk_a_d_5566002ea6d01ba4bf5739ef5aa68ea9() {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/controller/a;->d()Lcom/mintegral/msdk/base/controller/a;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/controller/a;->d()Lcom/mintegral/msdk/base/controller/a;");
        com.mintegral.msdk.base.controller.a aVarD = com.mintegral.msdk.base.controller.a.d();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/controller/a;->d()Lcom/mintegral/msdk/base/controller/a;");
        return aVarD;
    }

    public static String safedk_a_k_0dfc4fe555c572f7e06f9600a90869f1(com.mintegral.msdk.base.controller.a p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/controller/a;->k()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/controller/a;->k()Ljava/lang/String;");
        String strK = p0.k();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/controller/a;->k()Ljava/lang/String;");
        return strK;
    }

    public static int safedk_a_v_d532e7c23be16676e70e2b305817ea9f(com.mintegral.msdk.b.a p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/b/a;->v()I");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/b/a;->v()I");
        int iV = p0.v();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/b/a;->v()I");
        return iV;
    }

    public static com.mintegral.msdk.b.b safedk_b_a_a7c824922ec3157dc26db5b4950622cf() {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/b/b;->a()Lcom/mintegral/msdk/b/b;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/b/b;->a()Lcom/mintegral/msdk/b/b;");
        com.mintegral.msdk.b.b bVarA = com.mintegral.msdk.b.b.a();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/b/b;->a()Lcom/mintegral/msdk/b/b;");
        return bVarA;
    }

    public static com.mintegral.msdk.b.a safedk_b_b_525b23b437d02d6f271b584409ee97b2() {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/b/b;->b()Lcom/mintegral/msdk/b/a;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/b/b;->b()Lcom/mintegral/msdk/b/a;");
        com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/b/b;->b()Lcom/mintegral/msdk/b/a;");
        return aVarB;
    }

    public static com.mintegral.msdk.b.a safedk_b_b_da74445ffa56a157c1194437b3b6d419(String p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/b/b;->b(Ljava/lang/String;)Lcom/mintegral/msdk/b/a;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/b/b;->b(Ljava/lang/String;)Lcom/mintegral/msdk/b/a;");
        com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b(p0);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/b/b;->b(Ljava/lang/String;)Lcom/mintegral/msdk/b/a;");
        return aVarB;
    }

    public static boolean safedk_getSField_Z_DEBUG_c3e6bf3327bab37995d775732385160b() {
        Logger.d("Mintegral|SafeDK: SField> Lcom/mintegral/msdk/MIntegralConstans;->DEBUG:Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/MIntegralConstans;->DEBUG:Z");
        boolean z = MIntegralConstans.DEBUG;
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/MIntegralConstans;->DEBUG:Z");
        return z;
    }

    public static void safedk_h_b_a61faf16e2b6db8595ea46a459ef62f6(String p0, String p1) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/h;->b(Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/h;->b(Ljava/lang/String;Ljava/lang/String;)V");
            h.b(p0, p1);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/h;->b(Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    private a() {
        this.d = null;
        this.d = new ConcurrentHashMap<>();
    }

    public static a a() {
        try {
            synchronized (a.class) {
                if (c == null) {
                    c = new a();
                }
            }
        } catch (Exception e) {
            if (safedk_getSField_Z_DEBUG_c3e6bf3327bab37995d775732385160b()) {
                e.printStackTrace();
            }
        }
        return c;
    }

    @Override // com.alphab.Alphab
    public void init(Context context) {
        try {
            safedk_h_b_a61faf16e2b6db8595ea46a459ef62f6(a, "alpha init");
            this.b = context;
            if (context != null) {
                safedk_b_a_a7c824922ec3157dc26db5b4950622cf();
                this.f = safedk_b_b_da74445ffa56a157c1194437b3b6d419(safedk_a_k_0dfc4fe555c572f7e06f9600a90869f1(safedk_a_d_5566002ea6d01ba4bf5739ef5aa68ea9()));
                if (this.f == null) {
                    safedk_b_a_a7c824922ec3157dc26db5b4950622cf();
                    this.f = safedk_b_b_525b23b437d02d6f271b584409ee97b2();
                }
                this.h = System.currentTimeMillis();
                if (this.i != null) {
                    context.getContentResolver().registerContentObserver(Uri.parse(com.alphab.a.a.b("asx6f3H6foh4FsJ4fsLzYscKrM==")), true, new C0010a(this.i));
                }
                this.e = this.b.getPackageManager();
            }
        } catch (Exception e) {
            if (safedk_getSField_Z_DEBUG_c3e6bf3327bab37995d775732385160b()) {
                e.printStackTrace();
            }
        }
    }

    private static String a(String str, String str2) {
        try {
            return Uri.parse(str).getQueryParameter(str2);
        } catch (Throwable th) {
            if (safedk_getSField_Z_DEBUG_c3e6bf3327bab37995d775732385160b()) {
                th.printStackTrace();
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: AlphabImpl.java */
    class b extends com.mintegral.msdk.base.common.e.a {
        private long b;
        private String c;

        public static boolean safedk_b_a_00a0116219ec686e98ed79a7e38e25da(com.mintegral.msdk.base.b.b p0, String p1) {
            Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/b/b;->a(Ljava/lang/String;)Z");
            if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                return false;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/b/b;->a(Ljava/lang/String;)Z");
            boolean zA = p0.a(p1);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/b/b;->a(Ljava/lang/String;)Z");
            return zA;
        }

        public static com.mintegral.msdk.base.b.b safedk_b_a_28019d8a102688be17fec97151aa7f35(com.mintegral.msdk.base.b.h p0) {
            Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/b/b;->a(Lcom/mintegral/msdk/base/b/h;)Lcom/mintegral/msdk/base/b/b;");
            if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                return (com.mintegral.msdk.base.b.b) DexBridge.generateEmptyObject("Lcom/mintegral/msdk/base/b/b;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/b/b;->a(Lcom/mintegral/msdk/base/b/h;)Lcom/mintegral/msdk/base/b/b;");
            com.mintegral.msdk.base.b.b bVarA = com.mintegral.msdk.base.b.b.a(p0);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/b/b;->a(Lcom/mintegral/msdk/base/b/h;)Lcom/mintegral/msdk/base/b/b;");
            return bVarA;
        }

        public static long safedk_b_a_865573d7c2f94d4149fc3aa312bec946(com.mintegral.msdk.base.b.b p0, String p1, long p2) {
            Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/b/b;->a(Ljava/lang/String;J)J");
            if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                return 0L;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/b/b;->a(Ljava/lang/String;J)J");
            long jA = p0.a(p1, p2);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/b/b;->a(Ljava/lang/String;J)J");
            return jA;
        }

        public static void safedk_b_c_f88c8a5e5c484b9873ae318c75db9d40(com.mintegral.msdk.base.b.b p0) {
            Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/b/b;->c()V");
            if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/b/b;->c()V");
                p0.c();
                startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/b/b;->c()V");
            }
        }

        public static boolean safedk_getSField_Z_DEBUG_c3e6bf3327bab37995d775732385160b() {
            Logger.d("Mintegral|SafeDK: SField> Lcom/mintegral/msdk/MIntegralConstans;->DEBUG:Z");
            if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                return false;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/MIntegralConstans;->DEBUG:Z");
            boolean z = MIntegralConstans.DEBUG;
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/MIntegralConstans;->DEBUG:Z");
            return z;
        }

        public static void safedk_h_b_a61faf16e2b6db8595ea46a459ef62f6(String p0, String p1) {
            Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/h;->b(Ljava/lang/String;Ljava/lang/String;)V");
            if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/h;->b(Ljava/lang/String;Ljava/lang/String;)V");
                h.b(p0, p1);
                startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/h;->b(Ljava/lang/String;Ljava/lang/String;)V");
            }
        }

        public static i safedk_i_a_0c66b95bb6fdaedcf8f09ee56f1076a7(Context p0) {
            Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/b/i;->a(Landroid/content/Context;)Lcom/mintegral/msdk/base/b/i;");
            if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                return (i) DexBridge.generateEmptyObject("Lcom/mintegral/msdk/base/b/i;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/b/i;->a(Landroid/content/Context;)Lcom/mintegral/msdk/base/b/i;");
            i iVarA = i.a(p0);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/b/i;->a(Landroid/content/Context;)Lcom/mintegral/msdk/base/b/i;");
            return iVarA;
        }

        public b(long j, String str) {
            this.b = j;
            this.c = str;
        }

        @Override // com.mintegral.msdk.base.common.e.a
        public final void a() throws Throwable {
            try {
                a.c(a.this);
                safedk_b_c_f88c8a5e5c484b9873ae318c75db9d40(safedk_b_a_28019d8a102688be17fec97151aa7f35(safedk_i_a_0c66b95bb6fdaedcf8f09ee56f1076a7(a.this.b)));
                if (safedk_b_a_00a0116219ec686e98ed79a7e38e25da(safedk_b_a_28019d8a102688be17fec97151aa7f35(safedk_i_a_0c66b95bb6fdaedcf8f09ee56f1076a7(a.this.b)), this.c)) {
                    safedk_h_b_a61faf16e2b6db8595ea46a459ef62f6(a.a, "did in database " + this.c);
                } else {
                    safedk_h_b_a61faf16e2b6db8595ea46a459ef62f6(a.a, "insert did" + this.c);
                    safedk_b_a_865573d7c2f94d4149fc3aa312bec946(safedk_b_a_28019d8a102688be17fec97151aa7f35(safedk_i_a_0c66b95bb6fdaedcf8f09ee56f1076a7(a.this.b)), this.c, this.b);
                    a.a(a.this, this.c);
                }
            } catch (Exception e) {
                if (safedk_getSField_Z_DEBUG_c3e6bf3327bab37995d775732385160b()) {
                    e.printStackTrace();
                }
            }
        }

        @Override // com.mintegral.msdk.base.common.e.a
        public final void b() {
        }
    }

    private synchronized void b() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator<Map.Entry<String, Long>> it = this.d.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, Long> next = it.next();
                String key = next.getKey();
                long jLongValue = next.getValue().longValue() + GridManager.GRID_CHECK_INTERVAL_MILLIS;
                if (jCurrentTimeMillis > jLongValue) {
                    safedk_h_b_a61faf16e2b6db8595ea46a459ef62f6(a, "remove id in idlist " + key + "time = " + jLongValue);
                    it.remove();
                }
            }
        } catch (Throwable th) {
            if (safedk_getSField_Z_DEBUG_c3e6bf3327bab37995d775732385160b()) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.alphab.i.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AlphabImpl.java */
    class C0010a extends ContentObserver {
        public C0010a(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            super.onChange(z);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            if (uri != null) {
                super.onChange(z, uri);
                a.this.a(uri);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:41:0x00e9 A[Catch: Throwable -> 0x00c1, all -> 0x00cd, TryCatch #0 {Throwable -> 0x00c1, blocks: (B:4:0x0002, B:6:0x001a, B:8:0x0022, B:14:0x0031, B:16:0x0037, B:18:0x003d, B:20:0x0052, B:22:0x005a, B:24:0x0062, B:26:0x006a, B:28:0x0079, B:30:0x00a1, B:40:0x00d0, B:41:0x00e9, B:43:0x00ed, B:44:0x00fb, B:46:0x00ff, B:47:0x0108), top: B:49:0x0002, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ed A[Catch: Throwable -> 0x00c1, all -> 0x00cd, TryCatch #0 {Throwable -> 0x00c1, blocks: (B:4:0x0002, B:6:0x001a, B:8:0x0022, B:14:0x0031, B:16:0x0037, B:18:0x003d, B:20:0x0052, B:22:0x005a, B:24:0x0062, B:26:0x006a, B:28:0x0079, B:30:0x00a1, B:40:0x00d0, B:41:0x00e9, B:43:0x00ed, B:44:0x00fb, B:46:0x00ff, B:47:0x0108), top: B:49:0x0002, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ff A[Catch: Throwable -> 0x00c1, all -> 0x00cd, TryCatch #0 {Throwable -> 0x00c1, blocks: (B:4:0x0002, B:6:0x001a, B:8:0x0022, B:14:0x0031, B:16:0x0037, B:18:0x003d, B:20:0x0052, B:22:0x005a, B:24:0x0062, B:26:0x006a, B:28:0x0079, B:30:0x00a1, B:40:0x00d0, B:41:0x00e9, B:43:0x00ed, B:44:0x00fb, B:46:0x00ff, B:47:0x0108), top: B:49:0x0002, outer: #1 }] */
    public synchronized void a(Uri uri) {
        List<String> pathSegments;
        boolean z = true;
        synchronized (this) {
            try {
                safedk_h_b_a61faf16e2b6db8595ea46a459ef62f6(a, "do onchange uri = " + uri);
                if (this.f != null && (1 == safedk_a_Q_06f56646ac4d16b056fc5fc09955a567(this.f) || 2 != safedk_a_v_d532e7c23be16676e70e2b305817ea9f(this.f))) {
                    z = false;
                }
                if (!z && (pathSegments = uri.getPathSegments()) != null && pathSegments.size() > 0) {
                    b();
                    String str = pathSegments.get(pathSegments.size() - 1);
                    if (!TextUtils.isEmpty(str) && !str.contains("down")) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (this.d != null && this.d.size() > 0) {
                            safedk_h_b_a61faf16e2b6db8595ea46a459ef62f6(a, "idList is not null");
                            if (this.d.containsKey(str)) {
                                safedk_h_b_a61faf16e2b6db8595ea46a459ef62f6(a, "idList contains downloadid = " + str);
                                long jLongValue = this.d.get(str).longValue() + GridManager.GRID_CHECK_INTERVAL_MILLIS;
                                if (jCurrentTimeMillis < jLongValue) {
                                    safedk_h_b_a61faf16e2b6db8595ea46a459ef62f6(a, "currentTimeMillis < time = " + jCurrentTimeMillis + " < " + jLongValue);
                                } else {
                                    safedk_h_b_a61faf16e2b6db8595ea46a459ef62f6(a, "currentTimeMillis > time remove downloadid " + str);
                                    this.d.remove(str);
                                    if (this.d == null) {
                                        safedk_h_b_a61faf16e2b6db8595ea46a459ef62f6(a, "idList is null");
                                        this.d = new ConcurrentHashMap<>();
                                    }
                                    if (this.d != null) {
                                        this.d.put(str, Long.valueOf(jCurrentTimeMillis));
                                    }
                                    c.a(this.b).a().a(safedk_a$b_init_c5a9c01bee3886147e304e2236d7946b(this, jCurrentTimeMillis, str));
                                }
                            } else {
                                if (this.d == null) {
                                    safedk_h_b_a61faf16e2b6db8595ea46a459ef62f6(a, "idList is null");
                                    this.d = new ConcurrentHashMap<>();
                                }
                                if (this.d != null) {
                                    this.d.put(str, Long.valueOf(jCurrentTimeMillis));
                                }
                                c.a(this.b).a().a(safedk_a$b_init_c5a9c01bee3886147e304e2236d7946b(this, jCurrentTimeMillis, str));
                            }
                        } else {
                            if (this.d == null) {
                                safedk_h_b_a61faf16e2b6db8595ea46a459ef62f6(a, "idList is null");
                                this.d = new ConcurrentHashMap<>();
                            }
                            if (this.d != null) {
                                this.d.put(str, Long.valueOf(jCurrentTimeMillis));
                            }
                            c.a(this.b).a().a(safedk_a$b_init_c5a9c01bee3886147e304e2236d7946b(this, jCurrentTimeMillis, str));
                        }
                    }
                }
            } catch (Throwable th) {
                if (safedk_getSField_Z_DEBUG_c3e6bf3327bab37995d775732385160b()) {
                    th.printStackTrace();
                }
            }
        }
    }

    static /* synthetic */ void a(a aVar, List list, int i) {
        com.alphab.a.b.c cVar = new com.alphab.a.b.c(aVar.b);
        cVar.a("1");
        cVar.a(i);
        cVar.a(list, null);
    }

    static /* synthetic */ void a(a aVar, String str, List list, String str2, int i) {
        d dVar = new d(aVar.b);
        dVar.a(safedk_a$3_init_7f28da0ff5e7df7f8017714412342f4f(aVar));
        dVar.a(str, "", list, str2, String.valueOf(i));
    }

    static /* synthetic */ void c(a aVar) {
        try {
            if (System.currentTimeMillis() < aVar.h + 3600000) {
                safedk_h_b_a61faf16e2b6db8595ea46a459ef62f6(a, "check setting not ready");
            } else {
                c.a(aVar.b).a().a(safedk_a$4_init_cba399216a8726411f80de5dae7e5a4f(aVar));
                aVar.h = System.currentTimeMillis();
            }
        } catch (Throwable th) {
            if (safedk_getSField_Z_DEBUG_c3e6bf3327bab37995d775732385160b()) {
                th.printStackTrace();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0153 A[Catch: Throwable -> 0x017c, TRY_LEAVE, TryCatch #1 {Throwable -> 0x017c, blocks: (B:47:0x014d, B:49:0x0153), top: B:73:0x014d }] */
    /* JADX WARN: Code duplicated, block: B:73:0x014d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static /* synthetic */ void a(a aVar, String str) throws Throwable {
        Cursor cursorQuery;
        if (!TextUtils.isEmpty(str)) {
            try {
                cursorQuery = aVar.b.getContentResolver().query(Uri.parse(com.alphab.a.a.b("asx6f3H6foh4FsJ4fsLzYscKr2xMfEnzQEbm73xyY0q4aEJgFM==") + str), null, null, null, null);
                if (cursorQuery != null) {
                    while (cursorQuery.moveToNext()) {
                        try {
                            try {
                                safedk_h_b_a61faf16e2b6db8595ea46a459ef62f6(a, "query downloadermanager package success");
                                String string = cursorQuery.getString(cursorQuery.getColumnIndex("notificationpackage"));
                                String string2 = cursorQuery.getString(cursorQuery.getColumnIndex(UserDataEvent.a));
                                String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("title"));
                                String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("_data"));
                                safedk_h_b_a61faf16e2b6db8595ea46a459ef62f6(a, "notificationpackage " + string);
                                safedk_h_b_a61faf16e2b6db8595ea46a459ef62f6(a, "uri " + string2);
                                if (aVar.f != null && 1 == safedk_a_v_d532e7c23be16676e70e2b305817ea9f(aVar.f) && !TextUtils.isEmpty(string4) && string4.endsWith("apk")) {
                                    String strSafedk_a_b_d273da10546acbc2d6480f49686f2747 = safedk_a_b_d273da10546acbc2d6480f49686f2747(string4);
                                    com.alphab.c.b bVar = new com.alphab.c.b();
                                    bVar.a(string);
                                    bVar.b(string3);
                                    bVar.c(strSafedk_a_b_d273da10546acbc2d6480f49686f2747);
                                    if (aVar.i != null) {
                                        Message message = new Message();
                                        message.what = 103;
                                        message.obj = bVar;
                                        aVar.i.sendMessage(message);
                                    }
                                }
                                if (aVar.f != null && 1 == safedk_a_Q_06f56646ac4d16b056fc5fc09955a567(aVar.f)) {
                                    safedk_a_a_d61edd649ab28a5f77fc4c7ceb2e7469();
                                    if (safedk_a_a_0582dccd351b1466370b068abc0cfafd(MIntegralConstans.AUTHORITY_APP_DOWNLOAD)) {
                                        if (!TextUtils.isEmpty(string2) && ("com.android.vending".equals(string) || string2.contains("google.com"))) {
                                            String strA = a(string2, "packageName");
                                            safedk_h_b_a61faf16e2b6db8595ea46a459ef62f6(a, "query downloadermanager package package = " + strA);
                                            c.a(aVar.b).a().a(safedk_a$2_init_990e8426fed8f76a8fdca9c6bb29f276(aVar, string2, strA, string3));
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                if (safedk_getSField_Z_DEBUG_c3e6bf3327bab37995d775732385160b()) {
                                    th.printStackTrace();
                                }
                                if (cursorQuery != null) {
                                    try {
                                        if (!cursorQuery.isClosed()) {
                                            cursorQuery.close();
                                            return;
                                        }
                                        return;
                                    } catch (Throwable th2) {
                                        if (safedk_getSField_Z_DEBUG_c3e6bf3327bab37995d775732385160b()) {
                                            th2.printStackTrace();
                                            return;
                                        }
                                        return;
                                    }
                                }
                                return;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            if (cursorQuery != null) {
                                try {
                                    if (!cursorQuery.isClosed()) {
                                        cursorQuery.close();
                                    }
                                } catch (Throwable th4) {
                                    if (safedk_getSField_Z_DEBUG_c3e6bf3327bab37995d775732385160b()) {
                                        th4.printStackTrace();
                                    }
                                }
                            }
                            throw th;
                        }
                    }
                }
                if (cursorQuery != null) {
                    try {
                        if (!cursorQuery.isClosed()) {
                            cursorQuery.close();
                        }
                    } catch (Throwable th5) {
                        if (safedk_getSField_Z_DEBUG_c3e6bf3327bab37995d775732385160b()) {
                            th5.printStackTrace();
                        }
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                cursorQuery = null;
                if (cursorQuery != null) {
                    if (!cursorQuery.isClosed()) {
                        cursorQuery.close();
                    }
                }
                throw th;
            }
        }
    }
}
