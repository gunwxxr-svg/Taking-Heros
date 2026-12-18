package com.adcolony.sdk;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.applovin.sdk.AppLovinEventParameters;
import com.applovin.sdk.AppLovinEventTypes;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryCommonEventParams;
import com.outfit7.talkingfriends.billing.PurchaseDatabase;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class AdColonyEventTracker {
    public static final String CUSTOM_EVENT_1 = "ADCT_CUSTOM_EVENT_1";
    public static final String CUSTOM_EVENT_2 = "ADCT_CUSTOM_EVENT_2";
    public static final String CUSTOM_EVENT_3 = "ADCT_CUSTOM_EVENT_3";
    public static final String CUSTOM_EVENT_4 = "ADCT_CUSTOM_EVENT_4";
    public static final String CUSTOM_EVENT_5 = "ADCT_CUSTOM_EVENT_5";
    public static final String LOGIN_DEFAULT = "ADCT_DEFAULT_LOGIN";
    public static final String LOGIN_FACEBOOK = "ADCT_FACEBOOK_LOGIN";
    public static final String LOGIN_GOOGLE = "ADCT_GOOGLE_LOGIN";
    public static final String LOGIN_LINKEDIN = "ADCT_LINKEDIN_LOGIN";
    public static final String LOGIN_OPENID = "ADCT_OPENID_LOGIN";
    public static final String LOGIN_TWITTER = "ADCT_TWITTER_LOGIN";
    public static final String REGISTRATION_CUSTOM = "ADCT_CUSTOM_REGISTRATION";
    public static final String REGISTRATION_DEFAULT = "ADCT_DEFAULT_REGISTRATION";
    public static final String REGISTRATION_FACEBOOK = "ADCT_FACEBOOK_REGISTRATION";
    public static final String REGISTRATION_GOOGLE = "ADCT_GOOGLE_REGISTRATION";
    public static final String REGISTRATION_LINKEDIN = "ADCT_LINKEDIN_REGISTRATION";
    public static final String REGISTRATION_OPENID = "ADCT_OPENID_REGISTRATION";
    public static final String REGISTRATION_TWITTER = "ADCT_TWITTER_REGISTRATION";
    public static final String SOCIAL_SHARING_CUSTOM = "ADCT_CUSTOM_SHARING";
    public static final String SOCIAL_SHARING_FACEBOOK = "ADCT_FACEBOOK_SHARING";
    public static final String SOCIAL_SHARING_FLICKR = "ADCT_FLICKR_SHARING";
    public static final String SOCIAL_SHARING_FOURSQUARE = "ADCT_FOURSQUARE_SHARING";
    public static final String SOCIAL_SHARING_GOOGLE = "ADCT_GOOGLE_SHARING";
    public static final String SOCIAL_SHARING_INSTAGRAM = "ADCT_INSTAGRAM_SHARING";
    public static final String SOCIAL_SHARING_LINKEDIN = "ADCT_LINKEDIN_SHARING";
    public static final String SOCIAL_SHARING_PINTEREST = "ADCT_PINTEREST_SHARING";
    public static final String SOCIAL_SHARING_SNAPCHAT = "ADCT_SNAPCHAT_SHARING";
    public static final String SOCIAL_SHARING_TUMBLR = "ADCT_TUMBLR_SHARING";
    public static final String SOCIAL_SHARING_TWITTER = "ADCT_TWITTER_SHARING";
    public static final String SOCIAL_SHARING_VIMEO = "ADCT_VIMEO_SHARING";
    public static final String SOCIAL_SHARING_VINE = "ADCT_VINE_SHARING";
    public static final String SOCIAL_SHARING_YOUTUBE = "ADCT_YOUTUBE_SHARING";
    private static final List<JSONObject> a = null;
    private static final int b = 200;

    static {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/AdColonyEventTracker;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/AdColonyEventTracker;-><clinit>()V");
            safedk_AdColonyEventTracker_clinit_c6ededc8b26ab0c103e6536a7bfcb071();
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColonyEventTracker;-><clinit>()V");
        }
    }

    static void safedk_AdColonyEventTracker_clinit_c6ededc8b26ab0c103e6536a7bfcb071() {
        a = Collections.synchronizedList(new ArrayList());
    }

    static void a(JSONObject jSONObject) {
        synchronized (a) {
            if (200 > a.size()) {
                a.add(jSONObject);
            }
        }
    }

    static void a() {
        if (!l.C().equals("")) {
            synchronized (a) {
                Iterator<JSONObject> it = a.iterator();
                while (it.hasNext()) {
                    ADCNative.EventTracker__logEvent(it.next());
                }
                a.clear();
            }
        }
    }

    static boolean b() {
        boolean z;
        synchronized (a) {
            z = a.size() != 0;
        }
        return z;
    }

    public static void logTransaction(@Nullable String itemId, @Nullable Integer quantity, @Nullable Double price, @Nullable String currencyCode, @Nullable String receipt, @Nullable String store, @Nullable String description) {
        if (!a(description, "logTransaction")) {
            if (currencyCode != null && currencyCode.length() != 3) {
                new aa.a().a("Event logCreditsSpentWithName currency code is specified, but a three-letter ISO 4217 code, (e.g.: 'USD'). Event will not be sent.").a(aa.g);
                return;
            }
            HashMap map = new HashMap();
            map.put("item_id", itemId);
            map.put(PurchaseDatabase.PURCHASED_QUANTITY_COL, String.valueOf(quantity));
            map.put("price", String.valueOf(price));
            map.put("currency_code", currencyCode);
            map.put(BigQueryCommonEventParams.EventId.Receipt, receipt);
            map.put("store", store);
            map.put("description", description);
            logEvent("transaction", map);
        }
    }

    public static void logCreditsSpent(@Nullable String name, @Nullable Integer quantity, @Nullable Double value, @Nullable String currencyCode) {
        if (currencyCode != null && currencyCode.length() != 3) {
            new aa.a().a("Event logCreditsSpentWithName currency code is specified, but a three-letter ISO 4217 code, (e.g.: 'USD'). Event will not be sent.").a(aa.g);
            return;
        }
        HashMap map = new HashMap();
        map.put("name", name);
        map.put(PurchaseDatabase.PURCHASED_QUANTITY_COL, String.valueOf(quantity));
        map.put("value", String.valueOf(value));
        map.put("currency_code", currencyCode);
        logEvent("credits_spent", map);
    }

    public static void logPaymentInfoAdded() {
        logEvent("payment_info_added");
    }

    public static void logAchievementUnlocked(@Nullable String description) {
        if (!a(description, "logAchievementUnlocked")) {
            HashMap map = new HashMap();
            map.put("description", description);
            logEvent("achievement_unlocked", map);
        }
    }

    public static void logLevelAchieved(@Nullable Integer levelAchieved) {
        HashMap map = new HashMap();
        map.put("level_achieved", String.valueOf(levelAchieved));
        logEvent("level_achieved", map);
    }

    public static void logAppRated() {
        logEvent("app_rated");
    }

    public static void logActivated() {
        logEvent("activated");
    }

    public static void logTutorialCompleted() {
        logEvent("tutorial_completed");
    }

    public static void logSocialSharingEvent(@Nullable String network, @Nullable String description) {
        if (!a(description, "logSocialSharingEvent")) {
            HashMap map = new HashMap();
            map.put("network", network);
            map.put("description", description);
            logEvent("social_sharing_event", map);
        }
    }

    public static void logRegistrationCompleted(@Nullable String method, @Nullable String description) {
        if (!a(description, "logRegistrationCompleted")) {
            HashMap map = new HashMap();
            map.put("method", method);
            map.put("description", description);
            logEvent("registration_completed", map);
        }
    }

    public static void logCustomEvent(@Nullable String event, @Nullable String description) {
        if (!a(description, "logCustomEvent")) {
            HashMap map = new HashMap();
            map.put("event", event);
            map.put("description", description);
            logEvent("custom_event", map);
        }
    }

    public static void logAddToCart(@Nullable String itemId) {
        HashMap map = new HashMap();
        map.put("item_id", itemId);
        logEvent("add_to_cart", map);
    }

    public static void logAddToWishlist(@Nullable String itemId) {
        HashMap map = new HashMap();
        map.put("item_id", itemId);
        logEvent("add_to_wishlist", map);
    }

    public static void logCheckoutInitiated() {
        logEvent("checkout_initiated");
    }

    public static void logContentView(@Nullable String contentId, @Nullable String contentType) {
        HashMap map = new HashMap();
        map.put(AppLovinEventParameters.CONTENT_IDENTIFIER, contentId);
        map.put("content_type", contentType);
        logEvent("content_view", map);
    }

    public static void logInvite() {
        logEvent(AppLovinEventTypes.USER_SENT_INVITATION);
    }

    public static void logLogin(@Nullable String method) {
        HashMap map = new HashMap();
        map.put("method", method);
        logEvent(AppLovinEventTypes.USER_LOGGED_IN, map);
    }

    public static void logReservation() {
        logEvent(AppLovinEventTypes.USER_CREATED_RESERVATION);
    }

    public static void logSearch(@Nullable String searchString) {
        if (searchString != null && searchString.length() > 512) {
            new aa.a().a("logSearch searchString cannot exceed 512 characters. Event will ").a("not be sent.").a(aa.g);
            return;
        }
        HashMap map = new HashMap();
        map.put("search_string", searchString);
        logEvent(AppLovinEventTypes.USER_EXECUTED_SEARCH, map);
    }

    public static void logEvent(@Nullable String eventName) {
        logEvent(eventName, null);
    }

    public static void logEvent(@NonNull String eventName, @Nullable HashMap<String, String> payload) {
        JSONObject jSONObjectA = y.a();
        y.a(jSONObjectA, TJAdUnitConstants.PARAM_PLACEMENT_NAME, eventName);
        JSONObject jSONObjectA2 = y.a();
        if (payload != null) {
            for (Map.Entry<String, String> entry : payload.entrySet()) {
                if (entry.getValue() != null && !entry.getValue().equals("null")) {
                    y.a(jSONObjectA2, entry.getKey(), entry.getValue());
                }
            }
        }
        b(jSONObjectA2);
        y.a(jSONObjectA, "payload", jSONObjectA2);
        ADCNative.EventTracker__logEvent(jSONObjectA);
    }

    private static void b(JSONObject jSONObject) {
        y.a(jSONObject, "timezone", TimeZone.getDefault().getID());
        y.a(jSONObject, "action_time", String.valueOf(Math.round(System.currentTimeMillis() / 1000)));
    }

    private static boolean a(String str, String str2) {
        if (str == null || str.length() <= 512) {
            return false;
        }
        new aa.a().a("Description of event ").a(str2).a(" must be less").a(" than 512 characters").a(aa.g);
        return true;
    }
}
