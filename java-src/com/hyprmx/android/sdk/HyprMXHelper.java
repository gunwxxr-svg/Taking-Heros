package com.hyprmx.android.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.webkit.WebSettings;
import com.hyprmx.android.sdk.api.data.Offer;
import com.hyprmx.android.sdk.utility.HyprMXConstants;
import com.hyprmx.android.sdk.utility.HyprMXErrorType;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.HyprMXViewUtilities;
import com.hyprmx.android.sdk.utility.ManifestUtils;
import com.hyprmx.android.sdk.utility.Utils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class HyprMXHelper {
    public static final int HYPRMX_ACTIVITY_REQUEST_CODE = 17;
    public static final int OFFER_CANCELLED = 2;
    public static final int OFFER_COMPLETED = 1;
    public static final int REQUIRED_INFO_BACK_PRESS = 4;
    public static final int REQUIRED_INFO_ENTERED = 3;
    static WeakReference<HyprMXPresentation> a;
    private static HyprMXHelper d;
    private static volatile Context e;
    private static HyprMXOfferHolder f;
    private static ApiHelper g;
    private static CacheManager h;
    boolean b;
    private volatile boolean c = false;
    private final String i;
    private final String j;
    private final String k;
    private volatile String l;
    private boolean m;
    private final MraidPreloadManager n;
    private List<HyprMXReward> o;

    public interface HyprMXListener {
        @Deprecated
        void onNoContentAvailable();

        void onOfferCancelled(Offer offer);

        void onOfferCompleted(Offer offer);

        @Deprecated
        void onUserOptedOut();
    }

    public static Serializable safedk_Intent_getSerializableExtra_3e67601d4fb9fa07541e7aac144ad4d5(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;");
        return p0 == null ? (Serializable) DexBridge.generateEmptyObject("Ljava/io/Serializable;") : p0.getSerializableExtra(p1);
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    public static synchronized HyprMXHelper getInstance(Context context, String distributorId, String propertyId, String userId, boolean shouldPreCache) throws IllegalArgumentException {
        Utils.checkRunningOnMainThread();
        if (context == null || distributorId == null || propertyId == null || userId == null) {
            throw new IllegalArgumentException("context, distributorId, userId and propertyId must be non-null");
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("hyprmx_prefs_internal", 0);
        String string = sharedPreferences.getString("distributor_id", null);
        String string2 = sharedPreferences.getString("property_id", null);
        String string3 = sharedPreferences.getString("user_id", null);
        if (d == null || !distributorId.equals(string) || !propertyId.equals(string2) || !userId.equals(string3)) {
            e = context.getApplicationContext();
            DependencyHolder.a();
            HyprMXOfferHolder hyprMXOfferHolderC = DependencyHolder.c();
            DependencyHolder.a();
            ApiHelper apiHelperD = DependencyHolder.d();
            DependencyHolder.a();
            HyprMXHelper hyprMXHelper = new HyprMXHelper(distributorId, propertyId, userId, hyprMXOfferHolderC, apiHelperD, DependencyHolder.b());
            d = hyprMXHelper;
            hyprMXHelper.a(shouldPreCache);
        }
        return d;
    }

    public static synchronized HyprMXHelper getInstance(Context context, String distributorId, String propertyId, String userId) throws IllegalArgumentException {
        return getInstance(context, distributorId, propertyId, userId, true);
    }

    public static synchronized HyprMXHelper getInstance() {
        if (d == null) {
            HyprMXLog.e("HyprMXHelper is uninitialized. Make sure you call getInstance with options first!");
        }
        return d;
    }

    public void setRewards(HyprMXReward[] rewards) {
        String strA;
        int i = 0;
        Utils.checkRunningOnMainThread();
        SharedPreferences.Editor editorEdit = e.getSharedPreferences("hyprmx_prefs_internal", 0).edit();
        if (rewards != null) {
            this.o = Arrays.asList(rewards);
            Iterator<HyprMXReward> it = this.o.iterator();
            while (true) {
                int i2 = i;
                if (it.hasNext()) {
                    try {
                        strA = HyprMXReward.a(it.next());
                    } catch (JSONException e2) {
                        HyprMXLog.e("Exception attemping to deserialize HyprMXReward from JSON String", e2);
                        strA = null;
                    }
                    editorEdit.putString("hyprmx_rewards" + i2, strA);
                    i = i2 + 1;
                } else {
                    editorEdit.putInt("hyprmx_rewards_size", i2);
                    editorEdit.apply();
                    return;
                }
            }
        }
    }

    public List<HyprMXReward> getRewardsList() {
        Utils.assertRunningOnMainThread();
        return this.o;
    }

    @Deprecated
    public HyprMXReward[] getRewards() {
        Utils.assertRunningOnMainThread();
        return this.o != null ? (HyprMXReward[]) this.o.toArray(new HyprMXReward[this.o.size()]) : new HyprMXReward[0];
    }

    public static void processActivityResult(Activity activity, int requestCode, int resultCode, Intent data, HyprMXListener listener) {
        String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412;
        Offer offer;
        HyprMXPresentation hyprMXPresentation;
        Utils.assertRunningOnMainThread();
        if (getInstance() == null) {
            HyprMXLog.w("HyprMXHelper instance is null.");
            a(activity);
        }
        if (com.hyprmx.android.sdk.activity.DependencyHolder.getInstance().getHyprMXOfferHolder() == null) {
            HyprMXLog.e("HyprMXOfferHolder instance from DependencyHolder is null. This should never happen.");
            a(activity);
            Utils.assertThisShouldNeverBeCalled("HyprMXOfferHolder instance from DependencyHolder is null. This should never happen.");
        }
        if (a != null && (hyprMXPresentation = a.get()) != null) {
            hyprMXPresentation.a = true;
        }
        if (requestCode == 17) {
            HyprMXLog.v("Got a HyprMX result: " + resultCode);
            if (data != null) {
                offer = (Offer) safedk_Intent_getSerializableExtra_3e67601d4fb9fa07541e7aac144ad4d5(data, HyprMXConstants.OFFER_KEY);
                strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(data, HyprMXConstants.VIEWING_ID_KEY);
            } else {
                HyprMXLog.v("Data was NULL, no offer.");
                strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 = null;
                offer = null;
            }
            if (resultCode == 1 && offer == null) {
                HyprMXLog.w("Offer completed but offer is null.\nSetting result code to \"Canceled\"");
                g.sendClientError(HyprMXErrorType.HYPRErrorTypeSDKInternalError, "No offer object specified with \"offer completed\" result", 5);
                resultCode = 2;
            }
            switch (resultCode) {
                case 1:
                    HyprMXLog.v("offer completed");
                    f.offerHasBeenShown();
                    a(offer, strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412);
                    listener.onOfferCompleted(offer);
                    break;
                case 2:
                    HyprMXLog.v("offer canceled");
                    f.offerHasBeenShown();
                    a(offer, strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412);
                    listener.onOfferCancelled(offer);
                    break;
                case 3:
                    HyprMXViewUtilities.handleTransition(activity, null, false);
                    break;
                case 4:
                    HyprMXViewUtilities.handleTransition(activity, null, true);
                    break;
                default:
                    HyprMXLog.w("invalid result code: " + resultCode);
                    HyprMXLog.v("offer canceled");
                    f.offerHasBeenShown();
                    a(offer, strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412);
                    listener.onOfferCancelled(offer);
                    break;
            }
        }
    }

    public String getDistributorId() {
        return this.j;
    }

    public String getPropertyId() {
        return this.k;
    }

    public void setRequiredInformation(HashMap<String, String> info) {
        Utils.assertRunningOnMainThread();
        for (String str : info.keySet()) {
            f.addToRequiredInformation(str, info.get(str));
        }
    }

    public void setUserId(String userId) {
        Utils.assertRunningOnMainThread();
        this.l = userId;
        if (this.b) {
            a(this.j, userId);
        }
        f.offerHasBeenShown();
        this.n.clearPreloadedMraidOffer(false);
    }

    private HyprMXHelper(String distributorId, String propertyId, String userId, HyprMXOfferHolder hyprMXOfferHolder, ApiHelper apiHelper, CacheManager cacheManager) {
        Utils.assertRunningOnMainThread();
        if (TextUtils.isEmpty(userId)) {
            throw new IllegalArgumentException("User Id cannot be null or empty.");
        }
        if (TextUtils.isEmpty(distributorId)) {
            throw new IllegalArgumentException("Distributor ID cannot be null or empty.");
        }
        if (TextUtils.isEmpty(propertyId)) {
            throw new IllegalArgumentException("Property ID cannot be null or empty.");
        }
        this.j = distributorId;
        this.k = propertyId;
        this.l = userId;
        this.i = b(e);
        this.o = new ArrayList();
        h = cacheManager;
        g = apiHelper;
        f = hyprMXOfferHolder;
        this.n = new MraidPreloadManager(com.hyprmx.android.sdk.activity.DependencyHolder.getInstance().getHandler());
    }

    private void a(boolean z) {
        Utils.assertRunningOnMainThread();
        DependencyHolder.a().b = g;
        DependencyHolder.a().c = h;
        DependencyHolder.a().a = f;
        DependencyHolder.a().d = this.n;
        com.hyprmx.android.sdk.vast.DependencyHolder.getInstance().setApiHelper(g);
        com.hyprmx.android.sdk.vast.DependencyHolder.getInstance().setCacheManager(h);
        com.hyprmx.android.sdk.utility.DependencyHolder.getInstance().setHyprMXOfferHolder(f);
        com.hyprmx.android.sdk.utility.DependencyHolder.getInstance().setApiHelper(g);
        com.hyprmx.android.sdk.api.data.DependencyHolder.getInstance().setApiHelper(g);
        com.hyprmx.android.sdk.activity.DependencyHolder.getInstance().resetInstanceFields();
        com.hyprmx.android.sdk.activity.DependencyHolder.getInstance().setApiHelper(g);
        com.hyprmx.android.sdk.activity.DependencyHolder.getInstance().setHyprMXOfferHolder(f);
        com.hyprmx.android.sdk.activity.DependencyHolder.getInstance().setCacheManager(h);
        com.hyprmx.android.sdk.activity.DependencyHolder.getInstance().setMraidPreloadManager(this.n);
        if (Utils.isBuildVersionUnsupported()) {
            HyprMXLog.i("Request failed because HyprMX SDK supports api 19 and above.");
            return;
        }
        Context context = e;
        Utils.assertRunningOnMainThread();
        h.loadCacheJournalFromDisk(context, new CacheManager.CacheLoadListener() { // from class: com.hyprmx.android.sdk.HyprMXHelper.1
            @Override // com.hyprmx.android.sdk.CacheManager.CacheLoadListener
            public final void onCacheJournalLoaded() {
                Utils.assertRunningOnMainThread();
                HyprMXHelper.this.b = true;
                HyprMXLog.d("onCacheJournalLoaded");
                HyprMXHelper.this.a(HyprMXHelper.this.j, HyprMXHelper.this.l);
                HyprMXHelper.a();
                HyprMXHelper.a(HyprMXHelper.this.j, HyprMXHelper.this.k, HyprMXHelper.this.l);
                if (HyprMXHelper.this.m) {
                    HyprMXHelper.f.requestOffers("start");
                }
            }
        });
        this.m = z;
        ManifestUtils.checkAndDisplayWarningForMissingActivities(e);
        ManifestUtils.checkAndDisplayWarningForMissingPermissions(e);
        e.getApplicationInfo().flags &= 2;
        this.c = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2) {
        Utils.assertRunningOnMainThread();
        SharedPreferences sharedPreferences = e.getSharedPreferences("hyprmx_prefs_internal", 0);
        String string = sharedPreferences.getString("distributor_id", null);
        String string2 = sharedPreferences.getString("user_id", null);
        if (!str.equals(string) || !str2.equals(string2)) {
            if (this.k != null && !this.k.equals("1111testcache1111")) {
                h.clearCache(getContext());
            }
            sharedPreferences.edit().putString("distributor_id", str).putString("user_id", str2).apply();
        }
    }

    private static String b(Context context) {
        Utils.assertRunningOnMainThread();
        try {
            Class.forName("org.robolectric.Robolectric");
            return "RobolectricUserAgent";
        } catch (ClassNotFoundException e2) {
            if (Build.VERSION.SDK_INT >= 19) {
                try {
                    return WebSettings.getDefaultUserAgent(context).replace("\n", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                } catch (AndroidRuntimeException e3) {
                    HyprMXLog.e("WebView may have been updated while app was in session.");
                    return "";
                }
            }
            return null;
        }
    }

    public String getUserAgent() {
        return this.i;
    }

    public static Context getContext() {
        return e;
    }

    public String getUserId() {
        return this.l;
    }

    protected static void a(Context context) {
        HyprMXReward hyprMXRewardFromJson;
        HyprMXLog.d("Reinitializing HyprMX SDK.");
        if (context == null) {
            HyprMXLog.e("Activity passed in is null");
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("hyprmx_prefs_internal", 0);
        String string = sharedPreferences.getString("distributor_id", null);
        String string2 = sharedPreferences.getString("property_id", null);
        String string3 = sharedPreferences.getString("user_id", null);
        if (string == null || string2 == null) {
            HyprMXLog.e("savedDistributorId and savedPropertyId must not be null");
            return;
        }
        e = context.getApplicationContext();
        DependencyHolder.a();
        HyprMXOfferHolder hyprMXOfferHolderC = DependencyHolder.c();
        DependencyHolder.a();
        ApiHelper apiHelperD = DependencyHolder.d();
        DependencyHolder.a();
        HyprMXHelper hyprMXHelper = new HyprMXHelper(string, string2, string3, hyprMXOfferHolderC, apiHelperD, DependencyHolder.b());
        d = hyprMXHelper;
        hyprMXHelper.a(true);
        ArrayList arrayList = new ArrayList();
        int i = sharedPreferences.getInt("hyprmx_rewards_size", -1);
        if (i > 0) {
            for (int i2 = 0; i > i2; i2++) {
                try {
                    hyprMXRewardFromJson = HyprMXReward.fromJson(sharedPreferences.getString("hyprmx_rewards" + i2, null));
                } catch (JSONException e2) {
                    HyprMXLog.e("Exception attempting to deserialize HyprMXReward from JSON String", e2);
                    hyprMXRewardFromJson = null;
                }
                arrayList.add(hyprMXRewardFromJson);
            }
            d.o = arrayList;
        }
    }

    private static void a(Offer offer, String str) {
        if (offer != null && offer.type.equals("vast_video") && getInstance() != null) {
            f.requestOffers(ApiHelperImpl.POST_VIEW_RECHECK, offer.id, str);
        }
    }

    public boolean isInitialized() {
        return this.c;
    }

    static /* synthetic */ void a() {
        Utils.assertRunningOnMainThread();
        SharedPreferences sharedPreferences = e.getSharedPreferences("hyprmx_prefs_internal", 0);
        int i = sharedPreferences.getInt("vast_cache_version", 0);
        HyprMXLog.d("Saved HYPRMX_VAST_CACHE_VERSION: " + i);
        HyprMXLog.d("Current HYPRMX_VAST_CACHE_VERSION: 1");
        if (i == 1) {
            return;
        }
        h.clearCache(getContext());
        sharedPreferences.edit().putInt("vast_cache_version", 1).apply();
    }

    static /* synthetic */ void a(String str, String str2, String str3) {
        e.getSharedPreferences("hyprmx_prefs_internal", 0).edit().putString("distributor_id", str).putString("property_id", str2).putString("user_id", str3).apply();
    }
}
