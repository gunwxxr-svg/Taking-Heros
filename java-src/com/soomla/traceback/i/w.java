package com.soomla.traceback.i;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.LogUtils;

/* JADX INFO: loaded from: classes2.dex */
public abstract class w implements Runnable {

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static int f1700;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static long f1701;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static int f1702;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/w;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/w;-><clinit>()V");
            safedk_w_clinit_9913836186dffe5d265504c536df18e6();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/w;-><clinit>()V");
        }
    }

    static void safedk_w_clinit_9913836186dffe5d265504c536df18e6() {
        f1700 = 0;
        f1702 = 1;
        f1701 = -3878740556186581543L;
    }

    public abstract void safeRun() throws Exception;

    @Override // java.lang.Runnable
    public final void run() {
        int i = f1700 + 53;
        f1702 = i % 128;
        if (i % 2 == 0) {
        }
        try {
            safeRun();
            int i2 = f1700 + 115;
            f1702 = i2 % 128;
            switch (i2 % 2 == 0 ? '#' : (char) 20) {
                case 20:
                    break;
                default:
                    Object[] objArr = null;
                    int length = objArr.length;
                    break;
            }
        } catch (Throwable th) {
            try {
                bo.m973(m1376("㮉㸃犄뜍\uebb0ⰸ悮ꕆ\ud9c5ቊ囐譛쿓I䓵碫봧\uf1ae⨚源ꌁ\ue781").intern(), new StringBuilder().append(m1376("좁총钩尨➲\uef2e뛿縷䆿॰킰頾掴⬧\uf2a4멶").intern()).append(getClass().getName()).toString(), new StringBuilder().append(m1376("筷续\uf35b矝\ue876泹\ue13b").intern()).append(getClass().getName()).append(m1376("妱屁").intern()).toString(), th);
                LogUtils.LogError(m1376("㮉㸃犄뜍\uebb0ⰸ悮ꕆ\ud9c5ቊ囐譛쿓I䓵碫봧\uf1ae⨚源ꌁ\ue781").intern(), new StringBuilder().append(m1376("좁총钩尨➲\uef2e뛿縷䆿॰킰頾掴⬧\uf2a4멶").intern()).append(getClass().getName()).toString());
                LogUtils.LogError(m1376("㮉㸃犄뜍\uebb0ⰸ悮ꕆ\ud9c5ቊ囐譛쿓I䓵碫봧\uf1ae⨚源ꌁ\ue781").intern(), m1376("붕레纖㴒\uf3ec뙙瓋⪹\ue94b").intern(), th);
            } catch (Throwable th2) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001c  */
    /* JADX WARN: Code duplicated, block: B:22:0x003d  */
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x000f. Please report as an issue. */
    /* JADX WARN: Switch 'out' block B:12:0x0027 for B:15:0x002c already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static String m1376(String str) {
        Object charArray;
        int i = f1700 + 103;
        f1702 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                switch (str != null ? (char) 1 : (char) 0) {
                    case 1:
                        charArray = str.toCharArray();
                        break;
                    default:
                        charArray = str;
                        break;
                }
                break;
            default:
                Object obj = null;
                super.hashCode();
                switch (str != null ? (char) 0 : (char) 1) {
                    case 0:
                        charArray = str.toCharArray();
                        break;
                    default:
                        charArray = str;
                        break;
                }
                break;
        }
        char[] cArr = (char[]) charArray;
        char c = cArr[0];
        char[] cArr2 = new char[cArr.length - 1];
        int i2 = 1;
        while (true) {
            switch (i2 < cArr.length ? '\t' : (char) 1) {
                case '\t':
                    int i3 = f1700 + 9;
                    f1702 = i3 % 128;
                    if (i3 % 2 == 0) {
                        cArr2[i2 >> 1] = (char) (((long) (cArr[i2] | (i2 / c))) | f1701);
                        i2 += 5;
                    } else {
                        cArr2[i2 - 1] = (char) (((long) (cArr[i2] ^ (i2 * c))) ^ f1701);
                        i2++;
                    }
                    break;
            }
            return new String(cArr2);
        }
    }
}
