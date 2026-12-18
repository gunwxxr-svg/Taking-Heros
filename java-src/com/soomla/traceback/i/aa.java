package com.soomla.traceback.i;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.SafeRunnable;
import java.lang.reflect.Field;
import java.util.Map;
import net.singular.sdk.AttributionDataHandler;
import net.singular.sdk.Singular;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class aa implements ad {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static int f687;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static char f688;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static int f689;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private boolean f690 = false;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private boolean f692 = false;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private int f691 = 0;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/aa;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/aa;-><clinit>()V");
            safedk_aa_clinit_630a332e0d2fc31775e489165a367cc8();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/aa;-><clinit>()V");
        }
    }

    static void safedk_aa_clinit_630a332e0d2fc31775e489165a367cc8() {
        f689 = 0;
        f687 = 1;
        f688 = (char) 32606;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ int m576(aa aaVar) {
        int i = f689 + 113;
        f687 = i % 128;
        if (i % 2 == 0) {
        }
        int i2 = aaVar.f691;
        int i3 = f689 + 105;
        f687 = i3 % 128;
        switch (i3 % 2 == 0 ? '9' : ':') {
            case '9':
                Object[] objArr = null;
                int length = objArr.length;
            default:
                return i2;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ boolean m580(aa aaVar) {
        int i = f689 + 39;
        f687 = i % 128;
        if (i % 2 == 0) {
        }
        boolean z = aaVar.f692;
        int i2 = f689 + 51;
        f687 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
            default:
                int i3 = 69 / 0;
            case 0:
                return z;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ int m581(aa aaVar) {
        int i = f689 + 27;
        f687 = i % 128;
        if (i % 2 == 0) {
        }
        int i2 = aaVar.f691;
        aaVar.f691 = i2 + 1;
        int i3 = f689 + 23;
        f687 = i3 % 128;
        switch (i3 % 2 == 0 ? (char) 0 : (char) 1) {
            default:
                Object obj = null;
                super.hashCode();
            case 1:
                return i2;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ boolean m582(aa aaVar) {
        int i = f689 + 57;
        f687 = i % 128;
        if (i % 2 == 0) {
        }
        boolean z = aaVar.f690;
        int i2 = f689 + 69;
        f687 = i2 % 128;
        switch (i2 % 2 == 0 ? '\"' : '\\') {
            default:
                int i3 = 75 / 0;
            case '\\':
                return z;
        }
    }

    @Override // com.soomla.traceback.i.ad
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final void mo583(Context context, final v vVar) {
        new Handler(Looper.getMainLooper()).post(new SafeRunnable() { // from class: com.soomla.traceback.i.aa.5
            @Override // com.soomla.traceback.i.w
            public final void safeRun() {
                aa.m578(aa.this, vVar);
                final aa aaVar = aa.this;
                final v vVar2 = vVar;
                new Handler(Looper.getMainLooper()).postDelayed(new SafeRunnable() { // from class: com.soomla.traceback.i.aa.3
                    @Override // com.soomla.traceback.i.w
                    public final void safeRun() {
                        if (aa.m580(aa.this) && !aa.m582(aa.this)) {
                            try {
                                aa.m581(aa.this);
                                aa.m578(aa.this, vVar2);
                            } catch (Exception e) {
                                if ((e instanceof RuntimeException) && aa.m576(aa.this) < 20) {
                                    new Handler().postDelayed(this, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                                }
                            }
                        }
                    }
                }, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
            }
        });
        int i = f687 + 37;
        f689 = i % 128;
        if (i % 2 != 0) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0031 A[Catch: Throwable -> 0x0067, TRY_LEAVE, TryCatch #0 {Throwable -> 0x0067, blocks: (B:6:0x0012, B:8:0x0031, B:13:0x0047), top: B:18:0x000f }] */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m578(aa aaVar, final v vVar) {
        int i = f689 + 83;
        f687 = i % 128;
        try {
            switch (i % 2 == 0 ? (char) 0 : (char) 1) {
                case 1:
                    Field fieldM1083 = bt.m1083(Singular.class, Boolean.TYPE);
                    fieldM1083.setAccessible(true);
                    boolean zBooleanValue = ((Boolean) fieldM1083.get(fieldM1083.getName())).booleanValue();
                    aaVar.f692 = true;
                    if (zBooleanValue) {
                        Singular.getAttributionData(new AttributionDataHandler() { // from class: com.soomla.traceback.i.aa.4

                            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                            private static int f695;

                            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
                            private static int f696;

                            /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                            private static char[] f697;

                            /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                            private static boolean f698;

                            /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                            private static int f699;

                            /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
                            private static boolean f700;

                            static {
                                Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/aa$4;-><clinit>()V");
                                if (DexBridge.isSDKEnabled("com.soomla")) {
                                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                    startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/aa$4;-><clinit>()V");
                                    safedk_aa$4_clinit_d8ddb04b435df97369cffe57d2b3018c();
                                    startTimeStats.stopMeasure("Lcom/soomla/traceback/i/aa$4;-><clinit>()V");
                                }
                            }

                            static void safedk_aa$4_clinit_d8ddb04b435df97369cffe57d2b3018c() {
                                f695 = 0;
                                f696 = 1;
                                f697 = new char[]{224, 220, 218, 217, 206, 173, 246, 251, 244, 258, 249, 238, 255, 208, 252, 242, 240, 257, 210, 239, 209, 213, 241};
                                f700 = true;
                                f698 = true;
                                f699 = 141;
                            }

                            public final void handle(JSONObject jSONObject) {
                                int i2 = f696 + 77;
                                f695 = i2 % 128;
                                try {
                                    switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
                                        case 0:
                                            aa.m579(aa.this, br.m1013(jSONObject), vVar);
                                            Object[] objArr = null;
                                            int length = objArr.length;
                                            break;
                                        default:
                                            aa.m579(aa.this, br.m1013(jSONObject), vVar);
                                            break;
                                    }
                                } catch (Throwable th) {
                                    bo.m976(m584(null, "\u008d\u008f\u0092\u0091\u0090\u0088\u0088\u008f\u008e\u008d\u008c\u008b\u008a\u0089\u0088\u0087\u0081\u0086\u0085\u0084\u0083\u0082\u0082\u0081", null, 127).intern(), m584(null, "\u008d\u0090\u008b\u0097\u0088\u008c\u0096\u008c\u0092\u008c\u0095\u0088\u008f\u0087\u0092\u008a\u0094\u0087\u008d\u0092\u0092\u0085\u0086\u0088\u0087\u0086\u008d\u008f\u008d\u008d\u0093", null, 127).intern(), th, false);
                                }
                            }

                            /* JADX WARN: Switch 'out' block B:26:0x005a for B:28:0x005d already processed. Defaulting to fallback option. */
                            /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                            private static String m584(int[] iArr, String str, String str2, int i2) {
                                char[] charArray;
                                int i3;
                                int i4 = 0;
                                if (str2 != null) {
                                    int i5 = f695 + 59;
                                    f696 = i5 % 128;
                                    if (i5 % 2 == 0) {
                                    }
                                    charArray = str2.toCharArray();
                                } else {
                                    charArray = str2;
                                }
                                char[] cArr = charArray;
                                byte[] bytes = str != null ? str.getBytes("ISO-8859-1") : str;
                                char[] cArr2 = f697;
                                int i6 = f699;
                                switch (f700 ? '1' : 'V') {
                                    case 'V':
                                        switch (f698 ? (char) 21 : (char) 7) {
                                            case 21:
                                                int length = cArr.length;
                                                char[] cArr3 = new char[length];
                                                int i7 = f696 + 9;
                                                f695 = i7 % 128;
                                                if (i7 % 2 != 0) {
                                                }
                                                while (true) {
                                                    switch (i4 < length ? '\n' : 'Y') {
                                                        case '\n':
                                                            cArr3[i4] = (char) (cArr2[cArr[(length - 1) - i4] - i2] - i6);
                                                            i4++;
                                                            break;
                                                        default:
                                                            return new String(cArr3);
                                                    }
                                                }
                                                break;
                                            default:
                                                int length2 = iArr.length;
                                                char[] cArr4 = new char[length2];
                                                int i8 = 0;
                                                while (true) {
                                                    switch (i8 < length2 ? (char) 0 : (char) 1) {
                                                        case 1:
                                                            break;
                                                        default:
                                                            int i9 = f696 + 49;
                                                            f695 = i9 % 128;
                                                            switch (i9 % 2 != 0 ? (char) 0 : (char) 1) {
                                                                case 0:
                                                                    cArr4[i8] = (char) (cArr2[iArr[(length2 + 0) >> i8] >>> i2] * i6);
                                                                    i3 = i8 + 39;
                                                                    break;
                                                                default:
                                                                    cArr4[i8] = (char) (cArr2[iArr[(length2 - 1) - i8] - i2] - i6);
                                                                    i3 = i8 + 1;
                                                                    break;
                                                            }
                                                            i8 = i3;
                                                            break;
                                                    }
                                                    return new String(cArr4);
                                                }
                                        }
                                        break;
                                    default:
                                        int length3 = bytes.length;
                                        char[] cArr5 = new char[length3];
                                        while (i4 < length3) {
                                            cArr5[i4] = (char) (cArr2[bytes[(length3 - 1) - i4] + i2] - i6);
                                            i4++;
                                        }
                                        return new String(cArr5);
                                }
                            }
                        });
                    }
                    break;
                default:
                    Field fieldM1084 = bt.m1083(Singular.class, Boolean.TYPE);
                    fieldM1084.setAccessible(false);
                    boolean zBooleanValue2 = ((Boolean) fieldM1084.get(fieldM1084.getName())).booleanValue();
                    aaVar.f692 = false;
                    if (zBooleanValue2) {
                        Singular.getAttributionData(new AttributionDataHandler() { // from class: com.soomla.traceback.i.aa.4

                            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                            private static int f695;

                            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
                            private static int f696;

                            /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                            private static char[] f697;

                            /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                            private static boolean f698;

                            /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                            private static int f699;

                            /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
                            private static boolean f700;

                            static {
                                Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/aa$4;-><clinit>()V");
                                if (DexBridge.isSDKEnabled("com.soomla")) {
                                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                    startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/aa$4;-><clinit>()V");
                                    safedk_aa$4_clinit_d8ddb04b435df97369cffe57d2b3018c();
                                    startTimeStats.stopMeasure("Lcom/soomla/traceback/i/aa$4;-><clinit>()V");
                                }
                            }

                            static void safedk_aa$4_clinit_d8ddb04b435df97369cffe57d2b3018c() {
                                f695 = 0;
                                f696 = 1;
                                f697 = new char[]{224, 220, 218, 217, 206, 173, 246, 251, 244, 258, 249, 238, 255, 208, 252, 242, 240, 257, 210, 239, 209, 213, 241};
                                f700 = true;
                                f698 = true;
                                f699 = 141;
                            }

                            public final void handle(JSONObject jSONObject) {
                                int i2 = f696 + 77;
                                f695 = i2 % 128;
                                try {
                                    switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
                                        case 0:
                                            aa.m579(aa.this, br.m1013(jSONObject), vVar);
                                            Object[] objArr = null;
                                            int length = objArr.length;
                                            break;
                                        default:
                                            aa.m579(aa.this, br.m1013(jSONObject), vVar);
                                            break;
                                    }
                                } catch (Throwable th) {
                                    bo.m976(m584(null, "\u008d\u008f\u0092\u0091\u0090\u0088\u0088\u008f\u008e\u008d\u008c\u008b\u008a\u0089\u0088\u0087\u0081\u0086\u0085\u0084\u0083\u0082\u0082\u0081", null, 127).intern(), m584(null, "\u008d\u0090\u008b\u0097\u0088\u008c\u0096\u008c\u0092\u008c\u0095\u0088\u008f\u0087\u0092\u008a\u0094\u0087\u008d\u0092\u0092\u0085\u0086\u0088\u0087\u0086\u008d\u008f\u008d\u008d\u0093", null, 127).intern(), th, false);
                                }
                            }

                            /* JADX WARN: Switch 'out' block B:26:0x005a for B:28:0x005d already processed. Defaulting to fallback option. */
                            /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                            private static String m584(int[] iArr, String str, String str2, int i2) {
                                char[] charArray;
                                int i3;
                                int i4 = 0;
                                if (str2 != null) {
                                    int i5 = f695 + 59;
                                    f696 = i5 % 128;
                                    if (i5 % 2 == 0) {
                                    }
                                    charArray = str2.toCharArray();
                                } else {
                                    charArray = str2;
                                }
                                char[] cArr = charArray;
                                byte[] bytes = str != null ? str.getBytes("ISO-8859-1") : str;
                                char[] cArr2 = f697;
                                int i6 = f699;
                                switch (f700 ? '1' : 'V') {
                                    case 'V':
                                        switch (f698 ? (char) 21 : (char) 7) {
                                            case 21:
                                                int length = cArr.length;
                                                char[] cArr3 = new char[length];
                                                int i7 = f696 + 9;
                                                f695 = i7 % 128;
                                                if (i7 % 2 != 0) {
                                                }
                                                while (true) {
                                                    switch (i4 < length ? '\n' : 'Y') {
                                                        case '\n':
                                                            cArr3[i4] = (char) (cArr2[cArr[(length - 1) - i4] - i2] - i6);
                                                            i4++;
                                                            break;
                                                        default:
                                                            return new String(cArr3);
                                                    }
                                                }
                                                break;
                                            default:
                                                int length2 = iArr.length;
                                                char[] cArr4 = new char[length2];
                                                int i8 = 0;
                                                while (true) {
                                                    switch (i8 < length2 ? (char) 0 : (char) 1) {
                                                        case 1:
                                                            break;
                                                        default:
                                                            int i9 = f696 + 49;
                                                            f695 = i9 % 128;
                                                            switch (i9 % 2 != 0 ? (char) 0 : (char) 1) {
                                                                case 0:
                                                                    cArr4[i8] = (char) (cArr2[iArr[(length2 + 0) >> i8] >>> i2] * i6);
                                                                    i3 = i8 + 39;
                                                                    break;
                                                                default:
                                                                    cArr4[i8] = (char) (cArr2[iArr[(length2 - 1) - i8] - i2] - i6);
                                                                    i3 = i8 + 1;
                                                                    break;
                                                            }
                                                            i8 = i3;
                                                            break;
                                                    }
                                                    return new String(cArr4);
                                                }
                                        }
                                        break;
                                    default:
                                        int length3 = bytes.length;
                                        char[] cArr5 = new char[length3];
                                        while (i4 < length3) {
                                            cArr5[i4] = (char) (cArr2[bytes[(length3 - 1) - i4] + i2] - i6);
                                            i4++;
                                        }
                                        return new String(cArr5);
                                }
                            }
                        });
                    }
                    break;
            }
            int i2 = f689 + 95;
            f687 = i2 % 128;
            if (i2 % 2 == 0) {
            }
        } catch (Throwable th) {
            bo.m980(m577((char) 0, "\u0000\u0000\u0000\u0000", "回뽉桢뻌鹴猿᰼ढ़瞯䀁婆\uf70cﰹ㬋㓋䓣泯欃\uf754ㅈ줯핐⇸灕", 0, "迶낭┮퐯").intern(), m577((char) 3820, "\u0000\u0000\u0000\u0000", "嫿䁤읾뽩䚎ᆒ酔䠜鉥ﶮ牼欤ꇐᬈ⁊፝\ue211ﷅ䒿㊣鵳뙤뺵Ⓤ䐙ܭ\udfb6", -1876427805, "\ue3e0⟻\uec90\uf50e").intern(), m577((char) 0, "\u0000\u0000\u0000\u0000", "ੳ⾻흒ὗ\ue375풦\ufde1棩", 0, "Შプ弦蒄").intern(), th, null);
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m579(aa aaVar, Map map, v vVar) {
        int i = f687 + 33;
        f689 = i % 128;
        if (i % 2 != 0) {
        }
        vVar.m1325(m577((char) 62953, "\u0000\u0000\u0000\u0000", "刀瓹", 0, "蚚顈\ue934ﯵ").intern(), (Map<String, String>) map);
        aaVar.f690 = true;
        int i2 = f687 + 11;
        f689 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                break;
            default:
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:36:0x00af  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:6:0x0012  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x0040. Please report as an issue. */
    /* JADX WARN: Switch 'out' block B:21:0x006e for B:23:0x0071 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static String m577(char c, String str, String str2, int i, String str3) {
        String charArray;
        char[] charArray2;
        int i2;
        char c2;
        int i3 = f687 + 115;
        f689 = i3 % 128;
        if (i3 % 2 == 0) {
            switch (str3 != null ? (char) 23 : 'E') {
                case 'E':
                    charArray = str3;
                    break;
                default:
                    i2 = f689 + 3;
                    f687 = i2 % 128;
                    if (i2 % 2 == 0) {
                        c2 = 31;
                    } else {
                        c2 = 'H';
                    }
                    switch (c2) {
                        case 31:
                            int i4 = 98 / 0;
                            charArray = str3.toCharArray();
                            break;
                        default:
                            charArray = str3.toCharArray();
                            break;
                    }
                    break;
            }
        } else {
            int i5 = 9 / 0;
            if (str3 != null) {
                i2 = f689 + 3;
                f687 = i2 % 128;
                if (i2 % 2 == 0) {
                    c2 = 31;
                } else {
                    c2 = 'H';
                }
                switch (c2) {
                    case 31:
                        int i6 = 98 / 0;
                        charArray = str3.toCharArray();
                        break;
                    default:
                        charArray = str3.toCharArray();
                        break;
                }
            } else {
                charArray = str3;
            }
        }
        char[] cArr = (char[]) charArray;
        if (str2 != null) {
            charArray2 = str2.toCharArray();
            int i7 = f687 + 95;
            f689 = i7 % 128;
            switch (i7 % 2 != 0 ? 'J' : '?') {
            }
        } else {
            charArray2 = str2;
        }
        char[] cArr2 = charArray2;
        char[] charArray3 = str != null ? str.toCharArray() : str;
        char[] cArr3 = (char[]) cArr.clone();
        char[] cArr4 = (char[]) charArray3.clone();
        cArr3[0] = (char) (cArr3[0] ^ c);
        cArr4[2] = (char) (cArr4[2] + ((char) i));
        int length = cArr2.length;
        char[] cArr5 = new char[length];
        int i8 = 0;
        while (true) {
            switch (i8 < length ? (char) 1 : (char) 0) {
                case 1:
                    int i9 = f689 + 91;
                    f687 = i9 % 128;
                    if (i9 % 2 == 0) {
                    }
                    a.m575(cArr3, cArr4, i8);
                    cArr5[i8] = (char) (((long) (cArr2[i8] ^ cArr3[(i8 + 3) % 4])) ^ ((long) f688));
                    i8++;
                    break;
            }
            return new String(cArr5);
        }
    }
}
