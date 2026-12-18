package com.soomla.traceback.i;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SoomlaNetworkBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.LogUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class bm extends BroadcastReceiver {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static int f1316;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static String f1317;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static int f1318;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static int f1319;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private boolean f1320;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private Context f1321;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/bm;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/bm;-><clinit>()V");
            safedk_bm_clinit_b9cb6fd12a54769f8cd47080c5092ff9();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/bm;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public bm(Context context) {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/bm;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/soomla/traceback/i/bm;-><init>(Landroid/content/Context;)V");
    }

    public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
    }

    public static boolean safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(Intent p0, String p1, boolean p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z");
        if (p0 == null) {
            return false;
        }
        return p0.getBooleanExtra(p1, p2);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/bm;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/bm;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            safedk_bm_onReceive_ae457d29c3990f2643b0316c660e41e8(context, intent);
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/bm;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ void m966(bm bmVar, boolean z) {
        int i = f1316 + 115;
        f1319 = i % 128;
        if (i % 2 != 0) {
        }
        bmVar.m967(z);
        int i2 = f1316 + 15;
        f1319 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    private bm(Context p1, StartTimeStats p2) {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/bm;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.soomla|Lcom/soomla/traceback/i/bm;-><init>(Landroid/content/Context;)V")) {
            this.f1320 = false;
            this.f1321 = p1.getApplicationContext();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x005e, code lost:
    
        if (safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(r11, m968(18946, "\u0000\u0000\u0000\u0000", "ꢢ\ue135ꊫ挳똛䷧ଦ횭搩燍鯾ꝼꎁᣕ", 0, "\ue2ed\udd10ɜ뙊").intern(), false) != false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0060, code lost:
    
        com.soomla.traceback.LogUtils.LogDebug(com.soomla.traceback.i.bm.f1317, m968(26329, "\u0000\u0000\u0000\u0000", "㢯◳㵲ွ쯷儺\ued9f숼怘ᗤ洟퐭\ue84d᧷舤哐Ⲣ\u0c3a\ue73b츋찄됗\ue485\ued99謧娱Ꮺ졘䩊\uf430碊", 13056778, "ઽ윻\ud900빦").intern());
        com.soomla.traceback.i.ax.m872(r10.getApplicationContext()).m876(new android.content.Intent(com.soomla.traceback.i.bb.f1227));
        m967(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0090, code lost:
    
        com.safedk.android.internal.partials.SoomlaThreadBridge.threadStart(new com.soomla.traceback.i.bm.AnonymousClass1(r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00d2, code lost:
    
        if (safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(r11, m968(18946, "\u0000\u0000\u0000\u0000", "ꢢ\ue135ꊫ挳똛䷧ଦ횭搩燍鯾ꝼꎁᣕ", 0, "\ue2ed\udd10ɜ뙊").intern(), true) != false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void safedk_bm_onReceive_ae457d29c3990f2643b0316c660e41e8(final android.content.Context r10, android.content.Intent r11) {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.bm.safedk_bm_onReceive_ae457d29c3990f2643b0316c660e41e8(android.content.Context, android.content.Intent):void");
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public final synchronized boolean m969() {
        boolean z;
        int i = f1316 + 37;
        f1319 = i % 128;
        switch (i % 2 != 0 ? (char) 26 : 'L') {
            case 'L':
                z = this.f1320;
                break;
            default:
                z = this.f1320;
                Object obj = null;
                super.hashCode();
                break;
        }
        return z;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private synchronized void m967(boolean z) {
        int i = f1316 + 91;
        f1319 = i % 128;
        if (i % 2 != 0) {
        }
        this.f1320 = z;
        int i2 = f1319 + 49;
        f1316 = i2 % 128;
        switch (i2 % 2 == 0 ? 'X' : (char) 26) {
            default:
                int i3 = 95 / 0;
            case 26:
                break;
        }
        throw th;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public final boolean m970() {
        NetworkInfo networkInfoConnectivityManagerGetActiveNetworkInfo;
        int i = f1316 + 71;
        f1319 = i % 128;
        switch (i % 2 != 0 ? 'U' : '$') {
            case '$':
                networkInfoConnectivityManagerGetActiveNetworkInfo = SoomlaNetworkBridge.connectivityManagerGetActiveNetworkInfo((ConnectivityManager) this.f1321.getSystemService(m968((char) 0, "\u0000\u0000\u0000\u0000", "\u0ef2欠盷ᶷῼᕱꭢᳰ職윻벷雋", 0, "泙馡壆阐").intern()));
                if (networkInfoConnectivityManagerGetActiveNetworkInfo == null) {
                    return false;
                }
                break;
            default:
                networkInfoConnectivityManagerGetActiveNetworkInfo = SoomlaNetworkBridge.connectivityManagerGetActiveNetworkInfo((ConnectivityManager) this.f1321.getSystemService(m968((char) 0, "\u0000\u0000\u0000\u0000", "\u0ef2欠盷ᶷῼᕱꭢᳰ職윻벷雋", 1, "泙馡壆阐").intern()));
                switch (networkInfoConnectivityManagerGetActiveNetworkInfo != null ? (char) 21 : '=') {
                    case 21:
                        break;
                    default:
                        return false;
                }
                break;
        }
        if (!SoomlaNetworkBridge.networkInfoIsConnected(networkInfoConnectivityManagerGetActiveNetworkInfo)) {
            return false;
        }
        LogUtils.LogDebug(f1317, new StringBuilder().append(m968((char) 0, "\u0000\u0000\u0000\u0000", "⟙離攤⡌肹Ƀ\u0eda肼", 0, "觌휭㒞ຈ").intern()).append(networkInfoConnectivityManagerGetActiveNetworkInfo.getTypeName()).append(m968((char) 0, "\u0000\u0000\u0000\u0000", "턜蚴뭃꒼浀菶ᧉ䆼\ue2bc\uf739뺶", 1566170293, "뗼姜睝럥").intern()).toString());
        int i2 = f1316 + 3;
        f1319 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return true;
    }

    static void safedk_bm_clinit_b9cb6fd12a54769f8cd47080c5092ff9() {
        f1319 = 0;
        f1316 = 1;
        f1318 = -162038428;
        f1317 = m968((char) 65046, "\u0000\u0000\u0000\u0000", "ↁ\ua879胫僎뚱恝眈\udd58ᤰ\u1ae1疟墜쯽\uf7feም墠젊ꆍ蛌짃靈圗趠쵦䔪ႦԻ", 1177971302, "曁㙪ᙆ뗾").intern();
        int i = f1319 + 83;
        f1316 = i % 128;
        if (i % 2 == 0) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0012  */
    /* JADX WARN: Switch 'out' block B:15:0x0058 for B:17:0x005c already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static String m968(char c, String str, String str2, int i, String str3) {
        String charArray;
        char[] charArray2;
        int i2 = f1316 + 9;
        f1319 = i2 % 128;
        if (i2 % 2 == 0) {
            switch (str3 != null ? '>' : '!') {
                case '>':
                    charArray = str3.toCharArray();
                    break;
                default:
                    charArray = str3;
                    break;
            }
        } else {
            int i3 = 86 / 0;
            if (str3 != null) {
                charArray = str3.toCharArray();
            } else {
                charArray = str3;
            }
        }
        char[] cArr = (char[]) charArray;
        if (str2 != null) {
            charArray2 = str2.toCharArray();
            int i4 = f1316 + 67;
            f1319 = i4 % 128;
            if (i4 % 2 != 0) {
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
        int i5 = 0;
        while (true) {
            switch (i5 < length ? (char) 23 : (char) 14) {
                case 23:
                    int i6 = f1319 + 37;
                    f1316 = i6 % 128;
                    if (i6 % 2 == 0) {
                        a.m575(cArr3, cArr4, i5);
                        cArr5[i5] = (char) (((long) (cArr2[i5] & cArr3[(i5 >>> 2) >>> 2])) + ((long) f1318));
                        i5 += 77;
                    } else {
                        a.m575(cArr3, cArr4, i5);
                        cArr5[i5] = (char) (((long) (cArr2[i5] ^ cArr3[(i5 + 3) % 4])) ^ ((long) f1318));
                        i5++;
                    }
                    break;
            }
            return new String(cArr5);
        }
    }
}
