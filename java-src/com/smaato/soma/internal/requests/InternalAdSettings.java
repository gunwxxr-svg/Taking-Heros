package com.smaato.soma.internal.requests;

import android.view.View;
import com.ironsource.mediationsdk.utils.ServerResponseWrapper;
import com.smaato.soma.AdSettings;
import com.smaato.soma.AdType;
import com.smaato.soma.bannerutilities.constant.Values;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.internal.utilities.Converter;
import com.smaato.soma.internal.utilities.StringUtils;
import java.util.HashMap;
import java.util.Map;
import org.codehaus.jackson.JsonFactory;

/* JADX INFO: loaded from: classes4.dex */
public class InternalAdSettings {
    private final AdSettings adSettings;
    private final boolean isTablet;
    private final View view;

    public InternalAdSettings(AdSettings adSettings, View view, boolean isTablet) {
        this.adSettings = adSettings;
        this.view = view;
        this.isTablet = isTablet;
    }

    public Map<String, String> getRequestParameters() {
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.internal.requests.InternalAdSettings.1
        });
        Map<String, String> params = new HashMap<>();
        if (this.adSettings.getPublisherId() >= 0) {
            params.put("pub", String.valueOf(this.adSettings.getPublisherId()));
        }
        if (this.adSettings.getAdspaceId() >= 0) {
            params.put(Values.ADSPACE, String.valueOf(this.adSettings.getAdspaceId()));
        }
        params.put("mraidver", String.valueOf(2));
        params.put("secure", String.valueOf(this.adSettings.isHttpsOnly()));
        if (!this.adSettings.getAdType().getRequestString().isEmpty()) {
            params.put("formatstrict", String.valueOf(this.adSettings.isFormatStrict()));
            if (this.adSettings.getAdType().isVideo()) {
                params.put("vastver", Values.VAST_VERSION);
                params.put("linearity", "1");
                params.put(ServerResponseWrapper.RESPONSE_FIELD, "XML");
                params.put("format", "video");
                if (this.adSettings.getAdType() == AdType.VAST) {
                    params.put("videotype", "interstitial");
                } else if (this.adSettings.getAdType() == AdType.REWARDED) {
                    params.put("videotype", Values.VIDEO_TYPE_REWARDED);
                }
            } else {
                params.put(ServerResponseWrapper.RESPONSE_FIELD, JsonFactory.FORMAT_NAME_JSON);
                params.put("format", this.adSettings.getAdType().getRequestString());
                params.put("mediationversion", "2");
            }
            if (this.adSettings.getAdType() == AdType.NATIVE) {
                params.put("nver", "1");
                String nsupport = this.adSettings.getNativeSupport();
                if (!StringUtils.isEmpty(nsupport)) {
                    params.put("nsupport", nsupport);
                }
            }
        }
        String dimension = this.adSettings.getAdDimension().getRequestString(this.isTablet);
        if (!StringUtils.isEmpty(dimension)) {
            params.put("dimension", dimension);
            params.put("dimensionstrict", String.valueOf(this.adSettings.isDimensionStrict()));
        } else {
            int width = getBannerWidth();
            int height = getBannerHeight();
            if (width != 0 && height != 0) {
                params.put("width", String.valueOf(width));
                params.put("height", String.valueOf(height));
            }
        }
        return params;
    }

    private int getBannerWidth() {
        if (this.adSettings.getBannerWidth() > 0) {
            return this.adSettings.getBannerWidth();
        }
        if (this.view != null) {
            return Converter.getInstance().pixelsToDp(this.view.getWidth());
        }
        return 0;
    }

    private int getBannerHeight() {
        if (this.adSettings.getBannerHeight() > 0) {
            return this.adSettings.getBannerHeight();
        }
        if (this.view != null) {
            return Converter.getInstance().pixelsToDp(this.view.getHeight());
        }
        return 0;
    }
}
