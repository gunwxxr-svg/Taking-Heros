package com.soomla.traceback.i;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.webkit.WebView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.LogUtils;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class ar extends aw {

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static String f972;

    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    private static int f973;

    /* JADX INFO: renamed from: ͺ, reason: contains not printable characters */
    private static long f974;

    /* JADX INFO: renamed from: ॱˊ, reason: contains not printable characters */
    private static char[] f975;

    /* JADX INFO: renamed from: ᐝॱ, reason: contains not printable characters */
    private static int f976;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private boolean f977;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private boolean f978;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private boolean f979;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private int f980;

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    private boolean f981;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private o f982;

    /* JADX INFO: renamed from: ˋॱ, reason: contains not printable characters */
    private boolean f983;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private String f984;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private Class f985;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private boolean f986;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private boolean f987;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/ar;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/ar;-><clinit>()V");
            safedk_ar_clinit_eae7bfa1b07dd17643fdd56e123110d6();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/ar;-><clinit>()V");
        }
    }

    @Override // com.soomla.traceback.i.aw
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    protected final void mo807(JSONObject jSONObject, WebView webView) {
        int i = f973 + 1;
        f976 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ boolean m790(ar arVar) {
        boolean z;
        int i = f976 + 15;
        f973 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 0:
                z = arVar.f987;
                Object[] objArr = null;
                int length = objArr.length;
                break;
            default:
                z = arVar.f987;
                break;
        }
        int i2 = f976 + 103;
        f973 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return z;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ WebView m791(ar arVar, List list, boolean z) {
        int i = f973 + 9;
        f976 = i % 128;
        if (i % 2 == 0) {
        }
        WebView webViewM793 = arVar.m793((List<WebView>) list, z);
        int i2 = f976 + 17;
        f973 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return webViewM793;
    }

    ar(Context context, af afVar, o oVar, String str, String str2) {
        super(context, afVar, str2);
        this.f978 = false;
        this.f986 = false;
        this.f979 = false;
        this.f983 = false;
        this.f981 = false;
        this.f982 = oVar;
        try {
            this.f985 = Class.forName(str);
        } catch (ClassNotFoundException e) {
            LogUtils.LogError(m789(0, 30, (char) 3804).intern(), new StringBuilder().append(m789(30, 29, (char) 55751).intern()).append(str).append(m789(59, 2, (char) 33239).intern()).append(e.getLocalizedMessage()).toString());
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final void m801(String str, boolean z, boolean z2, List<String> list, String str2, int i, boolean z3, List<String> list2, boolean z4, boolean z5, boolean z6, boolean z7) {
        int i2 = f973 + 53;
        f976 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                super.m860(str, z, z2, list, list2, z5, z6, null, z7);
                this.f984 = str2;
                this.f980 = i;
                this.f987 = z3;
                this.f977 = z4;
                Object[] objArr = null;
                int length = objArr.length;
                break;
            default:
                super.m860(str, z, z2, list, list2, z5, z6, null, z7);
                this.f984 = str2;
                this.f980 = i;
                this.f987 = z3;
                this.f977 = z4;
                break;
        }
        int i3 = f976 + 113;
        f973 = i3 % 128;
        switch (i3 % 2 != 0 ? '\"' : (char) 26) {
            case 26:
                break;
            default:
                Object[] objArr2 = null;
                int length2 = objArr2.length;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:20:0x0044  */
    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX WARN: Code duplicated, block: B:26:0x005b  */
    /* JADX WARN: Code duplicated, block: B:27:0x005e  */
    /* JADX WARN: Code duplicated, block: B:29:0x006a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0081  */
    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final void m796(Activity activity, Bundle bundle) {
        char c;
        int i;
        char c2;
        int i2;
        int i3 = f973 + 49;
        f976 = i3 % 128;
        if (i3 % 2 != 0) {
            switch (activity != null ? (char) 26 : 'V') {
                case 'V':
                    break;
                default:
                    if (m788(activity.getClass().getName())) {
                        c = 5;
                    } else {
                        c = 21;
                    }
                    switch (c) {
                        case 5:
                            i = f976 + 3;
                            f973 = i % 128;
                            if (i % 2 != 0) {
                            }
                            this.f986 = false;
                            this.f979 = false;
                            if (bundle != null) {
                                c2 = 'Y';
                            } else {
                                c2 = '7';
                            }
                            switch (c2) {
                                case 'Y':
                                    this.f978 = bundle.getBoolean(f972);
                                    if (this.f978) {
                                        i2 = f973 + 19;
                                        f976 = i2 % 128;
                                        if (i2 % 2 == 0) {
                                        }
                                        this.f979 = true;
                                    }
                                    this.f981 = true;
                                    return;
                                default:
                                    this.f978 = false;
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            int i4 = 97 / 0;
            switch (activity != null ? (char) 1 : (char) 0) {
                case 0:
                    break;
                default:
                    if (m788(activity.getClass().getName())) {
                        c = 5;
                    } else {
                        c = 21;
                    }
                    switch (c) {
                        case 5:
                            i = f976 + 3;
                            f973 = i % 128;
                            if (i % 2 != 0) {
                            }
                            this.f986 = false;
                            this.f979 = false;
                            if (bundle != null) {
                                c2 = 'Y';
                            } else {
                                c2 = '7';
                            }
                            switch (c2) {
                                case 'Y':
                                    this.f978 = bundle.getBoolean(f972);
                                    if (this.f978) {
                                        i2 = f973 + 19;
                                        f976 = i2 % 128;
                                        if (i2 % 2 == 0) {
                                        }
                                        this.f979 = true;
                                    }
                                    this.f981 = true;
                                    return;
                                default:
                                    this.f978 = false;
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        int i5 = f976 + 81;
        f973 = i5 % 128;
        if (i5 % 2 != 0) {
            Object obj = null;
            super.hashCode();
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:17:0x003a. Please report as an issue. */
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
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final void m798(android.app.Activity r3, android.os.Bundle r4) {
        /*
            r2 = this;
            int r0 = com.soomla.traceback.i.ar.f976
            int r0 = r0 + 43
            int r1 = r0 % 128
            com.soomla.traceback.i.ar.f973 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto Lc
        Lc:
            if (r3 == 0) goto L55
            r0 = 25
        L10:
            switch(r0) {
                case 25: goto L15;
                default: goto L14;
            }
        L13:
        L14:
            return
        L15:
            java.lang.Class r0 = r3.getClass()
            java.lang.String r0 = r0.getName()
            boolean r0 = r2.m788(r0)
            if (r0 == 0) goto L13
            if (r4 == 0) goto L58
            r0 = 3
        L26:
            switch(r0) {
                case 3: goto L3e;
                default: goto L29;
            }
        L29:
            r0 = 1
            r2.f983 = r0
            int r0 = com.soomla.traceback.i.ar.f973
            int r0 = r0 + 103
            int r1 = r0 % 128
            com.soomla.traceback.i.ar.f976 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L52
            r0 = 11
        L3a:
            switch(r0) {
                case 11: goto L13;
                default: goto L3d;
            }
        L3d:
            goto L13
        L3e:
            int r0 = com.soomla.traceback.i.ar.f973
            int r0 = r0 + 41
            int r1 = r0 % 128
            com.soomla.traceback.i.ar.f976 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L4a
        L4a:
            java.lang.String r0 = com.soomla.traceback.i.ar.f972
            boolean r1 = r2.f978
            r4.putBoolean(r0, r1)
            goto L29
        L52:
            r0 = 58
            goto L3a
        L55:
            r0 = 96
            goto L10
        L58:
            r0 = 65
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.ar.m798(android.app.Activity, android.os.Bundle):void");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0082 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:31:0x0090  */
    /* JADX WARN: Code duplicated, block: B:33:0x0095  */
    /* JADX WARN: Code duplicated, block: B:35:0x009b  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b1 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:58:0x0100  */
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
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final void m795(final android.app.Activity r8) {
        /*
            Method dump skipped, instruction units count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.ar.m795(android.app.Activity):void");
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022  */
    /* JADX WARN: Code duplicated, block: B:13:0x002a  */
    /* JADX WARN: Code duplicated, block: B:18:0x0034  */
    /* JADX WARN: Code duplicated, block: B:20:0x0040  */
    /* JADX WARN: Code duplicated, block: B:22:0x0045  */
    /* JADX WARN: Code duplicated, block: B:23:0x0051  */
    /* JADX WARN: Code duplicated, block: B:25:0x0064  */
    /* JADX WARN: Code duplicated, block: B:28:0x002b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private WebView m793(List<WebView> list, boolean z) {
        int i;
        char c;
        WebView webView = null;
        int i2 = f973 + 67;
        f976 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 21 / 0;
            switch (list == null ? '4' : 'I') {
                default:
                    for (WebView webView2 : list) {
                        if (webView == null) {
                            webView = webView2;
                        }
                        m857(webView2);
                    }
                    if (z) {
                        i = f973 + 77;
                        f976 = i % 128;
                        if (i % 2 == 0) {
                            c = 'E';
                        } else {
                            c = 'M';
                        }
                        switch (c) {
                            case 'E':
                                m859(Integer.toHexString(webView.hashCode()));
                                int i4 = 47 / 0;
                                break;
                            default:
                                m859(Integer.toHexString(webView.hashCode()));
                                break;
                        }
                    }
                case '4':
                    return webView;
            }
        } else if (list != null) {
            while (r2.hasNext()) {
                if (webView == null) {
                    webView = webView2;
                }
                m857(webView2);
            }
            if (z) {
                i = f973 + 77;
                f976 = i % 128;
                if (i % 2 == 0) {
                    c = 'E';
                } else {
                    c = 'M';
                }
                switch (c) {
                    case 'E':
                        m859(Integer.toHexString(webView.hashCode()));
                        int i5 = 47 / 0;
                        break;
                    default:
                        m859(Integer.toHexString(webView.hashCode()));
                        break;
                }
            }
        }
        return webView;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:13:0x0034. Please report as an issue. */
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
    @Override // com.soomla.traceback.i.aw
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    protected final void mo805(android.webkit.WebView r5) {
        /*
            r4 = this;
            r0 = 1
            r1 = 0
            int r2 = com.soomla.traceback.i.ar.f973
            int r2 = r2 + 51
            int r3 = r2 % 128
            com.soomla.traceback.i.ar.f976 = r3
            int r2 = r2 % 2
            if (r2 != 0) goto Le
        Le:
            boolean r2 = r4.m864()
            if (r2 == 0) goto L38
            r2 = r0
        L15:
            switch(r2) {
                case 1: goto L19;
                default: goto L18;
            }
        L18:
            return
        L19:
            int r2 = com.soomla.traceback.i.ar.f976
            int r2 = r2 + 73
            int r3 = r2 % 128
            com.soomla.traceback.i.ar.f973 = r3
            int r2 = r2 % 2
            if (r2 == 0) goto L25
        L25:
            super.mo805(r5)
            int r2 = com.soomla.traceback.i.ar.f973
            int r2 = r2 + 55
            int r3 = r2 % 128
            com.soomla.traceback.i.ar.f976 = r3
            int r2 = r2 % 2
            if (r2 != 0) goto L3a
        L34:
            switch(r0) {
                case 1: goto L18;
                default: goto L37;
            }
        L37:
            goto L18
        L38:
            r2 = r1
            goto L15
        L3a:
            r0 = r1
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.ar.mo805(android.webkit.WebView):void");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:13:0x0046. Please report as an issue. */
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
    protected final void m808(android.app.Activity r4) {
        /*
            r3 = this;
            r1 = 0
            if (r4 == 0) goto L5a
            r0 = 1
        L4:
            switch(r0) {
                case 0: goto L49;
                default: goto L7;
            }
        L7:
            java.lang.Class r0 = r4.getClass()
            java.lang.String r0 = r0.getName()
            boolean r0 = r3.m788(r0)
            if (r0 == 0) goto L49
            int r0 = com.soomla.traceback.i.ar.f973
            int r0 = r0 + 65
            int r2 = r0 % 128
            com.soomla.traceback.i.ar.f976 = r2
            int r0 = r0 % 2
            if (r0 != 0) goto L21
        L21:
            r0 = 72
            r2 = 10
            java.lang.String r0 = m789(r0, r2, r1)
            java.lang.String r0 = r0.intern()
            java.lang.Class r1 = r4.getClass()
            java.lang.String r1 = r1.getName()
            r3.m792(r0, r1)
            int r0 = com.soomla.traceback.i.ar.f976
            int r0 = r0 + 73
            int r1 = r0 % 128
            com.soomla.traceback.i.ar.f973 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L57
            r0 = 93
        L46:
            switch(r0) {
                case 57: goto L49;
                default: goto L49;
            }
        L49:
            int r0 = com.soomla.traceback.i.ar.f973
            int r0 = r0 + 105
            int r1 = r0 % 128
            com.soomla.traceback.i.ar.f976 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L55
        L55:
        L56:
            return
        L57:
            r0 = 57
            goto L46
        L5a:
            r0 = r1
            goto L4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.ar.m808(android.app.Activity):void");
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    protected final void m799(String str) {
        int i = f976 + 21;
        f973 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                m788(str);
                Object obj = null;
                super.hashCode();
                break;
            default:
                m788(str);
                break;
        }
        int i2 = f976 + 67;
        f973 = i2 % 128;
        if (i2 % 2 != 0) {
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
    protected final void m804(android.app.Activity r5) {
        /*
            r4 = this;
            r1 = 1
            r2 = 0
            if (r5 == 0) goto L7d
            r0 = r1
        L5:
            switch(r0) {
                case 0: goto L46;
                default: goto L8;
            }
        L8:
            int r0 = com.soomla.traceback.i.ar.f973
            int r0 = r0 + 117
            int r3 = r0 % 128
            com.soomla.traceback.i.ar.f976 = r3
            int r0 = r0 % 2
            if (r0 != 0) goto L7b
            r0 = r1
        L15:
            switch(r0) {
                case 0: goto L48;
                default: goto L18;
            }
        L18:
            java.lang.Class r0 = r5.getClass()
            java.lang.String r0 = r0.getName()
            boolean r0 = r4.m788(r0)
            r3 = 93
            int r3 = r3 / 0
            if (r0 == 0) goto L46
        L2a:
            boolean r0 = r4.f979
            if (r0 == 0) goto L46
            int r0 = com.soomla.traceback.i.ar.f976
            int r0 = r0 + 75
            int r3 = r0 % 128
            com.soomla.traceback.i.ar.f973 = r3
            int r0 = r0 % 2
            if (r0 == 0) goto L57
            boolean r0 = r4.f983
            r3 = 12
            int r3 = r3 / 0
            if (r0 != 0) goto L79
            r0 = r1
        L43:
            switch(r0) {
                case 1: goto L5b;
                default: goto L47;
            }
        L46:
        L47:
            return
        L48:
            java.lang.Class r0 = r5.getClass()
            java.lang.String r0 = r0.getName()
            boolean r0 = r4.m788(r0)
            if (r0 == 0) goto L46
            goto L2a
        L57:
            boolean r0 = r4.f983
            if (r0 != 0) goto L46
        L5b:
            boolean r0 = r5.isFinishing()
            if (r0 == 0) goto L46
            android.webkit.WebView r0 = r4.m862()
            r4.f978 = r2
            r4.f986 = r1
            super.mo809(r0, r5)
            int r0 = com.soomla.traceback.i.ar.f976
            int r0 = r0 + 73
            int r1 = r0 % 128
            com.soomla.traceback.i.ar.f973 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L46
            goto L46
        L79:
            r0 = r2
            goto L43
        L7b:
            r0 = r2
            goto L15
        L7d:
            r0 = r2
            goto L5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.ar.m804(android.app.Activity):void");
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private void m792(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m789(82, 7, (char) 0).intern(), str2);
            int i = f973 + 95;
            f976 = i % 128;
            if (i % 2 == 0) {
            }
        } catch (JSONException e) {
            LogUtils.LogError(m789(0, 30, (char) 3804).intern(), new StringBuilder().append(m789(97, 36, (char) 0).intern()).append(e.getLocalizedMessage()).toString());
        }
        this.f982.m1199(str, jSONObject);
        int i2 = f973 + 43;
        f976 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
            case 0:
                break;
            default:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0036  */
    /* JADX WARN: Code duplicated, block: B:26:0x0092  */
    /* JADX WARN: Code duplicated, block: B:28:0x009b  */
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private boolean m788(String str) {
        char c;
        int i;
        try {
            Class<?> cls = Class.forName(str);
            int i2 = f976 + 61;
            f973 = i2 % 128;
            switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
                case 0:
                    switch (this.f985 == null ? (char) 0 : (char) 1) {
                        case 0:
                            break;
                        default:
                            if (this.f977) {
                                c = '@';
                            } else {
                                c = '*';
                            }
                            switch (c) {
                                case '*':
                                    break;
                                default:
                                    i = f976 + 13;
                                    f973 = i % 128;
                                    if (i % 2 != 0) {
                                        return this.f985.equals(cls);
                                    }
                                    boolean zEquals = this.f985.equals(cls);
                                    Object[] objArr = null;
                                    int length = objArr.length;
                                    return zEquals;
                            }
                            break;
                    }
                    return this.f985.isAssignableFrom(cls);
                default:
                    int i3 = 69 / 0;
                    switch (this.f985 == null ? (char) 0 : (char) 1) {
                        case 0:
                            break;
                        default:
                            if (this.f977) {
                                c = '@';
                            } else {
                                c = '*';
                            }
                            switch (c) {
                                case '*':
                                    break;
                                default:
                                    i = f976 + 13;
                                    f973 = i % 128;
                                    if (i % 2 != 0) {
                                        return this.f985.equals(cls);
                                    }
                                    boolean zEquals2 = this.f985.equals(cls);
                                    Object[] objArr2 = null;
                                    int length2 = objArr2.length;
                                    return zEquals2;
                            }
                            break;
                    }
                    return this.f985.isAssignableFrom(cls);
            }
        } catch (ClassNotFoundException e) {
            LogUtils.LogError(m789(0, 30, (char) 3804).intern(), new StringBuilder().append(m789(133, 37, (char) 0).intern()).append(str).append(m789(59, 2, (char) 33239).intern()).append(str).toString());
            return false;
        }
    }

    @Override // com.soomla.traceback.i.aw
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    protected final void mo806(WebView webView, Object obj) {
        int i = f973 + 35;
        f976 = i % 128;
        if (i % 2 == 0) {
        }
        switch (!this.f978 ? '?' : '\b') {
            case '?':
                this.f978 = true;
                this.f986 = false;
                super.mo806(webView, obj);
                int i2 = f973 + 35;
                f976 = i2 % 128;
                if (i2 % 2 == 0) {
                }
                break;
            default:
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(bb.f1215, true);
                } catch (JSONException e) {
                    LogUtils.LogError(m789(0, 30, (char) 3804).intern(), new StringBuilder().append(m789(170, 32, (char) 0).intern()).append(e.getLocalizedMessage()).toString());
                }
                super.m861(jSONObject, webView, obj);
                break;
        }
    }

    @Override // com.soomla.traceback.i.aw
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    protected final void mo809(WebView webView, Object obj) {
        int i = f976 + 41;
        f973 = i % 128;
        if (i % 2 != 0) {
        }
        this.f978 = false;
        this.f986 = true;
        super.mo809(webView, obj);
        int i2 = f976 + 61;
        f973 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                break;
            default:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    @Override // com.soomla.traceback.i.aw
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    protected final boolean mo802() {
        int i = f973 + 27;
        f976 = i % 128;
        if (i % 2 == 0) {
        }
        boolean z = this.f986;
        int i2 = f973 + 33;
        f976 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return z;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x000e. Please report as an issue. */
    @Override // com.soomla.traceback.i.aw
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    protected final boolean mo800() {
        int i = f976 + 29;
        f973 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
        }
        int i2 = f976 + 65;
        f973 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return false;
    }

    @Override // com.soomla.traceback.i.aw
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    protected final String mo803(String str) {
        int i = f976 + 13;
        f973 = i % 128;
        switch (i % 2 != 0 ? 'F' : (char) 20) {
            case 'F':
                int i2 = 17 / 0;
                break;
        }
        return m855(str);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    protected final void m797(Activity activity) {
        int i = f973 + 69;
        f976 = i % 128;
        if (i % 2 == 0) {
        }
        if (activity == null || !m788(activity.getClass().getName())) {
            return;
        }
        switch (this.f979 ? '=' : '0') {
            case '=':
                int i2 = f976 + 31;
                f973 = i2 % 128;
                if (i2 % 2 != 0) {
                }
                switch (this.f978 ? (char) 3 : (char) 25) {
                    case 25:
                        break;
                    default:
                        if (activity.isFinishing()) {
                            WebView webView = m862();
                            this.f978 = false;
                            this.f986 = true;
                            super.mo809(webView, activity);
                        }
                        break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ List m794(ar arVar, Activity activity) {
        List listM1023;
        Object obj = null;
        int i = f973 + 117;
        f976 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                listM1023 = bs.m1023(activity, WebView.class, arVar.f980, arVar.f984, false, true, null);
                break;
            default:
                listM1023 = bs.m1023(activity, WebView.class, arVar.f980, arVar.f984, false, false, null);
                break;
        }
        int i2 = f976 + 29;
        f973 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 21 : '\n') {
            default:
                super.hashCode();
            case '\n':
                return listM1023;
        }
    }

    static void safedk_ar_clinit_eae7bfa1b07dd17643fdd56e123110d6() {
        f973 = 0;
        f976 = 1;
        f974 = 854585515373735493L;
        f975 = new char[]{3727, 41174, 21017, 1118, 46980, 27076, 7010, 52584, 31889, 11987, 49208, 29250, 9605, 55082, 35163, 14516, 60152, 39968, 20080, 57770, 37836, 17676, 63358, 42630, 22743, 2581, 48571, 28661, 309, 45951, 55682, 30704, 34111, 54119, 24737, 48830, 52277, 6733, 43932, 63966, 5904, 42334, 62098, '(', 24166, 61420, 15843, 19261, 39229, 14013, 17621, 37387, 8263, 29056, 36812, 56666, 27306, 47334, 54891, 33261, 12210, 'a', 44582, 23806, 2704, 47462, 26428, 5613, 50070, 29253, 8200, 52950, 'a', 44582, 23806, 2704, 47460, 26424, 5611, 50064, 29261, 8201, 'a', 44582, 23806, 2689, 47477, 26420, 5627, 'a', 44582, 23806, 2716, 47456, 26424, 5610, 50054, 'E', 44599, 23800, 2720, 47462, 26489, 5631, 50055, 29260, 8196, 52956, 31888, 11036, 55776, 34725, 13951, 58425, 37603, 16563, 61291, 40221, 19337, 63879, 43101, 22046, 1234, 45858, 24883, 4067, 48625, 27772, 6696, 51407, 30347, 9488, 54095, 'T', 44589, 23787, 2747, 47411, 26410, 5566, 50068, 29261, 8196, 52928, 31891, 11026, 55713, 34693, 13924, 58405, 37625, 16574, 61297, 40259, 19421, 63950, 43092, 22045, 1225, 45858, 24868, 4064, 48560, 27749, 6696, 51328, 30339, 9541, 54045, 33172, 'E', 44599, 23800, 2720, 47462, 26489, 5631, 50055, 29260, 8196, 52956, 31888, 11036, 55781, 34729, 13893, 58431, 37601, 16521, 61306, 40202, 19405, 63950, 43079, 22039, 1181, 45928, 24884, 4067, 48575, 27692, 6779, 'c', 44586, 23783, 2785, 47463, 26422, 5617, 50062, 29252, 8204, 52892, 31875, 11086, 55776, 34725, 13934, 58418, 37620, 16569, 61300, 40266, 19432, 63882, 43104, 22032, 1234, 45941, 24873};
        f972 = m789(202, 28, (char) 0).intern();
        int i = f973 + 31;
        f976 = i % 128;
        switch (i % 2 == 0 ? 'M' : '>') {
            case '>':
                break;
            default:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static String m789(int i, int i2, char c) {
        char[] cArr;
        int i3 = 0;
        int i4 = f973 + 35;
        f976 = i4 % 128;
        switch (i4 % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                cArr = new char[i2];
                break;
            default:
                cArr = new char[i2];
                break;
        }
        int i5 = f973 + 49;
        f976 = i5 % 128;
        switch (i5 % 2 == 0 ? (char) 1 : (char) 0) {
        }
        while (i3 < i2) {
            int i6 = f976 + 29;
            f973 = i6 % 128;
            if (i6 % 2 != 0) {
            }
            cArr[i3] = (char) ((((long) f975[i + i3]) ^ (((long) i3) * f974)) ^ ((long) c));
            i3++;
            int i7 = f976 + 33;
            f973 = i7 % 128;
            switch (i7 % 2 != 0 ? (char) 1 : (char) 0) {
            }
        }
        return new String(cArr);
    }
}
