package com.mintegral.msdk.base.common.b;

import android.util.Log;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.base.utils.j;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MIntegralDirManager.java */
/* JADX INFO: loaded from: classes4.dex */
public final class e {
    private static e c;
    private b a;
    private ArrayList<a> b = new ArrayList<>();

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/common/b/e;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/b/e;-><clinit>()V");
            safedk_e_clinit_27f960e04a8c843dc79a13d5029e7406();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/b/e;-><clinit>()V");
        }
    }

    static void safedk_e_clinit_27f960e04a8c843dc79a13d5029e7406() {
        c = null;
    }

    private e(b bVar) {
        this.a = bVar;
    }

    public static synchronized void a(b bVar) {
        if (c == null) {
            c = new e(bVar);
        }
    }

    public static synchronized e a() {
        if (c == null && com.mintegral.msdk.base.controller.a.d().i() != null) {
            j.a(com.mintegral.msdk.base.controller.a.d().i());
        }
        if (c == null) {
            Log.e("MIntegralDirManager", "mDirectoryManager == null");
        }
        return c;
    }

    public static File a(c cVar) {
        try {
            if (a() != null) {
                for (a aVar : a().b) {
                    if (aVar.a.equals(cVar)) {
                        return aVar.b;
                    }
                }
            }
        } catch (Throwable th) {
            h.c("MIntegralDirManager", th.getMessage(), th);
        }
        return null;
    }

    public static String b(c cVar) {
        File fileA = a(cVar);
        if (fileA != null) {
            return fileA.getAbsolutePath();
        }
        return null;
    }

    public final boolean b() {
        return a(this.a.a());
    }

    private boolean a(com.mintegral.msdk.base.common.b.a aVar) {
        String strB;
        com.mintegral.msdk.base.common.b.a aVarC = aVar.c();
        if (aVarC == null) {
            strB = aVar.b();
        } else {
            strB = a(aVarC.a()).getAbsolutePath() + File.separator + aVar.b();
        }
        File file = new File(strB);
        if (!(!MintegralFilesBridge.fileExists(file) ? MintegralFilesBridge.fileMkdirs(file) : true)) {
            return false;
        }
        this.b.add(new a(aVar.a(), file));
        List<com.mintegral.msdk.base.common.b.a> listD = aVar.d();
        if (listD != null) {
            Iterator<com.mintegral.msdk.base.common.b.a> it = listD.iterator();
            while (it.hasNext()) {
                if (!a(it.next())) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: compiled from: MIntegralDirManager.java */
    /* JADX INFO: loaded from: classes5.dex */
    private static final class a {
        public c a;
        public File b;

        public a(c cVar, File file) {
            this.a = cVar;
            this.b = file;
        }
    }
}
