package com.soomla.traceback.integrations.unityads;

import android.text.TextUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.Advertising;
import com.soomla.traceback.CallbackSafeRunnable;
import com.soomla.traceback.ConnectorAdListener;
import com.soomla.traceback.FrameListener;
import com.soomla.traceback.LocalEvent;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.SafeRunnable;
import com.soomla.traceback.SoomlaConnector;
import com.unity3d.ads2.IUnityAdsListener;
import com.unity3d.ads2.UnityAds;
import com.unity3d.ads2.adunit.AdUnitActivity;
import com.unity3d.ads2.mediation.IUnityAdsExtendedListener;
import com.unity3d.ads2.properties.ClientProperties;
import com.unity3d.ads2.webview.WebViewApp;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
final class h extends ConnectorAdListener {

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static final String f2547 = null;

    /* JADX INFO: renamed from: ͺ, reason: contains not printable characters */
    private static char[] f2548;

    /* JADX INFO: renamed from: ॱˋ, reason: contains not printable characters */
    private static long f2549;

    /* JADX INFO: renamed from: ॱˎ, reason: contains not printable characters */
    private static int f2550;

    /* JADX INFO: renamed from: ॱᐝ, reason: contains not printable characters */
    private static int f2551;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private Map<String, JSONObject> f2552;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private Map<String, Advertising.AdType> f2553;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private String f2554;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private Advertising.AdType f2555;

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    private boolean f2556;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private String f2557;

    /* JADX INFO: renamed from: ˋॱ, reason: contains not printable characters */
    private boolean f2558;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private String f2559;

    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    private boolean f2560;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private JSONObject f2561;

