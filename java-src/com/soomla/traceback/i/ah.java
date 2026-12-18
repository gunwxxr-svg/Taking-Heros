package com.soomla.traceback.i;

import android.text.TextUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.OnValueReceivedListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class ah {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static int f818;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static char[] f819;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static long f820;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private static int f821;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private final List<String> f826 = Arrays.asList(m665(0, 20, 0).intern(), m665(20, 15, 0).intern(), "");

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private final int f825 = 7;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private final List<String> f823 = new ArrayList();

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private final int f822 = 2;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private JSONObject f824 = new JSONObject();

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/ah;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/ah;-><clinit>()V");
            safedk_ah_clinit_3bb13aec12fb8e7053cfc86973cb1f10();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/ah;-><clinit>()V");
        }
    }

    static void safedk_ah_clinit_3bb13aec12fb8e7053cfc86973cb1f10() {
        f821 = 0;
        f818 = 1;
        f820 = -5074211762554598852L;
        f819 = new char[]{'c', 2643, 5141, 7834, 10385, 13122, 15628, 18390, 20879, 23669, 26172, 28858, 31399, 34153, 36650, 39410, 41897, 44441, 47183, 49754, 'a', 2642, 5148, 7878, 10399, 13125, 15628, 18314, 20887, 23673, 26170, 28927, 31417, 34168, 36710, 't', 2638, 5145, 7895, 10389, 13134, 15625, 18375, 20875, '1', 2578, 5192, 'w', 2634, 5128, 'w', 2634, 5131, 7888, 'i', 2655, 5128, 25117, 26667, 30335, 31908, 12108, 9570, 15146, 'e', 2632, 5120};
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final void m672(be beVar) {
        Object[] objArr = null;
        Object[] objArr2 = 0;
        String strM926 = beVar.m926(m665(35, 9, (char) 0).intern(), m665(44, 3, (char) 0).intern(), new OnValueReceivedListener() { // from class: com.soomla.traceback.i.ah.5
            @Override // com.soomla.traceback.OnValueReceivedListener
            public final void onValueReceived(String str, String str2) {
                ah.m664(ah.this, str2);
            }
        });
        if (!TextUtils.isEmpty(strM926)) {
            try {
                this.f824 = new JSONObject(strM926);
                int i = f818 + 57;
                f821 = i % 128;
                switch (i % 2 != 0 ? (char) 1 : (char) 0) {
                    case 0:
                        break;
                    default:
                        int length = objArr.length;
                        break;
                }
            } catch (JSONException e) {
            }
        }
        int i2 = f821 + 35;
        f818 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 4 : (char) 25) {
            case 4:
                super.hashCode();
                break;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final List<String> m668() {
        int i = f821 + 77;
        f818 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                return br.m1006(this.f824, m665(104, 4, (char) 0).intern(), this.f826);
            default:
                return br.m1006(this.f824, m665(47, 3, (char) 0).intern(), this.f826);
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    final int m670() {
        int i = f818 + 99;
        f821 = i % 128;
        switch (i % 2 != 0 ? (char) 15 : '?') {
            case 15:
                return this.f824.optInt(m665(55, 2, (char) 0).intern(), 15);
            default:
                return this.f824.optInt(m665(50, 4, (char) 0).intern(), 7);
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final List<String> m671() {
        List<String> listM1006;
        int i = f821 + 3;
        f818 = i % 128;
        switch (i % 2 == 0 ? (char) 31 : 'R') {
            case 'R':
                listM1006 = br.m1006(this.f824, m665(54, 3, (char) 0).intern(), this.f823);
                break;
            default:
                listM1006 = br.m1006(this.f824, m665(46, 2, (char) 0).intern(), this.f823);
                break;
        }
        int i2 = f818 + 57;
        f821 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return listM1006;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final int m669() {
        int i = f818 + 3;
        f821 = i % 128;
        if (i % 2 != 0) {
        }
        int iOptInt = this.f824.optInt(m665(57, 4, (char) 25204).intern(), 2);
        int i2 = f818 + 9;
        f821 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return iOptInt;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final List<String> m667() {
        List<String> listM1006 = br.m1006(this.f824, m665(61, 3, (char) 12074).intern(), new ArrayList());
        int i = f821 + 67;
        f818 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            default:
                Object[] objArr = null;
                int length = objArr.length;
            case 0:
                return listM1006;
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final List<String> m666() {
        List<String> listM1006 = br.m1006(this.f824, m665(64, 3, (char) 0).intern(), new ArrayList());
        int i = f821 + 105;
        f818 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                int i2 = 0 / 0;
            default:
                return listM1006;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x001a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m664(ah ahVar, String str) {
        int i;
        int i2;
        int i3 = f821 + 109;
        f818 = i3 % 128;
        switch (i3 % 2 == 0 ? ';' : (char) 2) {
            case 2:
                if (!TextUtils.isEmpty(str)) {
                    try {
                        ahVar.f824 = new JSONObject(str);
                        i = f818 + 125;
                        f821 = i % 128;
                        if (i % 2 != 0) {
                        }
                    } catch (JSONException e) {
                    }
                }
                i2 = f818 + 7;
                f821 = i2 % 128;
                if (i2 % 2 != 0) {
                }
                break;
            default:
                int i4 = 0 / 0;
                if (!TextUtils.isEmpty(str)) {
                    ahVar.f824 = new JSONObject(str);
                    i = f818 + 125;
                    f821 = i % 128;
                    if (i % 2 != 0) {
                    }
                }
                i2 = f818 + 7;
                f821 = i2 % 128;
                if (i2 % 2 != 0) {
                }
                break;
        }
    }

    /* JADX WARN: Switch 'out' block B:3:0x0005 for B:5:0x0008 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static String m665(int i, int i2, char c) {
        char[] cArr = new char[i2];
        int i3 = 0;
        while (true) {
            switch (i3 < i2 ? (char) 0 : (char) 1) {
                case 1:
                    break;
                default:
                    int i4 = f818 + 21;
                    f821 = i4 % 128;
                    switch (i4 % 2 != 0 ? (char) 0 : (char) 1) {
                        case 0:
                            cArr[i3] = (char) ((((long) f819[i << i3]) - (((long) i3) / f820)) ^ ((long) c));
                            i3 += 14;
                            break;
                        default:
                            cArr[i3] = (char) ((((long) f819[i + i3]) ^ (((long) i3) * f820)) ^ ((long) c));
                            i3++;
                            break;
                    }
                    break;
            }
            String str = new String(cArr);
            int i5 = f818 + 63;
            f821 = i5 % 128;
            switch (i5 % 2 != 0 ? 'S' : '`') {
                default:
                    Object[] objArr = null;
                    int length = objArr.length;
                case '`':
                    return str;
            }
        }
    }
}
