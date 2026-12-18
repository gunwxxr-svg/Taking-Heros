package com.soomla.traceback.i;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SoomlaNetworkBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.LogUtils;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class bk {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static long f1306;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static int f1307;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static int f1308;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static char[] f1309;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/bk;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/bk;-><clinit>()V");
            safedk_bk_clinit_59038bf4bb1535dd00c6c56844f4413f();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/bk;-><clinit>()V");
        }
    }

    static void safedk_bk_clinit_59038bf4bb1535dd00c6c56844f4413f() {
        f1308 = 0;
        f1307 = 1;
        f1306 = 3486854645629683554L;
        f1309 = new char[]{30906, 65476, 30306, 61058, 25901, 56386, 21637, 51977, 17308, 47855, 12648, 43435, 8216, 42879, 8134, 61809, 30244, 65410, 26493, 60622, 22014, 56587, 17151, 51786, 13090, 47241, 8300, 43467, 12014, 38424, 8165, 34663, 3266, 30192, 64768, 25337, 59983, 21293, 55455, 16503, 51666, 20218, 46658, 45138, 14087, 48801, 9822, 44525, 5341, 39976, 988, 35689, 29185, 63914, 24911, 59624, 28621, 55084, 24268, 50755, 19893, 13441, 48180, 9166, 43880, 4638, 39338, 339, 35007, 4035, 'U', 34614, 3714, 38411, 7600, 'C', 34573, 3754, 38482, 7661, 42116, 11320, 45955, 15189, 49692, 18871, 53593, 22780, 57235, 26418, 61145, 'g', 34584, 3757, 38486, 53329, 22316, 56982, 18035, 48019, 15581, 46458, 11650, 42557, 8020, 38888, 2131, 32916, 31195, 62068, 27267, 'a', 34578, 3764, 38474, 7649, 42121, 11309, 46042, 15225, 49693, 18874, 53529, 22770, 57225, 26419, 61136, 30235, 64930, 33927, 3118, 37833, 7032, 41503, 10667, 45380, 14511, 49025, 18210, 52958, 22071, 56644, 50926, 16782, 51257, 'E', 34576, 3766, 38473, 7674, 42186, 11307, 46027, 15204, 49670, 18877, 53592, 22783, 57306, 26414, 61147, 30291, 65010, 33931, 3112, 37851, 7023, 't', 34577, ',', 34624, 3756, 38485, 7594, 42192, 11374, 9606, 41659};
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0058  */
    /* JADX WARN: Code duplicated, block: B:25:0x0064 A[Catch: Exception -> 0x007f, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x007f, blocks: (B:25:0x0064, B:34:0x007b), top: B:68:0x0062 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x007b A[Catch: Exception -> 0x007f, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x007f, blocks: (B:25:0x0064, B:34:0x007b), top: B:68:0x0062 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0053 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static String m956(HttpURLConnection httpURLConnection) throws Throwable {
        InputStream inputStreamUrlConnectionGetInputStream;
        BufferedReader bufferedReader;
        int i;
        String string = null;
        try {
            try {
                inputStreamUrlConnectionGetInputStream = SoomlaNetworkBridge.urlConnectionGetInputStream(httpURLConnection);
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(inputStreamUrlConnectionGetInputStream));
                    try {
                        StringBuffer stringBuffer = new StringBuffer();
                        while (true) {
                            String line = bufferedReader.readLine();
                            switch (line != null ? (char) 30 : '6') {
                                case '6':
                                    string = stringBuffer.toString();
                                    if (inputStreamUrlConnectionGetInputStream != null) {
                                        try {
                                            inputStreamUrlConnectionGetInputStream.close();
                                            break;
                                        } catch (Exception e) {
                                        }
                                    }
                                    try {
                                        bufferedReader.close();
                                        break;
                                    } catch (Exception e2) {
                                    }
                                    return string;
                                default:
                                    switch (stringBuffer.length() > 0 ? ',' : 'S') {
                                        case 'S':
                                            break;
                                        default:
                                            stringBuffer.append('\r');
                                            break;
                                    }
                                    stringBuffer.append(line);
                                    break;
                            }
                            e = e;
                            LogUtils.LogError(m952(0, 15, (char) 30953).intern(), m952(145, 22, (char) 0).intern(), e);
                            if (inputStreamUrlConnectionGetInputStream != null) {
                                try {
                                    inputStreamUrlConnectionGetInputStream.close();
                                } catch (Exception e3) {
                                }
                            }
                            if (bufferedReader != null) {
                                i = f1308 + 111;
                                f1307 = i % 128;
                                try {
                                    if (i % 2 == 0) {
                                        bufferedReader.close();
                                        int i2 = 84 / 0;
                                    } else {
                                        bufferedReader.close();
                                    }
                                } catch (Exception e4) {
                                }
                            }
                            return string;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        LogUtils.LogError(m952(0, 15, (char) 30953).intern(), m952(145, 22, (char) 0).intern(), e);
                        if (inputStreamUrlConnectionGetInputStream != null) {
                            inputStreamUrlConnectionGetInputStream.close();
                        }
                        if (bufferedReader != null) {
                            i = f1308 + 111;
                            f1307 = i % 128;
                            if (i % 2 == 0) {
                                bufferedReader.close();
                                int i3 = 84 / 0;
                            } else {
                                bufferedReader.close();
                            }
                        }
                    }
                } catch (Exception e6) {
                    e = e6;
                    bufferedReader = null;
                } catch (Throwable th) {
                    th = th;
                    if (inputStreamUrlConnectionGetInputStream != null) {
                        try {
                            inputStreamUrlConnectionGetInputStream.close();
                        } catch (Exception e7) {
                        }
                    }
                    if (string != 0) {
                        int i4 = f1308 + 23;
                        f1307 = i4 % 128;
                        if (i4 % 2 == 0) {
                        }
                        try {
                            string.close();
                        } catch (Exception e8) {
                            throw th;
                        }
                    }
                    int i5 = f1308 + 73;
                    f1307 = i5 % 128;
                    if (i5 % 2 == 0) {
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e9) {
            e = e9;
            bufferedReader = null;
            inputStreamUrlConnectionGetInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            inputStreamUrlConnectionGetInputStream = null;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:19:0x0040. Please report as an issue. */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static byte[] m954(byte[] bArr) throws Throwable {
        GZIPOutputStream gZIPOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream2.write(bArr);
                    gZIPOutputStream2.flush();
                    gZIPOutputStream2.close();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    int i = f1308 + 119;
                    f1307 = i % 128;
                    if (i % 2 == 0) {
                    }
                    return byteArray;
                } catch (Exception e) {
                    e = e;
                    gZIPOutputStream = gZIPOutputStream2;
                    throw new RuntimeException(e);
                } catch (Throwable th) {
                    th = th;
                    gZIPOutputStream = gZIPOutputStream2;
                    if (gZIPOutputStream != null) {
                        try {
                            gZIPOutputStream.close();
                            int i2 = f1308 + 67;
                            f1307 = i2 % 128;
                            switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
                            }
                        } catch (Exception e2) {
                        }
                    }
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static String m955(bi biVar) {
        Object obj = null;
        switch (biVar == null ? 'U' : (char) 27) {
            case 27:
                return biVar.m938();
            default:
                int i = f1308 + 97;
                f1307 = i % 128;
                if (i % 2 == 0) {
                }
                int i2 = f1307 + 65;
                f1308 = i2 % 128;
                switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
                    case 0:
                        super.hashCode();
                        return null;
                    default:
                        return null;
                }
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static bi m953(JSONObject jSONObject, String str) {
        DataOutputStream dataOutputStream;
        boolean z = true;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) SoomlaNetworkBridge.urlOpenConnection(new URL(str));
            httpURLConnection.setRequestMethod(m952(95, 4, (char) 53249).intern());
            httpURLConnection.setRequestProperty(m952(99, 12, (char) 48080).intern(), m952(111, 31, (char) 0).intern());
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setConnectTimeout(60000);
            httpURLConnection.setReadTimeout(60000);
            jSONObject.put(m952(167, 2, (char) 0).intern(), bt.m1070());
            String string = jSONObject.toString();
            String string2 = new StringBuilder().append(string.substring(0, string.lastIndexOf(125))).append(m952(169, 7, (char) 0).intern()).append(bt.m1075(string)).append(m952(176, 2, (char) 9636).intern()).toString();
            byte[] bytes = string2.getBytes(m952(70, 5, (char) 0).intern());
            switch (string2.length() > 256 ? (char) 1 : (char) 0) {
                case 0:
                    z = false;
                    break;
                default:
                    int i = f1307 + 73;
                    f1308 = i % 128;
                    if (i % 2 != 0) {
                    }
                    break;
            }
            if (z) {
                httpURLConnection.setRequestProperty(m952(75, 16, (char) 0).intern(), m952(91, 4, (char) 0).intern());
                bytes = m954(bytes);
            }
            try {
                try {
                    SoomlaNetworkBridge.urlConnectionConnect(httpURLConnection);
                    DataOutputStream dataOutputStream2 = new DataOutputStream(SoomlaNetworkBridge.urlConnectionGetOutputStream(httpURLConnection));
                    try {
                        dataOutputStream2.write(bytes);
                        dataOutputStream2.flush();
                        try {
                            dataOutputStream2.close();
                        } catch (Exception e) {
                        }
                        String strM956 = m956(httpURLConnection);
                        int iHttpUrlConnectionGetResponseCode = SoomlaNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection);
                        String strHttpUrlConnectionGetResponseMessage = SoomlaNetworkBridge.httpUrlConnectionGetResponseMessage(httpURLConnection);
                        switch (iHttpUrlConnectionGetResponseCode >= 400 ? '+' : '5') {
                            case '5':
                                break;
                            default:
                                int i2 = f1308 + 123;
                                f1307 = i2 % 128;
                                if (i2 % 2 == 0) {
                                }
                                SoomlaNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                                break;
                        }
                        return new bi(strM956, iHttpUrlConnectionGetResponseCode, strHttpUrlConnectionGetResponseMessage);
                    } catch (Throwable th) {
                        th = th;
                        dataOutputStream = dataOutputStream2;
                        if (dataOutputStream != null) {
                            try {
                                dataOutputStream.close();
                            } catch (Exception e2) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    throw e3;
                }
            } catch (Throwable th2) {
                th = th2;
                dataOutputStream = null;
            }
        } catch (Exception e4) {
            LogUtils.LogError(m952(0, 15, (char) 30953).intern(), new StringBuilder().append(m952(15, 28, (char) 61748).intern()).append(e4.getLocalizedMessage()).toString(), e4);
            return null;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static bi m951(String str) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) SoomlaNetworkBridge.urlOpenConnection(new URL(str));
            httpURLConnection.setRequestMethod(m952(142, 3, (char) 50857).intern());
            String strM956 = m956(httpURLConnection);
            int iHttpUrlConnectionGetResponseCode = SoomlaNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection);
            String strHttpUrlConnectionGetResponseMessage = SoomlaNetworkBridge.httpUrlConnectionGetResponseMessage(httpURLConnection);
            switch (iHttpUrlConnectionGetResponseCode >= 400 ? (char) 1 : (char) 0) {
                case 0:
                    break;
                default:
                    int i = f1307 + 65;
                    f1308 = i % 128;
                    switch (i % 2 != 0 ? 'Z' : ';') {
                        case 'Z':
                            SoomlaNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                            Object obj = null;
                            super.hashCode();
                            break;
                        default:
                            SoomlaNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                            break;
                    }
                    int i2 = f1307 + 77;
                    f1308 = i2 % 128;
                    if (i2 % 2 != 0) {
                    }
                    break;
            }
            return new bi(strM956, iHttpUrlConnectionGetResponseCode, strHttpUrlConnectionGetResponseMessage);
        } catch (Exception e) {
            LogUtils.LogError(m952(0, 15, (char) 30953).intern(), new StringBuilder().append(m952(43, 27, (char) 45079).intern()).append(e.getLocalizedMessage()).toString(), e);
            return null;
        }
    }

    /* JADX WARN: Switch 'out' block B:5:0x0010 for B:7:0x0014 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static String m952(int i, int i2, char c) {
        int i3 = f1308 + 123;
        f1307 = i3 % 128;
        if (i3 % 2 == 0) {
        }
        char[] cArr = new char[i2];
        int i4 = 0;
        while (true) {
            switch (i4 < i2 ? (char) 21 : 'W') {
                case 'W':
                    break;
                default:
                    int i5 = f1308 + 15;
                    f1307 = i5 % 128;
                    if (i5 % 2 == 0) {
                    }
                    cArr[i4] = (char) ((((long) f1309[i + i4]) ^ (((long) i4) * f1306)) ^ ((long) c));
                    int i6 = i4 + 1;
                    int i7 = f1307 + 13;
                    f1308 = i7 % 128;
                    if (i7 % 2 != 0) {
                    }
                    i4 = i6;
                    break;
            }
            return new String(cArr);
        }
    }
}
