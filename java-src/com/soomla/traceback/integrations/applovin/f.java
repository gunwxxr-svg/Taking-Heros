package com.soomla.traceback.integrations.applovin;

import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.IAgent;
import com.soomla.traceback.SoomlaConnector;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f extends SoomlaConnector {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static char[] f1980;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static int f1981;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static boolean f1982;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static int f1983;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static boolean f1984;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private static int f1985;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/applovin/f;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/applovin/f;-><clinit>()V");
            safedk_f_clinit_ce83e17dd8854bb8b416c44042cc6e5c();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/applovin/f;-><clinit>()V");
        }
    }

    static void safedk_f_clinit_ce83e17dd8854bb8b416c44042cc6e5c() {
        f1981 = 0;
        f1985 = 1;
        f1980 = new char[]{260, 275, 268, 257, 274, 263, 269, 190, 256, 241, 259, 270, 223, 234, 276, 232, 273, 198, 199, 281, 255, 272, 229, 225, 266, 265, 243, 219, 261, 258, 267, 204, 279, 227, 224, 242, 236, 192, 217, 206, 218, 262, 201, 249, 251, 196, 191, 205, 283, 231, 226, 216, 237, 235, 202, 207};
        f1982 = true;
        f1984 = true;
        f1983 = 158;
    }

    f(Context context, IAgent iAgent) {
        super(context, iAgent);
    }

    @Override // com.soomla.traceback.IConnector
    public void initialize() {
        int i = f1981 + 75;
        f1985 = i % 128;
        if (i % 2 == 0) {
        }
        loadWebViewJs(m1588(null, 127, null, "§\u0093\u0092\u0091\u0090\u0083\u0086\u008f\u0087\u008e\u008c\u008c\u008d\u008c\u0082\u0085\u008b\u008a\u0089\u0085±±\u0093\u008b·¦\u0083\u0086\u008f\u0087\u008e\u008c\u008c\u008d¦·¦\u0099\u0096\u009b\u009a\u0084\u0086\u0099\u0098\u0085\u008b\u0097\u0089\u0085\u0088\u0083\u0086\u0088\u0096\u0087\u0096\u0096¢¦·¦\u0083\u0086\u008f\u0087\u008e\u008c\u008c\u008d\u009a\u0084\u0095\u0089\u008b\u0084\u0095\u0096¤\u0088\u008d\u008e¶µµ\u008a¦\u0092\u0096\u0087\u0096\u0096¢\u0089\u0085\u0094\u0093\u008b\u0092ª\u0084\u0085\u0095\u0084±±\u0093\u0092\u0099\u0096\u009b\u009a\u0084\u0086\u0099\u0098\u0085\u008b\u0097\u0089\u0085´\u0099\u0096\u009b\u0085\u0091\u008b\u009e\u0094\u009c\u0095\u0085\u0095³\u008c\u009f²\u0089\u0085\u0094¡\u0096\u0085§±±±\u0081\u008b\u0096ª \u00ad\u0086¬\u0091\u009d\u0095\u0085\u0088\u0083\u0096\u0082\u0085\u008b\u0096\u0094\u0093\u0093¦\u008b\u0099\u0086\u0089\u0087\u009f\u0085\u0082\u0087\u0085\u008c\u0087°\u009f\u0087\u0084 \u0083\u0086\u008f\u0087\u0099\u008c\u008c\u0095¦\u0092\u0091\u008b\u009e\u0082\u0099\u0084\u0083\u0086 \u0081\u008b\u0096ª \u00ad\u0086¬\u0091\u009d\u0095\u0085¯®®\u0081\u008b\u0096ª \u00ad\u0086¬\u0091\u009d\u0095\u0085\u0092\u0081\u0086\u0094\u0093««\u0086§ª\u0085\u009d\u0083\u008b\u0099 \u0091\u009d\u0095\u0085©\u0086§¨\u009c\u0086\u0088\u0096\u0095\u008f\u0092\u0096\u0087\u0081§\u0093¦\u0095¦\u0092\u008b\u009f\u0095¥\u009d\u0095¤¡£\u0091\u0085\u0083\u008b\u009f\u008b\u0099¢\u0085\u008b\u009d ¡\u009e\u0087\u0089 \u0085\u0083\u008b\u009f\u0082\u0084\u0087\u009e\u009c\u0091\u009d\u0095\u0085\u0088\u0096\u0095\u008f\u0094\u0093\u0092\u0083\u0087\u0086\u0085\u0084\u0083\u0082\u0081\u009c\u0099\u0096\u009b\u009a\u0084\u0086\u0099\u0098\u0085\u008b\u0097\u0089\u0085\u0088\u0096\u0095\u008f\u0094\u0093\u0092\u0091\u0090\u0083\u0086\u008f\u0087\u008e\u008c\u008c\u008d\u008c\u0082\u0085\u008b\u008a\u0089\u0085\u0088\u0083\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern(), m1588(null, 127, null, "\u0083\u0086\u008f\u0087\u0099\u008c\u008c\u0095°\u0091\u0096\u008b\u0083\u0085\u0096\u0095\u008c").intern(), m1588(null, 127, null, "¨ ¸").intern());
        int i2 = f1985 + 53;
        f1981 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 22 : (char) 6) {
            case 6:
                break;
            default:
                int i3 = 26 / 0;
                break;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x0072. Please report as an issue. */
    /* JADX WARN: Switch 'out' block B:39:0x008f for B:41:0x0092 already processed. Defaulting to fallback option. */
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
    private static java.lang.String m1588(java.lang.String r10, int r11, int[] r12, java.lang.String r13) {
        /*
            Method dump skipped, instruction units count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.applovin.f.m1588(java.lang.String, int, int[], java.lang.String):java.lang.String");
    }
}
