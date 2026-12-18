package com.soomla.traceback.integrations.admob;

import android.view.View;
import android.webkit.WebView;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.NativeExpressAdView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.Advertising;

/* JADX INFO: loaded from: classes5.dex */
final class j extends a {

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static int f1890;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static int f1891;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static int f1892;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/admob/j;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/admob/j;-><clinit>()V");
            safedk_j_clinit_4874f59ee1a2b9a38c6606dfe040a08f();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/admob/j;-><clinit>()V");
        }
    }

    public static AdListener safedk_NativeExpressAdView_getAdListener_bc1f6f3b8e75ecfdd378ff48607bceac(NativeExpressAdView p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/NativeExpressAdView;->getAdListener()Lcom/google/android/gms/ads/AdListener;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/NativeExpressAdView;->getAdListener()Lcom/google/android/gms/ads/AdListener;");
        AdListener adListener = p0.getAdListener();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/NativeExpressAdView;->getAdListener()Lcom/google/android/gms/ads/AdListener;");
        return adListener;
    }

    public static String safedk_NativeExpressAdView_getAdUnitId_dccf8d565af64aa354cc2d06d751c6d2(NativeExpressAdView p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/NativeExpressAdView;->getAdUnitId()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/NativeExpressAdView;->getAdUnitId()Ljava/lang/String;");
        String adUnitId = p0.getAdUnitId();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/NativeExpressAdView;->getAdUnitId()Ljava/lang/String;");
        return adUnitId;
    }

    public static void safedk_NativeExpressAdView_setAdListener_898a042ebc78fb4e12716bcd5708b3b3(NativeExpressAdView p0, AdListener p1) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/NativeExpressAdView;->setAdListener(Lcom/google/android/gms/ads/AdListener;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/NativeExpressAdView;->setAdListener(Lcom/google/android/gms/ads/AdListener;)V");
            p0.setAdListener(p1);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/NativeExpressAdView;->setAdListener(Lcom/google/android/gms/ads/AdListener;)V");
        }
    }

    static void safedk_j_clinit_4874f59ee1a2b9a38c6606dfe040a08f() {
        f1890 = 0;
        f1891 = 1;
        f1892 = 92;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    j(f fVar) {
        super(fVar);
        m1524(PsExtractor.AUDIO_STREAM, 18, true, 1, "\uffdd\u000f\u000f\u0001\u000e\f\u0014￡\u0001\u0012\u0005\u0010�￪\ufffe\u000b￩\u0000").intern();
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void setupListeners() {
        int i = f1891 + 47;
        f1890 = i % 128;
        switch (i % 2 != 0 ? ';' : 'V') {
            case ';':
                m1438(m1524(3798, 46, false, 0, "\uffdd\u000f\u000f\u0001\u000e\f\u0014￡\u0001\u0012\u0005\u0010�￪\ufffe\u000b￩\u0000").intern());
                break;
            default:
                m1438(m1524(PsExtractor.AUDIO_STREAM, 18, true, 1, "\uffdd\u000f\u000f\u0001\u000e\f\u0014￡\u0001\u0012\u0005\u0010�￪\ufffe\u000b￩\u0000").intern());
                break;
        }
        int i2 = f1891 + 97;
        f1890 = i2 % 128;
        switch (i2 % 2 != 0 ? 'L' : 'N') {
            case 'L':
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void register() {
        int i = f1890 + 67;
        f1891 = i % 128;
        switch (i % 2 == 0 ? 'A' : 'B') {
            case 'B':
                m1442(m1524(PsExtractor.AUDIO_STREAM, 18, true, 1, "\uffdd\u000f\u000f\u0001\u000e\f\u0014￡\u0001\u0012\u0005\u0010�￪\ufffe\u000b￩\u0000").intern());
                break;
            default:
                m1442(m1524(15977, 114, true, 1, "\uffdd\u000f\u000f\u0001\u000e\f\u0014￡\u0001\u0012\u0005\u0010�￪\ufffe\u000b￩\u0000").intern());
                break;
        }
        int i2 = f1890 + 77;
        f1891 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void destroy() {
        int i = f1890 + 73;
        f1891 = i % 128;
        switch (i % 2 == 0 ? (char) 26 : (char) 22) {
            case 26:
                m1444(m1524(24156, 38, false, 1, "\uffdd\u000f\u000f\u0001\u000e\f\u0014￡\u0001\u0012\u0005\u0010�￪\ufffe\u000b￩\u0000").intern());
                break;
            default:
                m1444(m1524(PsExtractor.AUDIO_STREAM, 18, true, 1, "\uffdd\u000f\u000f\u0001\u000e\f\u0014￡\u0001\u0012\u0005\u0010�￪\ufffe\u000b￩\u0000").intern());
                break;
        }
        int i2 = f1890 + 1;
        f1891 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                break;
            default:
                int i3 = 77 / 0;
                break;
        }
    }

    @Override // com.soomla.traceback.integrations.admob.a
    /* JADX INFO: renamed from: ॱ */
    final Advertising.AdType mo1443() {
        int i = f1890 + 83;
        f1891 = i % 128;
        if (i % 2 == 0) {
        }
        Advertising.AdType adType = Advertising.AdType.NATIVE_HTML;
        int i2 = f1891 + 119;
        f1890 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return adType;
    }

    @Override // com.soomla.traceback.integrations.admob.a
    /* JADX INFO: renamed from: ˎ */
    final String mo1437() {
        int i = f1891 + 101;
        f1890 = i % 128;
        switch (i % 2 != 0 ? '#' : '5') {
            case '#':
                String name = NativeExpressAdView.class.getName();
                Object[] objArr = null;
                int length = objArr.length;
                return name;
            default:
                return NativeExpressAdView.class.getName();
        }
    }

    @Override // com.soomla.traceback.integrations.admob.a
    /* JADX INFO: renamed from: ˏ */
    final String mo1440(WebView webView) {
        Object obj = null;
        int i = f1891 + 13;
        f1890 = i % 128;
        if (i % 2 != 0) {
        }
        View view = webView;
        while (view != null && !NativeExpressAdView.class.isInstance(view)) {
            int i2 = f1891 + 29;
            f1890 = i2 % 128;
            switch (i2 % 2 != 0 ? 'c' : (char) 25) {
                case 'c':
                    view = (View) view.getParent();
                    super.hashCode();
                    break;
                default:
                    view = (View) view.getParent();
                    break;
            }
        }
        NativeExpressAdView nativeExpressAdView = (NativeExpressAdView) view;
        switch (nativeExpressAdView != null ? (char) 14 : 'c') {
            case 14:
                return safedk_NativeExpressAdView_getAdUnitId_dccf8d565af64aa354cc2d06d751c6d2(nativeExpressAdView);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.soomla.traceback.integrations.admob.a
    /* JADX INFO: renamed from: ˎ */
    final AdListener mo1436(Object obj) {
        Object obj2 = null;
        Object[] objArr = 0;
        switch (obj instanceof NativeExpressAdView ? (char) 1 : (char) 0) {
            case 1:
                AdListener adListenerSafedk_NativeExpressAdView_getAdListener_bc1f6f3b8e75ecfdd378ff48607bceac = safedk_NativeExpressAdView_getAdListener_bc1f6f3b8e75ecfdd378ff48607bceac((NativeExpressAdView) obj);
                int i = f1890 + 79;
                f1891 = i % 128;
                switch (i % 2 == 0 ? 'Z' : '7') {
                    case 'Z':
                        super.hashCode();
                        return adListenerSafedk_NativeExpressAdView_getAdListener_bc1f6f3b8e75ecfdd378ff48607bceac;
                    default:
                        return adListenerSafedk_NativeExpressAdView_getAdListener_bc1f6f3b8e75ecfdd378ff48607bceac;
                }
            default:
                int i2 = f1890 + 41;
                f1891 = i2 % 128;
                if (i2 % 2 != 0) {
                    return null;
                }
                int length = (objArr == true ? 1 : 0).length;
                return null;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x002f. Please report as an issue. */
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
            int r0 = com.soomla.traceback.integrations.admob.j.f1890
            int r0 = r0 + 71
            int r1 = r0 % 128
            com.soomla.traceback.integrations.admob.j.f1891 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto Lc
        Lc:
            boolean r0 = r3 instanceof com.google.android.gms.ads.NativeExpressAdView
            if (r0 == 0) goto L4b
            r0 = 80
        L12:
            switch(r0) {
                case 80: goto L33;
                default: goto L16;
            }
        L15:
        L16:
            return
        L17:
            r0 = 53
        L19:
            switch(r0) {
                case 6: goto L41;
                default: goto L1c;
            }
        L1c:
            com.google.android.gms.ads.NativeExpressAdView r3 = (com.google.android.gms.ads.NativeExpressAdView) r3
            safedk_NativeExpressAdView_setAdListener_898a042ebc78fb4e12716bcd5708b3b3(r3, r4)
        L21:
            int r0 = com.soomla.traceback.integrations.admob.j.f1891
            int r0 = r0 + 13
            int r1 = r0 % 128
            com.soomla.traceback.integrations.admob.j.f1890 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L4e
            r0 = 13
        L2f:
            switch(r0) {
                case 14: goto L15;
                default: goto L32;
            }
        L32:
            goto L15
        L33:
            int r0 = com.soomla.traceback.integrations.admob.j.f1891
            int r0 = r0 + 5
            int r1 = r0 % 128
            com.soomla.traceback.integrations.admob.j.f1890 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L17
            r0 = 6
            goto L19
        L41:
            com.google.android.gms.ads.NativeExpressAdView r3 = (com.google.android.gms.ads.NativeExpressAdView) r3
            safedk_NativeExpressAdView_setAdListener_898a042ebc78fb4e12716bcd5708b3b3(r3, r4)
            r0 = 0
            super.hashCode()
            goto L21
        L4b:
            r0 = 96
            goto L12
        L4e:
            r0 = 14
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.admob.j.mo1441(java.lang.Object, com.google.android.gms.ads.AdListener):void");
    }

    @Override // com.soomla.traceback.integrations.admob.a
    /* JADX INFO: renamed from: ˏ */
    final String mo1439() {
        String strIntern;
        int i = f1890 + 101;
        f1891 = i % 128;
        switch (i % 2 == 0 ? (char) 25 : 'U') {
            case 'U':
                strIntern = m1524(187, 33, false, 3, "\u000f\u0006\u0013\ufff4\ufff0\ufff0￮￭￢\uffc1￢\u0005￮\u0010\u0003\uffef\u0002\u0015\n\u0017\u0006￦\u0019\u0011\u0013\u0006\u0014\u0014￭\n\u0014\u0015\u0006").intern();
                break;
            default:
                strIntern = m1524(26304, 49, true, 5, "\u000f\u0006\u0013\ufff4\ufff0\ufff0￮￭￢\uffc1￢\u0005￮\u0010\u0003\uffef\u0002\u0015\n\u0017\u0006￦\u0019\u0011\u0013\u0006\u0014\u0014￭\n\u0014\u0015\u0006").intern();
                break;
        }
        int i2 = f1890 + 5;
        f1891 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
            default:
                int i3 = 94 / 0;
            case 0:
                return strIntern;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0043 A[FALL_THROUGH, RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    /* JADX WARN: Code duplicated, block: B:25:0x0061  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v8, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v9, types: [android.view.ViewParent] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.webkit.WebView] */
    @Override // com.soomla.traceback.integrations.admob.a
    /* JADX INFO: renamed from: ˋ */
    final Object mo1435(WebView webView) {
        ?? r3;
        int i;
        ?? r5 = 0;
        ?? r6 = 0;
        ?? r7 = 0;
        int i2 = f1891 + 61;
        f1890 = i2 % 128;
        switch (i2 % 2 != 0 ? 'L' : '4') {
            case 'L':
                int length = r5.length;
                r3 = NativeExpressAdView.class;
                break;
            default:
                r3 = NativeExpressAdView.class;
                break;
        }
        while (webView != 0) {
            int i3 = f1891 + 39;
            f1890 = i3 % 128;
            if (i3 % 2 != 0) {
                boolean zIsInstance = r3.isInstance(webView);
                super.hashCode();
                switch (!zIsInstance ? '`' : (char) 0) {
                    case '`':
                        break;
                    default:
                        i = f1891 + 99;
                        f1890 = i % 128;
                        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
                            case 0:
                                super.hashCode();
                            default:
                                return webView;
                        }
                        break;
                }
                webView = (View) webView.getParent();
            } else if (r3.isInstance(webView)) {
                i = f1891 + 99;
                f1890 = i % 128;
                switch (i % 2 == 0 ? (char) 1 : (char) 0) {
                    case 0:
                        super.hashCode();
                    default:
                        return webView;
                }
            } else {
                webView = (View) webView.getParent();
            }
        }
        i = f1891 + 99;
        f1890 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 0:
                super.hashCode();
            default:
                return webView;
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
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static java.lang.String m1524(int r7, int r8, boolean r9, int r10, java.lang.String r11) {
        /*
            r3 = 1
            r2 = 0
            int r0 = com.soomla.traceback.integrations.admob.j.f1890
            int r0 = r0 + 123
            int r1 = r0 % 128
            com.soomla.traceback.integrations.admob.j.f1891 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto Le
        Le:
            if (r11 == 0) goto L2c
            char[] r0 = r11.toCharArray()
        L14:
            char[] r0 = (char[]) r0
            char[] r1 = new char[r8]
            r4 = r2
        L19:
            if (r4 >= r8) goto L2e
            char r5 = r0[r4]
            int r5 = r5 + r7
            char r5 = (char) r5
            r1[r4] = r5
            char r5 = r1[r4]
            int r6 = com.soomla.traceback.integrations.admob.j.f1892
            int r5 = r5 - r6
            char r5 = (char) r5
            r1[r4] = r5
            int r4 = r4 + 1
            goto L19
        L2c:
            r0 = r11
            goto L14
        L2e:
            if (r10 <= 0) goto L4b
            int r0 = com.soomla.traceback.integrations.admob.j.f1891
            int r0 = r0 + 73
            int r4 = r0 % 128
            com.soomla.traceback.integrations.admob.j.f1890 = r4
            int r0 = r0 % 2
            if (r0 == 0) goto L3c
        L3c:
            char[] r0 = new char[r8]
            java.lang.System.arraycopy(r1, r2, r0, r2, r8)
            int r4 = r8 - r10
            java.lang.System.arraycopy(r0, r2, r1, r4, r10)
            int r4 = r8 - r10
            java.lang.System.arraycopy(r0, r10, r1, r2, r4)
        L4b:
            if (r9 == 0) goto L87
            r0 = r2
        L4e:
            switch(r0) {
                case 0: goto L59;
                default: goto L51;
            }
        L51:
            r0 = r1
        L52:
            java.lang.String r1 = new java.lang.String
            r1.<init>(r0)
            return r1
        L59:
            char[] r0 = new char[r8]
            int r4 = com.soomla.traceback.integrations.admob.j.f1891
            int r4 = r4 + 39
            int r5 = r4 % 128
            com.soomla.traceback.integrations.admob.j.f1890 = r5
            int r4 = r4 % 2
            if (r4 == 0) goto L82
            r4 = 81
        L69:
            switch(r4) {
                case 43: goto L80;
                default: goto L6c;
            }
        L6c:
            r5 = r2
        L6d:
            if (r5 >= r8) goto L85
            r4 = r3
        L70:
            switch(r4) {
                case 1: goto L74;
                default: goto L73;
            }
        L73:
            goto L52
        L74:
            int r4 = r8 - r5
            int r4 = r4 + (-1)
            char r4 = r1[r4]
            r0[r5] = r4
            int r4 = r5 + 1
            r5 = r4
            goto L6d
        L80:
            r5 = r2
            goto L6d
        L82:
            r4 = 43
            goto L69
        L85:
            r4 = r2
            goto L70
        L87:
            r0 = r3
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.admob.j.m1524(int, int, boolean, int, java.lang.String):java.lang.String");
    }
}
