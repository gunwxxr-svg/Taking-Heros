package com.mintegral.msdk.videocommon.download;

import android.text.TextUtils;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.utils.CommonMD5;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.File;

/* JADX INFO: compiled from: HTMLResourceManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class h {
    private String a;

    /* synthetic */ h(byte b) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: HTMLResourceManager.java */
    /* JADX INFO: loaded from: classes2.dex */
    static class a {
        public static h a;

        static {
            Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/download/h$a;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/videocommon/download/h$a;-><clinit>()V");
                safedk_h$a_clinit_c2e12305b6eb339fd08dc63458c7a045();
                startTimeStats.stopMeasure("Lcom/mintegral/msdk/videocommon/download/h$a;-><clinit>()V");
            }
        }

        static void safedk_h$a_clinit_c2e12305b6eb339fd08dc63458c7a045() {
            a = new h((byte) 0);
        }
    }

    private h() {
        this.a = com.mintegral.msdk.base.common.b.e.b(com.mintegral.msdk.base.common.b.c.g);
    }

    public static h a() {
        return a.a;
    }

    public final void b() {
        try {
            if (!TextUtils.isEmpty(this.a)) {
                f.a.a.a(new com.mintegral.msdk.base.common.e.a() { // from class: com.mintegral.msdk.videocommon.download.h.1
                    @Override // com.mintegral.msdk.base.common.e.a
                    public final void a() {
                        com.mintegral.msdk.base.utils.e.c(h.this.a);
                    }

                    @Override // com.mintegral.msdk.base.common.e.a
                    public final void b() {
                    }
                });
            }
        } catch (Exception e) {
            if (MIntegralConstans.DEBUG) {
                e.printStackTrace();
            }
        }
    }

    public final boolean a(String str, byte[] bArr) {
        try {
            com.mintegral.msdk.base.utils.h.b("HTMLResourceManager", "saveResHtmlFile url:" + str);
            if (bArr != null && bArr.length > 0) {
                String str2 = this.a + "/" + CommonMD5.getMD5(str) + ".html";
                com.mintegral.msdk.base.utils.h.b("HTMLResourceManager", "saveResHtmlFile folderName:" + str2);
                if (com.mintegral.msdk.base.utils.e.a(bArr, new File(str2))) {
                    return true;
                }
            }
        } catch (Exception e) {
            if (MIntegralConstans.DEBUG) {
                e.printStackTrace();
            }
        }
        return false;
    }

    public final String a(String str) {
        try {
            File file = new File(this.a + "/" + CommonMD5.getMD5(str) + ".html");
            if (MintegralFilesBridge.fileExists(file)) {
                return com.mintegral.msdk.base.utils.e.a(file);
            }
        } catch (Throwable th) {
            if (MIntegralConstans.DEBUG) {
                th.printStackTrace();
            }
        }
        return null;
    }
}
