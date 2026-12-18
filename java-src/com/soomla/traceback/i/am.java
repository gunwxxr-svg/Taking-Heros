package com.soomla.traceback.i;

import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.LocalEventManager;
import com.soomla.traceback.LogUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class am {

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static int f911;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static long f912;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static int f913;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private Context f914;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private String f915;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/am;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/am;-><clinit>()V");
            safedk_am_clinit_f09c72aa3b07cc47b0581fce768b39f2();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/am;-><clinit>()V");
        }
    }

    static void safedk_am_clinit_f09c72aa3b07cc47b0581fce768b39f2() {
        f911 = 0;
        f913 = 1;
        f912 = 2601490351288042944L;
    }

    public am(Context context, String str) {
        this.f914 = context.getApplicationContext();
        this.f915 = str;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    protected final void m747(Object obj) {
        LogUtils.LogDebug(m746((char) 0, "䗀\uf321妰␚", "鞅稲퐶\uded3쭓︁僧洈䦌\uf3c1숂橿ঢ়\u0fff\ud819㿝燈\ued0a㍳\ued93\ue2ae孒鑿긋銔", 997572102, "ڔ疾쐻ࠦ").intern(), m746((char) 0, "䗀\uf321妰␚", "㈔\uf73f\ueb6d諟ᑸ뻾＊䂀ᖠ䠇㣖⅜", 0, "쮭\ude1b똟䨚").intern());
        LocalEventManager.post(this.f914, new StringBuilder().append(bb.f1159).append(m746((char) 51767, "䗀\uf321妰␚", "⌲", -1673514230, "\u0a29䀳㞜ꋊ").intern()).append(this.f915).toString(), new JSONObject(), obj);
        int i = f911 + 51;
        f913 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 0:
                break;
            default:
                Object obj2 = null;
                super.hashCode();
                break;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:20:0x0045. Please report as an issue. */
    /* JADX WARN: Switch 'out' block B:22:0x006b for B:24:0x006f already processed. Defaulting to fallback option. */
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
    private static java.lang.String m746(char r12, java.lang.String r13, java.lang.String r14, int r15, java.lang.String r16) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.am.m746(char, java.lang.String, java.lang.String, int, java.lang.String):java.lang.String");
    }
}
