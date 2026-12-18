package com.soomla.traceback.i;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.JsCallback;
import com.soomla.traceback.JsContext;
import com.soomla.traceback.SafeRunnable;
import com.soomla.traceback.i.az.AnonymousClass5;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class ba implements JsContext {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static int f1129;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static int f1130;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static int f1131;

    /* JADX INFO: renamed from: ͺ, reason: contains not printable characters */
    private static int f1132;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private static int f1133;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private static byte[] f1134;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private String f1135;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private String f1136;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private String f1137;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private boolean f1138;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private az f1139;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/ba;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/ba;-><clinit>()V");
            safedk_ba_clinit_5e5156dbf34fa2a494119d066a9b6a3a();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/ba;-><clinit>()V");
        }
    }

    static void safedk_ba_clinit_5e5156dbf34fa2a494119d066a9b6a3a() {
        f1129 = 0;
        f1132 = 1;
        f1130 = 316326438;
        f1133 = 59;
        f1134 = new byte[]{127, -57, -34, -68, -47, -54, -9, -69, -44, 0, 0, 0};
        f1131 = -2117007927;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ String m900(ba baVar, String str) {
        int i = f1129 + 35;
        f1132 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                baVar.f1137 = str;
                Object obj = null;
                super.hashCode();
                return str;
            default:
                baVar.f1137 = str;
                return str;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ boolean m901(ba baVar) {
        boolean z;
        int i = f1132 + 29;
        f1129 = i % 128;
        switch (i % 2 != 0 ? ':' : 'H') {
            case ':':
                z = baVar.f1138;
                Object obj = null;
                super.hashCode();
                break;
            default:
                z = baVar.f1138;
                break;
        }
        int i2 = f1129 + 19;
        f1132 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return z;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ String m902(ba baVar) {
        int i = f1129 + 35;
        f1132 = i % 128;
        if (i % 2 == 0) {
        }
        String str = baVar.f1135;
        int i2 = f1132 + 111;
        f1129 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return str;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ String m903(ba baVar, String str) {
        int i = f1129 + 119;
        f1132 = i % 128;
        if (i % 2 == 0) {
        }
        baVar.f1136 = str;
        int i2 = f1132 + 49;
        f1129 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return str;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ String m904(ba baVar) {
        String str;
        int i = f1129 + 47;
        f1132 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 0:
                str = baVar.f1137;
                break;
            default:
                str = baVar.f1137;
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
        int i2 = f1129 + 101;
        f1132 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return str;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ boolean m906(ba baVar) {
        int i = f1132 + 7;
        f1129 = i % 128;
        if (i % 2 != 0) {
        }
        baVar.f1138 = true;
        int i2 = f1129 + 33;
        f1132 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return true;
    }

    public ba(az azVar, String str) {
        this.f1139 = azVar;
        this.f1135 = str;
    }

    public final String toString() {
        String string = new StringBuilder().append(m905((short) 53, 2117008001, -316326438, (byte) 0, -49).intern()).append(this.f1137).append(m905((short) -17, 2117007985, -316326429, (byte) 0, -58).intern()).append(this.f1136).append(m905((short) -50, 2117007968, -316326429, (byte) 0, -58).intern()).toString();
        int i = f1132 + 13;
        f1129 = i % 128;
        switch (i % 2 != 0 ? ' ' : 'D') {
            case ' ':
                Object obj = null;
                super.hashCode();
            default:
                return string;
        }
    }

    @Override // com.soomla.traceback.JsContext
    public final void callFunction(final JsCallback jsCallback, final String str, final Object... objArr) {
        int i = f1129 + 61;
        f1132 = i % 128;
        if (i % 2 == 0) {
        }
        final az azVar = this.f1139;
        if (azVar != null) {
            azVar.m889(new SafeRunnable() { // from class: com.soomla.traceback.i.ba.5

                /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                private static int f1140;

                /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
                private static int f1141;

                /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
                private static int[] f1142;

                static {
                    Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/ba$5;-><clinit>()V");
                    if (DexBridge.isSDKEnabled("com.soomla")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/ba$5;-><clinit>()V");
                        safedk_ba$5_clinit_905a0c8386a0e83d648d84ffe846686d();
                        startTimeStats.stopMeasure("Lcom/soomla/traceback/i/ba$5;-><clinit>()V");
                    }
                }

                static void safedk_ba$5_clinit_905a0c8386a0e83d648d84ffe846686d() {
                    f1140 = 0;
                    f1141 = 1;
                    f1142 = new int[]{1261886890, 507199072, -89077958, 532500899, -1515638638, -1577280983, 216617552, 943975006, 796009858, 1838947359, -1444650803, 457185955, -776412024, 1472990540, 398572783, 2039141831, -708058147, -770115135};
                }

                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    int i2 = f1141 + 51;
                    f1140 = i2 % 128;
                    if (i2 % 2 != 0) {
                    }
                    if (!ba.m901(ba.this)) {
                        az azVar2 = azVar;
                        azVar2.m889(azVar2.new AnonymousClass5(ba.m902(ba.this), new JsCallback() { // from class: com.soomla.traceback.i.ba.5.2

                            /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                            private static char f1148;

                            /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                            private static int f1149;

                            /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                            private static char[] f1150;

                            /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                            private static int f1151;

                            static {
                                Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/ba$5$2;-><clinit>()V");
                                if (DexBridge.isSDKEnabled("com.soomla")) {
                                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                    startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/ba$5$2;-><clinit>()V");
                                    safedk_ba$5$2_clinit_fc8cd9620c16e93a395ef9e181a93069();
                                    startTimeStats.stopMeasure("Lcom/soomla/traceback/i/ba$5$2;-><clinit>()V");
                                }
                            }

                            static void safedk_ba$5$2_clinit_fc8cd9620c16e93a395ef9e181a93069() {
                                f1151 = 0;
                                f1149 = 1;
                                f1150 = new char[]{'o', 'v', 'E', 'r', ' ', 'p', 'a', 's', 'i', 'n', 'g', 'm', 'd', 'u', 'l', 'e', 't', ':', '.', 'q', 'w', 'x', 'y', 'z', '{'};
                                f1148 = (char) 5;
                            }

                            @Override // com.soomla.traceback.JsCallback
                            public final void onResult(String str2) {
                                try {
                                    JSONObject jSONObject = new JSONObject(str2);
                                    ba.m900(ba.this, jSONObject.optString(m908("Ù", (byte) 106, 1).intern()));
                                    ba.m903(ba.this, jSONObject.optString(m908("Î", (byte) 88, 1).intern()));
                                    ba.m906(ba.this);
                                    azVar.m891(jsCallback, new StringBuilder().append(ba.m904(ba.this)).append(m908("J", (byte) 28, 1).intern()).append(str).toString(), objArr);
                                    int i3 = f1149 + 87;
                                    f1151 = i3 % 128;
                                    if (i3 % 2 != 0) {
                                    }
                                } catch (JSONException e) {
                                    jsCallback.onError(new StringBuilder().append(m908("\u0003\u0004\u0004\u0001\u0004\u0000\u0006\u0007\u0002\b\t\u0005\u000e\u0000\n\u0001\r\u000e\n\u0013\u0000\u0004\u0011\u0005\u000e\n\u0011\u0012\u0091", (byte) 113, 29).intern()).append(str2).toString());
                                }
                            }

                            @Override // com.soomla.traceback.JsCallback
                            public final void onError(String str2) {
                                jsCallback.onError(new StringBuilder().append(m908("\u0003\u0004\u0004\u0001\u0004\u0000\n\u0004\u0007\u000b\t\u0005\u000e\u0000\n\u0001\r\u000e\n\u0013\u0013\u0002", (byte) 93, 22).intern()).append(str2).toString());
                                int i3 = f1151 + 15;
                                f1149 = i3 % 128;
                                switch (i3 % 2 == 0 ? (char) 1 : (char) 0) {
                                    case 1:
                                        Object obj = null;
                                        super.hashCode();
                                        break;
                                }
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
                            /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                            private static java.lang.String m908(java.lang.String r11, byte r12, int r13) {
                                /*
                                    Method dump skipped, instruction units count: 244
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.ba.AnonymousClass5.AnonymousClass2.m908(java.lang.String, byte, int):java.lang.String");
                            }
                        }));
                    } else {
                        azVar.m891(jsCallback, new StringBuilder().append(ba.m904(ba.this)).append(m907(new int[]{904770175, -676364338}, 1).intern()).append(str).toString(), objArr);
                        int i3 = f1141 + 61;
                        f1140 = i3 % 128;
                        if (i3 % 2 != 0) {
                        }
                    }
                }

                /* JADX WARN: Switch 'out' block B:5:0x0021 for B:8:0x0026 already processed. Defaulting to fallback option. */
                /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                private static String m907(int[] iArr, int i2) {
                    int i3 = f1140 + 59;
                    f1141 = i3 % 128;
                    if (i3 % 2 == 0) {
                    }
                    char[] cArr = new char[4];
                    char[] cArr2 = new char[iArr.length << 1];
                    int[] iArr2 = (int[]) f1142.clone();
                    int i4 = 0;
                    while (true) {
                        switch (i4 < iArr.length ? '7' : (char) 17) {
                            case '7':
                                int i5 = f1141 + 91;
                                f1140 = i5 % 128;
                                if (i5 % 2 != 0) {
                                }
                                cArr[0] = (char) (iArr[i4] >> 16);
                                cArr[1] = (char) iArr[i4];
                                cArr[2] = (char) (iArr[i4 + 1] >> 16);
                                cArr[3] = (char) iArr[i4 + 1];
                                h.m1114(cArr, iArr2, false);
                                cArr2[i4 << 1] = cArr[0];
                                cArr2[(i4 << 1) + 1] = cArr[1];
                                cArr2[(i4 << 1) + 2] = cArr[2];
                                cArr2[(i4 << 1) + 3] = cArr[3];
                                i4 += 2;
                                break;
                        }
                        return new String(cArr2, 0, i2);
                    }
                }
            });
        }
        int i2 = f1132 + 61;
        f1129 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0091  */
    /* JADX WARN: Failed to find 'out' block for switch in B:26:0x0060. Please report as an issue. */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static String m905(short s, int i, int i2, byte b, int i3) {
        boolean z;
        int i4;
        int i5;
        int i6;
        short[] sArr = null;
        StringBuilder sb = new StringBuilder();
        int i7 = i3 + f1133;
        switch (i7 == -1 ? (char) 26 : '#') {
            case '#':
                z = false;
                break;
            default:
                z = true;
                break;
        }
        int i8 = z ? f1134 != null ? (byte) (f1134[f1130 + i2] + f1133) : (short) (sArr[f1130 + i2] + f1133) : i7;
        if (i8 > 0) {
            int i9 = f1130 + ((i2 + i8) - 2);
            switch (z ? (char) 1 : (char) 0) {
                case 0:
                    i4 = 0;
                    break;
                default:
                    int i10 = f1132 + 35;
                    f1129 = i10 % 128;
                    if (i10 % 2 != 0) {
                    }
                    i4 = 1;
                    break;
            }
            int i11 = i4 + i9;
            char c = (char) (f1131 + i);
            sb.append(c);
            int i12 = i11;
            int i13 = 1;
            while (true) {
                switch (i13 < i8 ? (char) 0 : (char) 1) {
                    case 1:
                        break;
                    default:
                        int i14 = f1129 + 39;
                        f1132 = i14 % 128;
                        switch (i14 % 2 == 0 ? (char) 1 : (char) 0) {
                            case 0:
                                if (f1134 == null) {
                                    i5 = i12 - 1;
                                    i6 = (short) (sArr[i12] + s);
                                } else {
                                    i5 = i12 - 1;
                                    i6 = (byte) (f1134[i12] + s);
                                }
                                break;
                            default:
                                byte[] bArr = f1134;
                                super.hashCode();
                                switch (bArr != null ? (char) 1 : (char) 0) {
                                    case 1:
                                        i5 = i12 - 1;
                                        i6 = (byte) (f1134[i12] + s);
                                        break;
                                    default:
                                        i5 = i12 - 1;
                                        i6 = (short) (sArr[i12] + s);
                                        break;
                                }
                                break;
                        }
                        c = (char) (c + (i6 ^ b));
                        sb.append(c);
                        i13++;
                        i12 = i5;
                        break;
                }
            }
        }
        String string = sb.toString();
        int i15 = f1129 + 39;
        f1132 = i15 % 128;
        if (i15 % 2 == 0) {
        }
        return string;
    }
}
