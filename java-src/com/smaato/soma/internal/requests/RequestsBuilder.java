package com.smaato.soma.internal.requests;

import android.content.Context;
import android.support.annotation.VisibleForTesting;
import android.view.View;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.AdSettings;
import com.smaato.soma.bannerutilities.constant.Values;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.internal.requests.gdprutils.SubjectToGdpr;
import com.smaato.soma.internal.requests.settings.DeviceDataCollector;
import com.smaato.soma.internal.requests.settings.InternalUserSettings;
import com.smaato.soma.internal.requests.settings.LocationCollector;
import com.smaato.soma.internal.requests.settings.UserSettings;
import com.smaato.soma.internal.utilities.StringUtils;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class RequestsBuilder {
    private static RequestsBuilder instance;
    private Proxy proxy;
    private String userAgent;
    private final String TAG = "HTTP_Connector";
    private boolean isPortrait = true;
    private boolean isRequestOnScreen = false;
    private int autoReloadFrequency = 0;
    private String secureSomaEndPoint = "https://soma.smaato.net/oapi/reqAd.jsp?";

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/requests/RequestsBuilder;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/requests/RequestsBuilder;-><clinit>()V");
            safedk_RequestsBuilder_clinit_5cc94bfbf0746a1e7cc9dd5d8bf5b6ed();
            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/requests/RequestsBuilder;-><clinit>()V");
        }
    }

    static void safedk_RequestsBuilder_clinit_5cc94bfbf0746a1e7cc9dd5d8bf5b6ed() {
        instance = null;
    }

    protected RequestsBuilder() {
    }

    public static RequestsBuilder getInstance() {
        if (instance == null) {
            instance = new RequestsBuilder();
        }
        return instance;
    }

    public String getSecureSomaEndPoint() {
        return this.secureSomaEndPoint;
    }

    public void setSecureSomaEndPoint(String somaEndPoint) {
        this.secureSomaEndPoint = somaEndPoint;
    }

    public final void setContext(Context context) {
        if (context != null) {
            DeviceDataCollector.getInstance().setContext(context.getApplicationContext());
            DeviceDataCollector.getInstance().initialize();
        }
    }

    public URL getAdRequest(AdSettings adSettings, UserSettings userSettings, LocationCollector locationCollector, View view, String subjectToGdpr, String consentString) {
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.internal.requests.RequestsBuilder.1
        });
        StringBuffer adRequest = new StringBuffer();
        adRequest.append(getSecureSomaEndPoint());
        DeviceDataCollector deviceDataCollector = DeviceDataCollector.getInstance();
        boolean isTablet = deviceDataCollector.isTablet();
        Map<String, String> requestParams = getGeneralRequestParameters();
        requestParams.putAll(new InternalAdSettings(adSettings, view, isTablet).getRequestParameters());
        requestParams.putAll(new InternalUserSettings(userSettings).getRequestParameters());
        requestParams.putAll(deviceDataCollector.getRequestParameters());
        requestParams.putAll(locationCollector.getRequestParameters(userSettings.getLatitude(), userSettings.getLongitude()));
        Map<String, String> gdprParams = getGdprRequestParameters(subjectToGdpr, consentString);
        if (!gdprParams.isEmpty()) {
            requestParams.putAll(gdprParams);
        }
        adRequest.append(urlEncodeRequestParameters(requestParams));
        try {
            return new URL(adRequest.toString());
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    protected Map<String, String> getGeneralRequestParameters() {
        Map<String, String> requestParams = new HashMap<>();
        requestParams.put("modifyRM", String.valueOf(true));
        requestParams.put("beacon", String.valueOf(true));
        requestParams.put("client", Values.SOMA_SDK_VERSION);
        requestParams.put("autorefresh", String.valueOf(this.autoReloadFrequency));
        requestParams.put("offscreen", String.valueOf(this.isRequestOnScreen));
        requestParams.put("apiver", String.valueOf(Values.SOMA_API_VER));
        requestParams.put("extensions", "moat");
        return requestParams;
    }

    @VisibleForTesting
    Map<String, String> getGdprRequestParameters(String subjectToGdpr, String consentString) {
        Map<String, String> requestParams = new HashMap<>();
        if (!StringUtils.isEmpty(consentString)) {
            requestParams.put("gdpr", SubjectToGdpr.CMPGDPREnabled.getValue());
            requestParams.put("gdpr_consent", consentString);
        } else if (!StringUtils.isEmpty(subjectToGdpr) && !SubjectToGdpr.CMPGDPRUnknown.getValue().equalsIgnoreCase(subjectToGdpr)) {
            requestParams.put("gdpr", subjectToGdpr);
        }
        return requestParams;
    }

    private static String urlEncodeRequestParameters(Map<String, String> requestParams) {
        StringBuilder paramString = new StringBuilder(requestParams.size());
        for (Map.Entry<String, String> entry : requestParams.entrySet()) {
            paramString.append(entry.getKey() + Constants.RequestParameters.EQUAL + StringUtils.urlEncodeUTF8(entry.getValue()) + Constants.RequestParameters.AMPERSAND);
        }
        return paramString.substring(0, paramString.length() - 1);
    }

    public String getUserAgent() {
        return this.userAgent;
    }

    public void setUserAgent(String userAgent) {
        this.userAgent = userAgent;
    }

    public int getAutoReloadFrequency() {
        return this.autoReloadFrequency;
    }

    public void setAutoReloadFrequency(int autoReloadFrequency) {
        this.autoReloadFrequency = autoReloadFrequency;
    }

    public boolean isRequestOffScreen() {
        return this.isRequestOnScreen;
    }

    public void setRequestOffScreen(boolean isRequestOffScreen) {
        this.isRequestOnScreen = isRequestOffScreen;
    }

    public Proxy getProxy() {
        return this.proxy;
    }

    public void setProxy(Proxy proxy) {
        this.proxy = proxy;
    }

    public boolean isPortrait() {
        return this.isPortrait;
    }

    public void setPortrait(boolean isPortrait) {
        this.isPortrait = isPortrait;
    }
}
