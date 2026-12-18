package com.soomla.traceback.integrations.mopub;

import android.webkit.WebView;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.gms.drive.MetadataChangeSet;
import com.mopub.common.AdReport;
import com.mopub.mobileads.AdAlertGestureListener;
import com.mopub.mobileads.BaseHtmlWebView;
import com.mopub.mobileads.HtmlBannerWebView;
import com.mopub.mobileads.MoPubView;
import com.mopub.mobileads.ViewGestureDetector;
import com.mopub.mraid.MraidBridge;
import com.mopub.mraid.TBMraidBridge;
import com.mopub.network.AdResponse;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.Advertising;
import com.soomla.traceback.JsonResultListener;
import com.soomla.traceback.LocalEvent;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.SoomlaConnector;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class f extends h {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static int f2253;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static long f2254;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static char[] f2255;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private static int f2256;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private Map<String, Boolean> f2257;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/mopub/f;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/mopub/f;-><clinit>()V");
            safedk_f_clinit_7fcc79e8ca2cdbd34f92abda065c12bf();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/mopub/f;-><clinit>()V");
        }
    }

    public static String safedk_AdResponse_getClickTrackingUrl_eb4e8206fc64b0ebdb6a0b9ca64c7787(AdResponse p0) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/network/AdResponse;->getClickTrackingUrl()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/network/AdResponse;->getClickTrackingUrl()Ljava/lang/String;");
        String clickTrackingUrl = p0.getClickTrackingUrl();
        startTimeStats.stopMeasure("Lcom/mopub/network/AdResponse;->getClickTrackingUrl()Ljava/lang/String;");
        return clickTrackingUrl;
    }

    public static boolean safedk_HtmlBannerWebView_wasClicked_fa33e860bd45228fe142b25f9ccb3d2b(HtmlBannerWebView p0) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/HtmlBannerWebView;->wasClicked()Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/HtmlBannerWebView;->wasClicked()Z");
        boolean zWasClicked = p0.wasClicked();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/HtmlBannerWebView;->wasClicked()Z");
        return zWasClicked;
    }

    /* JADX INFO: renamed from: safedk_TBMraidBridge_ॱ_ffa0698555a56fd75a336bf6f56babd8, reason: contains not printable characters */
    public static boolean m1755safedk_TBMraidBridge__ffa0698555a56fd75a336bf6f56babd8(MraidBridge p0) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mraid/TBMraidBridge;->ॱ(Lcom/mopub/mraid/MraidBridge;)Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mraid/TBMraidBridge;->ॱ(Lcom/mopub/mraid/MraidBridge;)Z");
        boolean zM572 = TBMraidBridge.m572(p0);
        startTimeStats.stopMeasure("Lcom/mopub/mraid/TBMraidBridge;->ॱ(Lcom/mopub/mraid/MraidBridge;)Z");
        return zM572;
    }

    static void safedk_f_clinit_7fcc79e8ca2cdbd34f92abda065c12bf() {
        f2253 = 0;
        f2256 = 1;
        f2254 = 6821831761643443342L;
        f2255 = new char[]{':', 'M', 5345, 10572, 15839, 21082, 26244, 31541, 36748, 42014, 47259, 52734, 63402, 58145, 56961, 51720, 42390, 37242, 36060, 30789, 21466, 20294, 14900, 5535, 258, 64656, 59498, 31408, 28219, 21403, 18194, 10380, 7264, 469, 62802, 57026, 49732, 46908, 39084, 35868, 'c', 5345, 10609, 15748, 21077, 26281, 31524, 36759, 42002, 'i', 5344, 10600, 15823, 21087, 26292, 31541, 36758, 42009, 47249, 52706, 57937, 63181, 2895, 14789, 11597, 4297, 1101, 27629, 24340, 17074, 46651, 40357, 33081, 62591, 56262, 53105, 13027, 9754, 3478, 59540, 64541, 49553, 54555, 47787, 36418, 37843, 26474, 19689, 11682, 14645, 1152, 4109, 32697, 19296, 22262, 41551, 35291, 38210, 32643, 27409, 22147, 16951, 11684, 6487, 1188, 61567, 56271, 51070, 45609, 40360, 35130, 29831, 24698, 19436, 14165, 8908, 3680, 63795, 58555, 53250, 48001, 42876, 37605, 32380, 46881, 41880, 40458, 35489, 58670, 53634, 52307, 14580, 4977, 4091, 31388, 21783, 16802, 48181, 43136, 33605, 65505, 60030, 50925, 12702, 11356, 6322, 29489, 28628, 23125, 46807, 41339, 40356, 35020, ' ', 5283, 10556, 49926, 55189, 59966, 65196, 37155, 42488, 47181, 19685, 24265, 19056, 30690, 25417, 3270, 14442, 9659, 53510, 64153, 58897, 37739, 48383, 43082, 21981, 16744, 27319, 5642, 962, 12050, 55399, 50682, 61764, 39645, 34364, 46076, 24357, 18561, 29701, 24868, 2809, 13892, 9175, 53039, 63657, 58421, 37250, 48468, 42604, 21495, 32604, 26780, 5200, 417, 11576, 54922, 49695, 61306, 39102, 33859, 45508, 23824, 18098, 29229, 8090, 2845, 13358, 'M', 5345, 10572, 15839, 21082, 'I', 5344, 10600, 15823, 21087, 26292, 31541, 36758, 42009, 47249, 52706, 57914, 63181, 2884, 8118, 13373, 18578, 23886, 29082, 34533, 39786, 44934, 50262, 55459, 60734, 432, 5641, 10888, 16296, 21625, 26818, 32018, 37300, 42551, 47788, 53007, 58328, 60046, 65079, 50085, 55054, 47233, 35885, 37368, 25932, 20175, 21057, 10030, 2239, 7172, 57821, 62798, 57085, 41593, 47040, 39751, 27694, 29089, 17689, 11999, 12911, 2025, 60282, 64714, 49169, 54548, 48824, 33293, 38831, 31586, 19680, 20576, 9627, 2323, 59773, 64964, 49238, 54525, 47986, 36830, 37387, 26303, 19772, 20914, 9437, 2892, 8183, 57902, 63153, 56600, 41401, 46143, 39072, 28656, 29266, 18167, 11624, 12701, 1037, 59590, 65330, 50096, 55007, 48451, 33212, 37981, 30877, 20244, 21426, 9787, 2725, 4553, 58390, 51386};
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ Map m1763(f fVar) {
        int i = f2253 + 79;
        f2256 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                int i2 = 40 / 0;
                break;
        }
        return fVar.f2257;
    }

    f(SoomlaConnector soomlaConnector) {
        super(soomlaConnector);
        this.f2257 = new HashMap();
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void setupListeners() {
        int i = f2253 + 77;
        f2256 = i % 128;
        if (i % 2 == 0) {
        }
        getAgent().setupViewListeners(m1764());
        int i2 = f2256 + 37;
        f2253 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
            case 0:
                int i3 = 80 / 0;
                break;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void register() {
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_DISPLAYED).append(m1757(1, 0, (char) 0).intern()).append(m1757(11, 1, (char) 0).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.mopub.f.2
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                f.m1758(f.this, jSONObject, (WebView) getParam(0, objArr));
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_CLICKED).append(m1757(1, 0, (char) 0).intern()).append(m1757(11, 1, (char) 0).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.mopub.f.3
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                f.m1761(f.this, jSONObject, (WebView) getParam(0, objArr));
            }
        });
        int i = f2256 + 61;
        f2253 = i % 128;
        switch (i % 2 != 0 ? 'K' : '#') {
            case 'K':
                int i2 = 86 / 0;
                break;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void destroy() {
        int i = f2253 + 23;
        f2256 = i % 128;
        if (i % 2 == 0) {
        }
        getAgent().removeViewListeners(m1764());
        int i2 = f2253 + 93;
        f2256 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x00a2. Please report as an issue. */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private JSONObject m1764() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1757(15, 12, (char) 63435).intern(), MoPubView.class.getName());
            jSONObject.put(m1757(13, 27, (char) 31441).intern(), m1757(9, 40, (char) 0).intern());
            jSONObject.put(m1757(14, 49, (char) 0).intern(), m1757(11, 1, (char) 0).intern());
            jSONObject.put(m1757(16, 63, (char) 14768).intern(), true);
            jSONObject.put(m1757(9, 79, (char) 59617).intern(), "");
            jSONObject.put(m1757(10, 88, (char) 11720).intern(), getWebViewJs());
            int i = f2253 + 85;
            f2256 = i % 128;
            switch (i % 2 == 0 ? 'a' : (char) 3) {
            }
        } catch (JSONException e) {
            LogUtils.LogError(m1757(26, 98, (char) 32720).intern(), new StringBuilder().append(m1757(29, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES, (char) 46948).intern()).append(e).append(m1757(3, 153, (char) 0).intern()).append(e.getLocalizedMessage()).toString());
        }
        int i2 = f2256 + 7;
        f2253 = i2 % 128;
        switch (i2 % 2 != 0 ? '#' : 'D') {
            case '#':
                Object[] objArr = null;
                int length = objArr.length;
            default:
                return jSONObject;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:14:0x003a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0042  */
    /* JADX WARN: Code duplicated, block: B:18:0x0046  */
    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0087  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:40:0x008f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private JSONObject m1765(AdResponse adResponse, JSONObject jSONObject) {
        int i;
        char c;
        String str;
        if (!jSONObject.has(this.EVENT_KEY_DESTINATION_URL)) {
            int i2 = f2256 + 69;
            f2253 = i2 % 128;
            switch (i2 % 2 != 0 ? (char) 7 : 'C') {
                case 'C':
                    switch (!jSONObject.has(this.EVENT_KEY_FINAL_URL) ? (char) 0 : (char) 1) {
                        case 0:
                            i = f2253 + 15;
                            f2256 = i % 128;
                            if (i % 2 == 0) {
                            }
                            if (!jSONObject.has(this.EVENT_KEY_SOURCE_URL)) {
                                if (jSONObject.has(this.EVENT_KEY_ADVERTISER_ID)) {
                                    c = 0;
                                } else {
                                    c = 1;
                                }
                                switch (c) {
                                    case 0:
                                        break;
                                    default:
                                        str = m1773(jSONObject.optString(m1757(8, 156, (char) 50027).intern()));
                                        switch (str != null ? (char) 0 : (char) 1) {
                                            case 1:
                                                str = m1773(safedk_AdResponse_getClickTrackingUrl_eb4e8206fc64b0ebdb6a0b9ca64c7787(adResponse));
                                                break;
                                        }
                                        if (str != null) {
                                            return m1774(str, safedk_AdResponse_getClickTrackingUrl_eb4e8206fc64b0ebdb6a0b9ca64c7787(adResponse));
                                        }
                                        if (jSONObject.has(this.EVENT_KEY_SOURCE_URL)) {
                                            try {
                                                JSONObject jSONObject2 = new JSONObject();
                                                jSONObject2.put(this.EVENT_KEY_SOURCE_URL, jSONObject.optString(this.EVENT_KEY_SOURCE_URL));
                                                return jSONObject2;
                                            } catch (Exception e) {
                                            }
                                        }
                                        return null;
                                }
                            }
                            break;
                    }
                    break;
                default:
                    int i3 = 91 / 0;
                    if (!jSONObject.has(this.EVENT_KEY_FINAL_URL)) {
                        i = f2253 + 15;
                        f2256 = i % 128;
                        if (i % 2 == 0) {
                        }
                        if (!jSONObject.has(this.EVENT_KEY_SOURCE_URL)) {
                            if (jSONObject.has(this.EVENT_KEY_ADVERTISER_ID)) {
                                c = 0;
                            } else {
                                c = 1;
                            }
                            switch (c) {
                                case 0:
                                    break;
                                default:
                                    str = m1773(jSONObject.optString(m1757(8, 156, (char) 50027).intern()));
                                    switch (str != null ? (char) 0 : (char) 1) {
                                        case 1:
                                            str = m1773(safedk_AdResponse_getClickTrackingUrl_eb4e8206fc64b0ebdb6a0b9ca64c7787(adResponse));
                                            break;
                                    }
                                    if (str != null) {
                                        return m1774(str, safedk_AdResponse_getClickTrackingUrl_eb4e8206fc64b0ebdb6a0b9ca64c7787(adResponse));
                                    }
                                    if (jSONObject.has(this.EVENT_KEY_SOURCE_URL)) {
                                        JSONObject jSONObject3 = new JSONObject();
                                        jSONObject3.put(this.EVENT_KEY_SOURCE_URL, jSONObject.optString(this.EVENT_KEY_SOURCE_URL));
                                        return jSONObject3;
                                    }
                                    return null;
                            }
                        }
                    }
                    break;
            }
        }
        return m1780(jSONObject);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private AdResponse m1756(WebView webView) {
        Object objM1760;
        try {
            switch (webView instanceof MraidBridge.MraidWebView ? '\"' : '[') {
                case '[':
                    switch (webView instanceof HtmlBannerWebView ? '5' : ' ') {
                        case ' ':
                            getAgent().sendErrorForIntegration(m1757(26, 98, (char) 32720).intern(), new StringBuilder().append(m1757(37, 225, (char) 0).intern()).append(webView.getClass()).toString(), m1757(5, 220, (char) 0).intern(), null);
                            objM1760 = null;
                            break;
                        default:
                            int i = f2253 + 81;
                            f2256 = i % 128;
                            if (i % 2 == 0) {
                            }
                            Field firstFieldWithPrefix = getAgent().getFirstFieldWithPrefix(BaseHtmlWebView.class, ViewGestureDetector.class.getName());
                            firstFieldWithPrefix.setAccessible(true);
                            ViewGestureDetector viewGestureDetector = (ViewGestureDetector) firstFieldWithPrefix.get(webView);
                            Field firstFieldOfType = getAgent().getFirstFieldOfType(viewGestureDetector, AdAlertGestureListener.class);
                            firstFieldOfType.setAccessible(true);
                            objM1760 = firstFieldOfType.get(viewGestureDetector);
                            int i2 = f2253 + 23;
                            f2256 = i2 % 128;
                            if (i2 % 2 == 0) {
                            }
                            break;
                    }
                    break;
                default:
                    objM1760 = m1760(webView);
                    break;
            }
            if (objM1760 != null) {
                AdReport adReport = (AdReport) getAgent().getFirstFieldOfType(objM1760, AdReport.class).get(objM1760);
                Field firstFieldOfType2 = getAgent().getFirstFieldOfType(adReport, AdResponse.class);
                firstFieldOfType2.setAccessible(true);
                return (AdResponse) firstFieldOfType2.get(adReport);
            }
        } catch (Exception e) {
            getAgent().sendErrorForIntegration(m1757(26, 98, (char) 32720).intern(), new StringBuilder().append(m1757(37, 262, (char) 60107).intern()).append(e.getLocalizedMessage()).toString(), m1757(5, 220, (char) 0).intern(), e);
        }
        int i3 = f2253 + 7;
        f2256 = i3 % 128;
        if (i3 % 2 == 0) {
        }
        return null;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private MraidBridge m1760(WebView webView) {
        int i = f2253 + 111;
        f2256 = i % 128;
        if (i % 2 == 0) {
        }
        try {
            Field firstFieldWithPrefix = getAgent().getFirstFieldWithPrefix(MraidBridge.MraidWebView.class, MraidBridge.class.getName());
            firstFieldWithPrefix.setAccessible(true);
            Object obj = firstFieldWithPrefix.get(webView);
            Field firstFieldOfType = getAgent().getFirstFieldOfType(obj, MraidBridge.class);
            firstFieldOfType.setAccessible(true);
            MraidBridge mraidBridge = (MraidBridge) firstFieldOfType.get(obj);
            int i2 = f2253 + 61;
            f2256 = i2 % 128;
            if (i2 % 2 == 0) {
            }
            return mraidBridge;
        } catch (Exception e) {
            getAgent().sendErrorForIntegration(m1757(26, 98, (char) 32720).intern(), new StringBuilder().append(m1757(40, 299, (char) 59704).intern()).append(e.getLocalizedMessage()).toString(), m1757(5, 220, (char) 0).intern(), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ void m1758(f fVar, final JSONObject jSONObject, final WebView webView) {
        final AdResponse adResponseM1756 = fVar.m1756(webView);
        fVar.m1778(adResponseM1756, new JsonResultListener() { // from class: com.soomla.traceback.integrations.mopub.f.1
            public static String safedk_AdResponse_getAdUnitId_d6a47ee51f640d9d82af9538a440af47(AdResponse p0) {
                Logger.d("MoPub|SafeDK: Call> Lcom/mopub/network/AdResponse;->getAdUnitId()Ljava/lang/String;");
                if (!DexBridge.isSDKEnabled("com.mopub")) {
                    return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/network/AdResponse;->getAdUnitId()Ljava/lang/String;");
                String adUnitId = p0.getAdUnitId();
                startTimeStats.stopMeasure("Lcom/mopub/network/AdResponse;->getAdUnitId()Ljava/lang/String;");
                return adUnitId;
            }

            @Override // com.soomla.traceback.JsonResultListener
            public final void onResult(JSONObject jSONObject2) {
                f.this.getAgent().copyJSONEntries(jSONObject2, f.this.m1776(adResponseM1756));
                f.m1763(f.this).put(f.m1762(f.this, jSONObject, webView), Boolean.FALSE);
                f.m1759(f.this, jSONObject, adResponseM1756, jSONObject2);
                if (((h) f.this).f2286.get(jSONObject.optString(f.this.EVENT_KEY_AD_HASH)) != null) {
                    f.this.getAgent().copyJSONEntries(jSONObject, ((h) f.this).f2286.get(jSONObject.optString(f.this.EVENT_KEY_AD_HASH)));
                }
                f.this.sendEvent(f.this.EVENT_AD_DISPLAYED, f.this.m1775(jSONObject, Advertising.AdType.BANNER, safedk_AdResponse_getAdUnitId_d6a47ee51f640d9d82af9538a440af47(adResponseM1756), jSONObject2));
            }
        });
        int i = f2253 + 63;
        f2256 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                break;
            default:
                int i2 = 84 / 0;
                break;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m1761(f fVar, final JSONObject jSONObject, final WebView webView) {
        boolean zSafedk_HtmlBannerWebView_wasClicked_fa33e860bd45228fe142b25f9ccb3d2b;
        Object[] objArr = null;
        int i = f2253 + 101;
        f2256 = i % 128;
        if (i % 2 == 0) {
        }
        switch (webView instanceof MraidBridge.MraidWebView ? (char) 0 : (char) 1) {
            case 1:
                switch (webView instanceof HtmlBannerWebView ? (char) 1 : (char) 0) {
                    case 1:
                        zSafedk_HtmlBannerWebView_wasClicked_fa33e860bd45228fe142b25f9ccb3d2b = safedk_HtmlBannerWebView_wasClicked_fa33e860bd45228fe142b25f9ccb3d2b((HtmlBannerWebView) webView);
                        break;
                    default:
                        fVar.getAgent().sendErrorForIntegration(m1757(26, 98, (char) 32720).intern(), new StringBuilder().append(m1757(56, 164, (char) 24204).intern()).append(webView.getClass()).toString(), m1757(5, 220, (char) 0).intern(), null);
                        zSafedk_HtmlBannerWebView_wasClicked_fa33e860bd45228fe142b25f9ccb3d2b = false;
                        break;
                }
                break;
            default:
                int i2 = f2253 + 51;
                f2256 = i2 % 128;
                if (i2 % 2 == 0) {
                }
                zSafedk_HtmlBannerWebView_wasClicked_fa33e860bd45228fe142b25f9ccb3d2b = m1755safedk_TBMraidBridge__ffa0698555a56fd75a336bf6f56babd8(fVar.m1760(webView));
                break;
        }
        if (zSafedk_HtmlBannerWebView_wasClicked_fa33e860bd45228fe142b25f9ccb3d2b) {
            final AdResponse adResponseM1756 = fVar.m1756(webView);
            fVar.m1778(adResponseM1756, new JsonResultListener() { // from class: com.soomla.traceback.integrations.mopub.f.4

                /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                private static boolean f2264;

                /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                private static boolean f2265;

                /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
                private static int f2266;

                /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                private static char[] f2267;

                /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
                private static int f2268;

                /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
                private static int f2269;

                static {
                    Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/mopub/f$4;-><clinit>()V");
                    if (DexBridge.isSDKEnabled("com.soomla")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/mopub/f$4;-><clinit>()V");
                        safedk_f$4_clinit_15d51093afacdd5e752aae7153157448();
                        startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/mopub/f$4;-><clinit>()V");
                    }
                }

                public static String safedk_AdResponse_getAdUnitId_d6a47ee51f640d9d82af9538a440af47(AdResponse p0) {
                    Logger.d("MoPub|SafeDK: Call> Lcom/mopub/network/AdResponse;->getAdUnitId()Ljava/lang/String;");
                    if (!DexBridge.isSDKEnabled("com.mopub")) {
                        return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.mopub", "Lcom/mopub/network/AdResponse;->getAdUnitId()Ljava/lang/String;");
                    String adUnitId = p0.getAdUnitId();
                    startTimeStats.stopMeasure("Lcom/mopub/network/AdResponse;->getAdUnitId()Ljava/lang/String;");
                    return adUnitId;
                }

                static void safedk_f$4_clinit_15d51093afacdd5e752aae7153157448() {
                    f2269 = 0;
                    f2266 = 1;
                    f2267 = new char[]{239, 244, 227, 235, 230, 188, 177, 231, 250, 242, 240};
                    f2264 = true;
                    f2265 = true;
                    f2268 = TsExtractor.TS_STREAM_TYPE_HDMV_DTS;
                }

                /* JADX WARN: Code restructure failed: missing block: B:27:0x00ae, code lost:
                
                    if (r2.startsWith(m1766(null, null, 127, "\u0085\u008b\u0083\u008a\u0089\u0088\u0087\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern()) != false) goto L28;
                 */
                @Override // com.soomla.traceback.JsonResultListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onResult(org.json.JSONObject r7) {
                    /*
                        Method dump skipped, instruction units count: 366
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.mopub.f.AnonymousClass4.onResult(org.json.JSONObject):void");
                }

                /* JADX WARN: Switch 'out' block B:26:0x0060 for B:28:0x0063 already processed. Defaulting to fallback option. */
                /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                private static String m1766(int[] iArr, String str, int i3, String str2) {
                    char[] charArray;
                    int i4 = 0;
                    int i5 = f2269 + 43;
                    f2266 = i5 % 128;
                    if (i5 % 2 == 0) {
                    }
                    byte[] bytes = str2 != null ? str2.getBytes("ISO-8859-1") : str2;
                    switch (str != null ? (char) 0 : (char) 1) {
                        case 1:
                            charArray = str;
                            break;
                        default:
                            charArray = str.toCharArray();
                            break;
                    }
                    char[] cArr = charArray;
                    char[] cArr2 = f2267;
                    int i6 = f2268;
                    switch (f2264 ? (char) 0 : (char) 1) {
                        case 1:
                            if (!f2265) {
                                int length = iArr.length;
                                char[] cArr3 = new char[length];
                                while (i4 < length) {
                                    cArr3[i4] = (char) (cArr2[iArr[(length - 1) - i4] - i3] - i6);
                                    i4++;
                                }
                                return new String(cArr3);
                            }
                            int length2 = cArr.length;
                            char[] cArr4 = new char[length2];
                            int i7 = 0;
                            while (true) {
                                switch (i7 < length2 ? (char) 1 : (char) 0) {
                                    case 1:
                                        int i8 = f2266 + 45;
                                        f2269 = i8 % 128;
                                        if (i8 % 2 != 0) {
                                            cArr4[i7] = (char) (cArr2[cArr[(length2 << 0) - i7] >> i3] >>> i6);
                                            i7 += 37;
                                        } else {
                                            cArr4[i7] = (char) (cArr2[cArr[(length2 - 1) - i7] - i3] - i6);
                                            i7++;
                                        }
                                        break;
                                }
                                String str3 = new String(cArr4);
                                int i9 = f2266 + 91;
                                f2269 = i9 % 128;
                                switch (i9 % 2 == 0 ? 1 : 0) {
                                    case 1:
                                        return str3;
                                    default:
                                        Object[] objArr2 = null;
                                        int length3 = objArr2.length;
                                        return str3;
                                }
                            }
                        default:
                            int length4 = bytes.length;
                            char[] cArr5 = new char[length4];
                            while (i4 < length4) {
                                int i10 = f2269 + 109;
                                f2266 = i10 % 128;
                                if (i10 % 2 == 0) {
                                }
                                cArr5[i4] = (char) (cArr2[bytes[(length4 - 1) - i4] + i3] - i6);
                                i4++;
                            }
                            return new String(cArr5);
                    }
                }
            });
        }
        int i3 = f2256 + 91;
        f2253 = i3 % 128;
        switch (i3 % 2 == 0 ? (char) 1 : (char) 0) {
            case 0:
                int length = objArr.length;
                break;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ String m1762(f fVar, JSONObject jSONObject, WebView webView) {
        int i = f2253 + 121;
        f2256 = i % 128;
        switch (i % 2 == 0 ? 'A' : (char) 30) {
            case 30:
                return jSONObject.optString(fVar.EVENT_KEY_AD_HASH, Integer.toHexString(webView.hashCode()));
            default:
                String strOptString = jSONObject.optString(fVar.EVENT_KEY_AD_HASH, Integer.toHexString(webView.hashCode()));
                Object[] objArr = null;
                int length = objArr.length;
                return strOptString;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x002f. Please report as an issue. */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ void m1759(f fVar, JSONObject jSONObject, AdResponse adResponse, JSONObject jSONObject2) {
        int i = f2253 + 31;
        f2256 = i % 128;
        if (i % 2 == 0) {
        }
        ((h) fVar).f2286.remove(jSONObject.optString(fVar.EVENT_KEY_AD_HASH));
        String str = fVar.EVENT_KEY_DESTINATION_URL;
        try {
            jSONObject2.put(str, jSONObject.optString(str, null));
            int i2 = f2253 + 13;
            f2256 = i2 % 128;
            switch (i2 % 2 == 0 ? (char) 28 : '*') {
            }
        } catch (JSONException e) {
        }
        String str2 = fVar.EVENT_KEY_FINAL_URL;
        try {
            jSONObject2.put(str2, jSONObject.optString(str2, null));
        } catch (JSONException e2) {
        }
        String str3 = fVar.EVENT_KEY_SOURCE_URL;
        try {
            jSONObject2.put(str3, jSONObject.optString(str3, null));
        } catch (JSONException e3) {
        }
        String str4 = fVar.EVENT_KEY_ADVERTISER_ID;
        try {
            jSONObject2.put(str4, jSONObject.optString(str4, null));
        } catch (JSONException e4) {
        }
        String str5 = fVar.EVENT_KEY_ADVERTISER_ID_TYPE;
        try {
            jSONObject2.put(str5, jSONObject.optString(str5, null));
        } catch (JSONException e5) {
        }
        String str6 = fVar.EVENT_KEY_ADVERTISER_ID_SOURCE;
        try {
            jSONObject2.put(str6, jSONObject.optString(str6, null));
            int i3 = f2256 + 65;
            f2253 = i3 % 128;
            if (i3 % 2 != 0) {
            }
        } catch (JSONException e6) {
        }
        JSONObject jSONObjectM1765 = fVar.m1765(adResponse, jSONObject2);
        switch (jSONObjectM1765 != null ? '5' : 'T') {
            case 'T':
                break;
            default:
                int i4 = f2256 + 121;
                f2253 = i4 % 128;
                if (i4 % 2 != 0) {
                }
                if (jSONObjectM1765.has(fVar.EVENT_KEY_SOURCE_URL) || jSONObjectM1765.has(fVar.EVENT_KEY_FINAL_URL) || jSONObjectM1765.has(fVar.EVENT_KEY_DESTINATION_URL) || jSONObjectM1765.has(fVar.EVENT_KEY_ADVERTISER_ID)) {
                    ((h) fVar).f2286.put(jSONObject.optString(fVar.EVENT_KEY_AD_HASH), jSONObjectM1765);
                    fVar.getAgent().copyJSONEntries(jSONObject, jSONObjectM1765);
                }
                break;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static String m1757(int i, int i2, char c) {
        char[] cArr = new char[i];
        int i3 = f2253 + 115;
        f2256 = i3 % 128;
        if (i3 % 2 == 0) {
        }
        int i4 = 0;
        while (true) {
            switch (i4 < i ? '&' : 'J') {
                case '&':
                    cArr[i4] = (char) ((((long) f2255[i2 + i4]) ^ (((long) i4) * f2254)) ^ ((long) c));
                    i4++;
                    break;
                default:
                    String str = new String(cArr);
                    int i5 = f2253 + 79;
                    f2256 = i5 % 128;
                    if (i5 % 2 == 0) {
                    }
                    return str;
            }
        }
    }
}
