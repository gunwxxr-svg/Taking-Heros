package com.soomla.traceback.i;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.webkit.ConsoleMessage;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SoomlaNetworkBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.JsCallback;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.SafeRunnable;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class az {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static long f1091;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static int f1092;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static char[] f1093;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private static int f1094;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private String f1095;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private WebView f1096;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private HashMap<String, JsCallback> f1097 = new HashMap<>();

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private Handler f1098;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/az;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/az;-><clinit>()V");
            safedk_az_clinit_527d5110158ae8195682486dbc68e177();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/az;-><clinit>()V");
        }
    }

    static void safedk_az_clinit_527d5110158ae8195682486dbc68e177() {
        f1092 = 0;
        f1094 = 1;
        f1091 = -1852218773714566136L;
        f1093 = new char[]{':', 1064, 'u', 1148, 2166, 3125, 4120, 't', 1130, 2138, 3179, 4197, 5214, 6225, 7252, 8245, 9257, 10276, 11319, 12306, 4163, 5192, 6237, 7247, 'v', 1072, 2160, 3190, 12291, 13316, 14361, 39537, 40789, 39773, 53577, '\\', 1071, '<', 1063, '<', 1108, 2111, 21795, '%', 1082, 2085, 't', 1146, 2153, 3171, 4101, 5211, 6174, 7242, 8229, 9276, 10277, 11306, 12302, 13370, 14357, 15371, 16629, 17636, 18660, 19660, 20687, 21730, 22737, 23758, 24737, 25824, 26866, 27901, 28819, 29898, 30940, 31922, 33107, 34119, 35166, 36150, 37203, 38236, 39234, 40273, 41262, 42287, 43321, 44350, 45337, 46400, 47381, 48398, 49633, 50660, 51640, 52671, 53716, 54746, 55753, 56771, 57829, 58811, 59821, 60859, 61825, 62876, 63891, 64912, 552, 1645, 2617, 3683, 4610, 5645, 6723, 7706, 8811, 9773, 10797, 11903, 12873, 13889, 14937, 15877, 17123, 18153, 19172, 20219, 21192, 22144, 23253, 24209, 25275, 26349, 27299, 28406, 29330, 30349, 31364, 32397, 33650, 34662, 35650, 36733, 37715, 38749, 39772, 40780, 41748, 42791, 43802, 44857, 45846, 46857, 47960, 48986, 50085, 51195, 52146, 53172, 54146, 55181, 56259, 57242, 58347, 59309, 60409, 61411, 62365, 63443, 31109, 32155, 29099, 30106, 27028, 28079, 24992, 26021, 22980, 24024, 20949, 21958, 18915, 19932, 16889, 17898, 14612, 15625, 12565, 13568, 10558, 11575};
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ WebView m881(az azVar) {
        int i = f1092 + 5;
        f1094 = i % 128;
        if (i % 2 == 0) {
        }
        WebView webView = azVar.f1096;
        int i2 = f1092 + 3;
        f1094 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return webView;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ String m883(az azVar) {
        int i = f1094 + 3;
        f1092 = i % 128;
        if (i % 2 != 0) {
        }
        String str = azVar.f1095;
        int i2 = f1094 + 35;
        f1092 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return str;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ HashMap m884(az azVar) {
        HashMap<String, JsCallback> map;
        int i = f1094 + 49;
        f1092 = i % 128;
        switch (i % 2 != 0 ? '\f' : 'Y') {
            case '\f':
                map = azVar.f1097;
                Object[] objArr = null;
                int length = objArr.length;
                break;
            default:
                map = azVar.f1097;
                break;
        }
        int i2 = f1094 + 91;
        f1092 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return map;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ WebView m885(az azVar, Context context) {
        int i = f1094 + 107;
        f1092 = i % 128;
        if (i % 2 != 0) {
        }
        WebView webViewM880 = azVar.m880(context);
        int i2 = f1092 + 41;
        f1094 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return webViewM880;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ WebView m886(az azVar, WebView webView) {
        int i = f1092 + 1;
        f1094 = i % 128;
        switch (i % 2 == 0 ? '%' : '-') {
            case '%':
                azVar.f1096 = webView;
                Object obj = null;
                super.hashCode();
                return webView;
            default:
                azVar.f1096 = webView;
                return webView;
        }
    }

    public az(final Context context) {
        synchronized (this) {
            this.f1098 = new Handler(Looper.getMainLooper());
            this.f1098.post(new SafeRunnable() { // from class: com.soomla.traceback.i.az.2
                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    az.m886(az.this, az.m885(az.this, context));
                }
            });
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private WebView m880(Context context) {
        Object obj = null;
        try {
            WebView webView = new WebView(context);
            webView.setWillNotDraw(true);
            WebSettings settings = webView.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setDefaultTextEncodingName(m887(2, 5, (char) 0).intern());
            webView.setWebChromeClient(new WebChromeClient() { // from class: com.soomla.traceback.i.az.1

                /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                private static int f1099;

                /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                private static int f1100;

                /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                private static char f1101;

                static {
                    Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/az$1;-><clinit>()V");
                    if (DexBridge.isSDKEnabled("com.soomla")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/az$1;-><clinit>()V");
                        safedk_az$1_clinit_00e102df4829ae76ad5be9c2081df2cb();
                        startTimeStats.stopMeasure("Lcom/soomla/traceback/i/az$1;-><clinit>()V");
                    }
                }

                static void safedk_az$1_clinit_00e102df4829ae76ad5be9c2081df2cb() {
                    f1100 = 0;
                    f1099 = 1;
                    f1101 = (char) 40342;
                }

                @Override // android.webkit.WebChromeClient
                public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                    m892(new StringBuilder().append(consoleMessage.messageLevel()).append(m893((char) 28945, "\u0000\u0000\u0000\u0000", "쩦", -1326418534, "髸\uf075ᆰ籱").intern()).toString(), consoleMessage.sourceId(), consoleMessage.lineNumber(), consoleMessage.message());
                    boolean zOnConsoleMessage = super.onConsoleMessage(consoleMessage);
                    int i = f1100 + 63;
                    f1099 = i % 128;
                    switch (i % 2 == 0 ? (char) 0 : (char) 1) {
                        case 0:
                            Object obj2 = null;
                            super.hashCode();
                        default:
                            return zOnConsoleMessage;
                    }
                }

                @Override // android.webkit.WebChromeClient
                public final void onConsoleMessage(String str, int i, String str2) {
                    int i2 = f1099 + 81;
                    f1100 = i2 % 128;
                    if (i2 % 2 != 0) {
                    }
                    m892("", str, i, str2);
                    super.onConsoleMessage(str, i, str2);
                    int i3 = f1099 + 23;
                    f1100 = i3 % 128;
                    switch (i3 % 2 != 0 ? (char) 0 : (char) 1) {
                        case 0:
                            Object[] objArr = null;
                            int length = objArr.length;
                            break;
                    }
                }

                /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                private static void m892(String str, String str2, int i, String str3) {
                    LogUtils.LogDebug(m893((char) 59353, "\u0000\u0000\u0000\u0000", "\uec4dЙ鸬짣\u2fd9椚鹨讟짝Ң㇞⓾䉟䘏风ઈ䯭烄", 0, "ꇅ遭\ud9d6෧").intern(), new StringBuilder().append(str).append(str3).append(m893((char) 59561, "\u0000\u0000\u0000\u0000", "菊", 186628515, "ꌣᾹꤋꯨ").intern()).append(i).append(m893((char) 62599, "\u0000\u0000\u0000\u0000", "똾", -1660910419, "괿\u0084螝쯴").intern()).append(str2).toString());
                    int i2 = f1099 + 117;
                    f1100 = i2 % 128;
                    if (i2 % 2 != 0) {
                    }
                }

                /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                private static String m893(char c, String str, String str2, int i, String str3) {
                    char[] charArray;
                    char[] charArray2;
                    char[] charArray3;
                    int i2 = f1100 + 39;
                    f1099 = i2 % 128;
                    if (i2 % 2 == 0) {
                    }
                    switch (str3 != null ? (char) 11 : 'O') {
                        case 'O':
                            charArray = str3;
                            break;
                        default:
                            charArray = str3.toCharArray();
                            break;
                    }
                    char[] cArr = charArray;
                    switch (str2 != null ? '\b' : '`') {
                        case '`':
                            charArray2 = str2;
                            break;
                        default:
                            charArray2 = str2.toCharArray();
                            break;
                    }
                    char[] cArr2 = charArray2;
                    if (str != null) {
                        int i3 = f1099 + 93;
                        f1100 = i3 % 128;
                        if (i3 % 2 != 0) {
                        }
                        charArray3 = str.toCharArray();
                    } else {
                        charArray3 = str;
                    }
                    char[] cArr3 = (char[]) cArr.clone();
                    char[] cArr4 = (char[]) charArray3.clone();
                    cArr3[0] = (char) (cArr3[0] ^ c);
                    cArr4[2] = (char) (cArr4[2] + ((char) i));
                    int length = cArr2.length;
                    char[] cArr5 = new char[length];
                    int i4 = f1099 + 105;
                    f1100 = i4 % 128;
                    if (i4 % 2 != 0) {
                    }
                    for (int i5 = 0; i5 < length; i5++) {
                        com.soomla.traceback.i.a.m575(cArr3, cArr4, i5);
                        cArr5[i5] = (char) (((long) (cArr2[i5] ^ cArr3[(i5 + 3) % 4])) ^ ((long) f1101));
                    }
                    return new String(cArr5);
                }
            });
            webView.addJavascriptInterface(new Object() { // from class: com.soomla.traceback.i.az.4
                @JavascriptInterface
                public final void returnResultToJava(final String str, final String str2) {
                    az.this.m889(new SafeRunnable() { // from class: com.soomla.traceback.i.az.4.1

                        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                        private static boolean f1106;

                        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
                        private static boolean f1107;

                        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                        private static char[] f1108;

                        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                        private static int f1109;

                        /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
                        private static int f1110;

                        /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
                        private static int f1111;

                        static {
                            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/az$4$1;-><clinit>()V");
                            if (DexBridge.isSDKEnabled("com.soomla")) {
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/az$4$1;-><clinit>()V");
                                safedk_az$4$1_clinit_e939a633d2043b13a5c2d008858ba40c();
                                startTimeStats.stopMeasure("Lcom/soomla/traceback/i/az$4$1;-><clinit>()V");
                            }
                        }

                        static void safedk_az$4$1_clinit_e939a633d2043b13a5c2d008858ba40c() {
                            f1110 = 0;
                            f1111 = 1;
                            f1108 = new char[]{284, 266, 242, 283, 237, 286, 265, 276, 285, 279, 282, 288, 267, 269, 280, 273, 278};
                            f1107 = true;
                            f1106 = true;
                            f1109 = 168;
                        }

                        @Override // com.soomla.traceback.i.w
                        public final void safeRun() {
                            JsCallback jsCallback = (JsCallback) az.m884(az.this).remove(str);
                            if (jsCallback != null) {
                                int i = f1111 + 79;
                                f1110 = i % 128;
                                if (i % 2 != 0) {
                                }
                                switch (str2 != null ? ' ' : '`') {
                                    case '`':
                                        break;
                                    default:
                                        int i2 = f1110 + 67;
                                        f1111 = i2 % 128;
                                        if (i2 % 2 == 0) {
                                        }
                                        switch (str2.startsWith(m894(null, "\u0091\u008a\u0090\u0081\u008f\u008e\u008d\u008c\u0085\u008b\u008a\u0081\u0087\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081", null, 127).intern()) ? '\'' : ':') {
                                            case ':':
                                                break;
                                            default:
                                                int i3 = f1111 + 89;
                                                f1110 = i3 % 128;
                                                switch (i3 % 2 != 0 ? (char) 0 : (char) 1) {
                                                    case 0:
                                                        jsCallback.onError(str2.substring(m894(null, "\u0091\u008a\u0090\u0081\u008f\u008e\u008d\u008c\u0085\u008b\u008a\u0081\u0087\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081", null, 112).intern().length()));
                                                        break;
                                                    default:
                                                        jsCallback.onError(str2.substring(m894(null, "\u0091\u008a\u0090\u0081\u008f\u008e\u008d\u008c\u0085\u008b\u008a\u0081\u0087\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081", null, 127).intern().length()));
                                                        break;
                                                }
                                                break;
                                        }
                                        return;
                                }
                                jsCallback.onResult(str2);
                            }
                        }

                        /* JADX WARN: Failed to find 'out' block for switch in B:10:0x002d. Please report as an issue. */
                        /* JADX WARN: Failed to find 'out' block for switch in B:21:0x0057. Please report as an issue. */
                        /* JADX WARN: Switch 'out' block B:36:0x008e for B:38:0x0092 already processed. Defaulting to fallback option. */
                        /* JADX WARN: Switch 'out' block B:41:0x009f for B:43:0x00a2 already processed. Defaulting to fallback option. */
                        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                        private static String m894(int[] iArr, String str3, String str4, int i) throws UnsupportedEncodingException {
                            char[] charArray;
                            byte[] bytes;
                            int i2 = 0;
                            int i3 = f1111 + 11;
                            f1110 = i3 % 128;
                            if (i3 % 2 != 0) {
                            }
                            if (str4 != null) {
                                int i4 = f1111 + 121;
                                f1110 = i4 % 128;
                                if (i4 % 2 != 0) {
                                }
                                charArray = str4.toCharArray();
                                int i5 = f1110 + 5;
                                f1111 = i5 % 128;
                                switch (i5 % 2 == 0 ? (char) 1 : (char) 0) {
                                }
                            } else {
                                charArray = str4;
                            }
                            char[] cArr = charArray;
                            if (str3 != null) {
                                int i6 = f1111 + 77;
                                f1110 = i6 % 128;
                                switch (i6 % 2 != 0 ? (char) 1 : (char) 0) {
                                    case 1:
                                        bytes = str3.getBytes("ISO-8859-1");
                                        Object obj2 = null;
                                        super.hashCode();
                                        break;
                                    default:
                                        bytes = str3.getBytes("ISO-8859-1");
                                        break;
                                }
                                int i7 = f1111 + 55;
                                f1110 = i7 % 128;
                                switch (i7 % 2 != 0 ? (char) 1 : (char) 0) {
                                }
                            } else {
                                bytes = str3;
                            }
                            byte[] bArr = bytes;
                            char[] cArr2 = f1108;
                            int i8 = f1109;
                            if (f1107) {
                                int length = bArr.length;
                                char[] cArr3 = new char[length];
                                while (i2 < length) {
                                    cArr3[i2] = (char) (cArr2[bArr[(length - 1) - i2] + i] - i8);
                                    i2++;
                                }
                                return new String(cArr3);
                            }
                            switch (f1106 ? (char) 1 : (char) 0) {
                                case 1:
                                    int length2 = cArr.length;
                                    char[] cArr4 = new char[length2];
                                    int i9 = 0;
                                    while (true) {
                                        switch (i9 < length2 ? (char) 1 : (char) 0) {
                                            case 1:
                                                int i10 = f1110 + 33;
                                                f1111 = i10 % 128;
                                                if (i10 % 2 == 0) {
                                                }
                                                cArr4[i9] = (char) (cArr2[cArr[(length2 - 1) - i9] - i] - i8);
                                                i9++;
                                                break;
                                        }
                                        return new String(cArr4);
                                    }
                                default:
                                    int length3 = iArr.length;
                                    char[] cArr5 = new char[length3];
                                    while (true) {
                                        switch (i2 < length3 ? 'P' : (char) 17) {
                                            case 'P':
                                                int i11 = f1110 + 123;
                                                f1111 = i11 % 128;
                                                if (i11 % 2 == 0) {
                                                }
                                                cArr5[i2] = (char) (cArr2[iArr[(length3 - 1) - i2] - i] - i8);
                                                i2++;
                                                break;
                                        }
                                        return new String(cArr5);
                                    }
                            }
                        }
                    });
                }
            }, m887(7, 13, (char) 0).intern());
            SoomlaNetworkBridge.webviewLoadUrl(webView, m887(20, 11, (char) 4130).intern());
            int i = f1094 + 77;
            f1092 = i % 128;
            switch (i % 2 == 0 ? (char) 0 : (char) 1) {
                case 1:
                    super.hashCode();
                    return webView;
                default:
                    return webView;
            }
        } catch (Exception e) {
            this.f1095 = new StringBuilder().append(e.getClass().getName()).append(m887(0, 2, (char) 0).intern()).append(e.getLocalizedMessage()).toString();
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0022, code lost:
    
        if (r0 == r2) goto L8;
     */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void m889(java.lang.Runnable r5) {
        /*
            r4 = this;
            android.os.Handler r1 = r4.m882()
            if (r1 == 0) goto L3c
            int r0 = com.soomla.traceback.i.az.f1092
            int r0 = r0 + 91
            int r2 = r0 % 128
            com.soomla.traceback.i.az.f1094 = r2
            int r0 = r0 % 2
            if (r0 != 0) goto L3d
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            java.lang.Thread r2 = r2.getThread()
            r3 = 0
            super.hashCode()
            if (r0 != r2) goto L50
        L24:
            r5.run()
            int r0 = com.soomla.traceback.i.az.f1092
            int r0 = r0 + 61
            int r1 = r0 % 128
            com.soomla.traceback.i.az.f1094 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L56
            r0 = 1
        L34:
            switch(r0) {
                case 0: goto L54;
                default: goto L38;
            }
        L38:
            r0 = 86
            int r0 = r0 / 0
        L3c:
            return
        L3d:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            java.lang.Thread r2 = r2.getThread()
            if (r0 != r2) goto L58
            r0 = 78
        L4d:
            switch(r0) {
                case 78: goto L24;
                default: goto L50;
            }
        L50:
            r1.post(r5)
            goto L3c
        L54:
            goto L3c
        L56:
            r0 = 0
            goto L34
        L58:
            r0 = 39
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.az.m889(java.lang.Runnable):void");
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final void m891(JsCallback jsCallback, String str, Object... objArr) {
        m889(new AnonymousClass5(a.m898(str, objArr), jsCallback));
        int i = f1092 + 103;
        f1094 = i % 128;
        if (i % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: com.soomla.traceback.i.az$5, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    final class AnonymousClass5 extends SafeRunnable {

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private static int f1115;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private static int f1116;

        /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
        private static int f1117;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private /* synthetic */ JsCallback f1119;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private /* synthetic */ String f1120;

        static {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/az$5;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/az$5;-><clinit>()V");
                safedk_az$5_clinit_a1b38d7ac9a4331e865cd1b9c6964c75();
                startTimeStats.stopMeasure("Lcom/soomla/traceback/i/az$5;-><clinit>()V");
            }
        }

        static void safedk_az$5_clinit_a1b38d7ac9a4331e865cd1b9c6964c75() {
            f1115 = 0;
            f1117 = 1;
            f1116 = 191;
        }

        AnonymousClass5(String str, JsCallback jsCallback) {
            this.f1120 = str;
            this.f1119 = jsCallback;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0038, code lost:
        
            com.safedk.android.internal.partials.SoomlaNetworkBridge.webviewLoadUrl(com.soomla.traceback.i.az.m881(r8.f1118), new java.lang.StringBuilder().append(m895(11, true, "\r\t\u0002\u000b￼\f\ufffa\u000f\ufffa\u0003ￓ", 10, 294).intern()).append(com.soomla.traceback.i.az.m888(r0, r8.f1120)).toString());
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0069, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0083, code lost:
        
            if (com.soomla.traceback.i.az.m881(r8.f1118) == null) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0036, code lost:
        
            if (com.soomla.traceback.i.az.m881(r8.f1118) != null) goto L10;
         */
        /* JADX WARN: Failed to find 'out' block for switch in B:17:0x00c0. Please report as an issue. */
        @Override // com.soomla.traceback.i.w
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void safeRun() {
            /*
                Method dump skipped, instruction units count: 216
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.az.AnonymousClass5.safeRun():void");
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:12:0x0026. Please report as an issue. */
        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private static String m895(int i, boolean z, String str, int i2, int i3) {
            char[] charArray;
            char[] cArr;
            if (str != null) {
                int i4 = f1117 + 83;
                f1115 = i4 % 128;
                switch (i4 % 2 != 0 ? '[' : '6') {
                    case '[':
                        charArray = str.toCharArray();
                        Object obj = null;
                        super.hashCode();
                        break;
                    default:
                        charArray = str.toCharArray();
                        break;
                }
                int i5 = f1115 + 107;
                f1117 = i5 % 128;
                switch (i5 % 2 == 0 ? (char) 0 : (char) 1) {
                }
            } else {
                charArray = str;
            }
            char[] cArr2 = charArray;
            char[] cArr3 = new char[i];
            for (int i6 = 0; i6 < i; i6++) {
                cArr3[i6] = (char) (cArr2[i6] + i3);
                cArr3[i6] = (char) (cArr3[i6] - f1116);
            }
            if (i2 > 0) {
                char[] cArr4 = new char[i];
                System.arraycopy(cArr3, 0, cArr4, 0, i);
                System.arraycopy(cArr4, 0, cArr3, i - i2, i2);
                System.arraycopy(cArr4, i2, cArr3, 0, i - i2);
            }
            switch (z ? (char) 0 : (char) 1) {
                case 0:
                    cArr = new char[i];
                    for (int i7 = 0; i7 < i; i7++) {
                        cArr[i7] = cArr3[(i - i7) - 1];
                    }
                    break;
                default:
                    cArr = cArr3;
                    break;
            }
            return new String(cArr);
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private synchronized Handler m882() {
        Handler handler;
        int i = f1094 + 11;
        f1092 = i % 128;
        if (i % 2 != 0) {
        }
        handler = this.f1098;
        int i2 = f1094 + 47;
        f1092 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 24 : (char) 23) {
            default:
                Object[] objArr = null;
                int length = objArr.length;
            case 23:
                break;
        }
        throw th;
        return handler;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public final void m890() {
        Object[] objArr = null;
        if (this.f1096 != null) {
            int i = f1094 + 71;
            f1092 = i % 128;
            if (i % 2 != 0) {
            }
            this.f1096.removeJavascriptInterface(m887(7, 13, (char) 0).intern());
            SoomlaNetworkBridge.webviewLoadUrl(this.f1096, m887(20, 11, (char) 4130).intern());
            this.f1096.stopLoading();
            switch (Build.VERSION.SDK_INT < 19 ? '+' : '[') {
                case '+':
                    int i2 = f1094 + 19;
                    f1092 = i2 % 128;
                    switch (i2 % 2 == 0 ? 'I' : (char) 20) {
                        case 'I':
                            this.f1096.freeMemory();
                            break;
                        default:
                            this.f1096.freeMemory();
                            int length = objArr.length;
                            break;
                    }
                    break;
            }
            this.f1096.clearHistory();
            this.f1096.removeAllViews();
            this.f1096.destroyDrawingCache();
            this.f1096.destroy();
            this.f1096 = null;
        }
        int i3 = f1094 + 35;
        f1092 = i3 % 128;
        if (i3 % 2 != 0) {
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class a {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private static int f1121;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private static char[] f1122;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private static long f1123;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private static int f1124;

        static {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/az$a;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/az$a;-><clinit>()V");
                safedk_az$a_clinit_5b2b86a45c947c654e04a260db51c53e();
                startTimeStats.stopMeasure("Lcom/soomla/traceback/i/az$a;-><clinit>()V");
            }
        }

        static void safedk_az$a_clinit_5b2b86a45c947c654e04a260db51c53e() {
            f1124 = 0;
            f1121 = 1;
            f1123 = 433797626349011056L;
            f1122 = new char[]{',', 49232, 27552, 43910, 60237, 10992, 27190, 43420, '\\', '\\', 49196, 26771, 23448, 39830, '\n', 27849, 44171, '\r', '\\', 49154, 1717, 50882, 34308, 18405};
        }

        /* JADX WARN: Code duplicated, block: B:12:0x002d A[PHI: r0
          0x002d: PHI (r0v22 java.lang.Object) = (r0v11 java.lang.Object), (r0v23 java.lang.Object) binds: [B:21:0x005c, B:11:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Switch 'out' block B:3:0x000b for B:5:0x000f already processed. Defaulting to fallback option. */
        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        public static String m898(String str, Object... objArr) {
            Object obj;
            Object obj2;
            Object[] objArr2 = null;
            Object[] objArr3 = 0;
            StringBuilder sb = new StringBuilder();
            int length = objArr.length;
            int i = 0;
            while (true) {
                switch (i < length ? 'K' : (char) 17) {
                    case 17:
                        break;
                    default:
                        int i2 = f1121 + 49;
                        f1124 = i2 % 128;
                        switch (i2 % 2 != 0 ? (char) 0 : '7') {
                            case '7':
                                obj = objArr[i];
                                if (sb.length() > 0) {
                                    sb.append(m896(0, 2, (char) 0).intern());
                                    obj2 = obj;
                                } else {
                                    obj2 = obj;
                                }
                                break;
                            default:
                                obj = objArr[i];
                                int length2 = sb.length();
                                super.hashCode();
                                if (length2 <= 0) {
                                    obj2 = obj;
                                } else {
                                    sb.append(m896(0, 2, (char) 0).intern());
                                    obj2 = obj;
                                }
                                break;
                        }
                        if (obj2 != null) {
                            int i3 = f1124 + 123;
                            f1121 = i3 % 128;
                            switch (i3 % 2 == 0 ? (char) 1 : (char) 0) {
                                case 1:
                                    sb.append(m897(obj2));
                                    int length3 = objArr2.length;
                                    break;
                                default:
                                    sb.append(m897(obj2));
                                    break;
                            }
                        }
                        i++;
                        break;
                }
                return String.format(m896(2, 6, (char) 27525).intern(), str, sb);
            }
        }

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private static String m897(Object obj) {
            int i = f1124 + 67;
            f1121 = i % 128;
            if (i % 2 == 0) {
            }
            switch (obj instanceof String ? (char) 0 : (char) 1) {
                case 0:
                    int i2 = f1124 + 115;
                    f1121 = i2 % 128;
                    if (i2 % 2 == 0) {
                    }
                    return String.format(m896(20, 4, (char) 1687).intern(), ((String) obj).replace(m896(8, 1, (char) 0).intern(), m896(9, 2, (char) 0).intern()).replace(m896(11, 1, (char) 26801).intern(), m896(12, 2, (char) 23492).intern()).replace(m896(14, 1, (char) 0).intern(), m896(15, 2, (char) 27797).intern()).replace(m896(17, 1, (char) 0).intern(), m896(18, 2, (char) 0).intern()));
                default:
                    try {
                        Double.parseDouble(obj.toString());
                        String string = obj.toString();
                        int i3 = f1121 + 43;
                        f1124 = i3 % 128;
                        if (i3 % 2 != 0) {
                        }
                        return string;
                    } catch (NumberFormatException e) {
                        return "";
                    }
            }
        }

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private static String m896(int i, int i2, char c) {
            int i3 = f1121 + 19;
            f1124 = i3 % 128;
            if (i3 % 2 != 0) {
            }
            char[] cArr = new char[i2];
            int i4 = 0;
            while (true) {
                switch (i4 < i2 ? '!' : 'A') {
                    case '!':
                        cArr[i4] = (char) ((((long) f1122[i + i4]) ^ (((long) i4) * f1123)) ^ ((long) c));
                        i4++;
                        break;
                    default:
                        String str = new String(cArr);
                        int i5 = f1121 + 79;
                        f1124 = i5 % 128;
                        if (i5 % 2 != 0) {
                        }
                        return str;
                }
            }
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ String m888(String str, String str2) {
        int i = f1094 + 105;
        f1092 = i % 128;
        if (i % 2 != 0) {
        }
        String str3 = String.format(m887(46, 126, (char) 0).intern(), m887(7, 13, (char) 0).intern(), str, str2.replace(m887(31, 1, (char) 39469).intern(), m887(32, 2, (char) 40713).intern()).replace(m887(34, 1, (char) 53614).intern(), m887(35, 2, (char) 0).intern()).replace(m887(37, 2, (char) 0).intern(), m887(39, 3, (char) 0).intern()).replace(m887(42, 1, (char) 21766).intern(), m887(43, 3, (char) 0).intern()), m887(172, 22, (char) 31217).intern(), m887(7, 13, (char) 0).intern(), str, m887(172, 22, (char) 31217).intern());
        int i2 = f1092 + 85;
        f1094 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
            case 0:
                int i3 = 65 / 0;
            default:
                return str3;
        }
    }

    /* JADX WARN: Switch 'out' block B:5:0x0010 for B:7:0x0014 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static String m887(int i, int i2, char c) {
        char[] cArr = new char[i2];
        int i3 = f1094 + 101;
        f1092 = i3 % 128;
        if (i3 % 2 != 0) {
        }
        int i4 = 0;
        while (true) {
            switch (i4 < i2 ? '<' : ')') {
                case '<':
                    int i5 = f1094 + 107;
                    f1092 = i5 % 128;
                    if (i5 % 2 != 0) {
                    }
                    cArr[i4] = (char) ((((long) f1093[i + i4]) ^ (((long) i4) * f1091)) ^ ((long) c));
                    i4++;
                    break;
            }
            return new String(cArr);
        }
    }
}
