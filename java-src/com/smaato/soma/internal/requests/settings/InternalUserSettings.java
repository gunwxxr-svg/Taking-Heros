package com.smaato.soma.internal.requests.settings;

import com.bee7.sdk.publisher.PublisherWorker;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.internal.utilities.StringUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class InternalUserSettings {
    private UserSettings userSettings;

    public InternalUserSettings(UserSettings userSettings) {
        this.userSettings = userSettings;
    }

    public final Map<String, String> getRequestParameters() {
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.internal.requests.settings.InternalUserSettings.1
        });
        Map<String, String> params = new HashMap<>();
        params.put("coppa", String.valueOf(this.userSettings.isCOPPA()));
        String genderValue = this.userSettings.getUserGender().getValue();
        if (!StringUtils.isEmpty(genderValue)) {
            params.put(PublisherWorker.PREF_AGE_GATE_GENDER_KEY, genderValue);
        }
        if (this.userSettings.getAge() > 0) {
            params.put(IronSourceSegment.AGE, String.valueOf(this.userSettings.getAge()));
        }
        String keywords = this.userSettings.getKeywordList();
        if (!StringUtils.isEmpty(keywords)) {
            params.put("kws", keywords);
        }
        String searchQuery = this.userSettings.getSearchQuery();
        if (!StringUtils.isEmpty(searchQuery)) {
            params.put("qs", searchQuery);
        }
        String region = this.userSettings.getRegion();
        if (!StringUtils.isEmpty(region)) {
            params.put(TtmlNode.TAG_REGION, region);
        }
        String city = this.userSettings.getCity();
        if (!StringUtils.isEmpty(city)) {
            params.put("city", city);
        }
        return params;
    }
}