    /* JADX INFO: renamed from: ॱˊ, reason: contains not printable characters */
    private JSONObject f2562;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private boolean f2563;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private JSONObject f2564;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/unityads/h;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/unityads/h;-><clinit>()V");
            safedk_h_clinit_8170c4ab13d5f71e65dda7886686e7bb();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/unityads/h;-><clinit>()V");
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ boolean m1937(h hVar) {
        int i = f2550 + 35;
        f2551 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                hVar.f2560 = true;
                break;
            default:
                hVar.f2560 = true;
                break;
        }
        int i2 = f2550 + 71;
        f2551 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ boolean m1940(h hVar) {
        boolean z;
        Object[] objArr = null;
        Object[] objArr2 = 0;
        int i = f2550 + 93;
        f2551 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 0:
                z = hVar.f2558;
                int length = objArr.length;
                break;
            default:
                z = hVar.f2558;
                break;
        }
        int i2 = f2550 + 49;
        f2551 = i2 % 128;
        switch (i2 % 2 != 0 ? ';' : '\n') {
            case ';':
                int length2 = (objArr2 == true ? 1 : 0).length;
            default:
                return z;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ String m1941(h hVar, String str) {
        int i = f2551 + 123;
        f2550 = i % 128;
        if (i % 2 == 0) {
        }
        hVar.f2554 = str;
        int i2 = f2551 + 109;
        f2550 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return str;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ Advertising.AdType m1946(h hVar, Advertising.AdType adType) {
        int i = f2551 + 105;
        f2550 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 0:
                hVar.f2555 = adType;
                break;
            default:
                hVar.f2555 = adType;
                Object obj = null;
                super.hashCode();
                break;
        }
        int i2 = f2551 + 59;
        f2550 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return adType;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ String m1947(h hVar, String str) {
        int i = f2550 + 71;
        f2551 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                hVar.f2557 = str;
                Object[] objArr = null;
                int length = objArr.length;
                return str;
            default:
                hVar.f2557 = str;
                return str;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ Map m1948(h hVar) {
        int i = f2551 + 77;
        f2550 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                Map<String, Advertising.AdType> map = hVar.f2553;
                Object obj = null;
                super.hashCode();
                return map;
            default:
                return hVar.f2553;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ Map m1951(h hVar) {
        int i = f2550 + 39;
        f2551 = i % 128;
        if (i % 2 != 0) {
        }
        Map<String, JSONObject> map = hVar.f2552;
        int i2 = f2550 + 75;
        f2551 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 17 : '\f') {
            default:
                Object obj = null;
                super.hashCode();
            case '\f':
                return map;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ void m1952(h hVar, JSONObject jSONObject) {
        int i = f2551 + 53;
        f2550 = i % 128;
        if (i % 2 == 0) {
        }
        hVar.m1945(jSONObject);
        int i2 = f2550 + 71;
        f2551 = i2 % 128;
        switch (i2 % 2 != 0 ? 'S' : 'G') {
            case 'S':
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    static /* synthetic */ void m1953(h hVar) {
        int i = f2551 + 75;
        f2550 = i % 128;
        if (i % 2 == 0) {
        }
        hVar.m1942();
        int i2 = f2551 + 113;
        f2550 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    h(SoomlaConnector soomlaConnector) {
        super(soomlaConnector);
        this.f2553 = new HashMap();
        this.f2552 = new HashMap();
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void setupListeners() {
        int i = f2551 + 111;
        f2550 = i % 128;
        if (i % 2 == 0) {
        }
        getAgent().setupActivityListener(m1934());
        int i2 = f2550 + 15;
        f2551 = i2 % 128;
        switch (i2 % 2 != 0 ? 'G' : 'C') {
            case 'G':
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void destroy() {
        int i = f2550 + 77;
        f2551 = i % 128;
        if (i % 2 != 0) {
        }
        getAgent().removeActivityListener(m1934());
        int i2 = f2550 + 97;
        f2551 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private JSONObject m1934() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1938(1, (char) 0, 14).intern(), AdUnitActivity.class.getName());
            jSONObject.put(m1938(15, (char) 0, 14).intern(), f2547);
            jSONObject.put(m1938(29, (char) 50758, 10).intern(), getWebViewJs());
            jSONObject.put(m1938(39, (char) 8837, 14).intern(), true);
            jSONObject.put(m1938(53, (char) 0, 16).intern(), true);
        } catch (JSONException e) {
            LogUtils.LogError(m1938(69, (char) 61543, 28).intern(), new StringBuilder().append(m1938(97, (char) 0, 29).intern()).append(e).append(m1938(126, (char) 0, 3).intern()).append(e.getLocalizedMessage()).toString());
        }
        int i = f2550 + 55;
        f2551 = i % 128;
        switch (i % 2 != 0 ? 'a' : '\t') {
            case 'a':
                Object[] objArr = null;
                int length = objArr.length;
            default:
                return jSONObject;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private void m1942() {
        this.f2560 = false;
        this.f2558 = false;
        switch (this.f2559 == null ? 'S' : 'V') {
            case 'V':
                break;
            default:
                int i = f2551 + 55;
                f2550 = i % 128;
                if (i % 2 == 0) {
                }
                this.f2559 = ClientProperties.getGameId();
                break;
        }
        JSONObject jSONObjectM1935 = m1935(getAgent().copyJSONObject(this.f2561));
        try {
            jSONObjectM1935.put(this.EVENT_KEY_AD_PACKAGE, this.f2554);
        } catch (JSONException e) {
            LogUtils.LogDebug(m1938(69, (char) 61543, 28).intern(), new StringBuilder().append(m1938(129, (char) 65311, 33).intern()).append(e.getLocalizedMessage()).toString());
        }
        this.f2563 = true;
        sendEvent(this.EVENT_AD_DISPLAYED, jSONObjectM1935);
        switch (this.f2564 != null ? (char) 20 : (char) 21) {
            case 20:
                int i2 = f2551 + 19;
                f2550 = i2 % 128;
                if (i2 % 2 != 0) {
                    m1945(this.f2564);
                } else {
                    m1945(this.f2564);
                    int i3 = 84 / 0;
                }
                break;
        }
        switch (TextUtils.isEmpty(this.f2554) ? (char) 0 : (char) 1) {
            case 1:
                break;
            default:
                if (this.f2552.get(jSONObjectM1935.optString(m1938(162, (char) 0, 6).intern())) == null) {
                    return;
                }
                break;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.f2561 != null) {
                jSONObject.put(this.EVENT_KEY_AD_HASH, this.f2561.optString(this.EVENT_KEY_AD_HASH, null));
            }
            switch (!TextUtils.isEmpty(this.f2554) ? (char) 14 : '\r') {
                case 14:
                    jSONObject.put(this.EVENT_KEY_ADVERTISER_ID, this.f2554);
                    jSONObject.put(this.EVENT_KEY_ADVERTISER_ID_TYPE, Advertising.AdvertiserIdType.PACKAGE_NAME.getValue());
                    break;
                default:
                    getAgent().copyJSONEntries(jSONObject, this.f2552.get(jSONObjectM1935.optString(m1938(162, (char) 0, 6).intern())));
                    break;
            }
            jSONObject.put(this.EVENT_KEY_ADVERTISER_ID_SOURCE, m1938(168, (char) 34910, 7).intern());
        } catch (JSONException e2) {
            LogUtils.LogError(m1938(69, (char) 61543, 28).intern(), m1938(175, (char) 0, 29).intern(), e2);
        }
        m1945(jSONObject);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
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
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private void m1945(org.json.JSONObject r6) {
        /*
            r5 = this;
            r4 = 0
            r0 = 77
            r1 = 1
            int r2 = com.soomla.traceback.integrations.unityads.h.f2551
            int r2 = r2 + 39
            int r3 = r2 % 128
            com.soomla.traceback.integrations.unityads.h.f2550 = r3
            int r2 = r2 % 2
            if (r2 != 0) goto L93
            r2 = 13
        L12:
            switch(r2) {
                case 13: goto L7c;
                default: goto L15;
            }
        L15:
            boolean r0 = r5.f2556
            if (r0 != 0) goto L41
        L19:
            java.lang.String r0 = r5.EVENT_KEY_ADVERTISER_ID
            boolean r0 = r6.has(r0)
            if (r0 != 0) goto L42
            int r0 = com.soomla.traceback.integrations.unityads.h.f2551
            int r0 = r0 + 45
            int r2 = r0 % 128
            com.soomla.traceback.integrations.unityads.h.f2550 = r2
            int r0 = r0 % 2
            if (r0 != 0) goto L97
            r0 = r1
        L2e:
            switch(r0) {
                case 1: goto L87;
                default: goto L31;
            }
        L31:
            java.lang.String r0 = r5.EVENT_KEY_DESTINATION_URL
            boolean r0 = r6.has(r0)
            if (r0 != 0) goto L42
        L39:
            java.lang.String r0 = r5.EVENT_KEY_FINAL_URL
            boolean r0 = r6.has(r0)
            if (r0 != 0) goto L42
        L41:
            return
        L42:
            boolean r0 = r5.f2563
            if (r0 != 0) goto L50
            r5.f2564 = r6
            org.json.JSONObject r0 = r5.f2564
            java.lang.String r1 = r5.EVENT_KEY_TIMESTAMP
            r0.remove(r1)
            goto L41
        L50:
            r5.f2556 = r1
            r5.f2564 = r4
            com.soomla.traceback.IAgent r0 = r5.getAgent()
            org.json.JSONObject r0 = r0.copyJSONObject(r6)
            r5.f2562 = r0
            org.json.JSONObject r0 = r5.f2562
            java.lang.String r1 = r5.EVENT_KEY_TIMESTAMP
            r0.remove(r1)
            java.lang.String r0 = r5.EVENT_IMP_EXTRA
            org.json.JSONObject r1 = r5.m1935(r6)
            r5.sendEvent(r0, r1)
            int r0 = com.soomla.traceback.integrations.unityads.h.f2550
            int r0 = r0 + 11
            int r1 = r0 % 128
            com.soomla.traceback.integrations.unityads.h.f2551 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L7a
        L7a:
        L7b:
            goto L41
        L7c:
            boolean r2 = r5.f2556
            int r3 = r0 / 0
            if (r2 != 0) goto L83
            r0 = 7
        L83:
            switch(r0) {
                case 7: goto L19;
                default: goto L86;
            }
        L86:
            goto L41
        L87:
            java.lang.String r0 = r5.EVENT_KEY_DESTINATION_URL
            boolean r0 = r6.has(r0)
            super.hashCode()
            if (r0 != 0) goto L42
            goto L39
        L93:
            r2 = 43
            goto L12
        L97:
            r0 = 0
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.unityads.h.m1945(org.json.JSONObject):void");
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private JSONObject m1935(JSONObject jSONObject) {
        Integer numValueOf;
        int i = f2551 + 75;
        f2550 = i % 128;
        if (i % 2 == 0) {
        }
        try {
            jSONObject.put(m1938(283, (char) 59170, 6).intern(), this.f2559);
            jSONObject.put(m1938(162, (char) 0, 6).intern(), this.f2557);
            String str = this.EVENT_KEY_AD_TYPE;
            switch (this.f2555 == null ? (char) 1 : (char) 0) {
                case 0:
                    int i2 = f2551 + 9;
                    f2550 = i2 % 128;
                    if (i2 % 2 == 0) {
                    }
                    numValueOf = Integer.valueOf(this.f2555.getValue());
                    int i3 = f2551 + 65;
                    f2550 = i3 % 128;
                    if (i3 % 2 == 0) {
                    }
                    break;
                default:
                    numValueOf = null;
                    break;
            }
            jSONObject.put(str, numValueOf);
            jSONObject.put(this.EVENT_KEY_INTEGRATION, getConnector().getConnectorName());
            jSONObject.put(this.EVENT_KEY_IV, m1938(289, (char) 0, 5).intern());
            jSONObject.put(this.EVENT_KEY_SIV, getConnector().getSdkVersion());
            int i4 = f2551 + 55;
            f2550 = i4 % 128;
            if (i4 % 2 == 0) {
            }
        } catch (JSONException e) {
            LogUtils.LogError(m1938(69, (char) 61543, 28).intern(), new StringBuilder().append(m1938(294, (char) 38367, 27).intern()).append(e.getLocalizedMessage()).toString());
        }
        return jSONObject;
    }

    /* JADX INFO: loaded from: classes5.dex */
    class c implements IUnityAdsListener {

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        IUnityAdsListener f2579;

        c(IUnityAdsListener iUnityAdsListener) {
            this.f2579 = iUnityAdsListener;
        }

        public void onUnityAdsReady(String str) {
            if (this.f2579 != null) {
                this.f2579.onUnityAdsReady(str);
            }
        }

        public void onUnityAdsStart(final String str) {
            h.this.onCallbackReceived(new CallbackSafeRunnable() { // from class: com.soomla.traceback.integrations.unityads.h.c.3
                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    h.m1947(h.this, str);
                    h.m1946(h.this, h.m1950(h.this, str));
                    h.m1937(h.this);
                    if (h.m1940(h.this)) {
                        h.m1953(h.this);
                    }
                }
            });
            if (this.f2579 != null) {
                this.f2579.onUnityAdsStart(str);
            }
        }

        public void onUnityAdsFinish(String str, UnityAds.FinishState finishState) {
            if (this.f2579 != null) {
                this.f2579.onUnityAdsFinish(str, finishState);
            }
        }

        public void onUnityAdsError(UnityAds.UnityAdsError unityAdsError, String str) {
            if (this.f2579 != null) {
                this.f2579.onUnityAdsError(unityAdsError, str);
            }
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    class b extends c implements IUnityAdsExtendedListener {
        b(IUnityAdsListener iUnityAdsListener) {
            super(iUnityAdsListener);
        }

        public final void onUnityAdsClick(String str) {
            if (this.f2579 != null && (this.f2579 instanceof IUnityAdsExtendedListener)) {
                this.f2579.onUnityAdsClick(str);
            }
        }

        public final void onUnityAdsPlacementStateChanged(String str, UnityAds.PlacementState placementState, UnityAds.PlacementState placementState2) {
            if (this.f2579 != null && (this.f2579 instanceof IUnityAdsExtendedListener)) {
                this.f2579.onUnityAdsPlacementStateChanged(str, placementState, placementState2);
            }
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void register() {
        String strIntern = m1938(0, (char) 16422, 1).intern();
        getAgent().setupFrameListener(new FrameListener() { // from class: com.soomla.traceback.integrations.unityads.h.7
            @Override // com.soomla.traceback.FrameListener
            public final void onFrameChanged() {
                WebViewApp currentApp = WebViewApp.getCurrentApp();
                if (currentApp != null) {
                    if (!(currentApp instanceof a)) {
                        WebViewApp.setCurrentApp(new a(h.this, currentApp));
                    }
                    h.m1943(h.this);
                    h.this.getAgent().removeFrameListener(this);
                }
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_DISPLAYED).append(strIntern).append(f2547).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.unityads.h.1
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                h.m1936(h.this, jSONObject);
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_DISPLAYED_EXTRA).append(strIntern).append(f2547).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.unityads.h.5
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                h.m1952(h.this, jSONObject);
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_CLICKED).append(strIntern).append(f2547).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.unityads.h.3
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                h.m1944(h.this, jSONObject);
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_VIDEO_COMPLETED).append(strIntern).append(f2547).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.unityads.h.2
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                h.m1949(h.this, jSONObject);
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_CLOSED).append(strIntern).append(f2547).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.unityads.h.4
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                h.m1939(h.this, jSONObject);
            }
        });
        int i = f2551 + 63;
        f2550 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 0:
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ void m1936(h hVar, JSONObject jSONObject) {
        hVar.postOnMainThread(new SafeRunnable() { // from class: com.soomla.traceback.integrations.unityads.h.8
            @Override // com.soomla.traceback.i.w
            public final void safeRun() {
                h.m1943(h.this);
            }
        });
        hVar.f2561 = hVar.getAgent().copyJSONObject(jSONObject);
        hVar.f2556 = false;
        hVar.f2562 = null;
        hVar.f2558 = true;
        switch (hVar.f2560 ? 'c' : 'U') {
            case 'c':
                int i = f2550 + 69;
                f2551 = i % 128;
                if (i % 2 != 0) {
                }
                hVar.m1942();
                break;
        }
        int i2 = f2550 + 27;
        f2551 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
            case 0:
                int i3 = 62 / 0;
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
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m1944(com.soomla.traceback.integrations.unityads.h r6, org.json.JSONObject r7) {
        /*
            r5 = 6175(0x181f, float:8.653E-42)
            r1 = 1
            r2 = 0
            int r0 = com.soomla.traceback.integrations.unityads.h.f2550
            int r0 = r0 + 29
            int r3 = r0 % 128
            com.soomla.traceback.integrations.unityads.h.f2551 = r3
            int r0 = r0 % 2
            if (r0 == 0) goto La7
            r0 = r2
        L11:
            switch(r0) {
                case 1: goto L54;
                default: goto L14;
            }
        L14:
            java.lang.String r0 = r6.EVENT_KEY_CLICK_URL
            java.lang.String r0 = r7.optString(r0)
            r3 = 3564(0xdec, float:4.994E-42)
            r4 = 22
            java.lang.String r3 = m1938(r3, r5, r4)
            java.lang.String r3 = r3.intern()
            boolean r3 = r0.startsWith(r3)
            if (r3 != 0) goto La2
            r3 = r1
        L2d:
            switch(r3) {
                case 0: goto L49;
                default: goto L30;
            }
        L30:
            r3 = 243(0xf3, float:3.4E-43)
            r4 = 24699(0x607b, float:3.461E-41)
            r5 = 40
            java.lang.String r3 = m1938(r3, r4, r5)
            java.lang.String r3 = r3.intern()
            boolean r0 = r0.startsWith(r3)
            if (r0 == 0) goto La4
            r0 = 21
        L46:
            switch(r0) {
                case 44: goto L6d;
                default: goto L49;
            }
        L49:
            java.lang.String r0 = r6.EVENT_I_CLICKED
            org.json.JSONObject r1 = r6.m1935(r7)
            r6.sendEvent(r0, r1)
        L53:
            return
        L54:
            java.lang.String r0 = r6.EVENT_KEY_CLICK_URL
            java.lang.String r0 = r7.optString(r0)
            r3 = 204(0xcc, float:2.86E-43)
            r4 = 39
            java.lang.String r3 = m1938(r3, r5, r4)
            java.lang.String r3 = r3.intern()
            boolean r3 = r0.startsWith(r3)
            if (r3 != 0) goto L49
            goto L30
        L6d:
            org.json.JSONObject r0 = r6.f2562
            if (r0 == 0) goto L8e
            int r0 = com.soomla.traceback.integrations.unityads.h.f2551
            int r0 = r0 + 17
            int r3 = r0 % 128
            com.soomla.traceback.integrations.unityads.h.f2550 = r3
            int r0 = r0 % 2
            if (r0 != 0) goto Laa
            r0 = r1
        L7e:
            switch(r0) {
                case 0: goto L98;
                default: goto L81;
            }
        L81:
            com.soomla.traceback.IAgent r0 = r6.getAgent()
            org.json.JSONObject r1 = r6.f2562
            r0.copyJSONEntries(r7, r1)
            r0 = 0
            super.hashCode()
        L8e:
            java.lang.String r0 = r6.EVENT_AD_CLICKED
            org.json.JSONObject r1 = r6.m1935(r7)
            r6.sendEvent(r0, r1)
            goto L53
        L98:
            com.soomla.traceback.IAgent r0 = r6.getAgent()
            org.json.JSONObject r1 = r6.f2562
            r0.copyJSONEntries(r7, r1)
            goto L8e
        La2:
            r3 = r2
            goto L2d
        La4:
            r0 = 44
            goto L46
        La7:
            r0 = r1
            goto L11
        Laa:
            r0 = r2
            goto L7e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.unityads.h.m1944(com.soomla.traceback.integrations.unityads.h, org.json.JSONObject):void");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:14:0x0038. Please report as an issue. */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ void m1949(h hVar, JSONObject jSONObject) {
        int i = f2551 + 119;
        f2550 = i % 128;
        switch (i % 2 == 0 ? '0' : (char) 26) {
            case '0':
                boolean z = hVar.f2563;
                Object[] objArr = null;
                int length = objArr.length;
                if (!z) {
                    return;
                }
                break;
            default:
                if (!hVar.f2563) {
                    return;
                }
                break;
        }
        if (hVar.f2562 != null) {
            hVar.getAgent().copyJSONEntries(jSONObject, hVar.f2562);
        }
        hVar.sendEvent(hVar.EVENT_VIDEO_COMPLETED, hVar.m1935(jSONObject));
        int i2 = f2550 + 77;
        f2551 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ void m1939(h hVar, JSONObject jSONObject) {
        int i = f2551 + 89;
        f2550 = i % 128;
        if (i % 2 == 0) {
        }
        hVar.f2563 = false;
        switch (hVar.f2562 != null ? (char) 0 : (char) 1) {
            case 0:
                int i2 = f2550 + 1;
                f2551 = i2 % 128;
                switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
                    case 1:
                        hVar.getAgent().copyJSONEntries(jSONObject, hVar.f2562);
                        break;
                    default:
                        hVar.getAgent().copyJSONEntries(jSONObject, hVar.f2562);
                        Object obj = null;
                        super.hashCode();
                        break;
                }
                break;
        }
        hVar.sendEvent(hVar.EVENT_AD_CLOSED, hVar.m1935(jSONObject));
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m1943(h hVar) {
        int i = f2550 + 53;
        f2551 = i % 128;
        if (i % 2 != 0) {
        }
        IUnityAdsListener listener = UnityAds.getListener();
        if (listener instanceof c) {
        }
        try {
            UnityAds.setListener(hVar.new b(listener));
            int i2 = f2551 + 79;
            f2550 = i2 % 128;
            switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
                case 1:
                    Object obj = null;
                    super.hashCode();
                    break;
            }
        } catch (Throwable th) {
            UnityAds.setListener(hVar.new c(listener));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0048, code lost:
    
        if (r3.f2553.containsKey(r4) == false) goto L19;
     */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ com.soomla.traceback.Advertising.AdType m1950(com.soomla.traceback.integrations.unityads.h r3, java.lang.String r4) {
        /*
            r1 = 28
            int r0 = com.soomla.traceback.integrations.unityads.h.f2551
            int r0 = r0 + 5
            int r2 = r0 % 128
            com.soomla.traceback.integrations.unityads.h.f2550 = r2
            int r0 = r0 % 2
            if (r0 != 0) goto L59
            r0 = r1
        Lf:
            switch(r0) {
                case 59: goto L42;
                default: goto L12;
            }
        L12:
            java.util.Map<java.lang.String, com.soomla.traceback.Advertising$AdType> r0 = r3.f2553
            boolean r0 = r0.containsKey(r4)
            r2 = 85
            int r2 = r2 / 0
            if (r0 == 0) goto L20
            r1 = 76
        L20:
            switch(r1) {
                case 28: goto L4a;
                default: goto L23;
            }
        L23:
            int r0 = com.soomla.traceback.integrations.unityads.h.f2551
            int r0 = r0 + 3
            int r1 = r0 % 128
            com.soomla.traceback.integrations.unityads.h.f2550 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L56
            r0 = 37
        L31:
            switch(r0) {
                case 44: goto L4d;
                default: goto L34;
            }
        L34:
            java.util.Map<java.lang.String, com.soomla.traceback.Advertising$AdType> r0 = r3.f2553
            java.lang.Object r0 = r0.get(r4)
            com.soomla.traceback.Advertising$AdType r0 = (com.soomla.traceback.Advertising.AdType) r0
            r1 = 69
            int r1 = r1 / 0
        L40:
        L41:
            return r0
        L42:
            java.util.Map<java.lang.String, com.soomla.traceback.Advertising$AdType> r0 = r3.f2553
            boolean r0 = r0.containsKey(r4)
            if (r0 != 0) goto L23
        L4a:
            com.soomla.traceback.Advertising$AdType r0 = com.soomla.traceback.Advertising.AdType.VIDEO
            goto L41
        L4d:
            java.util.Map<java.lang.String, com.soomla.traceback.Advertising$AdType> r0 = r3.f2553
            java.lang.Object r0 = r0.get(r4)
            com.soomla.traceback.Advertising$AdType r0 = (com.soomla.traceback.Advertising.AdType) r0
            goto L40
        L56:
            r0 = 44
            goto L31
        L59:
            r0 = 59
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.unityads.h.m1950(com.soomla.traceback.integrations.unityads.h, java.lang.String):com.soomla.traceback.Advertising$AdType");
    }

    static void safedk_h_clinit_8170c4ab13d5f71e65dda7886686e7bb() {
        f2551 = 0;
        f2550 = 1;
        f2549 = 3792961108192317641L;
        f2548 = new char[]{16412, 'a', 53421, 41427, 29240, 17232, 4996, 58560, 46358, 34364, 22376, 10132, 63682, 51457, 39504, 'i', 53415, 41446, 29246, 17219, 5023, 58583, 46347, 34337, 22398, 10164, 63720, 51465, 39500, 50732, 5884, 26496, 46194, 34091, 54725, 8858, 29532, 16493, 37155, 8944, 62015, 33650, 20617, 25028, 12554, 50789, 38803, 42152, 30179, 1303, 55879, 60314, 47320, 'u', 53434, 41463, 29197, 17229, 5001, 58579, 46352, 34317, 22399, 10174, 63735, 51461, 39512, 27291, 15285, 61492, 8417, 20922, 33393, 45839, 58315, 5361, 17740, 30301, 42775, 55262, 2209, 14697, 27187, 39674, 52171, 64674, 11600, 24108, 36600, 49066, 53339, 325, 12827, 25342, 37814, 50281, 62776, 'E', 53435, 41440, 29236, 17238, 5069, 58581, 46349, 34349, 22384, 10158, 63690, 51458, 39506, 27358, 15284, 3317, 56621, 44631, 32411, 20372, 8205, 61735, 49789, 37561, 25548, 13337, 1289, 54748, ' ', 53476, 41394, 65370, 12196, 24319, 36139, 48201, 60626, 7112, 18948, 31027, 43111, 55467, 2011, 13907, 25931, 38277, 50424, 62463, 8743, 20830, 33183, 45258, 57093, 3644, 15664, 28083, 40145, 52053, 64070, 10896, 22965, 35071, 46962, 58911, 'z', 53414, 41468, 29246, 17261, 5001, 34877, 22776, 10664, 64096, 52055, 39890, 27780, 'E', 53435, 41440, 29236, 17238, 5069, 58581, 46349, 34349, 22384, 10158, 63690, 51458, 39506, 27358, 15278, 3325, 56617, 44669, 32398, 20428, 8201, 61748, 49774, 37624, 25547, 13337, 1372, 54674, 6263, 51362, 47609, 27188, 23297, 3037, 64646, 44309, 40505, 20327, 16305, 57541, 53568, 33358, 29391, 9147, 5344, 50475, 46610, 26264, 22478, 14341, 59704, 55932, 35560, 31694, 11271, 7493, 52629, 48827, 28658, 20529, 274, 61830, 41666, 37640, 17458, 13681, 58800, 24595, 45254, 49565, 4688, 9004, 29612, 34018, 54571, 58950, 14084, 18376, 39084, 43374, 64125, 2785, 23442, 27784, 48461, 52788, 7871, 12195, 16483, 37210, 41493, 62159, 1013, 21601, 25914, 46574, 50888, 6036, 10319, 31010, 35263, 55993, 60271, 15443, 19743, 40398, 44701, 59205, 14218, 18141, 38172, 42063, 62635, '4', 53479, 41378, 29301, 17173, 38298, 17764, 13375, 59371, 54921, 34322, 28938, 8402, 5106, 49839, 45681, 27925, 23773, 3981, 65281, 44669, 39225, 18659, 15251, 60224, 55883, 46536, 25834, 22463, 1897, 63044, 41365};
        f2547 = com.soomla.traceback.integrations.unityads.c.class.getName();
        int i = f2550 + 47;
        f2551 = i % 128;
        switch (i % 2 != 0 ? 'J' : ';') {
            case ';':
                break;
            default:
                int i2 = 30 / 0;
                break;
        }
    }

    /* JADX WARN: Switch 'out' block B:5:0x0010 for B:7:0x0014 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static String m1938(int i, char c2, int i2) {
        int i3 = f2550 + 27;
        f2551 = i3 % 128;
        if (i3 % 2 != 0) {
        }
        char[] cArr = new char[i2];
        int i4 = 0;
        while (true) {
            switch (i4 < i2 ? '9' : (char) 26) {
                case 26:
                    break;
                default:
                    cArr[i4] = (char) ((((long) f2548[i + i4]) ^ (((long) i4) * f2549)) ^ ((long) c2));
                    int i5 = i4 + 1;
                    int i6 = f2551 + 101;
                    f2550 = i6 % 128;
                    if (i6 % 2 == 0) {
                    }
                    i4 = i5;
                    break;
            }
            return new String(cArr);
        }
    }
}
