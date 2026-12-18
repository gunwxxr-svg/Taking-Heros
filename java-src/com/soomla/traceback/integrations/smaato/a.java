package com.soomla.traceback.integrations.smaato;

import android.text.TextUtils;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.AdSettings;
import com.smaato.soma.AdType;
import com.smaato.soma.BannerStateListener;
import com.smaato.soma.BaseView;
import com.smaato.soma.ReceivedBannerInterface;
import com.smaato.soma.SentryClient;
import com.smaato.soma.exception.ClosingLandingPageFailed;
import com.smaato.soma.internal.ReceivedBanner;
import com.smaato.soma.internal.vast.VASTAd;
import com.smaato.soma.internal.views.CustomWebView;
import com.smaato.soma.interstitial.InterstitialBannerView;
import com.smaato.soma.video.VASTView;
import com.soomla.traceback.Advertising;
import com.soomla.traceback.CallbackSafeRunnable;
import com.soomla.traceback.ConnectorAdListener;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.SafeRunnable;
import com.soomla.traceback.SoomlaConnector;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
abstract class a extends ConnectorAdListener {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static int f2401;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static String f2402;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static char[] f2403;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static int f2404;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static long f2405;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private String[] f2406;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/smaato/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/smaato/a;-><clinit>()V");
            safedk_a_clinit_aa7deaaa674b5c8c50d1287b1b6dd455();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/smaato/a;-><clinit>()V");
        }
    }

    public static long safedk_AdSettings_getAdspaceId_d9bb5beed04e27e03c4fd70cf9bc5838(AdSettings p0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/AdSettings;->getAdspaceId()J");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/AdSettings;->getAdspaceId()J");
        long adspaceId = p0.getAdspaceId();
        startTimeStats.stopMeasure("Lcom/smaato/soma/AdSettings;->getAdspaceId()J");
        return adspaceId;
    }

    public static long safedk_AdSettings_getPublisherId_b282be05eb9500f831dffb5ca0e4c765(AdSettings p0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/AdSettings;->getPublisherId()J");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/AdSettings;->getPublisherId()J");
        long publisherId = p0.getPublisherId();
        startTimeStats.stopMeasure("Lcom/smaato/soma/AdSettings;->getPublisherId()J");
        return publisherId;
    }

    public static AdType[] safedk_AdType_values_0ddc2b83e4b1d14b45ccc1b97e1d88a7() {
        Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/AdType;->values()[Lcom/smaato/soma/AdType;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return (AdType[]) DexBridge.generateEmptyObject("[Lcom/smaato/soma/AdType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/AdType;->values()[Lcom/smaato/soma/AdType;");
        AdType[] adTypeArrValues = AdType.values();
        startTimeStats.stopMeasure("Lcom/smaato/soma/AdType;->values()[Lcom/smaato/soma/AdType;");
        return adTypeArrValues;
    }

    public static AdSettings safedk_BaseView_getAdSettings_93265081b6dded68c955c66dbc0ffc2f(BaseView p0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/BaseView;->getAdSettings()Lcom/smaato/soma/AdSettings;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BaseView;->getAdSettings()Lcom/smaato/soma/AdSettings;");
        AdSettings adSettings = p0.getAdSettings();
        startTimeStats.stopMeasure("Lcom/smaato/soma/BaseView;->getAdSettings()Lcom/smaato/soma/AdSettings;");
        return adSettings;
    }

    public static AdType safedk_ReceivedBanner_getAdType_bf6df04abe31736f5e83d86dcabd4993(ReceivedBanner p0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/internal/ReceivedBanner;->getAdType()Lcom/smaato/soma/AdType;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return (AdType) DexBridge.generateEmptyObject("Lcom/smaato/soma/AdType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/ReceivedBanner;->getAdType()Lcom/smaato/soma/AdType;");
        AdType adType = p0.getAdType();
        startTimeStats.stopMeasure("Lcom/smaato/soma/internal/ReceivedBanner;->getAdType()Lcom/smaato/soma/AdType;");
        return adType;
    }

    public static String safedk_ReceivedBanner_getClickUrl_9ed968ae1851a5843a5f612fee5fc083(ReceivedBanner p0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/internal/ReceivedBanner;->getClickUrl()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/ReceivedBanner;->getClickUrl()Ljava/lang/String;");
        String clickUrl = p0.getClickUrl();
        startTimeStats.stopMeasure("Lcom/smaato/soma/internal/ReceivedBanner;->getClickUrl()Ljava/lang/String;");
        return clickUrl;
    }

    public static String safedk_ReceivedBanner_getRichMediaData_a821af8468e500a779804c407aea0c3e(ReceivedBanner p0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/internal/ReceivedBanner;->getRichMediaData()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/ReceivedBanner;->getRichMediaData()Ljava/lang/String;");
        String richMediaData = p0.getRichMediaData();
        startTimeStats.stopMeasure("Lcom/smaato/soma/internal/ReceivedBanner;->getRichMediaData()Ljava/lang/String;");
        return richMediaData;
    }

    public static boolean safedk_ReceivedBanner_isMediationSuccess_f2cf49d4ca6acc09f743fe87170c7371(ReceivedBanner p0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/internal/ReceivedBanner;->isMediationSuccess()Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/ReceivedBanner;->isMediationSuccess()Z");
        boolean zIsMediationSuccess = p0.isMediationSuccess();
        startTimeStats.stopMeasure("Lcom/smaato/soma/internal/ReceivedBanner;->isMediationSuccess()Z");
        return zIsMediationSuccess;
    }

    public static SentryClient safedk_SentryClient_getInstance_8150e5659202276fd4e4c461eb13d648() {
        Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/SentryClient;->getInstance()Lcom/smaato/soma/SentryClient;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/SentryClient;->getInstance()Lcom/smaato/soma/SentryClient;");
        SentryClient sentryClient = SentryClient.getInstance();
        startTimeStats.stopMeasure("Lcom/smaato/soma/SentryClient;->getInstance()Lcom/smaato/soma/SentryClient;");
        return sentryClient;
    }

    public static String safedk_VASTAd_getVideoClickThrough_9cfd7105c13390aa5f2b57c0bbf128c8(VASTAd p0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/internal/vast/VASTAd;->getVideoClickThrough()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/vast/VASTAd;->getVideoClickThrough()Ljava/lang/String;");
        String videoClickThrough = p0.getVideoClickThrough();
        startTimeStats.stopMeasure("Lcom/smaato/soma/internal/vast/VASTAd;->getVideoClickThrough()Ljava/lang/String;");
        return videoClickThrough;
    }

    public static VASTAd safedk_VASTView_getVastAd_f58e3db0882a9e0499bcb6a4d880cffb(VASTView p0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/VASTView;->getVastAd()Lcom/smaato/soma/internal/vast/VASTAd;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->getVastAd()Lcom/smaato/soma/internal/vast/VASTAd;");
        VASTAd vastAd = p0.getVastAd();
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->getVastAd()Lcom/smaato/soma/internal/vast/VASTAd;");
        return vastAd;
    }

    public static String safedk_getField_String_publisherId_9b28f2c76de71df3ff89a7a6bc37def3(SentryClient pObj) {
        Logger.d("SmaatoSOMASDK|SafeDK: Field> Lcom/smaato/soma/SentryClient;->publisherId:Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/SentryClient;->publisherId:Ljava/lang/String;");
        String str = pObj.publisherId;
        startTimeStats.stopMeasure("Lcom/smaato/soma/SentryClient;->publisherId:Ljava/lang/String;");
        return str;
    }

    public static AdType safedk_getSField_AdType_MEDIATION_f0c0f927a7ae2b828e19095a0ef5769a() {
        Logger.d("SmaatoSOMASDK|SafeDK: SField> Lcom/smaato/soma/AdType;->MEDIATION:Lcom/smaato/soma/AdType;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return (AdType) DexBridge.generateEmptyObject("Lcom/smaato/soma/AdType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/AdType;->MEDIATION:Lcom/smaato/soma/AdType;");
        AdType adType = AdType.MEDIATION;
        startTimeStats.stopMeasure("Lcom/smaato/soma/AdType;->MEDIATION:Lcom/smaato/soma/AdType;");
        return adType;
    }

    public a(SoomlaConnector soomlaConnector) {
        super(soomlaConnector);
        this.f2406 = new String[]{m1863(17, (char) 0, 0).intern(), m1863(22, (char) 0, 17).intern(), m1863(14, (char) 0, 39).intern(), m1863(11, (char) 10190, 53).intern(), m1863(12, (char) 6170, 64).intern(), m1863(11, (char) 45943, 76).intern(), m1863(6, (char) 41276, 87).intern(), m1863(6, (char) 0, 93).intern(), m1863(5, (char) 0, 99).intern(), m1863(5, (char) 43401, 104).intern()};
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final ReceivedBanner m1872(CustomWebView customWebView) {
        int i = f2401 + 49;
        f2404 = i % 128;
        if (i % 2 != 0) {
        }
        try {
            ReceivedBanner receivedBanner = (ReceivedBanner) getAgent().getFirstFieldOfType((Class) customWebView.getClass(), ReceivedBannerInterface.class).get(customWebView);
            int i2 = f2404 + 77;
            f2401 = i2 % 128;
            switch (i2 % 2 == 0 ? (char) 1 : 'G') {
                case 'G':
                    return receivedBanner;
                default:
                    int i3 = 0 / 0;
                    return receivedBanner;
            }
        } catch (Exception e) {
            getAgent().sendErrorForIntegration(f2402, m1863(46, (char) 7209, 109).intern(), getConnector().getConnectorDisplayName(), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final BaseView m1869(CustomWebView customWebView) {
        Object obj = null;
        int i = f2404 + 55;
        f2401 = i % 128;
        if (i % 2 == 0) {
        }
        try {
            BaseView baseView = (BaseView) getAgent().getFirstFieldOfType((Class) customWebView.getClass(), BaseView.class).get(customWebView);
            int i2 = f2401 + 105;
            f2404 = i2 % 128;
            switch (i2 % 2 != 0 ? 'K' : '2') {
                case 'K':
                    super.hashCode();
                    return baseView;
                default:
                    return baseView;
            }
        } catch (Exception e) {
            getAgent().sendErrorForIntegration(f2402, m1863(41, (char) 28587, 155).intern(), getConnector().getConnectorDisplayName(), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private JSONObject m1866(JSONObject jSONObject, Advertising.AdType adType, ReceivedBanner receivedBanner, BaseView baseView) {
        Integer numValueOf;
        int i = f2404 + 7;
        f2401 = i % 128;
        if (i % 2 == 0) {
        }
        try {
            jSONObject.put(m1863(13, (char) 0, 196).intern(), safedk_AdSettings_getPublisherId_b282be05eb9500f831dffb5ca0e4c765(safedk_BaseView_getAdSettings_93265081b6dded68c955c66dbc0ffc2f(baseView)));
            jSONObject.put(m1863(9, (char) 0, 209).intern(), safedk_AdSettings_getAdspaceId_d9bb5beed04e27e03c4fd70cf9bc5838(safedk_BaseView_getAdSettings_93265081b6dded68c955c66dbc0ffc2f(baseView)));
            jSONObject.put(m1863(8, (char) 0, 218).intern(), safedk_ReceivedBanner_getAdType_bf6df04abe31736f5e83d86dcabd4993(receivedBanner));
            jSONObject.put(m1863(11, (char) 36720, 226).intern(), baseView.getClass().getName());
            String str = this.EVENT_KEY_AD_TYPE;
            switch (adType != null ? '6' : '<') {
                case '6':
                    int i2 = f2401 + 99;
                    f2404 = i2 % 128;
                    if (i2 % 2 != 0) {
                    }
                    numValueOf = Integer.valueOf(adType.getValue());
                    break;
                default:
                    numValueOf = null;
                    break;
            }
            jSONObject.put(str, numValueOf);
            jSONObject.put(this.EVENT_KEY_INTEGRATION, m1863(6, (char) 0, 237).intern());
            jSONObject.put(this.EVENT_KEY_IV, m1863(5, (char) 39187, 243).intern());
            jSONObject.put(this.EVENT_KEY_SIV, ((f) getConnector()).getSmaatoSdkVersion());
        } catch (JSONException e) {
            getAgent().sendErrorForIntegration(f2402, m1863(25, (char) 0, 248).intern(), getConnector().getConnectorDisplayName(), e);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final JSONObject m1873(JSONObject jSONObject, Advertising.AdType adType, VASTView vASTView) {
        Integer numValueOf;
        try {
            jSONObject.put(m1863(13, (char) 0, 196).intern(), m1864(vASTView));
            String str = this.EVENT_KEY_AD_TYPE;
            switch (adType != null ? 'J' : ')') {
                case ')':
                    numValueOf = null;
                    int i = f2404 + 23;
                    f2401 = i % 128;
                    if (i % 2 == 0) {
                    }
                    break;
                default:
                    numValueOf = Integer.valueOf(adType.getValue());
                    int i2 = f2401 + 125;
                    f2404 = i2 % 128;
                    if (i2 % 2 != 0) {
                    }
                    break;
            }
            jSONObject.put(str, numValueOf);
            jSONObject.put(this.EVENT_KEY_INTEGRATION, m1863(6, (char) 0, 237).intern());
            jSONObject.put(this.EVENT_KEY_IV, m1863(5, (char) 39187, 243).intern());
            jSONObject.put(this.EVENT_KEY_SIV, ((f) getConnector()).getSmaatoSdkVersion());
        } catch (JSONException e) {
            getAgent().sendErrorForIntegration(f2402, m1863(25, (char) 0, 248).intern(), getConnector().getConnectorDisplayName(), e);
        }
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0008 A[FALL_THROUGH, ORIG_RETURN, RETURN] */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private String m1864(VASTView vASTView) {
        switch (vASTView != null ? (char) 0 : (char) 1) {
            case 0:
                try {
                    switch (safedk_VASTView_getVastAd_f58e3db0882a9e0499bcb6a4d880cffb(vASTView) != null ? (char) 1 : (char) 0) {
                        default:
                            int i = f2401 + 125;
                            f2404 = i % 128;
                            if (i % 2 != 0) {
                                String queryParameter = getAgent().getQueryParameter(safedk_VASTAd_getVideoClickThrough_9cfd7105c13390aa5f2b57c0bbf128c8(safedk_VASTView_getVastAd_f58e3db0882a9e0499bcb6a4d880cffb(vASTView)), m1863(5, (char) 0, 6219).intern());
                                switch (TextUtils.isEmpty(queryParameter) ? (char) 0 : (char) 1) {
                                    case 0:
                                        break;
                                    default:
                                        return queryParameter;
                                }
                            } else {
                                String queryParameter2 = getAgent().getQueryParameter(safedk_VASTAd_getVideoClickThrough_9cfd7105c13390aa5f2b57c0bbf128c8(safedk_VASTView_getVastAd_f58e3db0882a9e0499bcb6a4d880cffb(vASTView)), m1863(3, (char) 0, 273).intern());
                                if (!TextUtils.isEmpty(queryParameter2)) {
                                    return queryParameter2;
                                }
                            }
                            try {
                                String strSafedk_getField_String_publisherId_9b28f2c76de71df3ff89a7a6bc37def3 = safedk_getField_String_publisherId_9b28f2c76de71df3ff89a7a6bc37def3(safedk_SentryClient_getInstance_8150e5659202276fd4e4c461eb13d648());
                                int i2 = f2404 + 117;
                                f2401 = i2 % 128;
                                if (i2 % 2 == 0) {
                                }
                                return strSafedk_getField_String_publisherId_9b28f2c76de71df3ff89a7a6bc37def3;
                            } catch (Error e) {
                                break;
                            }
                        case 0:
                            return "";
                    }
                } catch (Exception e2) {
                    getAgent().sendErrorForIntegration(f2402, m1863(26, (char) 41652, 276).intern(), getConnector().getConnectorDisplayName(), e2);
                }
            default:
                return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0043 A[Catch: JSONException -> 0x0048, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0048, blocks: (B:10:0x0018, B:13:0x0027, B:16:0x002d, B:20:0x0043, B:18:0x0039), top: B:33:0x0015 }] */
    /* JADX WARN: Failed to find 'out' block for switch in B:28:0x006a. Please report as an issue. */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final JSONObject m1867(ReceivedBanner receivedBanner) {
        String strSafedk_ReceivedBanner_getClickUrl_9ed968ae1851a5843a5f612fee5fc083;
        switch (receivedBanner != null ? (char) 0 : (char) 1) {
            default:
                int i = f2404 + 95;
                f2401 = i % 128;
                try {
                    switch (i % 2 == 0 ? (char) 1 : (char) 0) {
                        case 0:
                            strSafedk_ReceivedBanner_getClickUrl_9ed968ae1851a5843a5f612fee5fc083 = safedk_ReceivedBanner_getClickUrl_9ed968ae1851a5843a5f612fee5fc083(receivedBanner);
                            if (TextUtils.isEmpty(strSafedk_ReceivedBanner_getClickUrl_9ed968ae1851a5843a5f612fee5fc083)) {
                                strSafedk_ReceivedBanner_getClickUrl_9ed968ae1851a5843a5f612fee5fc083 = m1865(receivedBanner);
                            }
                            break;
                        default:
                            String strSafedk_ReceivedBanner_getClickUrl_9ed968ae1851a5843a5f612fee5fc084 = safedk_ReceivedBanner_getClickUrl_9ed968ae1851a5843a5f612fee5fc083(receivedBanner);
                            int i2 = 34 / 0;
                            switch (TextUtils.isEmpty(strSafedk_ReceivedBanner_getClickUrl_9ed968ae1851a5843a5f612fee5fc084) ? (char) 0 : (char) 1) {
                                case 0:
                                    strSafedk_ReceivedBanner_getClickUrl_9ed968ae1851a5843a5f612fee5fc083 = m1865(receivedBanner);
                                    break;
                                default:
                                    strSafedk_ReceivedBanner_getClickUrl_9ed968ae1851a5843a5f612fee5fc083 = strSafedk_ReceivedBanner_getClickUrl_9ed968ae1851a5843a5f612fee5fc084;
                                    break;
                            }
                            break;
                    }
                    if (strSafedk_ReceivedBanner_getClickUrl_9ed968ae1851a5843a5f612fee5fc083 != null) {
                        return new JSONObject().put(this.EVENT_KEY_DESTINATION_URL, strSafedk_ReceivedBanner_getClickUrl_9ed968ae1851a5843a5f612fee5fc083);
                    }
                } catch (JSONException e) {
                    LogUtils.LogError(f2402, m1863(24, (char) 0, IronSourceConstants.OFFERWALL_AVAILABLE).intern(), e);
                    break;
                }
            case 1:
                int i3 = f2401 + 31;
                f2404 = i3 % 128;
                switch (i3 % 2 != 0 ? 'C' : '\\') {
                }
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0053  */
    /* JADX WARN: Code duplicated, block: B:17:0x006b  */
    /* JADX WARN: Code duplicated, block: B:19:0x0070  */
    /* JADX WARN: Code duplicated, block: B:21:0x007c A[Catch: Exception -> 0x00a8, TRY_ENTER, TryCatch #0 {Exception -> 0x00a8, blocks: (B:4:0x0004, B:5:0x0036, B:15:0x005f, B:21:0x007c, B:24:0x008b, B:25:0x009c), top: B:36:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x009c A[Catch: Exception -> 0x00a8, TRY_LEAVE, TryCatch #0 {Exception -> 0x00a8, blocks: (B:4:0x0004, B:5:0x0036, B:15:0x005f, B:21:0x007c, B:24:0x008b, B:25:0x009c), top: B:36:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00cb A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:34:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:39:0x008a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x003c  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    final org.json.JSONObject m1871(java.lang.String r8, java.lang.String r9) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.smaato.a.m1871(java.lang.String, java.lang.String):org.json.JSONObject");
    }

    /* JADX WARN: Code duplicated, block: B:101:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:11:0x002a A[Catch: Exception -> 0x01a9, TryCatch #0 {Exception -> 0x01a9, blocks: (B:9:0x0024, B:11:0x002a, B:13:0x0030, B:23:0x005a, B:29:0x0078, B:32:0x0091, B:33:0x009d, B:40:0x00cd, B:43:0x00dc, B:44:0x00df, B:47:0x00f4, B:48:0x00f7, B:50:0x010b, B:52:0x0120, B:54:0x0134, B:56:0x0149, B:58:0x015b, B:63:0x0173, B:70:0x01a3, B:81:0x01d8, B:69:0x0193, B:65:0x0177), top: B:90:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:13:0x0030 A[Catch: Exception -> 0x01a9, TRY_LEAVE, TryCatch #0 {Exception -> 0x01a9, blocks: (B:9:0x0024, B:11:0x002a, B:13:0x0030, B:23:0x005a, B:29:0x0078, B:32:0x0091, B:33:0x009d, B:40:0x00cd, B:43:0x00dc, B:44:0x00df, B:47:0x00f4, B:48:0x00f7, B:50:0x010b, B:52:0x0120, B:54:0x0134, B:56:0x0149, B:58:0x015b, B:63:0x0173, B:70:0x01a3, B:81:0x01d8, B:69:0x0193, B:65:0x0177), top: B:90:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:20:0x004d  */
    /* JADX WARN: Code duplicated, block: B:27:0x006c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0078 A[Catch: Exception -> 0x01a9, TRY_ENTER, TryCatch #0 {Exception -> 0x01a9, blocks: (B:9:0x0024, B:11:0x002a, B:13:0x0030, B:23:0x005a, B:29:0x0078, B:32:0x0091, B:33:0x009d, B:40:0x00cd, B:43:0x00dc, B:44:0x00df, B:47:0x00f4, B:48:0x00f7, B:50:0x010b, B:52:0x0120, B:54:0x0134, B:56:0x0149, B:58:0x015b, B:63:0x0173, B:70:0x01a3, B:81:0x01d8, B:69:0x0193, B:65:0x0177), top: B:90:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0090  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00db  */
    /* JADX WARN: Code duplicated, block: B:44:0x00df A[Catch: Exception -> 0x01a9, TryCatch #0 {Exception -> 0x01a9, blocks: (B:9:0x0024, B:11:0x002a, B:13:0x0030, B:23:0x005a, B:29:0x0078, B:32:0x0091, B:33:0x009d, B:40:0x00cd, B:43:0x00dc, B:44:0x00df, B:47:0x00f4, B:48:0x00f7, B:50:0x010b, B:52:0x0120, B:54:0x0134, B:56:0x0149, B:58:0x015b, B:63:0x0173, B:70:0x01a3, B:81:0x01d8, B:69:0x0193, B:65:0x0177), top: B:90:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f7 A[Catch: Exception -> 0x01a9, TryCatch #0 {Exception -> 0x01a9, blocks: (B:9:0x0024, B:11:0x002a, B:13:0x0030, B:23:0x005a, B:29:0x0078, B:32:0x0091, B:33:0x009d, B:40:0x00cd, B:43:0x00dc, B:44:0x00df, B:47:0x00f4, B:48:0x00f7, B:50:0x010b, B:52:0x0120, B:54:0x0134, B:56:0x0149, B:58:0x015b, B:63:0x0173, B:70:0x01a3, B:81:0x01d8, B:69:0x0193, B:65:0x0177), top: B:90:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x010b A[Catch: Exception -> 0x01a9, TryCatch #0 {Exception -> 0x01a9, blocks: (B:9:0x0024, B:11:0x002a, B:13:0x0030, B:23:0x005a, B:29:0x0078, B:32:0x0091, B:33:0x009d, B:40:0x00cd, B:43:0x00dc, B:44:0x00df, B:47:0x00f4, B:48:0x00f7, B:50:0x010b, B:52:0x0120, B:54:0x0134, B:56:0x0149, B:58:0x015b, B:63:0x0173, B:70:0x01a3, B:81:0x01d8, B:69:0x0193, B:65:0x0177), top: B:90:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0171  */
    /* JADX WARN: Code duplicated, block: B:65:0x0177 A[Catch: Exception -> 0x01a9, TryCatch #0 {Exception -> 0x01a9, blocks: (B:9:0x0024, B:11:0x002a, B:13:0x0030, B:23:0x005a, B:29:0x0078, B:32:0x0091, B:33:0x009d, B:40:0x00cd, B:43:0x00dc, B:44:0x00df, B:47:0x00f4, B:48:0x00f7, B:50:0x010b, B:52:0x0120, B:54:0x0134, B:56:0x0149, B:58:0x015b, B:63:0x0173, B:70:0x01a3, B:81:0x01d8, B:69:0x0193, B:65:0x0177), top: B:90:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x018f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0192  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a3 A[Catch: Exception -> 0x01a9, LOOP:1: B:26:0x006a->B:70:0x01a3, LOOP_END, TRY_LEAVE, TryCatch #0 {Exception -> 0x01a9, blocks: (B:9:0x0024, B:11:0x002a, B:13:0x0030, B:23:0x005a, B:29:0x0078, B:32:0x0091, B:33:0x009d, B:40:0x00cd, B:43:0x00dc, B:44:0x00df, B:47:0x00f4, B:48:0x00f7, B:50:0x010b, B:52:0x0120, B:54:0x0134, B:56:0x0149, B:58:0x015b, B:63:0x0173, B:70:0x01a3, B:81:0x01d8, B:69:0x0193, B:65:0x0177), top: B:90:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:76:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:85:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:88:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:93:0x0176 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:? A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private String m1865(ReceivedBanner receivedBanner) {
        int i;
        String strSafedk_ReceivedBanner_getRichMediaData_a821af8468e500a779804c407aea0c3e;
        String[] strArr;
        int length;
        int i2;
        String str;
        char c;
        int i3;
        int iIndexOf;
        int i4;
        int i5;
        int length2;
        String strIntern;
        String strSubstring;
        boolean z;
        char c2;
        int i6;
        char c3;
        char c4;
        char c5;
        int i7;
        int i8 = f2404 + 111;
        f2401 = i8 % 128;
        switch (i8 % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                Object[] objArr = null;
                int length3 = objArr.length;
                if (receivedBanner != null) {
                    i = f2404 + 99;
                    f2401 = i % 128;
                    if (i % 2 == 0) {
                    }
                    try {
                        strSafedk_ReceivedBanner_getRichMediaData_a821af8468e500a779804c407aea0c3e = safedk_ReceivedBanner_getRichMediaData_a821af8468e500a779804c407aea0c3e(receivedBanner);
                        if (strSafedk_ReceivedBanner_getRichMediaData_a821af8468e500a779804c407aea0c3e != null) {
                            strArr = this.f2406;
                            length = strArr.length;
                            i2 = 0;
                            while (i2 < length) {
                                str = strArr[i2];
                                if (strSafedk_ReceivedBanner_getRichMediaData_a821af8468e500a779804c407aea0c3e.contains(str)) {
                                    c = '6';
                                } else {
                                    c = '=';
                                }
                                switch (c) {
                                    case '6':
                                        i3 = f2401 + 119;
                                        f2404 = i3 % 128;
                                        if (i3 % 2 != 0) {
                                        }
                                        i4 = f2404 + 121;
                                        f2401 = i4 % 128;
                                        if (i4 % 2 == 0) {
                                        }
                                        for (iIndexOf = strSafedk_ReceivedBanner_getRichMediaData_a821af8468e500a779804c407aea0c3e.indexOf(str, 0); iIndexOf >= 0; iIndexOf = strSafedk_ReceivedBanner_getRichMediaData_a821af8468e500a779804c407aea0c3e.indexOf(str, length2)) {
                                            i5 = f2401 + 73;
                                            f2404 = i5 % 128;
                                            if (i5 % 2 != 0) {
                                                length2 = iIndexOf / str.length();
                                                strIntern = str.contains(m1863(1, (char) 0, 8203).intern()) ? m1863(1, (char) 0, 358).intern() : m1863(1, (char) 33030, 359).intern();
                                            } else {
                                                length2 = iIndexOf + str.length();
                                                if (str.contains(m1863(1, (char) 0, 358).intern())) {
                                                }
                                            }
                                            strSubstring = strSafedk_ReceivedBanner_getRichMediaData_a821af8468e500a779804c407aea0c3e.substring(length2, strSafedk_ReceivedBanner_getRichMediaData_a821af8468e500a779804c407aea0c3e.indexOf(strIntern, length2));
                                            if (!strSubstring.startsWith(m1863(27, (char) 0, 421).intern())) {
                                                i6 = f2404 + 61;
                                                f2401 = i6 % 128;
                                                if (i6 % 2 == 0) {
                                                    c3 = 1;
                                                } else {
                                                    c3 = 0;
                                                }
                                                switch (c3) {
                                                    case 1:
                                                        if (strSubstring.startsWith(m1863(106, (char) 0, 32162).intern())) {
                                                            if (strSubstring.startsWith(m1863(37, (char) 7321, 478).intern())) {
                                                                c4 = 1;
                                                            } else {
                                                                c4 = 0;
                                                            }
                                                            switch (c4) {
                                                                case 1:
                                                                    z = false;
                                                                    break;
                                                                default:
                                                                    if (!strSubstring.startsWith(m1863(35, (char) 13389, 515).intern()) || strSubstring.startsWith(m1863(33, (char) 38653, 550).intern()) || strSubstring.startsWith(m1863(28, (char) 23912, 583).intern())) {
                                                                        z = false;
                                                                    } else {
                                                                        z = strSubstring.startsWith(m1863(8, (char) 63021, 333).intern()) || strSubstring.startsWith(m1863(7, (char) 0, 326).intern()) || strSubstring.startsWith(m1863(9, (char) 0, 611).intern());
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            z = false;
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        if (strSubstring.startsWith(m1863(30, (char) 0, 448).intern())) {
                                                            c5 = ')';
                                                        } else {
                                                            c5 = '\b';
                                                        }
                                                        switch (c5) {
                                                            case ')':
                                                                z = false;
                                                                break;
                                                            default:
                                                                if (strSubstring.startsWith(m1863(37, (char) 7321, 478).intern())) {
                                                                    c4 = 0;
                                                                } else {
                                                                    c4 = 1;
                                                                }
                                                                switch (c4) {
                                                                    case 1:
                                                                        z = false;
                                                                        break;
                                                                    default:
                                                                        if (!strSubstring.startsWith(m1863(35, (char) 13389, 515).intern())) {
                                                                        }
                                                                        break;
                                                                }
                                                                break;
                                                        }
                                                        break;
                                                }
                                            } else {
                                                z = false;
                                            }
                                            if (z) {
                                                c2 = '$';
                                            } else {
                                                c2 = 27;
                                            }
                                            switch (c2) {
                                                case 27:
                                                    break;
                                                default:
                                                    return strSubstring;
                                            }
                                        }
                                        break;
                                }
                                int i9 = i2 + 1;
                                i7 = f2404 + 105;
                                f2401 = i7 % 128;
                                if (i7 % 2 == 0) {
                                }
                                i2 = i9;
                            }
                        }
                    } catch (Exception e) {
                        getAgent().sendErrorForIntegration(f2402, m1863(39, (char) 0, 360).intern(), getConnector().getConnectorDisplayName(), e);
                    }
                }
                return null;
            default:
                if (receivedBanner != null) {
                    i = f2404 + 99;
                    f2401 = i % 128;
                    if (i % 2 == 0) {
                    }
                    strSafedk_ReceivedBanner_getRichMediaData_a821af8468e500a779804c407aea0c3e = safedk_ReceivedBanner_getRichMediaData_a821af8468e500a779804c407aea0c3e(receivedBanner);
                    if (strSafedk_ReceivedBanner_getRichMediaData_a821af8468e500a779804c407aea0c3e != null) {
                        strArr = this.f2406;
                        length = strArr.length;
                        i2 = 0;
                        while (i2 < length) {
                            str = strArr[i2];
                            if (strSafedk_ReceivedBanner_getRichMediaData_a821af8468e500a779804c407aea0c3e.contains(str)) {
                                c = '6';
                            } else {
                                c = '=';
                            }
                            switch (c) {
                                case '6':
                                    i3 = f2401 + 119;
                                    f2404 = i3 % 128;
                                    if (i3 % 2 != 0) {
                                    }
                                    i4 = f2404 + 121;
                                    f2401 = i4 % 128;
                                    if (i4 % 2 == 0) {
                                    }
                                    while (iIndexOf >= 0) {
                                        i5 = f2401 + 73;
                                        f2404 = i5 % 128;
                                        if (i5 % 2 != 0) {
                                            length2 = iIndexOf / str.length();
                                            if (str.contains(m1863(1, (char) 0, 8203).intern())) {
                                            }
                                        } else {
                                            length2 = iIndexOf + str.length();
                                            if (str.contains(m1863(1, (char) 0, 358).intern())) {
                                            }
                                        }
                                        strSubstring = strSafedk_ReceivedBanner_getRichMediaData_a821af8468e500a779804c407aea0c3e.substring(length2, strSafedk_ReceivedBanner_getRichMediaData_a821af8468e500a779804c407aea0c3e.indexOf(strIntern, length2));
                                        if (!strSubstring.startsWith(m1863(27, (char) 0, 421).intern())) {
                                            i6 = f2404 + 61;
                                            f2401 = i6 % 128;
                                            if (i6 % 2 == 0) {
                                                c3 = 1;
                                            } else {
                                                c3 = 0;
                                            }
                                            switch (c3) {
                                                case 1:
                                                    if (strSubstring.startsWith(m1863(106, (char) 0, 32162).intern())) {
                                                        z = false;
                                                        break;
                                                    } else {
                                                        if (strSubstring.startsWith(m1863(37, (char) 7321, 478).intern())) {
                                                            c4 = 0;
                                                        } else {
                                                            c4 = 1;
                                                        }
                                                        switch (c4) {
                                                            case 1:
                                                                z = false;
                                                                break;
                                                            default:
                                                                if (!strSubstring.startsWith(m1863(35, (char) 13389, 515).intern())) {
                                                                }
                                                                break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (strSubstring.startsWith(m1863(30, (char) 0, 448).intern())) {
                                                        c5 = '\b';
                                                    } else {
                                                        c5 = ')';
                                                    }
                                                    switch (c5) {
                                                        case ')':
                                                            z = false;
                                                            break;
                                                        default:
                                                            if (strSubstring.startsWith(m1863(37, (char) 7321, 478).intern())) {
                                                                c4 = 0;
                                                            } else {
                                                                c4 = 1;
                                                            }
                                                            switch (c4) {
                                                                case 1:
                                                                    z = false;
                                                                    break;
                                                                default:
                                                                    if (!strSubstring.startsWith(m1863(35, (char) 13389, 515).intern())) {
                                                                    }
                                                                    break;
                                                            }
                                                            break;
                                                    }
                                                    break;
                                            }
                                        } else {
                                            z = false;
                                        }
                                        if (z) {
                                            c2 = '$';
                                        } else {
                                            c2 = 27;
                                        }
                                        switch (c2) {
                                            case 27:
                                                break;
                                            default:
                                                return strSubstring;
                                        }
                                    }
                                    break;
                            }
                            int i10 = i2 + 1;
                            i7 = f2404 + 105;
                            f2401 = i7 % 128;
                            if (i7 % 2 == 0) {
                            }
                            i2 = i10;
                        }
                    }
                }
                return null;
        }
    }

    /* JADX INFO: renamed from: com.soomla.traceback.integrations.smaato.a$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    final class AnonymousClass2 extends SafeRunnable {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private /* synthetic */ CustomWebView f2407;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private /* synthetic */ BaseView f2409;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private /* synthetic */ JSONObject f2410;

        public static BannerStateListener safedk_BaseView_getBannerStateListener_580bd18b078981953b5d3e608a0ae8b0(BaseView p0) {
            Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/BaseView;->getBannerStateListener()Lcom/smaato/soma/BannerStateListener;");
            if (!DexBridge.isSDKEnabled("com.smaato")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BaseView;->getBannerStateListener()Lcom/smaato/soma/BannerStateListener;");
            BannerStateListener bannerStateListener = p0.getBannerStateListener();
            startTimeStats.stopMeasure("Lcom/smaato/soma/BaseView;->getBannerStateListener()Lcom/smaato/soma/BannerStateListener;");
            return bannerStateListener;
        }

        public static void safedk_BaseView_setBannerStateListener_b254aa54688486412bb680fb053267a6(BaseView p0, BannerStateListener p1) {
            Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/BaseView;->setBannerStateListener(Lcom/smaato/soma/BannerStateListener;)V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BaseView;->setBannerStateListener(Lcom/smaato/soma/BannerStateListener;)V");
                p0.setBannerStateListener(p1);
                startTimeStats.stopMeasure("Lcom/smaato/soma/BaseView;->setBannerStateListener(Lcom/smaato/soma/BannerStateListener;)V");
            }
        }

        AnonymousClass2(BaseView baseView, JSONObject jSONObject, CustomWebView customWebView) {
            this.f2409 = baseView;
            this.f2410 = jSONObject;
            this.f2407 = customWebView;
        }

        @Override // com.soomla.traceback.i.w
        public final void safeRun() {
            BannerStateListener bannerStateListenerSafedk_BaseView_getBannerStateListener_580bd18b078981953b5d3e608a0ae8b0 = safedk_BaseView_getBannerStateListener_580bd18b078981953b5d3e608a0ae8b0(this.f2409);
            if (!(bannerStateListenerSafedk_BaseView_getBannerStateListener_580bd18b078981953b5d3e608a0ae8b0 instanceof b)) {
                safedk_BaseView_setBannerStateListener_b254aa54688486412bb680fb053267a6(this.f2409, new b(bannerStateListenerSafedk_BaseView_getBannerStateListener_580bd18b078981953b5d3e608a0ae8b0, this.f2410, this.f2407) { // from class: com.soomla.traceback.integrations.smaato.a.2.4
                    {
                        a aVar = a.this;
                    }

                    @Override // com.soomla.traceback.integrations.smaato.a.b, com.smaato.soma.BannerStateListener
                    public final void onWillOpenLandingPage(BaseView baseView) {
                        super.onWillOpenLandingPage(baseView);
                        a.this.onCallbackReceived(new CallbackSafeRunnable() { // from class: com.soomla.traceback.integrations.smaato.a.2.4.1
                            @Override // com.soomla.traceback.i.w
                            public final void safeRun() {
                                CustomWebView customWebView = m1876();
                                if (customWebView != null && a.this.m1868(customWebView)) {
                                    a.this.m1870(m1875(), a.this.m1869(m1876()) instanceof InterstitialBannerView ? Advertising.AdType.INTERSTITIAL : Advertising.AdType.BANNER, customWebView);
                                }
                            }
                        });
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final void m1870(JSONObject jSONObject, Advertising.AdType adType, CustomWebView customWebView) {
        Object[] objArr = null;
        JSONObject jSONObject2 = new JSONObject();
        try {
            getAgent().copyJSONEntries(jSONObject2, jSONObject, true);
            jSONObject2.put(this.EVENT_KEY_CLICK_URL, jSONObject.optString(this.EVENT_KEY_DESTINATION_URL, null));
        } catch (JSONException e) {
            LogUtils.LogError(f2402, m1863(22, (char) 38548, 399).intern(), e);
        }
        m1874(this.EVENT_AD_CLICKED, jSONObject2, adType, customWebView);
        int i = f2401 + 21;
        f2404 = i % 128;
        switch (i % 2 != 0 ? 'H' : (char) 15) {
            case 'H':
                int length = objArr.length;
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0063, code lost:
    
        if (m1872(r9) == null) goto L23;
     */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final boolean m1868(com.smaato.soma.internal.views.CustomWebView r9) {
        /*
            r8 = this;
            r0 = 1
            r1 = 0
            com.smaato.soma.AdType[] r4 = safedk_AdType_values_0ddc2b83e4b1d14b45ccc1b97e1d88a7()
            int r5 = r4.length
            r3 = r1
        L8:
            if (r3 >= r5) goto L78
            r2 = r4[r3]
            java.lang.String r2 = r2.name()
            r6 = 9
            r7 = 620(0x26c, float:8.69E-43)
            java.lang.String r6 = m1863(r6, r1, r7)
            java.lang.String r6 = r6.intern()
            boolean r2 = r2.equals(r6)
            if (r2 == 0) goto Laa
            r2 = r1
        L23:
            switch(r2) {
                case 1: goto L74;
                default: goto L26;
            }
        L26:
            int r2 = com.soomla.traceback.integrations.smaato.a.f2401
            int r2 = r2 + 41
            int r3 = r2 % 128
            com.soomla.traceback.integrations.smaato.a.f2404 = r3
            int r2 = r2 % 2
            if (r2 == 0) goto L5f
            com.smaato.soma.internal.ReceivedBanner r2 = r8.m1872(r9)
            r3 = 61
            int r3 = r3 / 0
            if (r2 == 0) goto Lad
            r2 = r1
        L3d:
            switch(r2) {
                case 1: goto L65;
                default: goto L40;
            }
        L40:
            com.smaato.soma.internal.ReceivedBanner r2 = r8.m1872(r9)
            com.smaato.soma.AdType r2 = safedk_ReceivedBanner_getAdType_bf6df04abe31736f5e83d86dcabd4993(r2)
            com.smaato.soma.AdType r3 = safedk_getSField_AdType_MEDIATION_f0c0f927a7ae2b828e19095a0ef5769a()
            if (r2 == r3) goto L99
            int r2 = com.soomla.traceback.integrations.smaato.a.f2404
            int r2 = r2 + 85
            int r3 = r2 % 128
            com.soomla.traceback.integrations.smaato.a.f2401 = r3
            int r2 = r2 % 2
            if (r2 != 0) goto Laf
            r2 = r0
        L5b:
            switch(r2) {
                case 1: goto La8;
                default: goto L5e;
            }
        L5e:
            return r0
        L5f:
            com.smaato.soma.internal.ReceivedBanner r2 = r8.m1872(r9)
            if (r2 != 0) goto L40
        L65:
            int r0 = com.soomla.traceback.integrations.smaato.a.f2404
            int r0 = r0 + 91
            int r2 = r0 % 128
            com.soomla.traceback.integrations.smaato.a.f2401 = r2
            int r0 = r0 % 2
            if (r0 != 0) goto L71
        L71:
        L72:
            r0 = r1
            goto L5e
        L74:
            int r2 = r3 + 1
            r3 = r2
            goto L8
        L78:
            com.smaato.soma.internal.ReceivedBanner r2 = r8.m1872(r9)
            if (r2 == 0) goto L97
            com.smaato.soma.internal.ReceivedBanner r2 = r8.m1872(r9)
            boolean r2 = safedk_ReceivedBanner_isMediationSuccess_f2cf49d4ca6acc09f743fe87170c7371(r2)
            if (r2 == 0) goto L5e
            int r0 = com.soomla.traceback.integrations.smaato.a.f2404
            int r0 = r0 + 93
            int r2 = r0 % 128
            com.soomla.traceback.integrations.smaato.a.f2401 = r2
            int r0 = r0 % 2
            if (r0 != 0) goto L94
        L94:
        L95:
            r0 = r1
            goto L5e
        L97:
            r0 = r1
            goto L5e
        L99:
            int r0 = com.soomla.traceback.integrations.smaato.a.f2404
            int r0 = r0 + 89
            int r2 = r0 % 128
            com.soomla.traceback.integrations.smaato.a.f2401 = r2
            int r0 = r0 % 2
            if (r0 != 0) goto La5
        La5:
        La6:
            r0 = r1
            goto L5e
        La8:
            r0 = r1
            goto L5e
        Laa:
            r2 = r0
            goto L23
        Lad:
            r2 = r0
            goto L3d
        Laf:
            r2 = r1
            goto L5b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.smaato.a.m1868(com.smaato.soma.internal.views.CustomWebView):boolean");
    }

    /* JADX INFO: loaded from: classes4.dex */
    class b implements BannerStateListener {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private JSONObject f2413;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private BannerStateListener f2414;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private WeakReference<CustomWebView> f2416;

        public static void safedk_BannerStateListener_onWillCloseLandingPage_302be9f86ee92b3838e8dee5499d8ce5(BannerStateListener p0, BaseView p1) {
            Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/BannerStateListener;->onWillCloseLandingPage(Lcom/smaato/soma/BaseView;)V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerStateListener;->onWillCloseLandingPage(Lcom/smaato/soma/BaseView;)V");
                p0.onWillCloseLandingPage(p1);
                startTimeStats.stopMeasure("Lcom/smaato/soma/BannerStateListener;->onWillCloseLandingPage(Lcom/smaato/soma/BaseView;)V");
            }
        }

        public static void safedk_BannerStateListener_onWillOpenLandingPage_8810fba6b2c8692ad90ec76fb6316ec0(BannerStateListener p0, BaseView p1) {
            Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/BannerStateListener;->onWillOpenLandingPage(Lcom/smaato/soma/BaseView;)V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerStateListener;->onWillOpenLandingPage(Lcom/smaato/soma/BaseView;)V");
                p0.onWillOpenLandingPage(p1);
                startTimeStats.stopMeasure("Lcom/smaato/soma/BannerStateListener;->onWillOpenLandingPage(Lcom/smaato/soma/BaseView;)V");
            }
        }

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        public final CustomWebView m1876() {
            return this.f2416.get();
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public final JSONObject m1875() {
            return this.f2413;
        }

        b(BannerStateListener bannerStateListener, JSONObject jSONObject, CustomWebView customWebView) {
            this.f2414 = bannerStateListener;
            this.f2416 = new WeakReference<>(customWebView);
            this.f2413 = jSONObject;
        }

        @Override // com.smaato.soma.BannerStateListener
        public void onWillOpenLandingPage(BaseView baseView) {
            if (this.f2414 != null) {
                safedk_BannerStateListener_onWillOpenLandingPage_8810fba6b2c8692ad90ec76fb6316ec0(this.f2414, baseView);
            }
        }

        @Override // com.smaato.soma.BannerStateListener
        public void onWillCloseLandingPage(BaseView baseView) throws ClosingLandingPageFailed {
            if (this.f2414 != null) {
                safedk_BannerStateListener_onWillCloseLandingPage_302be9f86ee92b3838e8dee5499d8ce5(this.f2414, baseView);
            }
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final void m1874(String str, JSONObject jSONObject, Advertising.AdType adType, CustomWebView customWebView) {
        int i = f2401 + 99;
        f2404 = i % 128;
        if (i % 2 != 0) {
        }
        sendEvent(str, m1866(jSONObject, adType, m1872(customWebView), m1869(customWebView)));
        int i2 = f2401 + 97;
        f2404 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                break;
            default:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    static void safedk_a_clinit_aa7deaaa674b5c8c50d1287b1b6dd455() {
        f2404 = 0;
        f2401 = 1;
        f2405 = 451831486393188810L;
        char[] cArr = new char[652];
        ByteBuffer.wrap("\u0000a\u0081®\u0003Ë\u0085=\u0007D\u0088\u009b\nß\u008cí\u000e\u000f\u0090~\u0011\u0081\u0093Ý\u0015\f\u0097b\u00191\u009aö\u001c\u0082\u0000c\u0081¥\u0003ú\u0085*\u0007M\u0088\u009c\nÈ\u008cÅ\u000e<\u0090s\u0011\u0087\u0093Å\u0015,\u0097*\u0019~\u009a¹\u001cÕ\u009e\r \\¡Ä#è¥µ\u0000c\u0081¦\u0003ý\u0085=\u0007C\u0088\u0086\nÔ\u008cô\u000e?\u0090o\u0011\u0083\u0093Æ\u0015B\u0097`'\u00ad¦h$3¢ó \u008d¯i-\u0000«$)¤·ô6\b\u0018y\u0099¼\u001bç\u009d'\u001fY\u0090½\u0012Ô\u0094ð\u0016h\u0088:\tÞ\u008b\u0096³\u00142Ñ°\u008a6J´4;Ð¹¹?\u009d½\u001d#M¢´¡T \u0084¢Í$\u0004¦))ì\u0000h\u0081¸\u0003ñ\u00858\u0007\u0015\u0088Õ\u0000s\u0081¸\u0003÷\u0085c\u0007\n©ú(1ª~,ê®\u0086\u001cl\u009d\u0091\u001fÏ\u0099\u0018\u001bs\u0094û\u0016ò\u0090Ê\u0012\r\u008cG\r¤\u008fé\t6\u008bK\u0005w\u0086\u009a\u0000ê\u0082&<t½¡?\u0084¹ù;\u0014µa6·°ö2ß¬G.W¯¹)ê«2%I§` \u0088¢Ä\\5Þt_¸Ù¸[ÜÕ\u0011W[Ð®RôÌÜoîî\u0013lMê\u009ahñçyepãHa\u008fÿÅ~&ükz´øÉvÅõ\u001csxñ¤OÉÎ<L\u0006ÊNH×ÆëE)Ã~ABßÅ]ðÜ<ZtØ©V\u0084ÔÌS(ÑP/¡\u00adÏ,>ª\b(L\u0000s\u0081§\u0003Ä\u0085+\u0007J\u0088\u009e\nÕ\u008cõ\u000e8\u0090\u007f\u0011\u0096\u0093ç\u0015<\u0000s\u0081§\u0003Õ\u0085:\u0007{\u0088\u0082\nÝ\u008cå\u000e5\u0000s\u0081§\u0003Õ\u0085:\u0007|\u0088\u008b\nÌ\u008cã\u008f\u0003\u000e×\u008c²\nG\u0088=\u0007õ\u0085\u008f\u0003\u009a\u0081A\u001f\u0019\u009eç\u0000s\u0081§\u0003õ\u0085?\u0007\\\u0088\u009d\u0099!\u0018÷\u009a·\u001cc\u009e\u000f\u0000E\u0081¸\u0003æ\u00851\u0007Z\u0088Ò\nß\u008cô\u000e5\u0090{\u0011\u0090\u0093Ç\u0015\u0016\u0097%\u0019,\u009a³\u001cÖ\u009e\u000f Z¡\u008a#è¥ø'/©I*\u009e\u0000p\u0081¨\u0003ý¢ñ#\f¡R'\u0085¥î*f¨o.W¬\u00902Ú³91t·«5Ö»È8\u0017¾v<²\u0082é\u00039\u0081\u0014\u0007C\u0085\u009a\u000b²\u0088-\u000ej\u0000E\u0081¸\u0003æ\u00851\u0007Z\u0088Ò\nß\u008cô\u000e5\u0090{\u0011\u0090\u0093Ç\u0015\u0016\u0097%\u0019,\u009a¿\u001cÍ\u009e\u001a \u0014¡»#°¥æ'.©G\u0000h\u0081¾\u0003à\u0085.\u0007\u0012\u0088Ý\n\u0093öEw\u0093õÍs\u0003ñv~åü¾z\u0084\u0000E\u0081¸\u0003æ\u00851\u0007Z\u0088Ò\nÛ\u008cã\u000e$\u0090n\u0011\u008d\u0093À\u0015\u001f\u0097b\u0019n\u009a¿\u001cÄ\u0000'\u0081$\u0000E\u0081¸\u0003æ\u00851\u0007Z\u0088Ò\nÛ\u008cã\u000e$\u0090n\u0011\u008d\u0093À\u0015\u001f\u0097b\u0019h\u009a³\u001cÓ\u009e\u001e \u0014¡\u008b#º¥þ'|©@*\u0082¬Õ.é°n2z³\u00835Â·\u00189%»x<ô¾ö@\u001cÂ_C\u0090\u0096Ñ\u0017,\u0095r\u0013¥\u0091Î\u001eF\u009cI\u001av\u0098 \u0006ç\u0087\u001e\u0005]\u0083Ì\u0001µ\u008fô\f+\u008aW\b\u0095¶\u00807\u001fµ.3j\u0000h\u0081¾\u0003à\u0085.\u0007[\u0088È\n\u0093\u008c©\u000e3\u0090u\u0011\u008a\u0093Ú\u0015\n\u0097-\u0019`\u009aø\u001cË\u009e\u0005 W¡\u0096#©¥ä'=©\b*\u0093¬Õ.é\u0000h\u0081¾\u0003à\u0085.\u0007[\u0088È\n\u0093\u008c©\u000e3\u0090v\u0011\u008f\u0093\u0083\u0015\f\u00970\u0019g\u009aø\u001cÓ\u009e\u0003 @¡\u0091#¥¥ý'>©O*\u009c¬ß.ª°-2w³\u008f\u001cñ\u009d'\u001fy\u0099·\u001bÂ\u0094Q\u0016\n\u00900\u0012º\u008cæ\r\u001e\u008fB\t\u0093\u008b¾\u0005¸\u0086,\u0000U\u0082\u009a<Î½\f?\u007f¹h;·µÐ6\u001a°P2t¬¹.ò¯\u000f)T«\u0083%µ§½ .¢h\\\u009c4%µó7\u00ad±c3\u0016¼\u0085>Þ¸ä:z¤8%Æ§\u0084!Y£j- ®ÿ(\u009eª\t\u0014\u001e\u0095\u009d\u0017á\u0091°\u0013d\u009d\t\u001eÑ\u0098\u0092\u001aª\u0084o\u0006<\u0087Ì\u0001\u008a\u0083\u0015\rc\u008f\"\bí\u0096\u0095\u0017C\u0095\u001d\u0013Ó\u0091¦\u001e5\u009cn\u001aT\u0098Ú\u0006\u0090\u0087n\u0005}\u0083â\u0001Ð\u008f\u009e\fL\u008a1\bò¶½7bµR3\u001c±Ä?©¼{:.¸\u001a&Ö¤\u0096%1£2!ä¯Ð]\u0000ÜÖ^\u0088ØFZ3Õ WûÑÁS^Í\u001dLâÎ²HcÊ\u0004D\u0003ÇÑA§Ãe}0üó~Áø\u008az]ô=w¶ñ±s\u0083íK\u0000m\u0081«\u0003æ\u00855\u0007M\u0088\u0086\n\u0086\u008c©\u000e\u007f\u0000M\u0081\u008f\u0003Ð\u0085\u0017\u0007i\u0088¦\nõ\u008cÉ\u000e\u001e¶³7eµ;3ó±\u0084>S¼|:5¸Ý&\u009b§e%:£÷!ã¯\u0088,zª)(ù\u0096 \u0017{\u0095F\u0013\u0017\u0091Î".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 652);
        f2403 = cArr;
        f2402 = m1863(23, (char) 46816, 629).intern();
        int i = f2404 + 91;
        f2401 = i % 128;
        if (i % 2 == 0) {
        }
    }

    /* JADX WARN: Switch 'out' block B:7:0x001c for B:9:0x001f already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static String m1863(int i, char c, int i2) {
        int i3 = f2404 + 21;
        f2401 = i3 % 128;
        if (i3 % 2 == 0) {
        }
        char[] cArr = new char[i];
        int i4 = f2404 + 7;
        f2401 = i4 % 128;
        if (i4 % 2 == 0) {
        }
        int i5 = 0;
        while (true) {
            switch (i5 < i ? (char) 1 : (char) 0) {
                case 1:
                    int i6 = f2404 + 3;
                    f2401 = i6 % 128;
                    switch (i6 % 2 == 0 ? '?' : '9') {
                        case '?':
                            cArr[i5] = (char) ((((long) f2403[i2 - i5]) | (((long) i5) * f2405)) ^ ((long) c));
                            i5 += 71;
                            break;
                        default:
                            cArr[i5] = (char) ((((long) f2403[i2 + i5]) ^ (((long) i5) * f2405)) ^ ((long) c));
                            i5++;
                            break;
                    }
                    break;
            }
            return new String(cArr);
        }
    }
}
