package com.outfit7.talkingtom;

import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.TalkingFriendsApplicationSettings;
import com.outfit7.talkingfriends.settings.AppSettings;

/* JADX INFO: loaded from: classes2.dex */
public class TalkingTomSettings extends TalkingFriendsApplicationSettings {
    public TalkingTomSettings(MainProxy main) {
        setSettings(new AppSettings());
        setMainActivity(main);
        setAppName(main.getString(R.string.app_name));
        setAppNameCompact(AppVersion.APP_NAME_COMPACT);
        setAppNameCompactShort(AppVersion.APP_NAME_COMPACT_SHORT);
        setAssetsURLPrefixFallback("http://cdn.outfit7.com/android/asset/");
        setSampleImage("splash/Default.webp");
        setFlurryApiKey(AppVersion.FLURRY_API_KEY);
        setFacebookApiKey("b6c5066966b96764abe321ba83832c40");
        setFacebookApiSecret("21198c311c7e67083f8e0df99887e330");
        setFacebookPageId("131197693565327");
        setFacebookAppId("102884676430461");
    }
}
