package com.soomla.traceback.integrations.unityads;

import android.text.TextUtils;
import com.applovin.sdk.AppLovinErrorCodes;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.Advertising;
import com.soomla.traceback.CallbackSafeRunnable;
import com.soomla.traceback.ConnectorAdListener;
import com.soomla.traceback.FrameListener;
import com.soomla.traceback.LocalEvent;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.SoomlaConnector;
import com.tonyodev.fetch.FetchService;
import com.unity3d.ads.IUnityAdsListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.adunit.AdUnitActivity;
import com.unity3d.ads.mediation.IUnityAdsExtendedListener;
import com.unity3d.ads.properties.ClientProperties;
import com.unity3d.ads.webview.WebViewApp;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class f extends ConnectorAdListener {

    /* JADX INFO: renamed from: ʻॱ, reason: contains not printable characters */
    private static int f2505;

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    private static char[] f2506;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static final String f2507 = null;

    /* JADX INFO: renamed from: ॱˎ, reason: contains not printable characters */
    private static int f2508;

    /* JADX INFO: renamed from: ᐝॱ, reason: contains not printable characters */
    private static long f2509;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private String f2510;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private JSONObject f2511;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private Map<String, JSONObject> f2512;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private String f2513;

    /* JADX INFO: renamed from: ˋॱ, reason: contains not printable characters */
    private JSONObject f2514;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private String f2515;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private JSONObject f2516;

    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    private boolean f2517;

    /* JADX INFO: renamed from: ͺ, reason: contains not printable characters */
    private boolean f2518;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private Advertising.AdType f2519;

    /* JADX INFO: renamed from: ॱˊ, reason: contains not printable characters */
    private boolean f2520;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private boolean f2521;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private Map<String, Advertising.AdType> f2522;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/unityads/f;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/unityads/f;-><clinit>()V");
            safedk_f_clinit_365e2d4a1d0ce156807dcc1c497ba591();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/unityads/f;-><clinit>()V");
        }
    }

    public static String safedk_ClientProperties_getGameId_ef8700a932f8a98a87526a42d3e918ac() {
        Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/properties/ClientProperties;->getGameId()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/properties/ClientProperties;->getGameId()Ljava/lang/String;");
        String gameId = ClientProperties.getGameId();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/properties/ClientProperties;->getGameId()Ljava/lang/String;");
        return gameId;
    }

    public static IUnityAdsListener safedk_UnityAds_getListener_4ca45bee91f25bca0ce0e6002b83fe00() {
        Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/UnityAds;->getListener()Lcom/unity3d/ads/IUnityAdsListener;");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/UnityAds;->getListener()Lcom/unity3d/ads/IUnityAdsListener;");
        IUnityAdsListener listener = UnityAds.getListener();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/UnityAds;->getListener()Lcom/unity3d/ads/IUnityAdsListener;");
        return listener;
    }

    public static void safedk_UnityAds_setListener_33ceb6001a6fca81a6afe337fd3b2d8c(IUnityAdsListener p0) {
        Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/UnityAds;->setListener(Lcom/unity3d/ads/IUnityAdsListener;)V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/UnityAds;->setListener(Lcom/unity3d/ads/IUnityAdsListener;)V");
            UnityAds.setListener(p0);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/UnityAds;->setListener(Lcom/unity3d/ads/IUnityAdsListener;)V");
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ String m1913(f fVar, String str) {
        int i = f2508 + 9;
        f2505 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                fVar.f2510 = str;
                Object[] objArr = null;
                int length = objArr.length;
                return str;
            default:
                fVar.f2510 = str;
                return str;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ Map m1914(f fVar) {
        int i = f2505 + 105;
        f2508 = i % 128;
        if (i % 2 == 0) {
        }
        Map<String, JSONObject> map = fVar.f2512;
        int i2 = f2505 + 31;
        f2508 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                Object[] objArr = null;
                int length = objArr.length;
            default:
                return map;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ Map m1916(f fVar) {
        int i = f2508 + 109;
        f2505 = i % 128;
        switch (i % 2 != 0 ? '1' : 'O') {
            case '1':
                Map<String, Advertising.AdType> map = fVar.f2522;
                Object[] objArr = null;
                int length = objArr.length;
                return map;
            default:
                return fVar.f2522;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m1920(f fVar, String str) {
        int i = f2508 + 17;
        f2505 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 0:
                fVar.m1926(str);
                int i2 = 59 / 0;
                break;
            default:
                fVar.m1926(str);
                break;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ void m1927(f fVar, JSONObject jSONObject) {
        int i = f2505 + 87;
        f2508 = i % 128;
        switch (i % 2 == 0 ? (char) 6 : (char) 4) {
            case 6:
                fVar.m1918(jSONObject);
                Object obj = null;
                super.hashCode();
                break;
            default:
                fVar.m1918(jSONObject);
                break;
        }
        int i2 = f2508 + 13;
        f2505 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    f(SoomlaConnector soomlaConnector) {
        super(soomlaConnector);
        this.f2522 = new HashMap();
        this.f2512 = new HashMap();
        getAgent().setupFrameListener(new FrameListener() { // from class: com.soomla.traceback.integrations.unityads.f.7
            public static WebViewApp safedk_WebViewApp_getCurrentApp_dcca787dc514c978b2b0d7b4bb478d95() {
                Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/webview/WebViewApp;->getCurrentApp()Lcom/unity3d/ads/webview/WebViewApp;");
                if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
                    return (WebViewApp) DexBridge.generateEmptyObject("Lcom/unity3d/ads/webview/WebViewApp;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webview/WebViewApp;->getCurrentApp()Lcom/unity3d/ads/webview/WebViewApp;");
                WebViewApp currentApp = WebViewApp.getCurrentApp();
                startTimeStats.stopMeasure("Lcom/unity3d/ads/webview/WebViewApp;->getCurrentApp()Lcom/unity3d/ads/webview/WebViewApp;");
                return currentApp;
            }

            public static void safedk_WebViewApp_setCurrentApp_8eaad0a25957cb342c1f873793bce9a3(WebViewApp p0) {
                Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/webview/WebViewApp;->setCurrentApp(Lcom/unity3d/ads/webview/WebViewApp;)V");
                if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webview/WebViewApp;->setCurrentApp(Lcom/unity3d/ads/webview/WebViewApp;)V");
                    WebViewApp.setCurrentApp(p0);
                    startTimeStats.stopMeasure("Lcom/unity3d/ads/webview/WebViewApp;->setCurrentApp(Lcom/unity3d/ads/webview/WebViewApp;)V");
                }
            }

            @Override // com.soomla.traceback.FrameListener
            public final void onFrameChanged() {
                WebViewApp webViewAppSafedk_WebViewApp_getCurrentApp_dcca787dc514c978b2b0d7b4bb478d95 = safedk_WebViewApp_getCurrentApp_dcca787dc514c978b2b0d7b4bb478d95();
                if (webViewAppSafedk_WebViewApp_getCurrentApp_dcca787dc514c978b2b0d7b4bb478d95 != null) {
                    if (!(webViewAppSafedk_WebViewApp_getCurrentApp_dcca787dc514c978b2b0d7b4bb478d95 instanceof d)) {
                        safedk_WebViewApp_setCurrentApp_8eaad0a25957cb342c1f873793bce9a3(new d(f.this, webViewAppSafedk_WebViewApp_getCurrentApp_dcca787dc514c978b2b0d7b4bb478d95));
                    }
                    f.m1924(f.this);
                    f.this.getAgent().removeFrameListener(this);
                }
            }
        });
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public void setupListeners() {
        int i = f2505 + 103;
        f2508 = i % 128;
        if (i % 2 == 0) {
        }
        getAgent().setupActivityListener(m1922());
        int i2 = f2505 + 93;
        f2508 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public void register() {
        String strIntern = m1912((char) 54378, 0, 1).intern();
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_DISPLAYED).append(strIntern).append(f2507).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.unityads.f.3
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                f.m1921(f.this, jSONObject);
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_DISPLAYED_EXTRA).append(strIntern).append(f2507).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.unityads.f.2
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                f.m1927(f.this, jSONObject);
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_CLICKED).append(strIntern).append(f2507).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.unityads.f.5
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                f.m1915(f.this, jSONObject);
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_CUSTOM).append(strIntern).append(f2507).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.unityads.f.1
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                f.m1917(f.this, jSONObject);
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_CLOSED).append(strIntern).append(f2507).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.unityads.f.4
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                f.m1925(f.this, jSONObject);
            }
        });
        int i = f2505 + 37;
        f2508 = i % 128;
        switch (i % 2 == 0 ? (char) 23 : (char) 7) {
            case 7:
                break;
            default:
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public void destroy() {
        int i = f2505 + 69;
        f2508 = i % 128;
        if (i % 2 == 0) {
        }
        getAgent().removeActivityListener(m1922());
        int i2 = f2505 + 113;
        f2508 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private JSONObject m1922() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1912((char) 0, 1, 14).intern(), AdUnitActivity.class.getName());
            jSONObject.put(m1912((char) 0, 15, 14).intern(), f2507);
            jSONObject.put(m1912((char) 58035, 29, 10).intern(), new StringBuilder().append(m1912((char) 47998, 125, 33).intern()).append(getWebViewJs()).toString());
            jSONObject.put(m1912((char) 24561, 39, 14).intern(), true);
            jSONObject.put(m1912((char) 41567, 53, 16).intern(), true);
            int i = f2508 + 85;
            f2505 = i % 128;
            if (i % 2 != 0) {
            }
        } catch (JSONException e) {
            LogUtils.LogError(m1912((char) 0, 69, 24).intern(), new StringBuilder().append(m1912((char) 26999, 93, 29).intern()).append(e).append(m1912((char) 0, 122, 3).intern()).append(e.getLocalizedMessage()).toString());
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private void m1919() {
        this.f2518 = false;
        this.f2517 = false;
        switch (this.f2515 == null ? (char) 1 : (char) 0) {
            case 0:
                break;
            default:
                this.f2515 = safedk_ClientProperties_getGameId_ef8700a932f8a98a87526a42d3e918ac();
                break;
        }
        JSONObject jSONObjectM1923 = m1923(getAgent().copyJSONObject(this.f2516));
        try {
            jSONObjectM1923.put(this.EVENT_KEY_AD_PACKAGE, this.f2510);
        } catch (JSONException e) {
            LogUtils.LogDebug(m1912((char) 0, 69, 24).intern(), new StringBuilder().append(m1912((char) 0, 158, 33).intern()).append(e.getLocalizedMessage()).toString());
        }
        this.f2521 = true;
        sendEvent(this.EVENT_AD_DISPLAYED, jSONObjectM1923);
        if (this.f2511 != null) {
            m1918(this.f2511);
        }
        switch (TextUtils.isEmpty(this.f2510) ? ' ' : '6') {
            case '6':
                break;
            default:
                int i = f2505 + 123;
                f2508 = i % 128;
                switch (i % 2 == 0 ? (char) 1 : (char) 0) {
                    case 1:
                        if (this.f2512.get(jSONObjectM1923.optString(m1912((char) 0, 1669, 31).intern())) == null) {
                            return;
                        }
                        break;
                    default:
                        if (this.f2512.get(jSONObjectM1923.optString(m1912((char) 0, 191, 6).intern())) == null) {
                            return;
                        }
                        break;
                }
                break;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.f2516 != null) {
                jSONObject.put(this.EVENT_KEY_AD_HASH, this.f2516.optString(this.EVENT_KEY_AD_HASH, null));
            }
            if (TextUtils.isEmpty(this.f2510)) {
                getAgent().copyJSONEntries(jSONObject, this.f2512.get(jSONObjectM1923.optString(m1912((char) 0, 191, 6).intern())));
            } else {
                jSONObject.put(this.EVENT_KEY_ADVERTISER_ID, this.f2510);
                jSONObject.put(this.EVENT_KEY_ADVERTISER_ID_TYPE, Advertising.AdvertiserIdType.PACKAGE_NAME.getValue());
            }
            jSONObject.put(this.EVENT_KEY_ADVERTISER_ID_SOURCE, m1912((char) 11054, 197, 7).intern());
        } catch (JSONException e2) {
            LogUtils.LogError(m1912((char) 0, 69, 24).intern(), m1912((char) 27318, AppLovinErrorCodes.NO_FILL, 29).intern(), e2);
        }
        m1918(jSONObject);
        int i2 = f2508 + 15;
        f2505 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private void m1918(JSONObject jSONObject) {
        Object[] objArr = null;
        switch (!this.f2520 ? (char) 1 : (char) 0) {
            case 1:
                if (!jSONObject.has(this.EVENT_KEY_ADVERTISER_ID)) {
                    switch (!jSONObject.has(this.EVENT_KEY_DESTINATION_URL) ? 'S' : '`') {
                        case '`':
                            break;
                        default:
                            if (!jSONObject.has(this.EVENT_KEY_FINAL_URL)) {
                            }
                            break;
                    }
                }
                if (!this.f2521) {
                    int i = f2505 + 107;
                    f2508 = i % 128;
                    if (i % 2 == 0) {
                    }
                    this.f2511 = jSONObject;
                    this.f2511.remove(this.EVENT_KEY_TIMESTAMP);
                    int i2 = f2508 + 97;
                    f2505 = i2 % 128;
                    if (i2 % 2 != 0) {
                        int length = objArr.length;
                    }
                } else {
                    this.f2520 = true;
                    this.f2511 = null;
                    this.f2514 = getAgent().copyJSONObject(jSONObject);
                    this.f2514.remove(this.EVENT_KEY_TIMESTAMP);
                    sendEvent(this.EVENT_IMP_EXTRA, m1923(jSONObject));
                }
                break;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private JSONObject m1923(JSONObject jSONObject) {
        Integer num;
        try {
            jSONObject.put(m1912((char) 13887, 328, 6).intern(), this.f2515);
            jSONObject.put(m1912((char) 0, 191, 6).intern(), this.f2513);
            String str = this.EVENT_KEY_AD_TYPE;
            switch (this.f2519 != null ? 'N' : '\t') {
                case 'N':
                    int i = f2508 + 27;
                    f2505 = i % 128;
                    if (i % 2 != 0) {
                    }
                    Integer numValueOf = Integer.valueOf(this.f2519.getValue());
                    int i2 = f2508 + 9;
                    f2505 = i2 % 128;
                    switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
                        case 0:
                            num = numValueOf;
                            break;
                        default:
                            num = numValueOf;
                            break;
                    }
                    break;
                default:
                    num = null;
                    break;
            }
            jSONObject.put(str, num);
            jSONObject.put(this.EVENT_KEY_INTEGRATION, getConnector().getConnectorName());
            jSONObject.put(this.EVENT_KEY_IV, m1912((char) 52574, 334, 5).intern());
            jSONObject.put(this.EVENT_KEY_SIV, getConnector().getSdkVersion());
        } catch (JSONException e) {
            LogUtils.LogError(m1912((char) 0, 69, 24).intern(), new StringBuilder().append(m1912((char) 20610, 339, 27).intern()).append(e.getLocalizedMessage()).toString());
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private void m1926(String str) {
        Advertising.AdType adType;
        int i = f2508 + 69;
        f2505 = i % 128;
        if (i % 2 != 0) {
        }
        switch (!this.f2521 ? (char) 0 : (char) 1) {
            case 0:
                this.f2513 = str;
                switch (this.f2522.containsKey(str) ? (char) 31 : 'G') {
                    case 31:
                        adType = this.f2522.get(str);
                        break;
                    default:
                        adType = Advertising.AdType.VIDEO;
                        break;
                }
                this.f2519 = adType;
                this.f2518 = true;
                if (this.f2517) {
                    int i2 = f2505 + 69;
                    f2508 = i2 % 128;
                    if (i2 % 2 == 0) {
                    }
                    m1919();
                }
                break;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    class b implements IUnityAdsListener {

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        IUnityAdsListener f2536;

        public static void safedk_IUnityAdsListener_onUnityAdsError_941b2b2198e2b2b12f601c5962eac97a(IUnityAdsListener p0, UnityAds.UnityAdsError p1, String p2) {
            Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/IUnityAdsListener;->onUnityAdsError(Lcom/unity3d/ads/UnityAds$UnityAdsError;Ljava/lang/String;)V");
            if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/IUnityAdsListener;->onUnityAdsError(Lcom/unity3d/ads/UnityAds$UnityAdsError;Ljava/lang/String;)V");
                p0.onUnityAdsError(p1, p2);
                startTimeStats.stopMeasure("Lcom/unity3d/ads/IUnityAdsListener;->onUnityAdsError(Lcom/unity3d/ads/UnityAds$UnityAdsError;Ljava/lang/String;)V");
            }
        }

        public static void safedk_IUnityAdsListener_onUnityAdsFinish_60a69dbf37bf099ea429c646560a28da(IUnityAdsListener p0, String p1, UnityAds.FinishState p2) {
            Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/IUnityAdsListener;->onUnityAdsFinish(Ljava/lang/String;Lcom/unity3d/ads/UnityAds$FinishState;)V");
            if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/IUnityAdsListener;->onUnityAdsFinish(Ljava/lang/String;Lcom/unity3d/ads/UnityAds$FinishState;)V");
                p0.onUnityAdsFinish(p1, p2);
                startTimeStats.stopMeasure("Lcom/unity3d/ads/IUnityAdsListener;->onUnityAdsFinish(Ljava/lang/String;Lcom/unity3d/ads/UnityAds$FinishState;)V");
            }
        }

        public static void safedk_IUnityAdsListener_onUnityAdsReady_1c6f6a659bb7d0e085a6dad33a552c17(IUnityAdsListener p0, String p1) {
            Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/IUnityAdsListener;->onUnityAdsReady(Ljava/lang/String;)V");
            if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/IUnityAdsListener;->onUnityAdsReady(Ljava/lang/String;)V");
                p0.onUnityAdsReady(p1);
                startTimeStats.stopMeasure("Lcom/unity3d/ads/IUnityAdsListener;->onUnityAdsReady(Ljava/lang/String;)V");
            }
        }

        public static void safedk_IUnityAdsListener_onUnityAdsStart_1b1af874c0ae3de541b982753ab0f2a9(IUnityAdsListener p0, String p1) {
            Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/IUnityAdsListener;->onUnityAdsStart(Ljava/lang/String;)V");
            if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/IUnityAdsListener;->onUnityAdsStart(Ljava/lang/String;)V");
                p0.onUnityAdsStart(p1);
                startTimeStats.stopMeasure("Lcom/unity3d/ads/IUnityAdsListener;->onUnityAdsStart(Ljava/lang/String;)V");
            }
        }

        b(IUnityAdsListener iUnityAdsListener) {
            this.f2536 = iUnityAdsListener;
        }

        @Override // com.unity3d.ads.IUnityAdsListener
        public void onUnityAdsReady(String str) {
            if (this.f2536 != null) {
                safedk_IUnityAdsListener_onUnityAdsReady_1c6f6a659bb7d0e085a6dad33a552c17(this.f2536, str);
            }
        }

        @Override // com.unity3d.ads.IUnityAdsListener
        public void onUnityAdsStart(final String str) {
            f.this.onCallbackReceived(new CallbackSafeRunnable() { // from class: com.soomla.traceback.integrations.unityads.f.b.4
                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    f.m1920(f.this, str);
                }
            });
            if (this.f2536 != null) {
                safedk_IUnityAdsListener_onUnityAdsStart_1b1af874c0ae3de541b982753ab0f2a9(this.f2536, str);
            }
        }

        @Override // com.unity3d.ads.IUnityAdsListener
        public void onUnityAdsFinish(String str, UnityAds.FinishState finishState) {
            if (this.f2536 != null) {
                safedk_IUnityAdsListener_onUnityAdsFinish_60a69dbf37bf099ea429c646560a28da(this.f2536, str, finishState);
            }
        }

        @Override // com.unity3d.ads.IUnityAdsListener
        public void onUnityAdsError(UnityAds.UnityAdsError unityAdsError, String str) {
            if (this.f2536 != null) {
                safedk_IUnityAdsListener_onUnityAdsError_941b2b2198e2b2b12f601c5962eac97a(this.f2536, unityAdsError, str);
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    class a extends b implements IUnityAdsExtendedListener {
        public static void safedk_IUnityAdsExtendedListener_onUnityAdsClick_a759bdd0bae83ce90fb097e3e77bc846(IUnityAdsExtendedListener p0, String p1) {
            Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/mediation/IUnityAdsExtendedListener;->onUnityAdsClick(Ljava/lang/String;)V");
            if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/mediation/IUnityAdsExtendedListener;->onUnityAdsClick(Ljava/lang/String;)V");
                p0.onUnityAdsClick(p1);
                startTimeStats.stopMeasure("Lcom/unity3d/ads/mediation/IUnityAdsExtendedListener;->onUnityAdsClick(Ljava/lang/String;)V");
            }
        }

        public static void safedk_IUnityAdsExtendedListener_onUnityAdsPlacementStateChanged_6ec5d75971b930f31e960fdc158f1e06(IUnityAdsExtendedListener p0, String p1, UnityAds.PlacementState p2, UnityAds.PlacementState p3) {
            Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/mediation/IUnityAdsExtendedListener;->onUnityAdsPlacementStateChanged(Ljava/lang/String;Lcom/unity3d/ads/UnityAds$PlacementState;Lcom/unity3d/ads/UnityAds$PlacementState;)V");
            if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/mediation/IUnityAdsExtendedListener;->onUnityAdsPlacementStateChanged(Ljava/lang/String;Lcom/unity3d/ads/UnityAds$PlacementState;Lcom/unity3d/ads/UnityAds$PlacementState;)V");
                p0.onUnityAdsPlacementStateChanged(p1, p2, p3);
                startTimeStats.stopMeasure("Lcom/unity3d/ads/mediation/IUnityAdsExtendedListener;->onUnityAdsPlacementStateChanged(Ljava/lang/String;Lcom/unity3d/ads/UnityAds$PlacementState;Lcom/unity3d/ads/UnityAds$PlacementState;)V");
            }
        }

        a(IUnityAdsListener iUnityAdsListener) {
            super(iUnityAdsListener);
        }

        @Override // com.unity3d.ads.mediation.IUnityAdsExtendedListener
        public final void onUnityAdsClick(String str) {
            if (this.f2536 != null && (this.f2536 instanceof IUnityAdsExtendedListener)) {
                safedk_IUnityAdsExtendedListener_onUnityAdsClick_a759bdd0bae83ce90fb097e3e77bc846((IUnityAdsExtendedListener) this.f2536, str);
            }
        }

        @Override // com.unity3d.ads.mediation.IUnityAdsExtendedListener
        public final void onUnityAdsPlacementStateChanged(String str, UnityAds.PlacementState placementState, UnityAds.PlacementState placementState2) {
            if (this.f2536 != null && (this.f2536 instanceof IUnityAdsExtendedListener)) {
                safedk_IUnityAdsExtendedListener_onUnityAdsPlacementStateChanged_6ec5d75971b930f31e960fdc158f1e06((IUnityAdsExtendedListener) this.f2536, str, placementState, placementState2);
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:13:0x003a. Please report as an issue. */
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
    static /* synthetic */ void m1921(com.soomla.traceback.integrations.unityads.f r3, org.json.JSONObject r4) {
        /*
            r2 = 0
            int r0 = com.soomla.traceback.integrations.unityads.f.f2508
            int r0 = r0 + 9
            int r1 = r0 % 128
            com.soomla.traceback.integrations.unityads.f.f2505 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto Ld
        Ld:
            com.soomla.traceback.IAgent r0 = r3.getAgent()
            org.json.JSONObject r0 = r0.copyJSONObject(r4)
            r3.f2516 = r0
            r0 = 0
            r3.f2520 = r0
            r3.f2514 = r2
            r0 = 1
            r3.f2517 = r0
            boolean r0 = r3.f2518
            if (r0 == 0) goto L51
            r0 = 45
        L25:
            switch(r0) {
                case 45: goto L3e;
                default: goto L28;
            }
        L28:
            return
        L29:
            r3.m1919()
        L2c:
            int r0 = com.soomla.traceback.integrations.unityads.f.f2508
            int r0 = r0 + 25
            int r1 = r0 % 128
            com.soomla.traceback.integrations.unityads.f.f2505 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L54
            r0 = 39
        L3a:
            switch(r0) {
                case 33: goto L28;
                default: goto L3d;
            }
        L3d:
            goto L28
        L3e:
            int r0 = com.soomla.traceback.integrations.unityads.f.f2508
            int r0 = r0 + 101
            int r1 = r0 % 128
            com.soomla.traceback.integrations.unityads.f.f2505 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L29
            r3.m1919()
            super.hashCode()
            goto L2c
        L51:
            r0 = 8
            goto L25
        L54:
            r0 = 33
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.unityads.f.m1921(com.soomla.traceback.integrations.unityads.f, org.json.JSONObject):void");
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ void m1915(f fVar, JSONObject jSONObject) {
        int i = f2508 + 87;
        f2505 = i % 128;
        if (i % 2 != 0) {
        }
        String strOptString = jSONObject.optString(fVar.EVENT_KEY_CLICK_URL);
        if (!strOptString.startsWith(m1912((char) 0, 233, 39).intern())) {
            int i2 = f2508 + 55;
            f2505 = i2 % 128;
            if (i2 % 2 != 0) {
            }
            switch (strOptString.startsWith(m1912((char) 56944, 272, 40).intern()) ? (char) 0 : (char) 1) {
                case 0:
                    break;
                default:
                    switch (fVar.f2514 != null ? '_' : (char) 2) {
                        case 2:
                            break;
                        default:
                            fVar.getAgent().copyJSONEntries(jSONObject, fVar.f2514);
                            break;
                    }
                    fVar.sendEvent(fVar.EVENT_AD_CLICKED, fVar.m1923(jSONObject));
                    int i3 = f2505 + 29;
                    f2508 = i3 % 128;
                    switch (i3 % 2 != 0 ? (char) 1 : (char) 0) {
                        case 0:
                            Object[] objArr = null;
                            int length = objArr.length;
                            break;
                    }
                    break;
            }
            return;
        }
        fVar.sendEvent(fVar.EVENT_I_CLICKED, fVar.m1923(jSONObject));
        int i4 = f2508 + 103;
        f2505 = i4 % 128;
        if (i4 % 2 != 0) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0086  */
    /* JADX WARN: Code duplicated, block: B:24:0x0092  */
    /* JADX WARN: Code duplicated, block: B:26:0x0096  */
    /* JADX WARN: Code duplicated, block: B:28:0x009d  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cb  */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ void m1917(f fVar, JSONObject jSONObject) {
        int i;
        char c;
        JSONObject jSONObject2;
        Object obj = null;
        String str = (String) jSONObject.remove(m1912((char) 9779, FetchService.ACTION_RESUME, 5).intern());
        if (str.equals(fVar.EVENT_AD_DISPLAYED)) {
            int i2 = f2505 + 121;
            f2508 = i2 % 128;
            if (i2 % 2 == 0) {
                fVar.m1926(jSONObject.optString(m1912((char) 2119, 11465, 64).intern()));
            } else {
                fVar.m1926(jSONObject.optString(m1912((char) 2119, FetchService.ACTION_PRIORITY, 11).intern()));
            }
            int i3 = f2505 + 83;
            f2508 = i3 % 128;
            if (i3 % 2 == 0) {
                super.hashCode();
            }
            return;
        }
        switch (fVar.f2521 ? (char) 18 : '7') {
            case '7':
                break;
            default:
                int i4 = f2508 + 3;
                f2505 = i4 % 128;
                switch (i4 % 2 != 0 ? ' ' : '-') {
                    case ' ':
                        int i5 = 98 / 0;
                        switch (str.equals(fVar.EVENT_VIDEO_COMPLETED) ? (char) 1 : (char) 0) {
                            case 0:
                                break;
                            default:
                                i = f2508 + 87;
                                f2505 = i % 128;
                                if (i % 2 != 0) {
                                    c = 0;
                                } else {
                                    c = 1;
                                }
                                switch (c) {
                                    case 1:
                                        switch (fVar.f2514 == null ? (char) 1 : (char) 0) {
                                            case 1:
                                                break;
                                            default:
                                                fVar.getAgent().copyJSONEntries(jSONObject, fVar.f2514);
                                                break;
                                        }
                                        break;
                                    default:
                                        jSONObject2 = fVar.f2514;
                                        super.hashCode();
                                        if (jSONObject2 != null) {
                                            fVar.getAgent().copyJSONEntries(jSONObject, fVar.f2514);
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                    default:
                        if (str.equals(fVar.EVENT_VIDEO_COMPLETED)) {
                            i = f2508 + 87;
                            f2505 = i % 128;
                            if (i % 2 != 0) {
                                c = 0;
                            } else {
                                c = 1;
                            }
                            switch (c) {
                                case 1:
                                    switch (fVar.f2514 == null ? (char) 1 : (char) 0) {
                                        case 1:
                                            break;
                                        default:
                                            fVar.getAgent().copyJSONEntries(jSONObject, fVar.f2514);
                                            break;
                                    }
                                    break;
                                default:
                                    jSONObject2 = fVar.f2514;
                                    super.hashCode();
                                    if (jSONObject2 != null) {
                                        fVar.getAgent().copyJSONEntries(jSONObject, fVar.f2514);
                                    }
                                    break;
                            }
                        }
                        break;
                }
                fVar.sendEvent(str, fVar.m1923(jSONObject));
                break;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ void m1925(f fVar, JSONObject jSONObject) {
        int i = f2508 + 47;
        f2505 = i % 128;
        if (i % 2 != 0) {
        }
        fVar.f2521 = false;
        switch (fVar.f2514 == null ? (char) 1 : (char) 0) {
            case 1:
                break;
            default:
                int i2 = f2505 + 31;
                f2508 = i2 % 128;
                if (i2 % 2 == 0) {
                }
                fVar.getAgent().copyJSONEntries(jSONObject, fVar.f2514);
                break;
        }
        fVar.sendEvent(fVar.EVENT_AD_CLOSED, fVar.m1923(jSONObject));
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ void m1924(f fVar) {
        int i = f2508 + 49;
        f2505 = i % 128;
        if (i % 2 != 0) {
        }
        IUnityAdsListener iUnityAdsListenerSafedk_UnityAds_getListener_4ca45bee91f25bca0ce0e6002b83fe00 = safedk_UnityAds_getListener_4ca45bee91f25bca0ce0e6002b83fe00();
        if (!(iUnityAdsListenerSafedk_UnityAds_getListener_4ca45bee91f25bca0ce0e6002b83fe00 instanceof b)) {
            try {
                safedk_UnityAds_setListener_33ceb6001a6fca81a6afe337fd3b2d8c(fVar.new a(iUnityAdsListenerSafedk_UnityAds_getListener_4ca45bee91f25bca0ce0e6002b83fe00));
            } catch (Throwable th) {
                safedk_UnityAds_setListener_33ceb6001a6fca81a6afe337fd3b2d8c(fVar.new b(iUnityAdsListenerSafedk_UnityAds_getListener_4ca45bee91f25bca0ce0e6002b83fe00));
            }
        }
        int i2 = f2508 + 59;
        f2505 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
            case 0:
                break;
            default:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    static void safedk_f_clinit_365e2d4a1d0ce156807dcc1c497ba591() {
        f2505 = 0;
        f2508 = 1;
        f2509 = -4788794779602586246L;
        f2506 = new char[]{54352, 'a', 62750, 60085, 57357, 54684, 51979, 49322, 46655, 43940, 41267, 38538, 35935, 33237, 30551, 'i', 62740, 60032, 57355, 54671, 51984, 49341, 46626, 43961, 41253, 38570, 35957, 33245, 30539, 58073, 6074, 2067, 690, 14098, 10687, 8709, 21632, 18688, 17293, 24452, 43768, 46432, 49096, 35452, 38129, 40827, 59854, 62532, 65228, 51581, 54190, 56890, 10411, 41514, 22358, 18638, 16999, 30686, 26969, 25318, 5222, 2506, 891, 13567, 11829, 9102, 54528, 52886, 49163, 'S', 62773, 60091, 57379, 54692, 52003, 49404, 46594, 43938, 41259, 38567, 35931, 33242, 30547, 27855, 25165, 22517, 19828, 17149, 14458, 11761, 9027, 6168, 3461, 26930, 40063, 33777, 35190, 48365, 41525, 43464, 57171, 49858, 51292, 65479, 58656, 59553, 7714, 1531, 2850, 16050, 9241, 11158, 20745, 17631, 18949, 29034, 25843, 27238, 37360, 34656, 35475, 45071, ' ', 62807, 60116, 47880, 20069, 20984, 23344, 28386, 28798, 31719, 3398, 4303, 6742, 11734, 14117, 14981, 52281, 55201, 55596, 60593, 62985, 63919, 33542, 38547, 38930, 41846, 46843, 47150, 17321, 21818, 22740, 25172, 30169, 32599, 643, 5150, 'E', 62728, 60038, 57345, 54682, 52034, 49341, 46642, 43956, 41251, 38570, 35929, 33176, 30547, 27848, 25094, 22480, 19835, 17143, 14437, 11753, 9061, 6169, 3542, 772, 63621, 60996, 58292, 55595, 52925, 50210, 47612, 44896, 'z', 62741, 60058, 57355, 54689, 51974, 11085, 56891, 49598, 52005, 65259, 57389, 60318, 27379, 40894, 32816, 35511, 48940, 41460, 43529, 56466, 49411, 52125, 64518, 59105, 60256, 7651, 1594, 2297, 15739, 10204, 10365, 21213, 18246, 18880, 29368, 26401, 27110, 37430, 33953, 35079, 45952, 'h', 62734, 60032, 57374, 54738, 52045, 49395, 46627, 43966, 41251, 38576, 35911, 33163, 30550, 27778, 25157, 22479, 19831, 17083, 14434, 11757, 9061, 6173, 3482, 863, 63642, 60950, 58295, 55598, 52915, 50223, 47551, 44909, 42186, 39515, 36802, 34113, 31425, 28773, 56856, 11134, 13552, 15982, 3051, 5416, 7811, 26633, 30165, 32596, 18653, 21050, 24497, 43377, 45752, 48248, 35251, 37637, 40073, 58961, 62356, 64791, 50795, 54247, 56684, 9909, 12388, 15836, 1857, 4308, 6749, 26581, 29001, 31463, 17460, 20913, 23348, 42171, 44559, 48031, 9814, 54079, 52386, 50739, 62383, 2103, 64849, 58066, 59466, 56778, 49992, 51454, 48767, 41955, 43332, 40679, 13912, 49956, 56486, 54836, 58270, 64825, 52586, 14346, 10138, 11550, 6279, 20679, 42378, 47620, 45187, 34072, 39872, 36925, 59046, 64311, 61865, 50738, 56533, 53588, 10199, 15374, 12993, 1876, 7677, 4728, 26872, 32042, 29674, 18573, 23835, 21404, 43090, 48838};
        f2507 = f.class.getName();
        int i = f2505 + 109;
        f2508 = i % 128;
        if (i % 2 == 0) {
        }
    }

    /* JADX WARN: Switch 'out' block B:7:0x0015 for B:9:0x0019 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static String m1912(char c, int i, int i2) {
        char[] cArr;
        int i3;
        int i4 = f2508 + 91;
        f2505 = i4 % 128;
        switch (i4 % 2 != 0 ? 'B' : 'c') {
            case 'c':
                cArr = new char[i2];
                i3 = 0;
                break;
            default:
                cArr = new char[i2];
                i3 = 1;
                break;
        }
        while (true) {
            switch (i3 < i2 ? '\'' : '*') {
                case '*':
                    break;
                default:
                    cArr[i3] = (char) ((((long) f2506[i + i3]) ^ (((long) i3) * f2509)) ^ ((long) c));
                    int i5 = i3 + 1;
                    int i6 = f2508 + 119;
                    f2505 = i6 % 128;
                    if (i6 % 2 != 0) {
                    }
                    i3 = i5;
                    break;
            }
            String str = new String(cArr);
            int i7 = f2505 + 89;
            f2508 = i7 % 128;
            if (i7 % 2 == 0) {
            }
            return str;
        }
    }
}
