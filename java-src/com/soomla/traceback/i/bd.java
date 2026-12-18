package com.soomla.traceback.i;

import android.view.MotionEvent;
import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public final class bd implements View.OnTouchListener {

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static int f1245;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static char[] f1246;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static int f1247;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private View.OnTouchListener f1248;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private View.OnTouchListener f1249;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/bd;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/bd;-><clinit>()V");
            safedk_bd_clinit_f2b65e51e7a20319b97cee357d75e2b4();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/bd;-><clinit>()V");
        }
    }

    static void safedk_bd_clinit_f2b65e51e7a20319b97cee357d75e2b4() {
        f1247 = 0;
        f1245 = 1;
        f1246 = new char[]{'6', '|', 127, 127, 144, 138, 131, 134, 140, 145, 138, 135, 135, 137, 128, 'o', 'm', 'l', 'j', 'd', 'N', 'X', 'i', '4', 'e', 'l', 'r', 'a', 'a', 'n', 'G', 'I', 'k', 'i', 'i', 'l', 's', 'n', 'Z', 'W', 'k', 'p', 'F', 'G', 'k', 'D', 'I', 'p', 'p', 'r', 'k'};
    }

    public bd(View.OnTouchListener onTouchListener, View.OnTouchListener onTouchListener2) {
        this.f1249 = onTouchListener;
        this.f1248 = onTouchListener2;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        try {
            this.f1248.onTouch(view, motionEvent);
            int i = f1247 + 87;
            f1245 = i % 128;
            if (i % 2 == 0) {
            }
        } catch (Exception e) {
            bo.m976(m911(new int[]{0, 23, 30, 14}, false, "\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0000").intern(), m911(new int[]{23, 28, 0, 0}, true, "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001").intern(), e, false);
        }
        switch (this.f1249 != null ? '_' : '`') {
            case '_':
                int i2 = f1247 + 71;
                f1245 = i2 % 128;
                switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
                    case 1:
                        int i3 = 72 / 0;
                        return this.f1249.onTouch(view, motionEvent);
                    default:
                        return this.f1249.onTouch(view, motionEvent);
                }
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static String m911(int[] iArr, boolean z, String str) {
        char[] cArr;
        char c;
        char[] cArr2;
        int i = 0;
        int i2 = f1247 + 47;
        f1245 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        byte[] bytes = str != null ? str.getBytes("ISO-8859-1") : str;
        int i3 = iArr[0];
        int i4 = iArr[1];
        int i5 = iArr[2];
        int i6 = iArr[3];
        char[] cArr3 = new char[i4];
        System.arraycopy(f1246, i3, cArr3, 0, i4);
        if (bytes != null) {
            int i7 = f1245 + 67;
            f1247 = i7 % 128;
            if (i7 % 2 != 0) {
                c = 1;
                cArr2 = new char[i4];
            } else {
                c = 0;
                cArr2 = new char[i4];
            }
            while (true) {
                switch (i < i4 ? (char) 1 : (char) 0) {
                    case 0:
                        cArr = cArr2;
                        break;
                    default:
                        if (bytes[i] == 1) {
                            cArr2[i] = (char) (((cArr3[i] << 1) + 1) - c);
                        } else {
                            cArr2[i] = (char) ((cArr3[i] << 1) - c);
                        }
                        c = cArr2[i];
                        i++;
                        break;
                }
            }
        } else {
            cArr = cArr3;
        }
        switch (i6 > 0 ? '>' : '!') {
            case '!':
                break;
            default:
                char[] cArr4 = new char[i4];
                System.arraycopy(cArr, 0, cArr4, 0, i4);
                System.arraycopy(cArr4, 0, cArr, i4 - i6, i6);
                System.arraycopy(cArr4, i6, cArr, 0, i4 - i6);
                break;
        }
        switch (z ? (char) 0 : (char) 26) {
            case 0:
                char[] cArr5 = new char[i4];
                for (int i8 = 0; i8 < i4; i8++) {
                    int i9 = f1245 + 29;
                    f1247 = i9 % 128;
                    if (i9 % 2 != 0) {
                    }
                    cArr5[i8] = cArr[(i4 - i8) - 1];
                }
                cArr = cArr5;
                break;
        }
        switch (i5 > 0 ? '&' : 'D') {
            case 'D':
                break;
            default:
                int i10 = 0;
                while (i10 < i4) {
                    int i11 = f1247 + 87;
                    f1245 = i11 % 128;
                    if (i11 % 2 == 0) {
                        cArr[i10] = (char) (cArr[i10] / iArr[2]);
                        i10 += 89;
                    } else {
                        cArr[i10] = (char) (cArr[i10] - iArr[2]);
                        i10++;
                    }
                }
                break;
        }
        String str2 = new String(cArr);
        int i12 = f1245 + 1;
        f1247 = i12 % 128;
        if (i12 % 2 != 0) {
            Object[] objArr = null;
            int length = objArr.length;
        }
        return str2;
    }
}
