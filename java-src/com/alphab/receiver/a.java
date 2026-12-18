package com.alphab.receiver;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.b.c;
import com.mintegral.msdk.base.b.h;
import com.mintegral.msdk.base.b.i;
import com.mintegral.msdk.base.b.p;
import com.mintegral.msdk.base.common.e.b;
import com.mintegral.msdk.base.entity.k;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;

/* JADX INFO: compiled from: ParseAndLoad.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    private Intent c;
    private final int a = 1;
    private final int b = 2;
    private Handler d = new Handler(Looper.getMainLooper()) { // from class: com.alphab.receiver.a.1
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

        public static void safedk_c_a_d430a5171812efa11bec47010ac6e1e3(c p0, Context p1, String p2, String p3) {
            Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/b/c;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V");
            if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/b/c;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V");
                p0.a(p1, p2, p3);
                startTimeStats.stopMeasure("Lcom/mintegral/msdk/b/c;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V");
            }
        }

        public static c safedk_c_init_003393e6e64350aada824aeb85a587b0() {
            Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/b/c;-><init>()V");
            if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/b/c;-><init>()V");
            c cVar = new c();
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

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                switch (message.what) {
                    case 1:
                        safedk_c_a_d430a5171812efa11bec47010ac6e1e3(safedk_c_init_003393e6e64350aada824aeb85a587b0(), safedk_a_i_08937ade25b5ddc9f2cc695863955f3d(safedk_a_d_5566002ea6d01ba4bf5739ef5aa68ea9()), safedk_a_k_0dfc4fe555c572f7e06f9600a90869f1(safedk_a_d_5566002ea6d01ba4bf5739ef5aa68ea9()), safedk_a_l_b0dddce49064352e00eca5ff67bb7c50(safedk_a_d_5566002ea6d01ba4bf5739ef5aa68ea9()));
                        break;
                    case 2:
                        if (message.obj != null && (message.obj instanceof String)) {
                            String string = message.obj.toString();
                            if (!TextUtils.isEmpty(string)) {
                                com.alphab.a.b.c cVar = new com.alphab.a.b.c(safedk_a_i_08937ade25b5ddc9f2cc695863955f3d(safedk_a_d_5566002ea6d01ba4bf5739ef5aa68ea9()));
                                cVar.a("2");
                                cVar.a(message.arg1);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(string);
                                cVar.a(arrayList, "");
                            }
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
    private b e = safedk_b_init_c8076b0ab773eeafc5bc0f4c17463739(safedk_a_i_08937ade25b5ddc9f2cc695863955f3d(safedk_a_d_5566002ea6d01ba4bf5739ef5aa68ea9()));
    private com.mintegral.msdk.base.common.e.a f = safedk_a$2_init_becdc69e3eabcbb4b5ce74937fababfb(this);

    /* JADX WARN: Type inference failed for: r2v1, types: [com.alphab.receiver.a$2] */
    public static AnonymousClass2 safedk_a$2_init_becdc69e3eabcbb4b5ce74937fababfb(a p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/alphab/receiver/a$2;-><init>(Lcom/alphab/receiver/a;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/alphab/receiver/a$2;-><init>(Lcom/alphab/receiver/a;)V");
        ?? r2 = new com.mintegral.msdk.base.common.e.a() { // from class: com.alphab.receiver.a.2
            public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p1) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
                return p1 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p1.getAction();
            }

            public static Uri safedk_Intent_getData_2ebe776b675128f3fe522db50182bab5(Intent p1) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getData()Landroid/net/Uri;");
                return p1 == null ? (Uri) DexBridge.generateEmptyObject("Landroid/net/Uri;") : p1.getData();
            }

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

            public static int safedk_a_t_c9f476779285175a081f900b89e6be6b(com.mintegral.msdk.b.a p1) {
                Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/b/a;->t()I");
                if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                    return 0;
                }
                StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                startTimeStats2.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/b/a;->t()I");
                int iT = p1.t();
                startTimeStats2.stopMeasure("Lcom/mintegral/msdk/b/a;->t()I");
                return iT;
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

            public static com.mintegral.msdk.b.a safedk_b_b_525b23b437d02d6f271b584409ee97b2() {
                Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/b/b;->b()Lcom/mintegral/msdk/b/a;");
                if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                    return null;
                }
                StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                startTimeStats2.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/b/b;->b()Lcom/mintegral/msdk/b/a;");
                com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b();
                startTimeStats2.stopMeasure("Lcom/mintegral/msdk/b/b;->b()Lcom/mintegral/msdk/b/a;");
                return aVarB;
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

            public static boolean safedk_getSField_Z_DEBUG_c3e6bf3327bab37995d775732385160b() {
                Logger.d("Mintegral|SafeDK: SField> Lcom/mintegral/msdk/MIntegralConstans;->DEBUG:Z");
                if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                    return false;
                }
                StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                startTimeStats2.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/MIntegralConstans;->DEBUG:Z");
                boolean z = MIntegralConstans.DEBUG;
                startTimeStats2.stopMeasure("Lcom/mintegral/msdk/MIntegralConstans;->DEBUG:Z");
                return z;
            }

            @Override // com.mintegral.msdk.base.common.e.a
            public final void a() {
                String str;
                String schemeSpecificPart = null;
                try {
                    if (a.this.c != null && "android.intent.action.PACKAGE_ADDED".equals(safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(a.this.c))) {
                        Uri uriSafedk_Intent_getData_2ebe776b675128f3fe522db50182bab5 = safedk_Intent_getData_2ebe776b675128f3fe522db50182bab5(a.this.c);
                        if (uriSafedk_Intent_getData_2ebe776b675128f3fe522db50182bab5 != null) {
                            schemeSpecificPart = uriSafedk_Intent_getData_2ebe776b675128f3fe522db50182bab5.getSchemeSpecificPart();
                        }
                        if (TextUtils.isEmpty(schemeSpecificPart)) {
                            return;
                        } else {
                            str = schemeSpecificPart;
                        }
                    } else {
                        str = null;
                    }
                    safedk_b_a_a7c824922ec3157dc26db5b4950622cf();
                    com.mintegral.msdk.b.a aVarSafedk_b_b_da74445ffa56a157c1194437b3b6d419 = safedk_b_b_da74445ffa56a157c1194437b3b6d419(safedk_a_k_0dfc4fe555c572f7e06f9600a90869f1(safedk_a_d_5566002ea6d01ba4bf5739ef5aa68ea9()));
                    if (aVarSafedk_b_b_da74445ffa56a157c1194437b3b6d419 == null) {
                        safedk_b_a_a7c824922ec3157dc26db5b4950622cf();
                        aVarSafedk_b_b_da74445ffa56a157c1194437b3b6d419 = safedk_b_b_525b23b437d02d6f271b584409ee97b2();
                        a.this.d.sendEmptyMessage(1);
                    }
                    if (1 == safedk_a_t_c9f476779285175a081f900b89e6be6b(aVarSafedk_b_b_da74445ffa56a157c1194437b3b6d419)) {
                        a.a(a.this, str);
                    }
                } catch (Throwable th) {
                    if (safedk_getSField_Z_DEBUG_c3e6bf3327bab37995d775732385160b()) {
                        th.printStackTrace();
                    }
                }
            }

            @Override // com.mintegral.msdk.base.common.e.a
            public final void b() {
            }
        };
        startTimeStats.stopMeasure("Lcom/alphab/receiver/a$2;-><init>(Lcom/alphab/receiver/a;)V");
        return r2;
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

    public static void safedk_b_b_c6bc85993eb0519e6fca1c54d454d8ad(b p0, com.mintegral.msdk.base.common.e.a p1) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/common/e/b;->b(Lcom/mintegral/msdk/base/common/e/a;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/e/b;->b(Lcom/mintegral/msdk/base/common/e/a;)V");
            p0.b(p1);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/e/b;->b(Lcom/mintegral/msdk/base/common/e/a;)V");
        }
    }

    public static b safedk_b_init_c8076b0ab773eeafc5bc0f4c17463739(Context p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/common/e/b;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/e/b;-><init>(Landroid/content/Context;)V");
        b bVar = new b(p0);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/e/b;-><init>(Landroid/content/Context;)V");
        return bVar;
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

    public static void safedk_k_a_4c4e22de1ec6f64ae7de2c7d50a99f61(k p0, long p1) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/entity/k;->a(J)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/entity/k;->a(J)V");
            p0.a(p1);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/entity/k;->a(J)V");
        }
    }

    public static void safedk_k_a_6060dccf706defe4df5a199c69b5b4ac(k p0, int p1) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/entity/k;->a(I)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/entity/k;->a(I)V");
            p0.a(p1);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/entity/k;->a(I)V");
        }
    }

    public static void safedk_k_a_66f350977cc25257dfab678857e16120(k p0, String p1) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/entity/k;->a(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/entity/k;->a(Ljava/lang/String;)V");
            p0.a(p1);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/entity/k;->a(Ljava/lang/String;)V");
        }
    }

    public static int safedk_k_b_825512bb23ef0de786853a8c833381c9(k p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/entity/k;->b()I");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/entity/k;->b()I");
        int iB = p0.b();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/entity/k;->b()I");
        return iB;
    }

    public static long safedk_k_c_cbfbe80837eef1868e6ade1644bc0bf9(k p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/entity/k;->c()J");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/entity/k;->c()J");
        long jC = p0.c();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/entity/k;->c()J");
        return jC;
    }

    public static k safedk_k_init_65dde60c480a7fb7b5781b8c345afebe() {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/entity/k;-><init>()V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/entity/k;-><init>()V");
        k kVar = new k();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/entity/k;-><init>()V");
        return kVar;
    }

    public static p safedk_p_a_2db542b2c73ad16243bd2d8fe8f44749(h p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/b/p;->a(Lcom/mintegral/msdk/base/b/h;)Lcom/mintegral/msdk/base/b/p;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (p) DexBridge.generateEmptyObject("Lcom/mintegral/msdk/base/b/p;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/b/p;->a(Lcom/mintegral/msdk/base/b/h;)Lcom/mintegral/msdk/base/b/p;");
        p pVarA = p.a(p0);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/b/p;->a(Lcom/mintegral/msdk/base/b/h;)Lcom/mintegral/msdk/base/b/p;");
        return pVarA;
    }

    public static k safedk_p_a_b51b16f4220245c5be6d7b476f30ac33(p p0, String p1) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/b/p;->a(Ljava/lang/String;)Lcom/mintegral/msdk/base/entity/k;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/b/p;->a(Ljava/lang/String;)Lcom/mintegral/msdk/base/entity/k;");
        k kVarA = p0.a(p1);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/b/p;->a(Ljava/lang/String;)Lcom/mintegral/msdk/base/entity/k;");
        return kVarA;
    }

    public static long safedk_p_a_f3da7d71277b9c9271ff28b1aff9ad9c(p p0, k p1) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/b/p;->a(Lcom/mintegral/msdk/base/entity/k;)J");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/b/p;->a(Lcom/mintegral/msdk/base/entity/k;)J");
        long jA = p0.a(p1);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/b/p;->a(Lcom/mintegral/msdk/base/entity/k;)J");
        return jA;
    }

    public a(Intent intent) {
        this.c = intent;
        if (this.e != null) {
            safedk_b_b_c6bc85993eb0519e6fca1c54d454d8ad(this.e, this.f);
        }
    }

    static /* synthetic */ void a(a aVar, String str) {
        int i = 0;
        try {
            k kVarSafedk_p_a_b51b16f4220245c5be6d7b476f30ac33 = safedk_p_a_b51b16f4220245c5be6d7b476f30ac33(safedk_p_a_2db542b2c73ad16243bd2d8fe8f44749(safedk_i_a_0c66b95bb6fdaedcf8f09ee56f1076a7(safedk_a_i_08937ade25b5ddc9f2cc695863955f3d(safedk_a_d_5566002ea6d01ba4bf5739ef5aa68ea9()))), str);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (kVarSafedk_p_a_b51b16f4220245c5be6d7b476f30ac33 != null) {
                long jSafedk_k_c_cbfbe80837eef1868e6ade1644bc0bf9 = jCurrentTimeMillis - safedk_k_c_cbfbe80837eef1868e6ade1644bc0bf9(kVarSafedk_p_a_b51b16f4220245c5be6d7b476f30ac33);
                if ((jSafedk_k_c_cbfbe80837eef1868e6ade1644bc0bf9 > 120000 || safedk_k_b_825512bb23ef0de786853a8c833381c9(kVarSafedk_p_a_b51b16f4220245c5be6d7b476f30ac33) == 2) && jSafedk_k_c_cbfbe80837eef1868e6ade1644bc0bf9 <= 604800000) {
                    i = 1;
                }
            } else {
                k kVarSafedk_k_init_65dde60c480a7fb7b5781b8c345afebe = safedk_k_init_65dde60c480a7fb7b5781b8c345afebe();
                safedk_k_a_6060dccf706defe4df5a199c69b5b4ac(kVarSafedk_k_init_65dde60c480a7fb7b5781b8c345afebe, 3);
                safedk_k_a_4c4e22de1ec6f64ae7de2c7d50a99f61(kVarSafedk_k_init_65dde60c480a7fb7b5781b8c345afebe, jCurrentTimeMillis);
                safedk_k_a_66f350977cc25257dfab678857e16120(kVarSafedk_k_init_65dde60c480a7fb7b5781b8c345afebe, str);
                safedk_p_a_f3da7d71277b9c9271ff28b1aff9ad9c(safedk_p_a_2db542b2c73ad16243bd2d8fe8f44749(safedk_i_a_0c66b95bb6fdaedcf8f09ee56f1076a7(safedk_a_i_08937ade25b5ddc9f2cc695863955f3d(safedk_a_d_5566002ea6d01ba4bf5739ef5aa68ea9()))), kVarSafedk_k_init_65dde60c480a7fb7b5781b8c345afebe);
            }
            Message message = new Message();
            message.what = 2;
            message.obj = str;
            message.arg1 = i;
            aVar.d.sendMessage(message);
        } catch (Exception e) {
            if (safedk_getSField_Z_DEBUG_c3e6bf3327bab37995d775732385160b()) {
                e.printStackTrace();
            }
        }
    }
}
