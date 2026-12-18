package com.soomla.traceback.integrations.ironsource;

import android.app.Activity;
import android.content.Intent;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.IronSourceObject;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.sdk.RewardedVideoApi;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.controller.ControllerActivity;
import com.ironsource.sdk.controller.InterstitialActivity;
import com.ironsource.sdk.controller.IronSourceWebView;
import com.ironsource.sdk.controller.VideoEventsListener;
import com.outfit7.talkingfriends.MainProxy;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.Advertising;
import com.soomla.traceback.CallbackSafeRunnable;
import com.soomla.traceback.ConnectorAdListener;
import com.soomla.traceback.LocalEvent;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.SafeRunnable;
import com.soomla.traceback.SoomlaConnector;
import com.tonyodev.fetch.FetchService;
import java.lang.reflect.Field;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
final class g extends ConnectorAdListener {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static int f2216;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static int f2217;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static long f2218;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private static char[] f2219;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private JSONObject f2220;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private JSONObject f2221;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private Advertising.AdType f2222;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private String f2223;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private boolean f2224;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/ironsource/g;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/ironsource/g;-><clinit>()V");
            safedk_g_clinit_ac4d948747af207f6e39c2f8bccc76fb();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/ironsource/g;-><clinit>()V");
        }
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    public static AbstractAdapter safedk_IronSourceObject_getExistingAdapter_4150d5de405f7017df2e7d9c024d6541(IronSourceObject p0, String p1) {
        Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/IronSourceObject;->getExistingAdapter(Ljava/lang/String;)Lcom/ironsource/mediationsdk/AbstractAdapter;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/mediationsdk/IronSourceObject;->getExistingAdapter(Ljava/lang/String;)Lcom/ironsource/mediationsdk/AbstractAdapter;");
        AbstractAdapter existingAdapter = p0.getExistingAdapter(p1);
        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSourceObject;->getExistingAdapter(Ljava/lang/String;)Lcom/ironsource/mediationsdk/AbstractAdapter;");
        return existingAdapter;
    }

    public static IronSourceObject safedk_IronSourceObject_getInstance_cfbc3db6ada0b5f21c8d55c1565dd620() {
        Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/IronSourceObject;->getInstance()Lcom/ironsource/mediationsdk/IronSourceObject;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/mediationsdk/IronSourceObject;->getInstance()Lcom/ironsource/mediationsdk/IronSourceObject;");
        IronSourceObject ironSourceObject = IronSourceObject.getInstance();
        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSourceObject;->getInstance()Lcom/ironsource/mediationsdk/IronSourceObject;");
        return ironSourceObject;
    }

    public static String safedk_IronSourceObject_getIronSourceAppKey_3560344fbbe2bb5136a657af3f4da9e3(IronSourceObject p0) {
        Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/IronSourceObject;->getIronSourceAppKey()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/mediationsdk/IronSourceObject;->getIronSourceAppKey()Ljava/lang/String;");
        String ironSourceAppKey = p0.getIronSourceAppKey();
        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSourceObject;->getIronSourceAppKey()Ljava/lang/String;");
        return ironSourceAppKey;
    }

    public static String safedk_Placement_getPlacementName_95804d98d1c752825c86202ff4802d04(Placement p0) {
        Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/model/Placement;->getPlacementName()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/mediationsdk/model/Placement;->getPlacementName()Ljava/lang/String;");
        String placementName = p0.getPlacementName();
        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/model/Placement;->getPlacementName()Ljava/lang/String;");
        return placementName;
    }

    static void safedk_g_clinit_ac4d948747af207f6e39c2f8bccc76fb() {
        f2217 = 0;
        f2216 = 1;
        f2218 = 6570500825116857486L;
        f2219 = new char[]{52186, 'I', 21756, 43379, 64964, 21099, 42665, 64289, 20368, 42003, 63643, 19919, 41589, 63174, 19266, 40886, 62525, 18572, 40194, 61849, 18168, 48361, 59490, 5589, 16705, 61124, 6695, 18346, 62211, 6284, 17423, 61770, 7923, 19021, 63451, 'i', 21728, 43368, 64975, 21087, 42676, 64309, 20374, 42009, 63633, 19938, 41553, 63181, 19279, 61677, 42106, 22991, 3394, 41718, 22063, 3001, 48896, 21652, 2061, 'u', 21757, 43385, 65021, 21085, 42660, 64258, 20363, 42005, 63625, 19908, 41595, 63195, 19294, 37624, 50800, 15348, 28532, 49360, 13349, 27069, 56618, 13963, 27158, 57199, 12515, 25713, 55762, 3364, 26298, 55839, 38527, 49901, 16255, 27595, 50264, 12459, 27992, 55706, 12846, 28339, 56259, 13395, 24806, 56699, 2443, 25109, 56965, 2864, 26559, 53448, 3431, 31205, 53869, 3740, 31519, 55191, 'E', 21756, 43374, 64965, 21066, 42726, 64311, 20368, 42005, 63647, 19960, 41587, 63174, 19281, 40932, 62497, 18565, 40218, 61833, 18170, 39736, 61398, 17493, 39088, 60721, 16819, 38431, 60096, 16296, 6396, 19583, 45536, 62149, 42573, 23514, 3922, 41195, 21508, 2453, 48443, 22196, 2595, 32577, 11150, 54809, 33515, 11578, 55755, 33882, 12528, 56180, 34811, ' ', 21743, 43384, 64906, 21083, 42666, 64317, 20353, 42011, 63643, 19944, 'c', 21729, 43384, 64975, 21013, 42663, 64295, 31509, 12189, 53770, 34445, 10542, 56784, 32889, 13537, 57199, 'S', 21755, 43372, 64975, 21066, 42677, 64315, 20364, 42009, 63645, 19917, 41598, 63195, 53825, 34515, 31564, 12280, 32876, 29850, 10496, 40381, 30261, 's', 21755, 43372, 64975, 21066, 42677, 64315, 20364, 42009, 63645, 43039, 64678, 308, 21919, 64016, 3772, 21357, 59338, 3151, 20677, 58786, 2601, 24220, 58123, 14270, 23661, 57548, 13649, 22984, 61092, 13154, 18326, 60445, 12535, 17764, 59838, 15894, 'p', 21756, 43379, 64974, 21069, 42661, 64288, 20406, 41993, 63630, 19945, 34521, 53856, 12256, 31552, 54465, 8233, 32186, 51469, 8877, 32284, 52067, 9460, 28748, 'O', 21736, 43386, 64975, 21066, 42641, 64309, 20366, 42012, 'C', 21729, 43369, 64966, 21084, 42664, 64371, 20374, 42064, 63640, 19945, 41582, 63179, 19294, 40932, 62498, 18572, 40207, 61855, 18159, 39797, 61379, 17498, 39094, 60784, 16824, 38430, 60053, 16357, 37942, 59589, 15702, 37281, 58942, 15016, 36623, 58250, 14385, 27795, 37147, 50612, 27182, 40666, 49921, 30692, 39970, 49386, 30107, 39452, 52921, 29484, 42902, 52304, 28926, 42365, 51693, 32413, 41735, 55217, 31784, 41156, 54530, 31178, 44652, 53991, 1943, 44100, 53439, 1330, 43485, 56914, 765, 46967, 56319, 134, 46341, 55733, 3597, 45742, 59220, 3021, 45177, 58608};
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m1735(g gVar) {
        int i = f2216 + 13;
        f2217 = i % 128;
        if (i % 2 != 0) {
        }
        JSONObject jSONObject = gVar.f2220;
        int i2 = f2216 + 19;
        f2217 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
            default:
                Object[] objArr = null;
                int length = objArr.length;
            case 0:
                return jSONObject;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ Advertising.AdType m1740(g gVar) {
        int i = f2216 + 93;
        f2217 = i % 128;
        if (i % 2 != 0) {
        }
        Advertising.AdType adType = gVar.f2222;
        int i2 = f2217 + 63;
        f2216 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return adType;
    }

    g(SoomlaConnector soomlaConnector) {
        super(soomlaConnector);
        this.f2224 = false;
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void setupListeners() {
        int i = f2216 + 49;
        f2217 = i % 128;
        if (i % 2 != 0) {
        }
        getAgent().setupActivityListener(m1741());
        int i2 = f2217 + 9;
        f2216 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void register() {
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_DISPLAYED_EXTRA).append(m1733(0, (char) 52192, 1).intern()).append(m1733(1, (char) 0, 20).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.ironsource.g.4
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                g.m1737(g.this, jSONObject, (IronSourceWebView) getParam(0, objArr), (Activity) getParam(1, objArr));
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_CUSTOM).append(m1733(0, (char) 52192, 1).intern()).append(m1733(1, (char) 0, 20).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.ironsource.g.1
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                g.m1736(g.this, jSONObject);
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_CLICKED).append(m1733(0, (char) 52192, 1).intern()).append(m1733(1, (char) 0, 20).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.ironsource.g.3
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                g.m1732(g.this, jSONObject);
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_CLOSED).append(m1733(0, (char) 52192, 1).intern()).append(m1733(1, (char) 0, 20).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.ironsource.g.2
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                g.m1742(g.this, jSONObject);
            }
        });
        registerForEvent(this.EVENT_ACTIVITY_STARTED, new LocalEvent() { // from class: com.soomla.traceback.integrations.ironsource.g.5
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                g.m1734(g.this, jSONObject);
            }
        });
        int i = f2216 + 79;
        f2217 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void destroy() {
        int i = f2216 + 121;
        f2217 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                getAgent().removeActivityListener(m1741());
                break;
            default:
                getAgent().removeActivityListener(m1741());
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private JSONObject m1741() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1733(21, (char) 48264, 14).intern(), ControllerActivity.class.getName());
            jSONObject.put(m1733(35, (char) 0, 14).intern(), m1733(1, (char) 0, 20).intern());
            jSONObject.put(m1733(49, (char) 61575, 10).intern(), getWebViewJs());
            jSONObject.put(m1733(59, (char) 0, 14).intern(), true);
            jSONObject.put(m1733(73, (char) 37517, 17).intern(), true);
            int i = f2217 + 9;
            f2216 = i % 128;
            if (i % 2 == 0) {
            }
        } catch (JSONException e) {
            LogUtils.LogError(m1733(90, (char) 38444, 26).intern(), new StringBuilder().append(m1733(116, (char) 0, 29).intern()).append(e).append(m1733(145, (char) 6364, 3).intern()).append(e.getLocalizedMessage()).toString());
        }
        int i2 = f2216 + 19;
        f2217 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 1 : (char) 24) {
            default:
                Object[] objArr = null;
                int length = objArr.length;
            case 24:
                return jSONObject;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final JSONObject m1743(JSONObject jSONObject, Advertising.AdType adType) {
        Integer numValueOf;
        String strM1739;
        int i = f2216 + 91;
        f2217 = i % 128;
        if (i % 2 != 0) {
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put(m1733(186, (char) 31590, 9).intern(), safedk_IronSourceObject_getIronSourceAppKey_3560344fbbe2bb5136a657af3f4da9e3(safedk_IronSourceObject_getInstance_cfbc3db6ada0b5f21c8d55c1565dd620()));
            switch (adType == Advertising.AdType.REWARDED_VIDEO ? (char) 27 : (char) 17) {
                case 17:
                    break;
                default:
                    int i2 = f2217 + 75;
                    f2216 = i2 % 128;
                    if (i2 % 2 == 0) {
                    }
                    IronSourceObject ironSourceObjectSafedk_IronSourceObject_getInstance_cfbc3db6ada0b5f21c8d55c1565dd620 = safedk_IronSourceObject_getInstance_cfbc3db6ada0b5f21c8d55c1565dd620();
                    try {
                        strM1739 = m1738(safedk_IronSourceObject_getExistingAdapter_4150d5de405f7017df2e7d9c024d6541(ironSourceObjectSafedk_IronSourceObject_getInstance_cfbc3db6ada0b5f21c8d55c1565dd620, m1733(MainProxy.STORAGE_PERMISSION_REQUEST, (char) 0, 13).intern()));
                    } catch (Throwable th) {
                        strM1739 = null;
                    }
                    if (strM1739 == null) {
                        int i3 = f2216 + 111;
                        f2217 = i3 % 128;
                        try {
                            if (i3 % 2 != 0) {
                                strM1739 = m1739(ironSourceObjectSafedk_IronSourceObject_getInstance_cfbc3db6ada0b5f21c8d55c1565dd620);
                                Object[] objArr = null;
                                int length = objArr.length;
                            } else {
                                strM1739 = m1739(ironSourceObjectSafedk_IronSourceObject_getInstance_cfbc3db6ada0b5f21c8d55c1565dd620);
                            }
                            break;
                        } catch (Throwable th2) {
                        }
                    }
                    jSONObject.put(m1733(208, (char) 53809, 9).intern(), strM1739);
                    break;
            }
            String str = this.EVENT_KEY_AD_TYPE;
            switch (adType != null ? (char) 0 : (char) 1) {
                case 1:
                    int i4 = f2217 + 23;
                    f2216 = i4 % 128;
                    numValueOf = i4 % 2 != 0 ? null : null;
                    break;
                default:
                    int i5 = f2217 + 119;
                    f2216 = i5 % 128;
                    if (i5 % 2 == 0) {
                    }
                    numValueOf = Integer.valueOf(adType.getValue());
                    break;
            }
            jSONObject.put(str, numValueOf);
            jSONObject.put(this.EVENT_KEY_IV, getConnector().getConnectorVersion());
            jSONObject.put(this.EVENT_KEY_SIV, getConnector().getSdkVersion());
            if (this.f2223 != null) {
                jSONObject.put(this.EVENT_KEY_INTEGRATION, this.f2223);
                jSONObject.put(this.EVENT_KEY_PLGN, m1733(217, (char) 0, 10).intern());
            } else {
                jSONObject.put(this.EVENT_KEY_INTEGRATION, m1733(217, (char) 0, 10).intern());
            }
            getAgent().copyJSONEntries(jSONObject, this.f2221);
        } catch (JSONException e) {
            LogUtils.LogError(m1733(90, (char) 38444, 26).intern(), new StringBuilder().append(m1733(IronSourceConstants.INTERSTITIAL_AD_LOAD_FAILED, (char) 43098, 27).intern()).append(e.getLocalizedMessage()).toString());
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: com.soomla.traceback.integrations.ironsource.g$7, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    final class AnonymousClass7 extends SafeRunnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private static int f2230;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private static int f2231;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private static int f2232;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private static int f2233;

        /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
        private static byte[] f2234;

        /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
        private static int f2235;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private /* synthetic */ IronSourceWebView f2236;

        static {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/ironsource/g$7;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/ironsource/g$7;-><clinit>()V");
                safedk_g$7_clinit_8c2c248e2a3751f3e4af8ff8190d5ec1();
                startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/ironsource/g$7;-><clinit>()V");
            }
        }

        public static void safedk_IronSourceWebView_setVideoEventsListener_f5b388db62509ece7c429cd1131777a1(IronSourceWebView p0, VideoEventsListener p1) {
            Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/sdk/controller/IronSourceWebView;->setVideoEventsListener(Lcom/ironsource/sdk/controller/VideoEventsListener;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->setVideoEventsListener(Lcom/ironsource/sdk/controller/VideoEventsListener;)V");
                p0.setVideoEventsListener(p1);
                startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->setVideoEventsListener(Lcom/ironsource/sdk/controller/VideoEventsListener;)V");
            }
        }

        static void safedk_g$7_clinit_8c2c248e2a3751f3e4af8ff8190d5ec1() {
            f2235 = 0;
            f2230 = 1;
            f2231 = 410669042;
            f2233 = 82;
            f2234 = new byte[]{-62, -48, -70, -52, -76, -60, -51, -32, -100, -62, -55, -52, -78, -12, -103, -51, -60, -66, -42, -84, -56, -49, -66, -54, -45, -23, -78, -52, -54, -10, -85, -43, -49, -52, -54, -49, -49, -68, -21, 1, -84, -62, -52, -53, -51, -55, -40, -95, -125, -56, -78, -60, -84, -68, -59, -40, -108, -70, -63, -60, -86, -20, -111, -59, -68, -74, -50, -92, 8, 119, -77, -62, -73, -66, 1, 116, -76, -64, -80, -69, -54, -71, 2, 105, -66, -72, -69, -24, -38, -5, -35, 34, 12, 30, 6, 22, 31, 50, -18, 20, 27, 30, 4, 70, -21, 31, 22, 16, 40, -2, 98, -47, 13, 28, 17, 24, 91, -50, 14, 26, 11, 21, 35, 23, 21, 23, 86, -61, 24, 18, 21, 66};
            f2232 = 1194954332;
        }

        AnonymousClass7(IronSourceWebView ironSourceWebView) {
            this.f2236 = ironSourceWebView;
        }

        @Override // com.soomla.traceback.i.w
        public final void safeRun() {
            final VideoEventsListener videoEventsListener;
            int i = f2230 + 79;
            f2235 = i % 128;
            if (i % 2 != 0) {
            }
            try {
                Field declaredField = IronSourceWebView.class.getDeclaredField(m1744(-410669042, (byte) 0, (short) 61, -1194954223, -83).intern());
                declaredField.setAccessible(true);
                videoEventsListener = (VideoEventsListener) declaredField.get(this.f2236);
            } catch (IllegalAccessException e) {
                g.this.getAgent().sendErrorForIntegration(m1744(-410669022, (byte) 0, (short) 51, -1194954249, -83).intern(), new StringBuilder().append(m1744(-410668954, (byte) 0, (short) -21, -1194954263, -83).intern()).append(e.getLocalizedMessage()).toString(), g.this.getConnector().getConnectorDisplayName(), e);
                videoEventsListener = null;
            } catch (NoSuchFieldException e2) {
                g.this.getAgent().sendErrorForIntegration(m1744(-410669022, (byte) 0, (short) 51, -1194954249, -83).intern(), new StringBuilder().append(m1744(-410668996, (byte) 0, (short) 69, -1194954263, -83).intern()).append(e2.getLocalizedMessage()).toString(), g.this.getConnector().getConnectorDisplayName(), e2);
                videoEventsListener = null;
            }
            safedk_IronSourceWebView_setVideoEventsListener_f5b388db62509ece7c429cd1131777a1(this.f2236, new VideoEventsListener() { // from class: com.soomla.traceback.integrations.ironsource.g.7.4
                public static void safedk_VideoEventsListener_onVideoEnded_f76c01521305df18e48dc5275e5f7751(VideoEventsListener p0) {
                    Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/sdk/controller/VideoEventsListener;->onVideoEnded()V");
                    if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/sdk/controller/VideoEventsListener;->onVideoEnded()V");
                        p0.onVideoEnded();
                        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/VideoEventsListener;->onVideoEnded()V");
                    }
                }

                public static void safedk_VideoEventsListener_onVideoPaused_5c65ca8d58e7a40640b309b7edbcd0d2(VideoEventsListener p0) {
                    Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/sdk/controller/VideoEventsListener;->onVideoPaused()V");
                    if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/sdk/controller/VideoEventsListener;->onVideoPaused()V");
                        p0.onVideoPaused();
                        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/VideoEventsListener;->onVideoPaused()V");
                    }
                }

                public static void safedk_VideoEventsListener_onVideoResumed_f7eed64bd1df79c64216f5030fb91576(VideoEventsListener p0) {
                    Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/sdk/controller/VideoEventsListener;->onVideoResumed()V");
                    if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/sdk/controller/VideoEventsListener;->onVideoResumed()V");
                        p0.onVideoResumed();
                        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/VideoEventsListener;->onVideoResumed()V");
                    }
                }

                public static void safedk_VideoEventsListener_onVideoStarted_38fcaa2a30adaa38305728d55dfb5c76(VideoEventsListener p0) {
                    Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/sdk/controller/VideoEventsListener;->onVideoStarted()V");
                    if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/sdk/controller/VideoEventsListener;->onVideoStarted()V");
                        p0.onVideoStarted();
                        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/VideoEventsListener;->onVideoStarted()V");
                    }
                }

                public static void safedk_VideoEventsListener_onVideoStopped_080bdcc917eb8a24f3d6e05cc0607bf6(VideoEventsListener p0) {
                    Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/sdk/controller/VideoEventsListener;->onVideoStopped()V");
                    if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/sdk/controller/VideoEventsListener;->onVideoStopped()V");
                        p0.onVideoStopped();
                        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/VideoEventsListener;->onVideoStopped()V");
                    }
                }

                @Override // com.ironsource.sdk.controller.VideoEventsListener
                public final void onVideoStarted() {
                    g.this.onCallbackReceived(new CallbackSafeRunnable() { // from class: com.soomla.traceback.integrations.ironsource.g.7.4.4

                        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                        private static int[] f2245;

                        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                        private static int f2246;

                        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                        private static int f2247;

                        static {
                            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/ironsource/g$7$4$4;-><clinit>()V");
                            if (DexBridge.isSDKEnabled("com.soomla")) {
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/ironsource/g$7$4$4;-><clinit>()V");
                                safedk_g$7$4$4_clinit_f888def66eef462d11fc25a773ae27dd();
                                startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/ironsource/g$7$4$4;-><clinit>()V");
                            }
                        }

                        static void safedk_g$7$4$4_clinit_f888def66eef462d11fc25a773ae27dd() {
                            f2247 = 0;
                            f2246 = 1;
                            f2245 = new int[]{-1256548546, 1810177673, 696747246, -1978531271, 1489041480, 137423747, -380634188, -830508266, 727941847, -1665331414, -1686873923, -2069165314, 1475431592, 1507926694, -356588051, -466280236, -477480571, -1942442334};
                        }

                        @Override // com.soomla.traceback.i.w
                        public final void safeRun() {
                            int i2 = f2247 + 83;
                            f2246 = i2 % 128;
                            if (i2 % 2 == 0) {
                            }
                            LogUtils.LogDebug(m1746(new int[]{1602964431, 1796778691, 1841567215, 1495245959, -95771372, 682048669, -161558382, 162992288, -2106641639, 434876037, 1759870464, 100347643, 152285745, 760464513}, 26).intern(), m1746(new int[]{-615061753, 220102918, -1284183811, 1737536450, 610720580, -659183144, -315264486, -1646735730, 1751663419, 1562385972, -394932366, 106064551, -187232195, 656938946}, 28).intern());
                            g.this.sendEvent(g.this.EVENT_VIDEO_STARTED, g.this.m1743((JSONObject) null, g.m1740(g.this)));
                            int i3 = f2247 + 73;
                            f2246 = i3 % 128;
                            if (i3 % 2 == 0) {
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:10:0x0029  */
                        /* JADX WARN: Code duplicated, block: B:15:0x0044  */
                        /* JADX WARN: Code duplicated, block: B:19:0x0093  */
                        /* JADX WARN: Switch 'out' block B:8:0x0026 for B:11:0x002b already processed. Defaulting to fallback option. */
                        /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
                            java.lang.StackOverflowError
                            	at java.base/java.util.Formatter.parse(Formatter.java:2786)
                            	at java.base/java.util.Formatter.format(Formatter.java:2744)
                            	at java.base/java.util.Formatter.format(Formatter.java:2698)
                            	at java.base/java.lang.String.format(String.java:4455)
                            	at jadx.core.utils.InsnUtils.formatOffset(InsnUtils.java:40)
                            	at jadx.core.dex.nodes.BlockNode.toString(BlockNode.java:280)
                            	at java.base/java.lang.String.valueOf(String.java:4530)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.calcSwitchOut(SwitchRegionMaker.java:223)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:72)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
                            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            */
                        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                        private static java.lang.String m1746(int[] r10, int r11) {
                            /*
                                r2 = 4
                                r9 = 3
                                r8 = 2
                                r7 = 1
                                r4 = 0
                                int r0 = com.soomla.traceback.integrations.ironsource.g.AnonymousClass7.AnonymousClass4.C02264.f2247
                                int r0 = r0 + 105
                                int r1 = r0 % 128
                                com.soomla.traceback.integrations.ironsource.g.AnonymousClass7.AnonymousClass4.C02264.f2246 = r1
                                int r0 = r0 % 2
                                if (r0 != 0) goto L90
                                r0 = 87
                            L13:
                                switch(r0) {
                                    case 28: goto L34;
                                    default: goto L16;
                                }
                            L16:
                                char[] r2 = new char[r2]
                                int r0 = r10.length
                                int r0 = r0 + 0
                                char[] r1 = new char[r0]
                                int[] r0 = com.soomla.traceback.integrations.ironsource.g.AnonymousClass7.AnonymousClass4.C02264.f2245
                                java.lang.Object r0 = r0.clone()
                                int[] r0 = (int[]) r0
                            L25:
                                r3 = r4
                            L26:
                                int r5 = r10.length
                                if (r3 >= r5) goto L93
                                r5 = 16
                            L2b:
                                switch(r5) {
                                    case 16: goto L44;
                                    default: goto L2e;
                                }
                            L2e:
                                java.lang.String r0 = new java.lang.String
                                r0.<init>(r1, r4, r11)
                                return r0
                            L34:
                                char[] r2 = new char[r2]
                                int r0 = r10.length
                                int r0 = r0 << 1
                                char[] r1 = new char[r0]
                                int[] r0 = com.soomla.traceback.integrations.ironsource.g.AnonymousClass7.AnonymousClass4.C02264.f2245
                                java.lang.Object r0 = r0.clone()
                                int[] r0 = (int[]) r0
                                goto L25
                            L44:
                                r5 = r10[r3]
                                int r5 = r5 >> 16
                                char r5 = (char) r5
                                r2[r4] = r5
                                r5 = r10[r3]
                                char r5 = (char) r5
                                r2[r7] = r5
                                int r5 = r3 + 1
                                r5 = r10[r5]
                                int r5 = r5 >> 16
                                char r5 = (char) r5
                                r2[r8] = r5
                                int r5 = r3 + 1
                                r5 = r10[r5]
                                char r5 = (char) r5
                                r2[r9] = r5
                                com.soomla.traceback.integrations.ironsource.d.m1730(r2, r0, r4)
                                int r5 = r3 << 1
                                char r6 = r2[r4]
                                r1[r5] = r6
                                int r5 = r3 << 1
                                int r5 = r5 + 1
                                char r6 = r2[r7]
                                r1[r5] = r6
                                int r5 = r3 << 1
                                int r5 = r5 + 2
                                char r6 = r2[r8]
                                r1[r5] = r6
                                int r5 = r3 << 1
                                int r5 = r5 + 3
                                char r6 = r2[r9]
                                r1[r5] = r6
                                int r3 = r3 + 2
                                int r5 = com.soomla.traceback.integrations.ironsource.g.AnonymousClass7.AnonymousClass4.C02264.f2246
                                int r5 = r5 + 103
                                int r6 = r5 % 128
                                com.soomla.traceback.integrations.ironsource.g.AnonymousClass7.AnonymousClass4.C02264.f2247 = r6
                                int r5 = r5 % 2
                                if (r5 == 0) goto L26
                                goto L26
                            L90:
                                r0 = 28
                                goto L13
                            L93:
                                r5 = 25
                                goto L2b
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.ironsource.g.AnonymousClass7.AnonymousClass4.C02264.m1746(int[], int):java.lang.String");
                        }
                    });
                    if (videoEventsListener != null) {
                        safedk_VideoEventsListener_onVideoStarted_38fcaa2a30adaa38305728d55dfb5c76(videoEventsListener);
                    }
                }

                @Override // com.ironsource.sdk.controller.VideoEventsListener
                public final void onVideoPaused() {
                    if (videoEventsListener != null) {
                        safedk_VideoEventsListener_onVideoPaused_5c65ca8d58e7a40640b309b7edbcd0d2(videoEventsListener);
                    }
                }

                @Override // com.ironsource.sdk.controller.VideoEventsListener
                public final void onVideoResumed() {
                    if (videoEventsListener != null) {
                        safedk_VideoEventsListener_onVideoResumed_f7eed64bd1df79c64216f5030fb91576(videoEventsListener);
                    }
                }

                @Override // com.ironsource.sdk.controller.VideoEventsListener
                public final void onVideoEnded() {
                    g.this.onCallbackReceived(new CallbackSafeRunnable() { // from class: com.soomla.traceback.integrations.ironsource.g.7.4.3

                        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                        private static int f2240;

                        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                        private static char[] f2241;

                        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                        private static int f2242;

                        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                        private static char f2243;

                        static {
                            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/ironsource/g$7$4$3;-><clinit>()V");
                            if (DexBridge.isSDKEnabled("com.soomla")) {
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/ironsource/g$7$4$3;-><clinit>()V");
                                safedk_g$7$4$3_clinit_c3d0fa540e1568f2f78f5fb2101a73a0();
                                startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/ironsource/g$7$4$3;-><clinit>()V");
                            }
                        }

                        static void safedk_g$7$4$3_clinit_c3d0fa540e1568f2f78f5fb2101a73a0() {
                            f2242 = 0;
                            f2240 = 1;
                            f2241 = new char[]{'S', 'O', 'M', 'L', 'A', ' ', 'T', 'r', 'a', 'c', 'e', 'b', 'k', 'I', 'o', 'n', 'u', 'R', 'E', 'W', 'D', '_', 'V', 'v', 'i', 'd', 'm', 'p', 'l', 't', 'U', 'X', 'Y', 'Z', '[', '\\'};
                            f2243 = (char) 6;
                        }

                        @Override // com.soomla.traceback.i.w
                        public final void safeRun() {
                            LogUtils.LogDebug(m1745((byte) 25, "\u0001\u0002\u0002\u0003\u0004\u0005\u0000\u000b\b\t\n\u000b\u0006\t\u0006\u000f\u0013\r\u000f\u0010\u0002\f\r\n\n\u000b", 26).intern(), m1745((byte) 113, "\f\u0017\u0016\u0001\u000e\u0017\u0013\u0015\u0016\u0017\u000e\u0013\u0013\u0000\u000b\u001d\u0019\u001a\b\u0010\u0003\u000b\u0014 \u001c\u001d\u000b\u001c\u0007\u001c", 30).intern());
                            JSONObject jSONObject = new JSONObject();
                            switch (g.m1735(g.this) != null ? (char) 1 : (char) 0) {
                                case 1:
                                    int i2 = f2242 + 123;
                                    f2240 = i2 % 128;
                                    if (i2 % 2 == 0) {
                                    }
                                    g.this.getAgent().copyJSONEntries(jSONObject, g.m1735(g.this));
                                    int i3 = f2240 + 25;
                                    f2242 = i3 % 128;
                                    if (i3 % 2 != 0) {
                                    }
                                    break;
                            }
                            g.this.sendEvent(g.this.EVENT_VIDEO_COMPLETED, g.this.m1743(jSONObject, g.m1740(g.this)));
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
                        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                        private static java.lang.String m1745(byte r13, java.lang.String r14, int r15) {
                            /*
                                Method dump skipped, instruction units count: 272
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.ironsource.g.AnonymousClass7.AnonymousClass4.AnonymousClass3.m1745(byte, java.lang.String, int):java.lang.String");
                        }
                    });
                    if (videoEventsListener != null) {
                        safedk_VideoEventsListener_onVideoEnded_f76c01521305df18e48dc5275e5f7751(videoEventsListener);
                    }
                }

                @Override // com.ironsource.sdk.controller.VideoEventsListener
                public final void onVideoStopped() {
                    if (videoEventsListener != null) {
                        safedk_VideoEventsListener_onVideoStopped_080bdcc917eb8a24f3d6e05cc0607bf6(videoEventsListener);
                    }
                }
            });
            int i2 = f2230 + 23;
            f2235 = i2 % 128;
            if (i2 % 2 != 0) {
            }
        }

        /* JADX WARN: Code duplicated, block: B:36:0x00a1 A[PHI: r0
          0x00a1: PHI (r0v9 int) = (r0v8 int), (r0v18 int) binds: [B:35:0x009f, B:25:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private static String m1744(int i, byte b, short s, int i2, int i3) {
            boolean z;
            int i4;
            int i5;
            int i6;
            byte b2;
            boolean z2;
            short[] sArr = null;
            int i7 = 1;
            int i8 = 0;
            StringBuilder sb = new StringBuilder();
            int i9 = i3 + f2233;
            if (i9 == -1) {
                int i10 = f2235 + 49;
                f2230 = i10 % 128;
                switch (i10 % 2 == 0 ? 'P' : '?') {
                    case 'P':
                        z2 = false;
                        break;
                    default:
                        z2 = true;
                        break;
                }
                z = z2;
            } else {
                z = false;
            }
            if (z) {
                if (f2234 != null) {
                    int i11 = f2235 + 49;
                    f2230 = i11 % 128;
                    switch (i11 % 2 == 0 ? (char) 1 : (char) 0) {
                        case 0:
                            b2 = (byte) (f2234[f2231 + i] + f2233);
                            break;
                        default:
                            b2 = (byte) (f2234[i << f2231] % f2233);
                            break;
                    }
                    i9 = b2;
                } else {
                    i9 = (short) (sArr[f2231 + i] + f2233);
                }
            }
            if (i9 > 0) {
                int i12 = f2230 + 31;
                f2235 = i12 % 128;
                if (i12 % 2 != 0) {
                    i4 = ((i >> i9) / 5) % f2231;
                    switch (z ? (char) 1 : (char) 0) {
                        case 1:
                            i8 = 1;
                            break;
                    }
                } else {
                    i4 = ((i + i9) - 2) + f2231;
                    if (z) {
                        i8 = 1;
                    }
                }
                int i13 = i4 + i8;
                char c = (char) (f2232 + i2);
                sb.append(c);
                int i14 = i13;
                while (i7 < i9) {
                    if (f2234 != null) {
                        i5 = i14 - 1;
                        i6 = (byte) (f2234[i14] + s);
                    } else {
                        i5 = i14 - 1;
                        i6 = (short) (sArr[i14] + s);
                    }
                    c = (char) (c + (i6 ^ b));
                    sb.append(c);
                    i7++;
                    i14 = i5;
                }
            }
            return sb.toString();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0014, code lost:
    
        if (r12 == null) goto L7;
     */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String m1738(com.ironsource.mediationsdk.AbstractAdapter r12) {
        /*
            r11 = this;
            r9 = 0
            r0 = 1
            r10 = 0
            int r1 = com.soomla.traceback.integrations.ironsource.g.f2216
            int r1 = r1 + 39
            int r2 = r1 % 128
            com.soomla.traceback.integrations.ironsource.g.f2217 = r2
            int r1 = r1 % 2
            if (r1 == 0) goto L7d
            r1 = 93
        L11:
            switch(r1) {
                case 93: goto L73;
                default: goto L14;
            }
        L14:
            if (r12 != 0) goto L18
        L16:
            r0 = r9
        L17:
            return r0
        L18:
            com.soomla.traceback.IAgent r0 = r11.getAgent()     // Catch: java.lang.Exception -> L46
            java.lang.Class r1 = r12.getClass()     // Catch: java.lang.Exception -> L46
            java.lang.Class<com.ironsource.mediationsdk.utils.RewardedVideoHelper> r2 = com.ironsource.mediationsdk.utils.RewardedVideoHelper.class
            r3 = 0
            r4 = 1
            r5 = 0
            r6 = 0
            r7 = 1
            r8 = 2
            java.lang.reflect.Field r0 = r0.getFirstFieldOfType(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L46
            java.lang.Object r0 = r0.get(r12)     // Catch: java.lang.Exception -> L46
            com.ironsource.mediationsdk.utils.RewardedVideoHelper r0 = (com.ironsource.mediationsdk.utils.RewardedVideoHelper) r0     // Catch: java.lang.Exception -> L46
            if (r0 == 0) goto L71
            java.lang.String r0 = r0.getPlacementName()     // Catch: java.lang.Exception -> L46
            int r1 = com.soomla.traceback.integrations.ironsource.g.f2217
            int r1 = r1 + 35
            int r2 = r1 % 128
            com.soomla.traceback.integrations.ironsource.g.f2216 = r2
            int r1 = r1 % 2
            if (r1 != 0) goto L44
        L44:
        L45:
            goto L17
        L46:
            r0 = move-exception
            com.soomla.traceback.IAgent r1 = r11.getAgent()
            r2 = 90
            r3 = 38444(0x962c, float:5.3872E-41)
            r4 = 26
            java.lang.String r2 = m1733(r2, r3, r4)
            java.lang.String r2 = r2.intern()
            r3 = 287(0x11f, float:4.02E-43)
            r4 = 37
            java.lang.String r3 = m1733(r3, r10, r4)
            java.lang.String r3 = r3.intern()
            com.soomla.traceback.SoomlaConnector r4 = r11.getConnector()
            java.lang.String r4 = r4.getConnectorDisplayName()
            r1.sendErrorForIntegration(r2, r3, r4, r0)
        L71:
            r0 = r9
            goto L17
        L73:
            r1 = 28
            int r1 = r1 / 0
            if (r12 != 0) goto L80
        L79:
            switch(r0) {
                case 0: goto L18;
                default: goto L7c;
            }
        L7c:
            goto L16
        L7d:
            r1 = 23
            goto L11
        L80:
            r0 = r10
            goto L79
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.ironsource.g.m1738(com.ironsource.mediationsdk.AbstractAdapter):java.lang.String");
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private String m1739(IronSourceObject ironSourceObject) {
        if (ironSourceObject == null) {
            int i = f2216 + 61;
            f2217 = i % 128;
            if (i % 2 != 0) {
            }
            return null;
        }
        try {
            Object obj = getAgent().getFirstFieldOfType(IronSourceObject.class, RewardedVideoApi.class, false, 0, 8).get(ironSourceObject);
            switch (obj != null ? '7' : '?') {
                case '7':
                    Placement placement = (Placement) getAgent().getFirstFieldOfType((Class) obj.getClass(), Placement.class).get(obj);
                    switch (placement != null ? '8' : '/') {
                        case '8':
                            int i2 = f2216 + 53;
                            f2217 = i2 % 128;
                            if (i2 % 2 != 0) {
                            }
                            return safedk_Placement_getPlacementName_95804d98d1c752825c86202ff4802d04(placement);
                    }
                    getAgent().sendErrorForIntegration(m1733(90, (char) 38444, 26).intern(), m1733(FetchService.ACTION_REMOVE_REQUEST, (char) 14450, 46).intern(), getConnector().getConnectorDisplayName(), e);
                default:
                    return null;
            }
        } catch (Exception e) {
            getAgent().sendErrorForIntegration(m1733(90, (char) 38444, 26).intern(), m1733(FetchService.ACTION_REMOVE_REQUEST, (char) 14450, 46).intern(), getConnector().getConnectorDisplayName(), e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0029 A[FALL_THROUGH] */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m1737(g gVar, JSONObject jSONObject, IronSourceWebView ironSourceWebView, Activity activity) {
        Advertising.AdType adType;
        Object obj = null;
        if (!gVar.f2224) {
            if (!(activity instanceof InterstitialActivity)) {
                String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(activity.getIntent(), m1733(254, (char) 0, 11).intern());
                switch (strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 != null ? (char) 3 : '!') {
                    case 3:
                        int i = f2216 + 101;
                        f2217 = i % 128;
                        if (i % 2 == 0 ? m1733(265, (char) 34443, 13).intern().equalsIgnoreCase(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412) : m1733(32073, (char) 34443, 49).intern().equalsIgnoreCase(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412)) {
                            adType = Advertising.AdType.REWARDED_VIDEO;
                            break;
                        } else {
                            switch (m1733(278, (char) 0, 9).intern().equalsIgnoreCase(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412) ? (char) 30 : ',') {
                                case 30:
                                    int i2 = f2217 + 63;
                                    f2216 = i2 % 128;
                                    switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
                                        case 0:
                                            adType = Advertising.AdType.OFFER_WALL;
                                            break;
                                        default:
                                            adType = Advertising.AdType.OFFER_WALL;
                                            super.hashCode();
                                            break;
                                    }
                                    break;
                            }
                        }
                    default:
                        adType = Advertising.AdType.INTERSTITIAL;
                        break;
                }
            } else {
                adType = Advertising.AdType.INTERSTITIAL;
            }
            gVar.f2222 = adType;
            gVar.f2223 = jSONObject.optString(m1733(148, (char) 62134, 10).intern(), null);
            jSONObject.remove(m1733(148, (char) 62134, 10).intern());
            gVar.f2221 = gVar.getAgent().copyJSONObject(jSONObject, true);
            if (ironSourceWebView != null) {
                gVar.postOnMainThread(gVar.new AnonymousClass7(ironSourceWebView));
            }
            gVar.f2224 = true;
            gVar.f2220 = null;
            gVar.sendEvent(gVar.EVENT_AD_DISPLAYED, gVar.m1743(jSONObject, gVar.f2222));
        }
        int i3 = f2217 + 71;
        f2216 = i3 % 128;
        if (i3 % 2 == 0) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:13:0x002e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:19:0x004a  */
    /* JADX WARN: Code duplicated, block: B:21:0x004f A[PHI: r0
      0x004f: PHI (r0v20 boolean) = (r0v10 boolean), (r0v21 boolean) binds: [B:38:0x008c, B:20:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x0050 A[DONT_INVERT, PHI: r1
      0x0050: PHI (r1v2 boolean) = (r1v8 boolean), (r1v0 boolean), (r1v0 boolean) binds: [B:21:0x004f, B:40:0x0090, B:9:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:23:0x0052  */
    /* JADX WARN: Code duplicated, block: B:25:0x005e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    /* JADX WARN: Code duplicated, block: B:35:0x0085  */
    /* JADX WARN: Code duplicated, block: B:37:0x008a  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:6:0x0015  */
    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    /* JADX WARN: Switch 'out' block B:22:0x0050 for B:20:0x004c already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:22:0x0050 for B:38:0x008c already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m1736(g gVar, JSONObject jSONObject) {
        int i;
        boolean z;
        char c;
        int i2;
        char c2;
        int i3;
        char c3;
        boolean z2 = true;
        int i4 = f2216 + 25;
        f2217 = i4 % 128;
        if (i4 % 2 == 0) {
            if (gVar.f2224) {
                i = f2217 + 21;
                f2216 = i % 128;
                if (i % 2 == 0) {
                    z = false;
                    if (gVar.f2220 == null) {
                        c = 30;
                    } else {
                        c = '4';
                    }
                    switch (c) {
                        case '4':
                            z2 = z;
                            break;
                    }
                    if (z2) {
                        i2 = f2217 + 57;
                        f2216 = i2 % 128;
                        if (i2 % 2 == 0) {
                            c2 = '+';
                        } else {
                            c2 = 'T';
                        }
                        switch (c2) {
                            case 'T':
                                gVar.sendEvent(gVar.EVENT_IMP_EXTRA, gVar.m1743(jSONObject, gVar.f2222));
                                break;
                            default:
                                gVar.sendEvent(gVar.EVENT_IMP_EXTRA, gVar.m1743(jSONObject, gVar.f2222));
                                Object obj = null;
                                super.hashCode();
                                break;
                        }
                    }
                } else if (gVar.f2220 == null) {
                    if (z2) {
                        i2 = f2217 + 57;
                        f2216 = i2 % 128;
                        if (i2 % 2 == 0) {
                            c2 = '+';
                        } else {
                            c2 = 'T';
                        }
                        switch (c2) {
                            case 'T':
                                gVar.sendEvent(gVar.EVENT_IMP_EXTRA, gVar.m1743(jSONObject, gVar.f2222));
                                break;
                            default:
                                gVar.sendEvent(gVar.EVENT_IMP_EXTRA, gVar.m1743(jSONObject, gVar.f2222));
                                Object obj2 = null;
                                super.hashCode();
                                break;
                        }
                    }
                } else {
                    z = true;
                }
                if (!jSONObject.has(gVar.EVENT_KEY_FINAL_URL)) {
                    i3 = f2216 + 73;
                    f2217 = i3 % 128;
                    if (i3 % 2 != 0) {
                    }
                    if (!jSONObject.has(gVar.EVENT_KEY_DESTINATION_URL)) {
                        if (jSONObject.has(gVar.EVENT_KEY_ADVERTISER_ID)) {
                            c3 = ';';
                        } else {
                            c3 = '\t';
                        }
                        switch (c3) {
                            case ';':
                                break;
                            default:
                                z2 = z;
                                break;
                        }
                        if (z2) {
                            i2 = f2217 + 57;
                            f2216 = i2 % 128;
                            if (i2 % 2 == 0) {
                                c2 = '+';
                            } else {
                                c2 = 'T';
                            }
                            switch (c2) {
                                case 'T':
                                    gVar.sendEvent(gVar.EVENT_IMP_EXTRA, gVar.m1743(jSONObject, gVar.f2222));
                                    break;
                                default:
                                    gVar.sendEvent(gVar.EVENT_IMP_EXTRA, gVar.m1743(jSONObject, gVar.f2222));
                                    Object obj3 = null;
                                    super.hashCode();
                                    break;
                            }
                        }
                    }
                }
                gVar.f2220 = gVar.getAgent().copyJSONObject(jSONObject);
                gVar.f2220.remove(gVar.EVENT_KEY_TIMESTAMP);
                if (z2) {
                    i2 = f2217 + 57;
                    f2216 = i2 % 128;
                    if (i2 % 2 == 0) {
                        c2 = '+';
                    } else {
                        c2 = 'T';
                    }
                    switch (c2) {
                        case 'T':
                            gVar.sendEvent(gVar.EVENT_IMP_EXTRA, gVar.m1743(jSONObject, gVar.f2222));
                            break;
                        default:
                            gVar.sendEvent(gVar.EVENT_IMP_EXTRA, gVar.m1743(jSONObject, gVar.f2222));
                            Object obj4 = null;
                            super.hashCode();
                            break;
                    }
                }
            }
        } else {
            int i5 = 55 / 0;
            if (gVar.f2224) {
                i = f2217 + 21;
                f2216 = i % 128;
                if (i % 2 == 0) {
                    z = false;
                    if (gVar.f2220 == null) {
                        c = 30;
                    } else {
                        c = '4';
                    }
                    switch (c) {
                        case '4':
                            z2 = z;
                            break;
                    }
                    if (z2) {
                        i2 = f2217 + 57;
                        f2216 = i2 % 128;
                        if (i2 % 2 == 0) {
                            c2 = '+';
                        } else {
                            c2 = 'T';
                        }
                        switch (c2) {
                            case 'T':
                                gVar.sendEvent(gVar.EVENT_IMP_EXTRA, gVar.m1743(jSONObject, gVar.f2222));
                                break;
                            default:
                                gVar.sendEvent(gVar.EVENT_IMP_EXTRA, gVar.m1743(jSONObject, gVar.f2222));
                                Object obj5 = null;
                                super.hashCode();
                                break;
                        }
                    }
                } else if (gVar.f2220 == null) {
                    if (z2) {
                        i2 = f2217 + 57;
                        f2216 = i2 % 128;
                        if (i2 % 2 == 0) {
                            c2 = '+';
                        } else {
                            c2 = 'T';
                        }
                        switch (c2) {
                            case 'T':
                                gVar.sendEvent(gVar.EVENT_IMP_EXTRA, gVar.m1743(jSONObject, gVar.f2222));
                                break;
                            default:
                                gVar.sendEvent(gVar.EVENT_IMP_EXTRA, gVar.m1743(jSONObject, gVar.f2222));
                                Object obj6 = null;
                                super.hashCode();
                                break;
                        }
                    }
                } else {
                    z = true;
                }
                if (!jSONObject.has(gVar.EVENT_KEY_FINAL_URL)) {
                    i3 = f2216 + 73;
                    f2217 = i3 % 128;
                    if (i3 % 2 != 0) {
                    }
                    if (!jSONObject.has(gVar.EVENT_KEY_DESTINATION_URL)) {
                        if (jSONObject.has(gVar.EVENT_KEY_ADVERTISER_ID)) {
                            c3 = ';';
                        } else {
                            c3 = '\t';
                        }
                        switch (c3) {
                            case ';':
                                break;
                            default:
                                z2 = z;
                                break;
                        }
                        if (z2) {
                            i2 = f2217 + 57;
                            f2216 = i2 % 128;
                            if (i2 % 2 == 0) {
                                c2 = '+';
                            } else {
                                c2 = 'T';
                            }
                            switch (c2) {
                                case 'T':
                                    gVar.sendEvent(gVar.EVENT_IMP_EXTRA, gVar.m1743(jSONObject, gVar.f2222));
                                    break;
                                default:
                                    gVar.sendEvent(gVar.EVENT_IMP_EXTRA, gVar.m1743(jSONObject, gVar.f2222));
                                    Object obj7 = null;
                                    super.hashCode();
                                    break;
                            }
                        }
                    }
                }
                gVar.f2220 = gVar.getAgent().copyJSONObject(jSONObject);
                gVar.f2220.remove(gVar.EVENT_KEY_TIMESTAMP);
                if (z2) {
                    i2 = f2217 + 57;
                    f2216 = i2 % 128;
                    if (i2 % 2 == 0) {
                        c2 = '+';
                    } else {
                        c2 = 'T';
                    }
                    switch (c2) {
                        case 'T':
                            gVar.sendEvent(gVar.EVENT_IMP_EXTRA, gVar.m1743(jSONObject, gVar.f2222));
                            break;
                        default:
                            gVar.sendEvent(gVar.EVENT_IMP_EXTRA, gVar.m1743(jSONObject, gVar.f2222));
                            Object obj8 = null;
                            super.hashCode();
                            break;
                    }
                }
            }
        }
        int i6 = f2216 + 59;
        f2217 = i6 % 128;
        if (i6 % 2 != 0) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003f  */
    /* JADX WARN: Code duplicated, block: B:25:0x005f  */
    /* JADX WARN: Failed to find 'out' block for switch in B:20:0x0054. Please report as an issue. */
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
    static /* synthetic */ void m1732(com.soomla.traceback.integrations.ironsource.g r4, org.json.JSONObject r5) {
        /*
            r1 = 1
            r0 = 0
            int r2 = com.soomla.traceback.integrations.ironsource.g.f2217
            int r2 = r2 + 41
            int r3 = r2 % 128
            com.soomla.traceback.integrations.ironsource.g.f2216 = r3
            int r2 = r2 % 2
            if (r2 != 0) goto L58
            r2 = r0
        Lf:
            switch(r2) {
                case 1: goto L36;
                default: goto L12;
            }
        L12:
            org.json.JSONObject r2 = r4.f2220
            r3 = 0
            int r3 = r3.length
            if (r2 == 0) goto L5a
            r2 = 18
        L1a:
            switch(r2) {
                case 18: goto L3f;
                default: goto L1d;
            }
        L1d:
            java.lang.String r0 = r4.EVENT_AD_CLICKED
            com.soomla.traceback.Advertising$AdType r1 = r4.f2222
            org.json.JSONObject r1 = r4.m1743(r5, r1)
            r4.sendEvent(r0, r1)
            int r0 = com.soomla.traceback.integrations.ironsource.g.f2216
            int r0 = r0 + 9
            int r1 = r0 % 128
            com.soomla.traceback.integrations.ironsource.g.f2217 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L34
        L34:
        L35:
            return
        L36:
            org.json.JSONObject r2 = r4.f2220
            if (r2 == 0) goto L5d
            r2 = 19
        L3c:
            switch(r2) {
                case 3: goto L1d;
                default: goto L3f;
            }
        L3f:
            com.soomla.traceback.IAgent r2 = r4.getAgent()
            org.json.JSONObject r3 = r4.f2220
            r2.copyJSONEntries(r5, r3)
            int r2 = com.soomla.traceback.integrations.ironsource.g.f2217
            int r2 = r2 + 41
            int r3 = r2 % 128
            com.soomla.traceback.integrations.ironsource.g.f2216 = r3
            int r2 = r2 % 2
            if (r2 != 0) goto L5f
        L54:
            switch(r0) {
                case 1: goto L1d;
                default: goto L57;
            }
        L57:
            goto L1d
        L58:
            r2 = r1
            goto Lf
        L5a:
            r2 = 88
            goto L1a
        L5d:
            r2 = 3
            goto L3c
        L5f:
            r0 = r1
            goto L54
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.ironsource.g.m1732(com.soomla.traceback.integrations.ironsource.g, org.json.JSONObject):void");
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ void m1742(g gVar, JSONObject jSONObject) {
        int i = f2217 + 25;
        f2216 = i % 128;
        if (i % 2 == 0) {
        }
        if (gVar.f2224) {
            gVar.f2224 = false;
            LogUtils.LogDebug(m1733(90, (char) 38444, 26).intern(), new StringBuilder().append(gVar.f2222).append(m1733(158, (char) 32609, 10).intern()).toString());
            JSONObject jSONObjectM1743 = gVar.m1743(jSONObject, gVar.f2222);
            switch (gVar.f2220 != null ? 'H' : 'L') {
                case 'L':
                    break;
                default:
                    gVar.getAgent().copyJSONEntries(jSONObjectM1743, gVar.f2220);
                    break;
            }
            gVar.sendEvent(gVar.EVENT_AD_CLOSED, jSONObjectM1743);
            int i2 = f2216 + 61;
            f2217 = i2 % 128;
            if (i2 % 2 != 0) {
            }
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
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ void m1734(com.soomla.traceback.integrations.ironsource.g r8, org.json.JSONObject r9) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.ironsource.g.m1734(com.soomla.traceback.integrations.ironsource.g, org.json.JSONObject):void");
    }

    /* JADX WARN: Switch 'out' block B:5:0x0010 for B:7:0x0013 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static String m1733(int i, char c, int i2) {
        int i3 = f2216 + 47;
        f2217 = i3 % 128;
        if (i3 % 2 != 0) {
        }
        char[] cArr = new char[i2];
        int i4 = 0;
        while (true) {
            switch (i4 < i2 ? (char) 1 : (char) 0) {
                case 1:
                    cArr[i4] = (char) ((((long) f2219[i + i4]) ^ (((long) i4) * f2218)) ^ ((long) c));
                    int i5 = i4 + 1;
                    int i6 = f2216 + 75;
                    f2217 = i6 % 128;
                    if (i6 % 2 != 0) {
                    }
                    i4 = i5;
                    break;
            }
            return new String(cArr);
        }
    }
}
