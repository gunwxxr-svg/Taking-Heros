package com.mintegral.msdk.mtgjscommon.windvane;

import android.net.Uri;
import android.text.TextUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: WindVaneUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class j {
    private static final String[] a = null;
    private static final Pattern b = null;
    private static final Pattern c = null;
    private static final Pattern d = null;
    private static final Pattern e = null;
    private static Map<String, String> f;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/windvane/j;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/windvane/j;-><clinit>()V");
            safedk_j_clinit_ad4d61f2921ae3bb90e7bc532a709302();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/windvane/j;-><clinit>()V");
        }
    }

    static void safedk_j_clinit_ad4d61f2921ae3bb90e7bc532a709302() {
        a = new String[]{"wv_hybrid:", "mraid:", "ssp:", "mvb_hybrid:"};
        b = Pattern.compile("hybrid://(.+?):(.+?)/(.+?)(\\?(.*?))?");
        c = Pattern.compile("mraid://(.+?):(.+?)/(.+?)(\\?(.*?))?");
        d = Pattern.compile("ssp://(.+?):(.+?)/(.+?)(\\?(.*?))?");
        e = Pattern.compile("mv://(.+?):(.+?)/(.+?)(\\?(.*?))?");
        f = new HashMap();
        for (e eVar : e.a()) {
            f.put(eVar.b(), eVar.c());
        }
    }

    public static boolean a(String str) {
        for (String str2 : a) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static Pattern b(String str) {
        if ("wv_hybrid:".equals(str)) {
            return e;
        }
        if ("mraid:".equals(str)) {
            return c;
        }
        if ("ssp:".equals(str)) {
            return d;
        }
        if ("mvb_hybrid:".equals(str)) {
            return e;
        }
        return null;
    }

    public static String c(String str) {
        boolean z;
        char[] cArr = {'\'', '\\'};
        StringBuffer stringBuffer = new StringBuffer(1000);
        stringBuffer.setLength(0);
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt > 255) {
                stringBuffer.append("\\u");
                String upperCase = Integer.toHexString(cCharAt >>> '\b').toUpperCase();
                if (upperCase.length() == 1) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(upperCase);
                String upperCase2 = Integer.toHexString(cCharAt & 255).toUpperCase();
                if (upperCase2.length() == 1) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(upperCase2);
            } else {
                int i2 = 0;
                while (true) {
                    if (i2 >= 2) {
                        z = false;
                        break;
                    }
                    if (cArr[i2] != cCharAt) {
                        i2++;
                    } else {
                        stringBuffer.append("\\" + cCharAt);
                        z = true;
                        break;
                    }
                }
                if (!z) {
                    stringBuffer.append(cCharAt);
                }
            }
        }
        return new String(stringBuffer);
    }

    public static boolean d(String str) {
        return e(str).startsWith("image");
    }

    public static String e(String str) {
        String strSubstring;
        String path;
        int iLastIndexOf;
        if (!TextUtils.isEmpty(str) && (path = Uri.parse(str).getPath()) != null && (iLastIndexOf = path.lastIndexOf(".")) != -1) {
            strSubstring = path.substring(iLastIndexOf + 1);
        } else {
            strSubstring = "";
        }
        String str2 = f.get(strSubstring);
        if (str2 == null) {
            return "";
        }
        return str2;
    }
}
