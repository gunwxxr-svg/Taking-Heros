package com.soomla.traceback.i;

import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public final class bc implements View.OnClickListener {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static int f1240;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static int f1241;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static int f1242;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private View.OnClickListener f1243;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private View.OnClickListener f1244;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/bc;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/bc;-><clinit>()V");
            safedk_bc_clinit_08b49aeb8f28a9550f7e5f7a7489a7e6();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/bc;-><clinit>()V");
        }
    }

    static void safedk_bc_clinit_08b49aeb8f28a9550f7e5f7a7489a7e6() {
        f1240 = 0;
        f1242 = 1;
        f1241 = 91;
    }

    public bc(View.OnClickListener onClickListener, View.OnClickListener onClickListener2) {
        this.f1243 = onClickListener;
        this.f1244 = onClickListener2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = f1242 + 75;
        f1240 = i % 128;
        try {
            switch (i % 2 != 0 ? 'C' : 'Y') {
                case 'C':
                    this.f1244.onClick(view);
                    Object[] objArr = null;
                    int length = objArr.length;
                    break;
                default:
                    this.f1244.onClick(view);
                    break;
            }
        } catch (Exception e) {
            bo.m976(m910(24, true, "￨\ufff3\ufff4\ufff6\ufff6\ufffa\u0019\f\u0015\f\u001b\u001a\u0010\ufff3\u0012\n\u0010\u0013￪\u0015\ufff6￩\ufffbￇ", 6, 180).intern(), m910(28, false, "\r\uffbf\f\u0013\u0001￫\b\u0012\u0013\u0004\r\u0004\u0011\uffbf\u000e\r￢\u000b\b\u0002\n\u0004\u0011\u0011\u000e\u0011\uffbf\b", 21, 188).intern(), e, false);
        }
        switch (this.f1243 != null ? (char) 30 : (char) 21) {
            case 21:
                break;
            default:
                int i2 = f1242 + 31;
                f1240 = i2 % 128;
                if (i2 % 2 != 0) {
                }
                this.f1243.onClick(view);
                break;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static String m910(int i, boolean z, String str, int i2, int i3) {
        Object charArray;
        int i4;
        char[] cArr;
        switch (str != null ? (char) 0 : (char) 1) {
            case 0:
                int i5 = f1240 + 41;
                f1242 = i5 % 128;
                if (i5 % 2 != 0) {
                    charArray = str.toCharArray();
                } else {
                    charArray = str.toCharArray();
                    Object obj = null;
                    super.hashCode();
                }
                break;
            default:
                charArray = str;
                break;
        }
        char[] cArr2 = (char[]) charArray;
        char[] cArr3 = new char[i];
        int i6 = 0;
        while (true) {
            switch (i6 < i ? (char) 0 : (char) 1) {
                case 0:
                    cArr3[i6] = (char) (cArr2[i6] + i3);
                    cArr3[i6] = (char) (cArr3[i6] - f1241);
                    i6++;
                    break;
                default:
                    if (i2 > 0) {
                        char[] cArr4 = new char[i];
                        System.arraycopy(cArr3, 0, cArr4, 0, i);
                        System.arraycopy(cArr4, 0, cArr3, i - i2, i2);
                        System.arraycopy(cArr4, i2, cArr3, 0, i - i2);
                    }
                    switch (z ? (char) 0 : (char) 1) {
                        case 0:
                            int i7 = f1240 + 59;
                            f1242 = i7 % 128;
                            if (i7 % 2 == 0) {
                                i4 = 1;
                                cArr = new char[i];
                            } else {
                                i4 = 0;
                                cArr = new char[i];
                            }
                            while (i4 < i) {
                                cArr[i4] = cArr3[(i - i4) - 1];
                                i4++;
                            }
                            break;
                        default:
                            cArr = cArr3;
                            break;
                    }
                    return new String(cArr);
            }
        }
    }
}
