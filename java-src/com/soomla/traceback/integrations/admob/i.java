package com.soomla.traceback.integrations.admob;

import android.view.View;
import android.webkit.WebView;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.doubleclick.PublisherAdView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.Advertising;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes5.dex */
final class i extends a {

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static char[] f1887;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static int f1888;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static int f1889;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/admob/i;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/admob/i;-><clinit>()V");
            safedk_i_clinit_1f2b63007f901fed6c5198fe7941cf69();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/admob/i;-><clinit>()V");
        }
    }

    public static AdListener safedk_PublisherAdView_getAdListener_ff457337b97ab5cc96812ec678f33bb4(PublisherAdView p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->getAdListener()Lcom/google/android/gms/ads/AdListener;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->getAdListener()Lcom/google/android/gms/ads/AdListener;");
        AdListener adListener = p0.getAdListener();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->getAdListener()Lcom/google/android/gms/ads/AdListener;");
        return adListener;
    }

    public static String safedk_PublisherAdView_getAdUnitId_c33bb66d4b4efdddbba060b4f262d9e3(PublisherAdView p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->getAdUnitId()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->getAdUnitId()Ljava/lang/String;");
        String adUnitId = p0.getAdUnitId();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->getAdUnitId()Ljava/lang/String;");
        return adUnitId;
    }

    public static void safedk_PublisherAdView_setAdListener_f8e58c81d4a96bc0769ba9dfcd32b1f0(PublisherAdView p0, AdListener p1) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->setAdListener(Lcom/google/android/gms/ads/AdListener;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->setAdListener(Lcom/google/android/gms/ads/AdListener;)V");
            p0.setAdListener(p1);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->setAdListener(Lcom/google/android/gms/ads/AdListener;)V");
        }
    }

    static void safedk_i_clinit_1f2b63007f901fed6c5198fe7941cf69() {
        f1889 = 0;
        f1888 = 1;
        f1887 = new char[]{';', 'n', 'g', '_', ']', 'R', 'Y', 'k', 'f', 'm', 'n', 'j', 'g', 'k', 'b', 'Y', 'h', '^', 'X', 'R', '2', 'X', '^', 'h', 'Y', 'b', 'k', 'g', 'j', 'n', 'm', 'f', 'k', 'Y', 'R', ']', '_', 'g', 'n', 'a', 'Z', 'n', 's', 'l', 'i', 'i', 'k', 'b', 'Q', 'O', 'N', 'L', 'F', '0', '0'};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    i(f fVar) {
        super(fVar);
        m1523(new int[]{0, 20, 0, 0}, "\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001", true).intern();
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void setupListeners() {
        int i = f1888 + 107;
        f1889 = i % 128;
        switch (i % 2 != 0 ? (char) 29 : (char) 14) {
            case 29:
                m1438(m1523(new int[]{0, 20, 0, 0}, "\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001", true).intern());
                break;
            default:
                m1438(m1523(new int[]{0, 20, 0, 0}, "\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001", true).intern());
                break;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void register() {
        int i = f1889 + 7;
        f1888 = i % 128;
        if (i % 2 == 0) {
        }
        m1442(m1523(new int[]{0, 20, 0, 0}, "\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001", true).intern());
        int i2 = f1888 + 5;
        f1889 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                break;
            default:
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void destroy() {
        int i = f1888 + 125;
        f1889 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 0:
                m1444(m1523(new int[]{0, 20, 0, 0}, "\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001", true).intern());
                break;
            default:
                m1444(m1523(new int[]{0, 20, 0, 0}, "\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001", false).intern());
                break;
        }
        int i2 = f1888 + 49;
        f1889 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    @Override // com.soomla.traceback.integrations.admob.a
    /* JADX INFO: renamed from: ॱ */
    final Advertising.AdType mo1443() {
        Advertising.AdType adType;
        int i = f1889 + 41;
        f1888 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                adType = Advertising.AdType.BANNER;
                break;
            default:
                adType = Advertising.AdType.BANNER;
                int i2 = 93 / 0;
                break;
        }
        int i3 = f1888 + 17;
        f1889 = i3 % 128;
        if (i3 % 2 != 0) {
        }
        return adType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.soomla.traceback.integrations.admob.a
    /* JADX INFO: renamed from: ˎ */
    final String mo1437() {
        String name;
        Object obj = null;
        Object[] objArr = 0;
        int i = f1889 + 107;
        f1888 = i % 128;
        switch (i % 2 == 0 ? 'Y' : '@') {
            case '@':
                name = PublisherAdView.class.getName();
                break;
            default:
                name = PublisherAdView.class.getName();
                int length = (objArr == true ? 1 : 0).length;
                break;
        }
        int i2 = f1888 + 57;
        f1889 = i2 % 128;
        switch (i2 % 2 != 0 ? '2' : (char) 15) {
            default:
                super.hashCode();
            case 15:
                return name;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v15, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.webkit.WebView] */
    @Override // com.soomla.traceback.integrations.admob.a
    /* JADX INFO: renamed from: ˏ */
    final String mo1440(WebView webView) {
        int i = f1888 + 55;
        f1889 = i % 128;
        if (i % 2 != 0) {
        }
        int i2 = f1889 + 83;
        f1888 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
        }
        while (webView != 0 && !PublisherAdView.class.isInstance(webView)) {
            int i3 = f1889 + 99;
            f1888 = i3 % 128;
            if (i3 % 2 == 0) {
            }
            webView = (View) webView.getParent();
        }
        PublisherAdView publisherAdView = (PublisherAdView) webView;
        switch (publisherAdView != null ? '+' : '\b') {
            case '\b':
                return null;
            default:
                return safedk_PublisherAdView_getAdUnitId_c33bb66d4b4efdddbba060b4f262d9e3(publisherAdView);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0017, code lost:
    
        if (r0 != false) goto L8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.soomla.traceback.integrations.admob.a
    /* JADX INFO: renamed from: ˎ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final com.google.android.gms.ads.AdListener mo1436(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 0
            r1 = 0
            int r2 = com.soomla.traceback.integrations.admob.i.f1889
            int r2 = r2 + 1
            int r3 = r2 % 128
            com.soomla.traceback.integrations.admob.i.f1888 = r3
            int r2 = r2 % 2
            if (r2 != 0) goto L39
            r2 = r0
        Lf:
            switch(r2) {
                case 1: goto L2e;
                default: goto L12;
            }
        L12:
            boolean r0 = r5 instanceof com.google.android.gms.ads.doubleclick.PublisherAdView
            super.hashCode()
            if (r0 == 0) goto L35
        L19:
            com.google.android.gms.ads.doubleclick.PublisherAdView r5 = (com.google.android.gms.ads.doubleclick.PublisherAdView) r5
            com.google.android.gms.ads.AdListener r0 = safedk_PublisherAdView_getAdListener_ff457337b97ab5cc96812ec678f33bb4(r5)
            int r2 = com.soomla.traceback.integrations.admob.i.f1888
            int r2 = r2 + 35
            int r3 = r2 % 128
            com.soomla.traceback.integrations.admob.i.f1889 = r3
            int r2 = r2 % 2
            if (r2 == 0) goto L37
        L2c:
            int r1 = r1.length
        L2d:
            return r0
        L2e:
            boolean r2 = r5 instanceof com.google.android.gms.ads.doubleclick.PublisherAdView
            if (r2 == 0) goto L3b
        L32:
            switch(r0) {
                case 0: goto L19;
                default: goto L35;
            }
        L35:
            r0 = r1
            goto L2d
        L37:
            goto L2d
        L39:
            r2 = 1
            goto Lf
        L3b:
            r0 = 34
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.admob.i.mo1436(java.lang.Object):com.google.android.gms.ads.AdListener");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:14:0x0035. Please report as an issue. */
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
    final void mo1441(java.lang.Object r5, com.google.android.gms.ads.AdListener r6) {
        /*
            r4 = this;
            r1 = 1
            r0 = 0
            int r2 = com.soomla.traceback.integrations.admob.i.f1889
            int r2 = r2 + 117
            int r3 = r2 % 128
            com.soomla.traceback.integrations.admob.i.f1888 = r3
            int r2 = r2 % 2
            if (r2 != 0) goto Le
        Le:
            boolean r2 = r5 instanceof com.google.android.gms.ads.doubleclick.PublisherAdView
            if (r2 == 0) goto L39
            r2 = r0
        L13:
            switch(r2) {
                case 0: goto L18;
                default: goto L17;
            }
        L16:
        L17:
            return
        L18:
            int r2 = com.soomla.traceback.integrations.admob.i.f1888
            int r2 = r2 + 33
            int r3 = r2 % 128
            com.soomla.traceback.integrations.admob.i.f1889 = r3
            int r2 = r2 % 2
            if (r2 == 0) goto L24
        L24:
            com.google.android.gms.ads.doubleclick.PublisherAdView r5 = (com.google.android.gms.ads.doubleclick.PublisherAdView) r5
            safedk_PublisherAdView_setAdListener_f8e58c81d4a96bc0769ba9dfcd32b1f0(r5, r6)
            int r2 = com.soomla.traceback.integrations.admob.i.f1888
            int r2 = r2 + 21
            int r3 = r2 % 128
            com.soomla.traceback.integrations.admob.i.f1889 = r3
            int r2 = r2 % 2
            if (r2 == 0) goto L3b
        L35:
            switch(r0) {
                case 0: goto L16;
                default: goto L38;
            }
        L38:
            goto L16
        L39:
            r2 = r1
            goto L13
        L3b:
            r0 = r1
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.admob.i.mo1441(java.lang.Object, com.google.android.gms.ads.AdListener):void");
    }

    @Override // com.soomla.traceback.integrations.admob.a
    /* JADX INFO: renamed from: ˏ */
    final String mo1439() {
        int i = f1888 + 51;
        f1889 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                return m1523(new int[]{20, 35, 0, 27}, "\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001", true).intern();
            default:
                return m1523(new int[]{20, 35, 0, 27}, "\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001", false).intern();
        }
    }

    @Override // com.soomla.traceback.integrations.admob.a
    /* JADX INFO: renamed from: ˋ */
    final Object mo1435(WebView webView) {
        View view;
        int i = f1889 + 31;
        f1888 = i % 128;
        if (i % 2 == 0) {
        }
        View view2 = webView;
        while (true) {
            switch (view2 != null ? (char) 0 : (char) 1) {
                case 0:
                    switch (!PublisherAdView.class.isInstance(view2) ? (char) 7 : (char) 14) {
                        case 7:
                            int i2 = f1889 + 77;
                            f1888 = i2 % 128;
                            switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
                                case 1:
                                    view = (View) view2.getParent();
                                    Object obj = null;
                                    super.hashCode();
                                    break;
                                default:
                                    view = (View) view2.getParent();
                                    break;
                            }
                            view2 = view;
                            break;
                        default:
                            break;
                    }
                    break;
                default:
                    break;
            }
        }
        return view2;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0013  */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static String m1523(int[] iArr, String str, boolean z) throws UnsupportedEncodingException {
        Object bytes;
        char[] cArr;
        char c;
        char[] cArr2;
        int i = f1889 + 57;
        f1888 = i % 128;
        if (i % 2 == 0) {
            Object[] objArr = null;
            int length = objArr.length;
            if (str != null) {
                bytes = str.getBytes("ISO-8859-1");
            } else {
                bytes = str;
            }
        } else if (str == null) {
            bytes = str;
        } else {
            bytes = str.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        char[] cArr3 = new char[i3];
        System.arraycopy(f1887, i2, cArr3, 0, i3);
        switch (bArr != null ? (char) 4 : 'J') {
            case 'J':
                cArr = cArr3;
                break;
            default:
                int i6 = f1889 + 41;
                f1888 = i6 % 128;
                if (i6 % 2 == 0) {
                    c = 1;
                    cArr2 = new char[i3];
                } else {
                    c = 0;
                    cArr2 = new char[i3];
                }
                for (int i7 = 0; i7 < i3; i7++) {
                    if (bArr[i7] == 1) {
                        int i8 = f1889 + 63;
                        f1888 = i8 % 128;
                        switch (i8 % 2 == 0 ? (char) 22 : 'H') {
                            case 'H':
                                cArr2[i7] = (char) (((cArr3[i7] << 1) + 1) - c);
                                break;
                            default:
                                cArr2[i7] = (char) (((cArr3[i7] * 1) - 1) >>> c);
                                break;
                        }
                    } else {
                        cArr2[i7] = (char) ((cArr3[i7] << 1) - c);
                    }
                    c = cArr2[i7];
                }
                cArr = cArr2;
                break;
        }
        if (i5 > 0) {
            int i9 = f1888 + 35;
            f1889 = i9 % 128;
            if (i9 % 2 != 0) {
            }
            char[] cArr4 = new char[i3];
            System.arraycopy(cArr, 0, cArr4, 0, i3);
            System.arraycopy(cArr4, 0, cArr, i3 - i5, i5);
            System.arraycopy(cArr4, i5, cArr, 0, i3 - i5);
        }
        if (z) {
            char[] cArr5 = new char[i3];
            for (int i10 = 0; i10 < i3; i10++) {
                int i11 = f1889 + 85;
                f1888 = i11 % 128;
                if (i11 % 2 == 0) {
                }
                cArr5[i10] = cArr[(i3 - i10) - 1];
            }
            cArr = cArr5;
        }
        if (i4 > 0) {
            int i12 = f1889 + 89;
            f1888 = i12 % 128;
            int i13 = i12 % 2 == 0 ? 1 : 0;
            while (true) {
                switch (i13 < i3 ? (char) 16 : '\t') {
                    case 16:
                        cArr[i13] = (char) (cArr[i13] - iArr[2]);
                        i13++;
                        break;
                }
            }
        }
        return new String(cArr);
    }
}
