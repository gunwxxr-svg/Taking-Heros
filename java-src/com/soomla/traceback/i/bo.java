package com.soomla.traceback.i;

import android.text.TextUtils;
import android.util.Log;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.LogUtils;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class bo {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static int f1329;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static long f1330;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static WeakReference<o> f1331;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static int f1332;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/bo;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/bo;-><clinit>()V");
            safedk_bo_clinit_8a9700a206eec50188b707da09e511f8();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/bo;-><clinit>()V");
        }
    }

    static void safedk_bo_clinit_8a9700a206eec50188b707da09e511f8() {
        f1329 = 0;
        f1332 = 1;
        f1330 = 695558498244837291L;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static void m978(o oVar) {
        f1331 = new WeakReference<>(oVar);
        int i = f1329 + 125;
        f1332 = i % 128;
        switch (i % 2 == 0 ? 'P' : 'Q') {
            case 'P':
                int i2 = 95 / 0;
                break;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static void m976(String str, String str2, Throwable th, boolean z) {
        int i = f1332 + 115;
        f1329 = i % 128;
        try {
            switch (i % 2 != 0 ? 'c' : '&') {
                case 'c':
                    m977(str, str2, th, z, false);
                    break;
                default:
                    m977(str, str2, th, z, false);
                    break;
            }
            int i2 = f1329 + 49;
            f1332 = i2 % 128;
            if (i2 % 2 == 0) {
            }
        } catch (Throwable th2) {
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public static void m980(String str, String str2, String str3, Throwable th, JSONObject jSONObject) {
        int i = f1332 + 101;
        f1329 = i % 128;
        try {
            switch (i % 2 != 0 ? '<' : (char) 1) {
                case '<':
                    m975(str, str2, str3, Thread.currentThread().getStackTrace()[5].getLineNumber(), th, jSONObject, true, false);
                    break;
                default:
                    m975(str, str2, str3, Thread.currentThread().getStackTrace()[5].getLineNumber(), th, jSONObject, true, false);
                    break;
            }
            int i2 = f1332 + 5;
            f1329 = i2 % 128;
            if (i2 % 2 != 0) {
            }
        } catch (Throwable th2) {
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static void m973(String str, String str2, String str3, Throwable th) {
        int i = f1329 + 49;
        f1332 = i % 128;
        try {
            switch (i % 2 == 0 ? (char) 28 : (char) 26) {
                case 26:
                    m975(str, str2, str3, Thread.currentThread().getStackTrace()[4].getLineNumber(), th, null, false, false);
                    break;
                default:
                    m975(str, str2, str3, Thread.currentThread().getStackTrace()[5].getLineNumber(), th, null, true, false);
                    break;
            }
            int i2 = f1332 + 103;
            f1329 = i2 % 128;
            switch (i2 % 2 != 0 ? (char) 18 : 'D') {
                case 'D':
                    break;
                default:
                    int i3 = 46 / 0;
                    break;
            }
        } catch (Throwable th2) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0095  */
    /* JADX WARN: Code duplicated, block: B:14:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:19:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:24:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:28:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:29:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014 A[Catch: Throwable -> 0x00c1, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Throwable -> 0x00c1, blocks: (B:7:0x0014, B:12:0x0096, B:21:0x00b5, B:25:0x00c5), top: B:31:0x00c5 }] */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static void m975(String str, String str2, String str3, int i, Throwable th, JSONObject jSONObject, boolean z, boolean z2) {
        String str4;
        o oVar;
        char c;
        int i2;
        String string;
        int i3;
        int i4 = f1329 + 97;
        f1332 = i4 % 128;
        switch (i4 % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                try {
                    Object[] objArr = null;
                    int length = objArr.length;
                    if (z) {
                        string = new StringBuilder().append(str3).append(m974((char) 43194, "㾫\ud863Ễধ", "͜", 1443678788, "䒎ೊ멖䮨").intern()).append(i).toString();
                        LogUtils.LogError(str, new StringBuilder().append(m974((char) 0, "㾫\ud863Ễধ", "뤑ㆱ〲蟻啒郺\ud902툾킠껔沥", 2091225125, "│ꖐ杼⏍").intern()).append(string).append(m974((char) 30027, "㾫\ud863Ễধ", "뮐勫\uddce䲈떚㍤囏蹋\uf8c9쳻౹詋\uef6c", -872565146, "曶ﶶ䯋\uf875").intern()).toString());
                        LogUtils.LogError(str, str2, th);
                        i3 = f1332 + 95;
                        f1329 = i3 % 128;
                        switch (i3 % 2 == 0 ? (char) 0 : (char) 1) {
                            case 1:
                                str4 = string;
                                break;
                            default:
                                str4 = string;
                                break;
                        }
                    } else {
                        str4 = str3;
                    }
                    oVar = f1331.get();
                    if (oVar != null) {
                        c = 26;
                    } else {
                        c = 'A';
                    }
                    switch (c) {
                        case 26:
                            i2 = f1329 + 49;
                            f1332 = i2 % 128;
                            if (i2 % 2 == 0) {
                            }
                            oVar.m1198(str, str2, str4, Log.getStackTraceString(th), jSONObject, z2);
                    }
                } catch (Throwable th2) {
                    return;
                }
                break;
            default:
                if (z) {
                    string = new StringBuilder().append(str3).append(m974((char) 43194, "㾫\ud863Ễধ", "͜", 1443678788, "䒎ೊ멖䮨").intern()).append(i).toString();
                    LogUtils.LogError(str, new StringBuilder().append(m974((char) 0, "㾫\ud863Ễধ", "뤑ㆱ〲蟻啒郺\ud902툾킠껔沥", 2091225125, "│ꖐ杼⏍").intern()).append(string).append(m974((char) 30027, "㾫\ud863Ễধ", "뮐勫\uddce䲈떚㍤囏蹋\uf8c9쳻౹詋\uef6c", -872565146, "曶ﶶ䯋\uf875").intern()).toString());
                    LogUtils.LogError(str, str2, th);
                    i3 = f1332 + 95;
                    f1329 = i3 % 128;
                    switch (i3 % 2 == 0 ? (char) 0 : (char) 1) {
                        case 1:
                            str4 = string;
                            break;
                        default:
                            str4 = string;
                            break;
                    }
                } else {
                    str4 = str3;
                }
                oVar = f1331.get();
                if (oVar != null) {
                    c = 26;
                } else {
                    c = 'A';
                }
                switch (c) {
                    case 26:
                        i2 = f1329 + 49;
                        f1332 = i2 % 128;
                        if (i2 % 2 == 0) {
                        }
                        oVar.m1198(str, str2, str4, Log.getStackTraceString(th), jSONObject, z2);
                        break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static void m977(String str, String str2, Throwable th, boolean z, boolean z2) {
        try {
            int lineNumber = Thread.currentThread().getStackTrace()[4].getLineNumber();
            switch (z ? (char) 1 : (char) 30) {
                case 1:
                    LogUtils.LogError(str, str2);
                    if (th != null) {
                        int i = f1332 + 15;
                        f1329 = i % 128;
                        switch (i % 2 != 0 ? '\\' : (char) 16) {
                            case '\\':
                                LogUtils.LogError(str, m974((char) 0, "㾫\ud863Ễধ", "\uf2e0貜ᐤ㭆꘢媈䞫檖", 1, "\udadc噖賴쩗").intern(), th);
                                break;
                            default:
                                LogUtils.LogError(str, m974((char) 0, "㾫\ud863Ễধ", "\uf2e0貜ᐤ㭆꘢媈䞫檖", 0, "\udadc噖賴쩗").intern(), th);
                                break;
                        }
                        int i2 = f1332 + 111;
                        f1329 = i2 % 128;
                        if (i2 % 2 != 0) {
                        }
                    }
                    break;
                default:
                    LogUtils.LogError(str, new StringBuilder().append(m974((char) 13299, "㾫\ud863Ễধ", "綤\u0ad4좟뮳袡潔슝㹙ⅿ\ue277\ue76c부ᔟ鞄˸鱜襔ﾝ跲", 1789651491, "⌂ꯪ\uf36a\ue633").intern()).append(lineNumber).toString());
                    LogUtils.LogError(str, str2, th);
                    break;
            }
            m975(str, str2, new StringBuilder().append(m974((char) 0, "㾫\ud863Ễধ", "嶲\ue25f\udbc0訯䆳✱ﶀ䍝뤗鈠", 0, "\ue75c濧ꡤƏ").intern()).append(lineNumber).toString(), lineNumber, th, null, false, z2);
        } catch (Throwable th2) {
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static void m979(String str, String str2, String str3, String str4) {
        String string;
        try {
            int lineNumber = Thread.currentThread().getStackTrace()[4].getLineNumber();
            try {
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
                String string2 = new StringBuilder().append(str3).append(m974((char) 43194, "㾫\ud863Ễধ", "͜", 1443678788, "䒎ೊ멖䮨").intern()).append(lineNumber).toString();
                LogUtils.LogError(str, new StringBuilder().append(m974((char) 0, "㾫\ud863Ễধ", "뤑ㆱ〲蟻啒郺\ud902툾킠껔沥", 2091225125, "│ꖐ杼⏍").intern()).append(string2).append(m974((char) 30027, "㾫\ud863Ễধ", "뮐勫\uddce䲈떚㍤囏蹋\uf8c9쳻౹詋\uef6c", -872565146, "曶ﶶ䯋\uf875").intern()).toString());
                StringBuilder sbAppend = new StringBuilder().append(str2);
                if (str4 != null) {
                    string = new StringBuilder().append(m974((char) 38118, "㾫\ud863Ễধ", "Ꚑ", -1200853323, "떇汮\ue6b8㮔").intern()).append(str4).toString();
                    int i = f1329 + 23;
                    f1332 = i % 128;
                    if (i % 2 == 0) {
                    }
                } else {
                    string = "";
                }
                LogUtils.LogError(str, sbAppend.append(string).toString());
                o oVar = f1331.get();
                switch (oVar != null ? (char) 1 : (char) 0) {
                    case 0:
                        break;
                    default:
                        int i2 = f1332 + 111;
                        f1329 = i2 % 128;
                        switch (i2 % 2 != 0 ? (char) 25 : '`') {
                            case '`':
                                oVar.m1197(str, str2, string2, str4);
                                break;
                            default:
                                oVar.m1197(str, str2, string2, str4);
                                int i3 = 2 / 0;
                                break;
                        }
                        break;
                }
            } catch (Throwable th) {
            }
        } catch (Throwable th2) {
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static String m974(char c, String str, String str2, int i, String str3) {
        char[] charArray;
        char[] charArray2;
        int i2 = f1329 + 23;
        f1332 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        char[] charArray3 = str3 != null ? str3.toCharArray() : str3;
        switch (str2 != null ? (char) 0 : (char) 1) {
            case 1:
                charArray = str2;
                break;
            default:
                int i3 = f1329 + 89;
                f1332 = i3 % 128;
                if (i3 % 2 != 0) {
                    charArray = str2.toCharArray();
                } else {
                    charArray = str2.toCharArray();
                    int i4 = 86 / 0;
                }
                break;
        }
        char[] cArr = charArray;
        switch (str != null ? (char) 1 : (char) 0) {
            case 0:
                charArray2 = str;
                break;
            default:
                charArray2 = str.toCharArray();
                break;
        }
        char[] cArr2 = (char[]) charArray3.clone();
        char[] cArr3 = (char[]) charArray2.clone();
        cArr2[0] = (char) (cArr2[0] ^ c);
        cArr3[2] = (char) (cArr3[2] + ((char) i));
        int length = cArr.length;
        char[] cArr4 = new char[length];
        int i5 = 0;
        while (true) {
            switch (i5 < length ? (char) 1 : (char) 0) {
                case 1:
                    a.m575(cArr2, cArr3, i5);
                    cArr4[i5] = (char) (((long) (cArr[i5] ^ cArr2[(i5 + 3) % 4])) ^ f1330);
                    i5++;
                    break;
                default:
                    return new String(cArr4);
            }
        }
    }
}
