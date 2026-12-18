package com.soomla.traceback.integrations.mopub;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.support.v4.content.LocalBroadcastManager;
import android.webkit.WebView;
import com.mopub.mobileads.MraidVideoPlayerActivity;
import com.mopub.mobileads.RewardedMraidActivity;
import com.mopub.mobileads.VastVideoConfig;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.Advertising;
import com.soomla.traceback.CallbackSafeRunnable;
import com.soomla.traceback.LocalEvent;
import com.soomla.traceback.SoomlaConnector;
import com.soomla.traceback.WebViewClientWrapper;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class k extends n {

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static int f2310;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static int[] f2311;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private static int f2312;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private BroadcastReceiver f2313;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private BroadcastReceiver f2314;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/mopub/k;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/mopub/k;-><clinit>()V");
            safedk_k_clinit_e1e7d8009362cd6a1519b996493dc361();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/mopub/k;-><clinit>()V");
        }
    }

    public static void safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(IntentFilter p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V");
        if (p0 == null) {
            return;
        }
        p0.addAction(p1);
    }

    public static boolean safedk_VastVideoConfig_isRewardedVideo_149bcf1f5a945e24b5bcecb4570d4257(VastVideoConfig p0) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/VastVideoConfig;->isRewardedVideo()Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoConfig;->isRewardedVideo()Z");
        boolean zIsRewardedVideo = p0.isRewardedVideo();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoConfig;->isRewardedVideo()Z");
        return zIsRewardedVideo;
    }

    static void safedk_k_clinit_e1e7d8009362cd6a1519b996493dc361() {
        f2310 = 0;
        f2312 = 1;
        f2311 = new int[]{-1756025294, 1104416401, -1096709721, -266181427, -474948826, 126919841, 990699009, -1358595688, -389441223, -1706763920, 593088858, 1733454509, -1438459211, -1519780301, -808910457, -1324293408, 1261174492, -854663515};
    }

    k(SoomlaConnector soomlaConnector) {
        super(soomlaConnector);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0035. Please report as an issue. */
    @Override // com.soomla.traceback.IConnectorAdListener
    public final void setupListeners() {
        try {
            getAgent().setupActivityListener(m1777(RewardedMraidActivity.class.getName(), m1800(new int[]{1593400983, 1181880859, 1707329776, -1043462615, 209528953, 80735115, 1579002402, -1088595755, 1459908530, -1920724704}, 18).intern()));
            int i = f2310 + 83;
            f2312 = i % 128;
            switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            }
        } catch (Throwable th) {
        }
        getAgent().setupActivityListener(m1781(MraidVideoPlayerActivity.class.getName(), m1800(new int[]{1593400983, 1181880859, 1707329776, -1043462615, 209528953, 80735115, 1579002402, -1088595755, 1459908530, -1920724704}, 18).intern()));
        int i2 = f2312 + 57;
        f2310 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
            case 0:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void register() {
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_DISPLAYED).append(m1800(new int[]{-961026375, 1026854888}, 1).intern()).append(m1800(new int[]{1593400983, 1181880859, 1707329776, -1043462615, 209528953, 80735115, 1579002402, -1088595755, 1459908530, -1920724704}, 18).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.mopub.k.2
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                k.this.m1837(jSONObject, (Activity) getParam(1, objArr));
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_CLICKED).append(m1800(new int[]{-961026375, 1026854888}, 1).intern()).append(m1800(new int[]{1593400983, 1181880859, 1707329776, -1043462615, 209528953, 80735115, 1579002402, -1088595755, 1459908530, -1920724704}, 18).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.mopub.k.5
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                k.this.m1842(jSONObject, (WebView) getParam(0, objArr), (WebViewClientWrapper) getParam(1, objArr));
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_CLOSED).append(m1800(new int[]{-961026375, 1026854888}, 1).intern()).append(m1800(new int[]{1593400983, 1181880859, 1707329776, -1043462615, 209528953, 80735115, 1579002402, -1088595755, 1459908530, -1920724704}, 18).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.mopub.k.4
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                k.this.mo1802(jSONObject, (Activity) getParam(1, objArr));
            }
        });
        int i = f2312 + 121;
        f2310 = i % 128;
        switch (i % 2 != 0 ? ':' : '\b') {
            case ':':
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void destroy() {
        int i = f2310 + 11;
        f2312 = i % 128;
        try {
            switch (i % 2 == 0 ? (char) 0 : (char) 1) {
                case 1:
                    getAgent().removeActivityListener(m1777(RewardedMraidActivity.class.getName(), m1800(new int[]{1593400983, 1181880859, 1707329776, -1043462615, 209528953, 80735115, 1579002402, -1088595755, 1459908530, -1920724704}, 18).intern()));
                    break;
                default:
                    getAgent().removeActivityListener(m1777(RewardedMraidActivity.class.getName(), m1800(new int[]{1593400983, 1181880859, 1707329776, -1043462615, 209528953, 80735115, 1579002402, -1088595755, 1459908530, -1920724704}, 48).intern()));
                    break;
            }
        } catch (Throwable th) {
        }
        getAgent().removeActivityListener(m1781(MraidVideoPlayerActivity.class.getName(), m1800(new int[]{1593400983, 1181880859, 1707329776, -1043462615, 209528953, 80735115, 1579002402, -1088595755, 1459908530, -1920724704}, 18).intern()));
    }

    @Override // com.soomla.traceback.integrations.mopub.n
    /* JADX INFO: renamed from: ˋ */
    final Advertising.AdType mo1769() {
        int i = f2312 + 23;
        f2310 = i % 128;
        if (i % 2 != 0) {
        }
        Advertising.AdType adType = Advertising.AdType.REWARDED_VIDEO;
        int i2 = f2310 + 21;
        f2312 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
            default:
                Object[] objArr = null;
                int length = objArr.length;
            case 0:
                return adType;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002f, code lost:
    
        if (r0 != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0031, code lost:
    
        r0 = com.soomla.traceback.integrations.mopub.k.f2310 + 103;
        com.soomla.traceback.integrations.mopub.k.f2312 = r0 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003b, code lost:
    
        if ((r0 % 2) != 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003d, code lost:
    
        r3 = m1831(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0041, code lost:
    
        if (r3 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
    
        r0 = '\n';
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0045, code lost:
    
        switch(r0) {
            case 10: goto L30;
            default: goto L18;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0048, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
    
        if (r0 != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0056, code lost:
    
        if ((r6 instanceof com.mopub.mobileads.MraidVideoPlayerActivity) == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0058, code lost:
    
        r7.run();
        r0 = com.soomla.traceback.integrations.mopub.k.f2310 + 79;
        com.soomla.traceback.integrations.mopub.k.f2312 = r0 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0065, code lost:
    
        if ((r0 % 2) != 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006c, code lost:
    
        if (safedk_VastVideoConfig_isRewardedVideo_149bcf1f5a945e24b5bcecb4570d4257(r3) == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006e, code lost:
    
        r0 = '5';
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0070, code lost:
    
        switch(r0) {
            case 95: goto L18;
            default: goto L34;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0073, code lost:
    
        r0 = com.soomla.traceback.integrations.mopub.k.f2310 + 81;
        com.soomla.traceback.integrations.mopub.k.f2312 = r0 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007d, code lost:
    
        if ((r0 % 2) != 0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007f, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0081, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0083, code lost:
    
        m1841((com.mopub.mobileads.MraidVideoPlayerActivity) r6, r3, r7);
        m1840(r6);
        r0 = new android.content.IntentFilter();
        safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(r0, m1800(new int[]{1715582709, 1222039722, 1957496133, 1051208482, -1939383440, 1088371343, 142334670, -318188281, -2034522093, -645560350, 209528953, 80735115, -473974812, -649865942, -538747440, -1990116784, -1120028795, -1510155461, -689491045, -1905890553}, 39).intern());
        r5.f2314 = new com.soomla.traceback.integrations.mopub.k.AnonymousClass3(r5);
        android.support.v4.content.LocalBroadcastManager.getInstance(r6).registerReceiver(r5.f2314, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b4, code lost:
    
        r0 = '\'';
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b6, code lost:
    
        r0 = '_';
     */
    @Override // com.soomla.traceback.integrations.mopub.n
    /* JADX INFO: renamed from: ˊ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void mo1768(android.app.Activity r6, java.lang.Runnable r7) {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.mopub.k.mo1768(android.app.Activity, java.lang.Runnable):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0048, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0049, code lost:
    
        r1 = com.soomla.traceback.integrations.mopub.k.f2310 + 117;
        com.soomla.traceback.integrations.mopub.k.f2312 = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0053, code lost:
    
        if ((r1 % 2) != 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0055, code lost:
    
        switch(r3) {
            case 0: goto L15;
            default: goto L15;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005f, code lost:
    
        if (r1 != false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0064, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0014, code lost:
    
        if ((r7 instanceof com.mopub.mobileads.RewardedMraidActivity) != false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        m1843((com.mopub.mobileads.RewardedMraidActivity) r7, r8);
        r1 = new android.content.IntentFilter();
        safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(r1, m1800(new int[]{1715582709, 1222039722, 1957496133, 1051208482, -1939383440, 1088371343, 142334670, -318188281, -2034522093, -645560350, 209528953, 80735115, -1685333500, 877822300, -785313838, -244276844, -929596566, 1285092208, -1536762648, -1443446671, 720586693, 285239210}, 42).intern());
        r6.f2313 = new com.soomla.traceback.integrations.mopub.k.AnonymousClass1(r6);
        android.support.v4.content.LocalBroadcastManager.getInstance(r7).registerReceiver(r6.f2313, r1);
     */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean m1801(android.app.Activity r7, java.lang.Runnable r8) {
        /*
            r6 = this;
            r3 = 1
            r2 = 0
            int r1 = com.soomla.traceback.integrations.mopub.k.f2312
            int r1 = r1 + 99
            int r4 = r1 % 128
            com.soomla.traceback.integrations.mopub.k.f2310 = r4
            int r1 = r1 % 2
            if (r1 == 0) goto L62
            r1 = r3
        Lf:
            switch(r1) {
                case 1: goto L5b;
                default: goto L12;
            }
        L12:
            boolean r1 = r7 instanceof com.mopub.mobileads.RewardedMraidActivity     // Catch: java.lang.NoClassDefFoundError -> L66
            if (r1 == 0) goto L49
        L16:
            r0 = r7
            com.mopub.mobileads.RewardedMraidActivity r0 = (com.mopub.mobileads.RewardedMraidActivity) r0     // Catch: java.lang.NoClassDefFoundError -> L66
            r1 = r0
            r6.m1843(r1, r8)     // Catch: java.lang.NoClassDefFoundError -> L66
            android.content.IntentFilter r1 = new android.content.IntentFilter     // Catch: java.lang.NoClassDefFoundError -> L66
            r1.<init>()     // Catch: java.lang.NoClassDefFoundError -> L66
            r4 = 22
            int[] r4 = new int[r4]     // Catch: java.lang.NoClassDefFoundError -> L66
            r4 = {x006e: FILL_ARRAY_DATA , data: [1715582709, 1222039722, 1957496133, 1051208482, -1939383440, 1088371343, 142334670, -318188281, -2034522093, -645560350, 209528953, 80735115, -1685333500, 877822300, -785313838, -244276844, -929596566, 1285092208, -1536762648, -1443446671, 720586693, 285239210} // fill-array     // Catch: java.lang.NoClassDefFoundError -> L66
            r5 = 42
            java.lang.String r4 = m1800(r4, r5)     // Catch: java.lang.NoClassDefFoundError -> L66
            java.lang.String r4 = r4.intern()     // Catch: java.lang.NoClassDefFoundError -> L66
            safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(r1, r4)     // Catch: java.lang.NoClassDefFoundError -> L66
            com.soomla.traceback.integrations.mopub.k$1 r4 = new com.soomla.traceback.integrations.mopub.k$1     // Catch: java.lang.NoClassDefFoundError -> L66
            r4.<init>(r6)     // Catch: java.lang.NoClassDefFoundError -> L66
            r6.f2313 = r4     // Catch: java.lang.NoClassDefFoundError -> L66
            android.support.v4.content.LocalBroadcastManager r4 = android.support.v4.content.LocalBroadcastManager.getInstance(r7)     // Catch: java.lang.NoClassDefFoundError -> L66
            android.content.BroadcastReceiver r5 = r6.f2313     // Catch: java.lang.NoClassDefFoundError -> L66
            r4.registerReceiver(r5, r1)     // Catch: java.lang.NoClassDefFoundError -> L66
            r1 = r3
        L48:
            return r1
        L49:
            int r1 = com.soomla.traceback.integrations.mopub.k.f2310
            int r1 = r1 + 117
            int r4 = r1 % 128
            com.soomla.traceback.integrations.mopub.k.f2312 = r4
            int r1 = r1 % 2
            if (r1 != 0) goto L64
        L55:
            switch(r3) {
                case 0: goto L58;
                default: goto L59;
            }
        L58:
        L59:
            r1 = r2
            goto L48
        L5b:
            boolean r1 = r7 instanceof com.mopub.mobileads.RewardedMraidActivity     // Catch: java.lang.NoClassDefFoundError -> L66
            r4 = 0
            int r4 = r4.length     // Catch: java.lang.NoClassDefFoundError -> L66
            if (r1 == 0) goto L49
            goto L16
        L62:
            r1 = r2
            goto Lf
        L64:
            r3 = r2
            goto L55
        L66:
            r1 = move-exception
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.mopub.k.m1801(android.app.Activity, java.lang.Runnable):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    /* JADX WARN: Code duplicated, block: B:12:0x002c  */
    /* JADX WARN: Code duplicated, block: B:14:0x0030  */
    /* JADX WARN: Code duplicated, block: B:19:0x003a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x0060  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.soomla.traceback.integrations.mopub.n
    /* JADX INFO: renamed from: ˋ */
    final boolean mo1770(Activity activity) {
        int i;
        Object[] objArr;
        int i2;
        char c;
        Object[] objArr2 = null;
        Object[] objArr3 = 0;
        if (activity instanceof MraidVideoPlayerActivity) {
            VastVideoConfig vastVideoConfig = m1831(activity);
            if (vastVideoConfig != null) {
                int i3 = f2312 + 41;
                f2310 = i3 % 128;
                if (i3 % 2 == 0) {
                    if (safedk_VastVideoConfig_isRewardedVideo_149bcf1f5a945e24b5bcecb4570d4257(vastVideoConfig)) {
                        i2 = f2310 + 79;
                        f2312 = i2 % 128;
                        if (i2 % 2 == 0) {
                            c = 7;
                        } else {
                            c = 'K';
                        }
                        switch (c) {
                            case 'K':
                                objArr = true;
                                break;
                            default:
                                objArr = true;
                                break;
                        }
                    } else {
                        i = f2310 + 111;
                        f2312 = i % 128;
                        if (i % 2 == 0) {
                        }
                        objArr = false;
                    }
                } else {
                    boolean zSafedk_VastVideoConfig_isRewardedVideo_149bcf1f5a945e24b5bcecb4570d4257 = safedk_VastVideoConfig_isRewardedVideo_149bcf1f5a945e24b5bcecb4570d4257(vastVideoConfig);
                    int length = (objArr3 == true ? 1 : 0).length;
                    if (zSafedk_VastVideoConfig_isRewardedVideo_149bcf1f5a945e24b5bcecb4570d4257) {
                        i2 = f2310 + 79;
                        f2312 = i2 % 128;
                        if (i2 % 2 == 0) {
                            c = 7;
                        } else {
                            c = 'K';
                        }
                        switch (c) {
                            case 'K':
                                objArr = true;
                                break;
                            default:
                                objArr = true;
                                break;
                        }
                    } else {
                        i = f2310 + 111;
                        f2312 = i % 128;
                        if (i % 2 == 0) {
                        }
                        objArr = false;
                    }
                }
            } else {
                i = f2310 + 111;
                f2312 = i % 128;
                if (i % 2 == 0) {
                }
                objArr = false;
            }
            if (objArr == false) {
                return true;
            }
        }
        int i4 = f2310 + 99;
        f2312 = i4 % 128;
        switch (i4 % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                int length2 = objArr2.length;
                return false;
            default:
                return false;
        }
    }

    @Override // com.soomla.traceback.integrations.mopub.n
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final void mo1802(JSONObject jSONObject, Activity activity) {
        super.mo1802(jSONObject, activity);
        switch (this.f2314 != null ? (char) 1 : (char) 0) {
            case 0:
                break;
            default:
                int i = f2312 + 37;
                f2310 = i % 128;
                if (i % 2 == 0) {
                    LocalBroadcastManager.getInstance(activity).unregisterReceiver(this.f2314);
                    this.f2314 = null;
                } else {
                    LocalBroadcastManager.getInstance(activity).unregisterReceiver(this.f2314);
                    this.f2314 = null;
                    int i2 = 44 / 0;
                }
                break;
        }
        switch (this.f2313 != null ? (char) 24 : 'H') {
            case 24:
                int i3 = f2310 + 87;
                f2312 = i3 % 128;
                if (i3 % 2 == 0) {
                }
                LocalBroadcastManager.getInstance(activity).unregisterReceiver(this.f2313);
                this.f2313 = null;
                break;
        }
        int i4 = f2310 + 83;
        f2312 = i4 % 128;
        if (i4 % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: com.soomla.traceback.integrations.mopub.k$3, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    final class AnonymousClass3 extends BroadcastReceiver {

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        final /* synthetic */ k f2318;

        /* JADX WARN: Illegal instructions before constructor call */
        AnonymousClass3(k kVar) {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/mopub/k$3;-><init>(Lcom/soomla/traceback/integrations/mopub/k;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(kVar, startTimeStats);
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/mopub/k$3;-><init>(Lcom/soomla/traceback/integrations/mopub/k;)V");
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/mopub/k$3;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/mopub/k$3;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                safedk_k$3_onReceive_b1e852c280efb48ce752fc58ff5b27ec(context, intent);
                startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/mopub/k$3;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            }
        }

        private AnonymousClass3(k p1, StartTimeStats p2) {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/mopub/k$3;-><init>(Lcom/soomla/traceback/integrations/mopub/k;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.soomla|Lcom/soomla/traceback/integrations/mopub/k$3;-><init>(Lcom/soomla/traceback/integrations/mopub/k;)V")) {
                this.f2318 = p1;
            } else {
                this.f2318 = p1;
            }
        }

        public void safedk_k$3_onReceive_b1e852c280efb48ce752fc58ff5b27ec(Context p0, Intent p1) {
            this.f2318.onCallbackReceived(new CallbackSafeRunnable() { // from class: com.soomla.traceback.integrations.mopub.k.3.1
                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    AnonymousClass3.this.f2318.m1839();
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.soomla.traceback.integrations.mopub.k$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    final class AnonymousClass1 extends BroadcastReceiver {

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        final /* synthetic */ k f2315;

        /* JADX WARN: Illegal instructions before constructor call */
        AnonymousClass1(k kVar) {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/mopub/k$1;-><init>(Lcom/soomla/traceback/integrations/mopub/k;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(kVar, startTimeStats);
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/mopub/k$1;-><init>(Lcom/soomla/traceback/integrations/mopub/k;)V");
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/mopub/k$1;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/mopub/k$1;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                safedk_k$1_onReceive_60a43d8750b96c653c3ad1dc4786bed0(context, intent);
                startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/mopub/k$1;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            }
        }

        private AnonymousClass1(k p1, StartTimeStats p2) {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/mopub/k$1;-><init>(Lcom/soomla/traceback/integrations/mopub/k;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.soomla|Lcom/soomla/traceback/integrations/mopub/k$1;-><init>(Lcom/soomla/traceback/integrations/mopub/k;)V")) {
                this.f2315 = p1;
            } else {
                this.f2315 = p1;
            }
        }

        public void safedk_k$1_onReceive_60a43d8750b96c653c3ad1dc4786bed0(Context p0, Intent p1) {
            this.f2315.onCallbackReceived(new CallbackSafeRunnable() { // from class: com.soomla.traceback.integrations.mopub.k.1.4
                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    AnonymousClass1.this.f2315.m1839();
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0050  */
    /* JADX WARN: Code duplicated, block: B:19:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    /* JADX WARN: Switch 'out' block B:5:0x0020 for B:8:0x0025 already processed. Defaulting to fallback option. */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static java.lang.String m1800(int[] r10, int r11) {
        /*
            r9 = 2
            r8 = 3
            r2 = 1
            r3 = 0
            int r0 = com.soomla.traceback.integrations.mopub.k.f2312
            int r0 = r0 + 111
            int r1 = r0 % 128
            com.soomla.traceback.integrations.mopub.k.f2310 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L3e
            char[] r5 = new char[r8]
            int r0 = r10.length
            int r0 = r0 >>> 0
            char[] r4 = new char[r0]
            int[] r0 = com.soomla.traceback.integrations.mopub.k.f2311
            java.lang.Object r0 = r0.clone()
            int[] r0 = (int[]) r0
            r1 = r2
        L20:
            int r6 = r10.length
            if (r1 >= r6) goto La2
            r6 = 46
        L25:
            switch(r6) {
                case 46: goto L50;
                default: goto L28;
            }
        L28:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r4, r3, r11)
            int r1 = com.soomla.traceback.integrations.mopub.k.f2312
            int r1 = r1 + 25
            int r4 = r1 % 128
            com.soomla.traceback.integrations.mopub.k.f2310 = r4
            int r1 = r1 % 2
            if (r1 == 0) goto La0
        L39:
            switch(r3) {
                case 0: goto L9c;
                default: goto L3d;
            }
        L3d:
            return r0
        L3e:
            r0 = 4
            char[] r5 = new char[r0]
            int r0 = r10.length
            int r0 = r0 << 1
            char[] r4 = new char[r0]
            int[] r0 = com.soomla.traceback.integrations.mopub.k.f2311
            java.lang.Object r0 = r0.clone()
            int[] r0 = (int[]) r0
            r1 = r3
            goto L20
        L50:
            r6 = r10[r1]
            int r6 = r6 >> 16
            char r6 = (char) r6
            r5[r3] = r6
            r6 = r10[r1]
            char r6 = (char) r6
            r5[r2] = r6
            int r6 = r1 + 1
            r6 = r10[r6]
            int r6 = r6 >> 16
            char r6 = (char) r6
            r5[r9] = r6
            int r6 = r1 + 1
            r6 = r10[r6]
            char r6 = (char) r6
            r5[r8] = r6
            com.soomla.traceback.integrations.mopub.b.m1749(r5, r0, r3)
            int r6 = r1 << 1
            char r7 = r5[r3]
            r4[r6] = r7
            int r6 = r1 << 1
            int r6 = r6 + 1
            char r7 = r5[r2]
            r4[r6] = r7
            int r6 = r1 << 1
            int r6 = r6 + 2
            char r7 = r5[r9]
            r4[r6] = r7
            int r6 = r1 << 1
            int r6 = r6 + 3
            char r7 = r5[r8]
            r4[r6] = r7
            int r1 = r1 + 2
            int r6 = com.soomla.traceback.integrations.mopub.k.f2310
            int r6 = r6 + 101
            int r7 = r6 % 128
            com.soomla.traceback.integrations.mopub.k.f2312 = r7
            int r6 = r6 % 2
            if (r6 != 0) goto L20
            goto L20
        L9c:
            r1 = 0
            int r1 = r1.length
            goto L3d
        La0:
            r3 = r2
            goto L39
        La2:
            r6 = 8
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.mopub.k.m1800(int[], int):java.lang.String");
    }
}
