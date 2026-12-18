package com.soomla.traceback.integrations.admob;

import android.view.View;
import android.webkit.WebView;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.Advertising;

/* JADX INFO: loaded from: classes4.dex */
final class b extends a {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static int f1774;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static int f1775;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static long f1776;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static char[] f1777;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/admob/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/admob/b;-><clinit>()V");
            safedk_b_clinit_338221816e09f0d4b8564e532082295e();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/admob/b;-><clinit>()V");
        }
    }

    public static AdListener safedk_AdView_getAdListener_6454877f63bd48c17c9cb2b924030d02(AdView p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdView;->getAdListener()Lcom/google/android/gms/ads/AdListener;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdView;->getAdListener()Lcom/google/android/gms/ads/AdListener;");
        AdListener adListener = p0.getAdListener();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdView;->getAdListener()Lcom/google/android/gms/ads/AdListener;");
        return adListener;
    }

    public static String safedk_AdView_getAdUnitId_e8a86a19419538a550074dd8b624cb94(AdView p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdView;->getAdUnitId()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdView;->getAdUnitId()Ljava/lang/String;");
        String adUnitId = p0.getAdUnitId();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdView;->getAdUnitId()Ljava/lang/String;");
        return adUnitId;
    }

    public static void safedk_AdView_setAdListener_a438c40ab60420c2b347b47adf8edb3c(AdView p0, AdListener p1) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdView;->setAdListener(Lcom/google/android/gms/ads/AdListener;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdView;->setAdListener(Lcom/google/android/gms/ads/AdListener;)V");
            p0.setAdListener(p1);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdView;->setAdListener(Lcom/google/android/gms/ads/AdListener;)V");
        }
    }

    static void safedk_b_clinit_338221816e09f0d4b8564e532082295e() {
        f1775 = 0;
        f1774 = 1;
        f1776 = -2942615987545673543L;
        f1777 = new char[]{9449, 21621, 50583, 30444, 58926, 6007, 32927, 12745, 41230, 53836, 17376, 59036, 38457, 2034, 46249, 9319, 54547, 17081, 62337, 25443, 4099, 33178, 12638, 44577, 24523, 52415, 31862, 60730, 39668, 2945, 47901, 10440, 55702, 18764, 50750, 30706, 58540};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    b(f fVar) {
        super(fVar);
        m1446(0, (char) 9384, 11).intern();
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void setupListeners() {
        int i = f1775 + 39;
        f1774 = i % 128;
        if (i % 2 == 0) {
        }
        m1438(m1446(0, (char) 9384, 11).intern());
        int i2 = f1775 + 101;
        f1774 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
            case 0:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void register() {
        int i = f1775 + 39;
        f1774 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                m1442(m1446(1, (char) 9384, 72).intern());
                break;
            default:
                m1442(m1446(0, (char) 9384, 11).intern());
                break;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void destroy() {
        int i = f1775 + 71;
        f1774 = i % 128;
        if (i % 2 == 0) {
        }
        m1444(m1446(0, (char) 9384, 11).intern());
        int i2 = f1774 + 87;
        f1775 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    @Override // com.soomla.traceback.integrations.admob.a
    /* JADX INFO: renamed from: ॱ */
    final Advertising.AdType mo1443() {
        int i = f1774 + 39;
        f1775 = i % 128;
        switch (i % 2 != 0 ? '\n' : '?') {
            case '\n':
                Advertising.AdType adType = Advertising.AdType.BANNER;
                Object obj = null;
                super.hashCode();
                return adType;
            default:
                return Advertising.AdType.BANNER;
        }
    }

    @Override // com.soomla.traceback.integrations.admob.a
    /* JADX INFO: renamed from: ˎ */
    final String mo1437() {
        int i = f1774 + 49;
        f1775 = i % 128;
        if (i % 2 != 0) {
        }
        String name = AdView.class.getName();
        int i2 = f1774 + 71;
        f1775 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return name;
    }

    @Override // com.soomla.traceback.integrations.admob.a
    /* JADX INFO: renamed from: ˏ */
    final String mo1440(WebView webView) {
        Object obj = null;
        View view = webView;
        while (true) {
            switch (view != null ? '\r' : '#') {
                case '#':
                    break;
                default:
                    switch (!AdView.class.isInstance(view) ? (char) 1 : (char) 0) {
                        case 1:
                            view = (View) view.getParent();
                            break;
                    }
                    break;
            }
        }
        AdView adView = (AdView) view;
        if (adView == null) {
            int i = f1775 + 27;
            f1774 = i % 128;
            if (i % 2 != 0) {
                return null;
            }
            int i2 = 77 / 0;
            return null;
        }
        String strSafedk_AdView_getAdUnitId_e8a86a19419538a550074dd8b624cb94 = safedk_AdView_getAdUnitId_e8a86a19419538a550074dd8b624cb94(adView);
        int i3 = f1774 + 89;
        f1775 = i3 % 128;
        if (i3 % 2 == 0) {
            return strSafedk_AdView_getAdUnitId_e8a86a19419538a550074dd8b624cb94;
        }
        super.hashCode();
        return strSafedk_AdView_getAdUnitId_e8a86a19419538a550074dd8b624cb94;
    }

    @Override // com.soomla.traceback.integrations.admob.a
    /* JADX INFO: renamed from: ˎ */
    final AdListener mo1436(Object obj) {
        Object obj2 = null;
        int i = f1774 + 103;
        f1775 = i % 128;
        if (i % 2 != 0) {
        }
        switch (obj instanceof AdView ? (char) 1 : (char) 0) {
            case 0:
                return null;
            default:
                int i2 = f1775 + 117;
                f1774 = i2 % 128;
                switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
                    case 0:
                        return safedk_AdView_getAdListener_6454877f63bd48c17c9cb2b924030d02((AdView) obj);
                    default:
                        AdListener adListenerSafedk_AdView_getAdListener_6454877f63bd48c17c9cb2b924030d02 = safedk_AdView_getAdListener_6454877f63bd48c17c9cb2b924030d02((AdView) obj);
                        super.hashCode();
                        return adListenerSafedk_AdView_getAdListener_6454877f63bd48c17c9cb2b924030d02;
                }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:13:0x0033. Please report as an issue. */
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
    @Override // com.soomla.traceback.integrations.admob.a
    /* JADX INFO: renamed from: ˏ */
    final void mo1441(java.lang.Object r3, com.google.android.gms.ads.AdListener r4) {
        /*
            r2 = this;
            int r0 = com.soomla.traceback.integrations.admob.b.f1774
            int r0 = r0 + 33
            int r1 = r0 % 128
            com.soomla.traceback.integrations.admob.b.f1775 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto Lc
        Lc:
            boolean r0 = r3 instanceof com.google.android.gms.ads.AdView
            if (r0 == 0) goto L3a
            r0 = 1
        L11:
            switch(r0) {
                case 0: goto L36;
                default: goto L14;
            }
        L14:
            int r0 = com.soomla.traceback.integrations.admob.b.f1775
            int r0 = r0 + 13
            int r1 = r0 % 128
            com.soomla.traceback.integrations.admob.b.f1774 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L20
        L20:
            com.google.android.gms.ads.AdView r3 = (com.google.android.gms.ads.AdView) r3
            safedk_AdView_setAdListener_a438c40ab60420c2b347b47adf8edb3c(r3, r4)
            int r0 = com.soomla.traceback.integrations.admob.b.f1774
            int r0 = r0 + 25
            int r1 = r0 % 128
            com.soomla.traceback.integrations.admob.b.f1775 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L37
            r0 = 9
        L33:
            switch(r0) {
                case 9: goto L36;
                default: goto L36;
            }
        L36:
            return
        L37:
            r0 = 40
            goto L33
        L3a:
            r0 = 0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.admob.b.mo1441(java.lang.Object, com.google.android.gms.ads.AdListener):void");
    }

    @Override // com.soomla.traceback.integrations.admob.a
    /* JADX INFO: renamed from: ˏ */
    final String mo1439() {
        int i = f1775 + 107;
        f1774 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                return m1446(72, (char) 59087, 66).intern();
            default:
                return m1446(11, (char) 59087, 26).intern();
        }
    }

    @Override // com.soomla.traceback.integrations.admob.a
    /* JADX INFO: renamed from: ˋ */
    final Object mo1435(WebView webView) {
        int i = f1774 + 119;
        f1775 = i % 128;
        if (i % 2 != 0) {
        }
        for (View view = webView; view != null; view = (View) view.getParent()) {
            int i2 = f1774 + 51;
            f1775 = i2 % 128;
            switch (i2 % 2 != 0 ? 'Q' : (char) 20) {
                case 20:
                    if (AdView.class.isInstance(view)) {
                        return view;
                    }
                    break;
                    break;
                default:
                    int i3 = 86 / 0;
                    switch (!AdView.class.isInstance(view) ? (char) 0 : (char) 1) {
                        case 0:
                            break;
                        default:
                            return view;
                    }
                    break;
            }
        }
        return view;
    }

    /* JADX WARN: Switch 'out' block B:3:0x0004 for B:5:0x0008 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static String m1446(int i, char c, int i2) {
        int i3;
        char[] cArr = new char[i2];
        int i4 = 0;
        while (true) {
            switch (i4 < i2 ? '\b' : 'F') {
                case '\b':
                    int i5 = f1775 + 87;
                    f1774 = i5 % 128;
                    switch (i5 % 2 == 0 ? (char) 1 : (char) 0) {
                        case 0:
                            cArr[i4] = (char) ((((long) f1777[i + i4]) ^ (((long) i4) * f1776)) ^ ((long) c));
                            i3 = i4 + 1;
                            break;
                        default:
                            cArr[i4] = (char) ((((long) f1777[i >> i4]) + (((long) i4) ^ f1776)) * ((long) c));
                            i3 = i4 + 39;
                            break;
                    }
                    i4 = i3;
                    break;
            }
            String str = new String(cArr);
            int i6 = f1775 + 23;
            f1774 = i6 % 128;
            if (i6 % 2 == 0) {
            }
            return str;
        }
    }
}
