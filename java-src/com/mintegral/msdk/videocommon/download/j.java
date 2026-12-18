package com.mintegral.msdk.videocommon.download;

import android.net.Uri;
import android.text.TextUtils;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.utils.CommonMD5;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: ResourceManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class j {
    private static String a;
    private String b;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/download/j;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/videocommon/download/j;-><clinit>()V");
            safedk_j_clinit_5de33d24f894a26c42b186258b6d3bc0();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/videocommon/download/j;-><clinit>()V");
        }
    }

    /* synthetic */ j(byte b) {
        this();
    }

    static void safedk_j_clinit_5de33d24f894a26c42b186258b6d3bc0() {
        a = "ResourceManager";
    }

    /* JADX INFO: compiled from: ResourceManager.java */
    /* JADX INFO: loaded from: classes.dex */
    private static class a {
        public static j a;

        static {
            Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/download/j$a;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/videocommon/download/j$a;-><clinit>()V");
                safedk_j$a_clinit_ed31510d2fa65ae1b7e2696094030a65();
                startTimeStats.stopMeasure("Lcom/mintegral/msdk/videocommon/download/j$a;-><clinit>()V");
            }
        }

        static void safedk_j$a_clinit_ed31510d2fa65ae1b7e2696094030a65() {
            a = new j((byte) 0);
        }
    }

    private j() {
        this.b = com.mintegral.msdk.base.common.b.e.b(com.mintegral.msdk.base.common.b.c.e);
    }

    public static j a() {
        return a.a;
    }

    public final void b() {
        try {
            if (!TextUtils.isEmpty(this.b)) {
                f.a.a.a(new com.mintegral.msdk.base.common.e.a() { // from class: com.mintegral.msdk.videocommon.download.j.1
                    @Override // com.mintegral.msdk.base.common.e.a
                    public final void a() {
                        com.mintegral.msdk.base.utils.e.c(j.this.b);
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
        List<String> queryParameters;
        if (bArr != null) {
            try {
                if (bArr.length > 0) {
                    String str2 = this.b + "/" + CommonMD5.getMD5(str) + ".zip";
                    File file = new File(str2);
                    if (com.mintegral.msdk.base.utils.e.a(bArr, file) && (queryParameters = Uri.parse(str).getQueryParameters("md5filename")) != null && queryParameters.size() > 0) {
                        String str3 = queryParameters.get(0);
                        if (!TextUtils.isEmpty(str3) && str3.equals(com.mintegral.msdk.base.utils.d.a(file)) && com.mintegral.msdk.base.utils.e.a(str2, this.b + "/" + CommonMD5.getMD5(str))) {
                            com.mintegral.msdk.base.utils.e.b(file);
                            return true;
                        }
                    }
                    com.mintegral.msdk.base.utils.e.b(file);
                }
            } catch (Exception e) {
                if (MIntegralConstans.DEBUG) {
                    e.printStackTrace();
                }
            }
        }
        return false;
    }

    public final String a(String str) {
        String str2;
        try {
            String str3 = this.b + "/" + CommonMD5.getMD5(str);
            List<String> queryParameters = Uri.parse(str).getQueryParameters("foldername");
            com.mintegral.msdk.base.utils.h.a(a, "check zip 下载情况：url:" + str);
            com.mintegral.msdk.base.utils.h.a(a, "check zip 下载情况：indexHtml:" + queryParameters);
            if (queryParameters != null && queryParameters.size() > 0) {
                String str4 = queryParameters.get(0);
                if (!TextUtils.isEmpty(str4)) {
                    String str5 = str3 + "/" + str4 + "/" + str4 + ".html";
                    if (com.mintegral.msdk.base.utils.e.a(str5)) {
                        String strSubstring = "";
                        try {
                            strSubstring = str.substring(str.indexOf("?") + 1);
                        } catch (Exception e) {
                        }
                        if (!TextUtils.isEmpty(strSubstring)) {
                            str2 = "?" + strSubstring;
                        } else {
                            str2 = "";
                        }
                        return "file://" + str5 + str2;
                    }
                }
            }
        } catch (Exception e2) {
            if (MIntegralConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
        return null;
    }
}
