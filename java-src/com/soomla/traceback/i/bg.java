package com.soomla.traceback.i;

import android.text.TextUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.LogUtils;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class bg {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static int f1283;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static int f1284;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private static char f1285;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private bj f1286;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private boolean f1287;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private String f1288;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private boolean f1289;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private int f1290;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private String f1291;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/bg;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/bg;-><clinit>()V");
            safedk_bg_clinit_2e174660c2ebbed785c8636ddf55cba9();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/bg;-><clinit>()V");
        }
    }

    static void safedk_bg_clinit_2e174660c2ebbed785c8636ddf55cba9() {
        f1283 = 0;
        f1284 = 1;
        f1285 = (char) 45157;
    }

    public bg(String str, String str2, bj bjVar) {
        this(str, str2, bjVar, (byte) 0);
    }

    private bg(String str, String str2, bj bjVar, byte b) {
        this.f1287 = false;
        this.f1291 = "";
        this.f1288 = "";
        this.f1290 = 0;
        this.f1289 = true;
        this.f1288 = str2;
        this.f1290 = 10000;
        this.f1291 = str;
        this.f1286 = bjVar;
        m931(this.f1286.m949(new StringBuilder().append(this.f1288).append(m932((char) 15786, "\u0000\u0000\u0000\u0000", "骬", 177452097, "䇥鎴ꨊ蠽").intern()).toString()) <= 0);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static JSONObject m929(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(m932((char) 1770, "\u0000\u0000\u0000\u0000", "䧅曆㪖쒷", 0, "\uf32d蝠\ueafdࠆ").intern(), UUID.randomUUID().toString());
        jSONObject2.put(m932((char) 0, "\u0000\u0000\u0000\u0000", "蜭女챶ㄇῈ뻭캤੬", 0, "췀崏\uaa3a퀶").intern(), jSONObject);
        int i = f1284 + 67;
        f1283 = i % 128;
        if (i % 2 != 0) {
        }
        return jSONObject2;
    }

    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public final java.util.Queue<com.soomla.traceback.i.bl> m936(int r12) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.bg.m936(int):java.util.Queue");
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final int m933() {
        int iM949 = this.f1286.m949(new StringBuilder().append(this.f1288).append(m932((char) 15786, "\u0000\u0000\u0000\u0000", "骬", 177452097, "䇥鎴ꨊ蠽").intern()).toString());
        int i = f1284 + 73;
        f1283 = i % 128;
        if (i % 2 != 0) {
        }
        return iM949;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final void m934(bl blVar) {
        if (this.f1286.m949(new StringBuilder().append(this.f1288).append(m932((char) 15786, "\u0000\u0000\u0000\u0000", "骬", 177452097, "䇥鎴ꨊ蠽").intern()).toString()) <= this.f1290) {
            String string = blVar.m963().toString();
            LogUtils.LogDebug(m930(), m932((char) 19489, "\u0000\u0000\u0000\u0000", "霦\udb9c鳍㞗\uf2e6娥䵗陔䮟ᕔ⢘\ue701\u2db7䱃", 0, "≆\u2452⇓\ue34c").intern(), string);
            String string2 = new StringBuilder().append(this.f1288).append(blVar.m960()).toString();
            switch (TextUtils.isEmpty(string2) ? '*' : (char) 16) {
                case 16:
                    this.f1286.m950(string2, string);
                    m931(false);
                    break;
                default:
                    int i = f1283 + 81;
                    f1284 = i % 128;
                    if (i % 2 == 0) {
                    }
                    LogUtils.LogError(m930(), m932((char) 58655, "\u0000\u0000\u0000\u0000", "繖\u200b⺒嫘蛋\u0b53僲狵\u0a31\u2efe\u085c\udef5ᏹ蛾\ud80b̚ⰶ˒䬱䍤\uf88fỬ\uf892䗂鍦㺒纹磗堸ꫨ䉹쿅聢ⴻ某귰\uecae墺뎶㇙⅀嫂梑\ud841", 0, "骪ꠄᾳ᧥").intern());
                    return;
            }
        }
        int i2 = f1284 + 87;
        f1283 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final void m935(bl blVar) {
        this.f1286.m943(new StringBuilder().append(this.f1288).append(blVar.m960()).toString());
        int i = f1283 + 67;
        f1284 = i % 128;
        if (i % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private synchronized void m931(boolean z) {
        int i = f1283 + 69;
        f1284 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                this.f1289 = z;
                break;
            default:
                this.f1289 = z;
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
        int i2 = f1284 + 75;
        f1283 = i2 % 128;
        switch (i2 % 2 != 0 ? 'J' : 'X') {
            case 'J':
                int i3 = 98 / 0;
            default:
                break;
        }
        throw th;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private String m930() {
        String string = new StringBuilder().append(m932((char) 0, "\u0000\u0000\u0000\u0000", "䘆屌䯫澿\uefdcﳂ\u0a62\udf98ℜĿ㬜ﺯ쌗咚ᆞ㉢옿䬾ࡠ䑮Მ", -923501338, "\ue646\uf47c⯈敇").intern()).append(this.f1291).append(m932((char) 25046, "\u0000\u0000\u0000\u0000", "绹", 356751367, "ނ䎘형\ue061").intern()).toString();
        int i = f1283 + 41;
        f1284 = i % 128;
        if (i % 2 == 0) {
        }
        return string;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static String m932(char c, String str, String str2, int i, String str3) {
        char[] charArray;
        Object charArray2;
        int i2 = f1283 + 119;
        f1284 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        if (str3 != null) {
            int i3 = f1283 + 23;
            f1284 = i3 % 128;
            if (i3 % 2 == 0) {
            }
            charArray = str3.toCharArray();
        } else {
            charArray = str3;
        }
        char[] cArr = charArray;
        switch (str2 != null ? (char) 1 : (char) 0) {
            case 1:
                charArray2 = str2.toCharArray();
                break;
            default:
                charArray2 = str2;
                break;
        }
        char[] cArr2 = (char[]) charArray2;
        char[] charArray3 = str != null ? str.toCharArray() : str;
        char[] cArr3 = (char[]) cArr.clone();
        char[] cArr4 = (char[]) charArray3.clone();
        cArr3[0] = (char) (cArr3[0] ^ c);
        cArr4[2] = (char) (cArr4[2] + ((char) i));
        int length = cArr2.length;
        char[] cArr5 = new char[length];
        int i4 = 0;
        int i5 = f1283 + 101;
        f1284 = i5 % 128;
        if (i5 % 2 == 0) {
        }
        while (true) {
            switch (i4 < length ? (char) 1 : (char) 0) {
                case 1:
                    a.m575(cArr3, cArr4, i4);
                    cArr5[i4] = (char) (((long) (cArr2[i4] ^ cArr3[(i4 + 3) % 4])) ^ ((long) f1285));
                    i4++;
                    break;
                default:
                    return new String(cArr5);
            }
        }
    }
}
