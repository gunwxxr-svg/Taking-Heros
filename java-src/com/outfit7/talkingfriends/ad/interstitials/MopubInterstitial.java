package com.outfit7.talkingfriends.ad.interstitials;

import android.app.Activity;
import com.mopub.mobileads.MoPubErrorCode;
import com.mopub.mobileads.MoPubInterstitial;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.ad.AdManager;
import com.outfit7.talkingfriends.ad.AdParams;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.outfit7.talkingfriends.ad.Interstitial;
import com.outfit7.talkingfriends.ad.MoPubAdProvider;
import com.outfit7.talkingfriends.ad.O7AdInfo;
import com.outfit7.talkingfriends.exceptions.AgeGateNotPassedException;
import com.outfit7.talkingfriends.exceptions.MissingAdProviderIdException;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.io.IOException;
import java.util.Locale;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public class MopubInterstitial extends BaseInterstitial.BaseAd<GridParams> implements BaseInterstitial.Ads, MoPubInterstitial.InterstitialAdListener {
    private static final String TAG = Logger.createTag(MopubInterstitial.class, "MopubInterstitial");
    private static String mInstalledApps;
    private Condition cond;
    private Lock lock;
    private O7AdInfo mAdInfo;
    private Interstitial mInterstitial;
    private MoPubInterstitial mMopub;
    private volatile MopubType mType;

    public static void safedk_MoPubInterstitial_destroy_1a9a50238563544dbb094486c595f961(MoPubInterstitial p0) {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubInterstitial;->destroy()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubInterstitial;->destroy()V");
            p0.destroy();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubInterstitial;->destroy()V");
        }
    }

    public static MoPubInterstitial safedk_MoPubInterstitial_init_a7393241585667bb96ace3f6a2ae0e64(Activity p0, String p1) {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubInterstitial;-><init>(Landroid/app/Activity;Ljava/lang/String;)V");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubInterstitial;-><init>(Landroid/app/Activity;Ljava/lang/String;)V");
        MoPubInterstitial moPubInterstitial = new MoPubInterstitial(p0, p1);
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubInterstitial;-><init>(Landroid/app/Activity;Ljava/lang/String;)V");
        return moPubInterstitial;
    }

    public static boolean safedk_MoPubInterstitial_isReady_b313eebbe60f521cfc945f4f94b2c55b(MoPubInterstitial p0) {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubInterstitial;->isReady()Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubInterstitial;->isReady()Z");
        boolean zIsReady = p0.isReady();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubInterstitial;->isReady()Z");
        return zIsReady;
    }

    public static void safedk_MoPubInterstitial_setInterstitialAdListener_3fc04eca56567ef92d1126b8a1593674(MoPubInterstitial p0, MoPubInterstitial.InterstitialAdListener p1) {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubInterstitial;->setInterstitialAdListener(Lcom/mopub/mobileads/MoPubInterstitial$InterstitialAdListener;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubInterstitial;->setInterstitialAdListener(Lcom/mopub/mobileads/MoPubInterstitial$InterstitialAdListener;)V");
            p0.setInterstitialAdListener(p1);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubInterstitial;->setInterstitialAdListener(Lcom/mopub/mobileads/MoPubInterstitial$InterstitialAdListener;)V");
        }
    }

    public static boolean safedk_MoPubInterstitial_show_8d1fd2b3f1ea47f767dc0c1b8bee43bb(MoPubInterstitial p0) {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubInterstitial;->show()Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubInterstitial;->show()Z");
        boolean zShow = p0.show();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubInterstitial;->show()Z");
        return zShow;
    }

    public static MoPubErrorCode safedk_getSField_MoPubErrorCode_NO_FILL_1fbe3a1acae7fea251c1430eaafa7ed8() {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: SField> Lcom/mopub/mobileads/MoPubErrorCode;->NO_FILL:Lcom/mopub/mobileads/MoPubErrorCode;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (MoPubErrorCode) DexBridge.generateEmptyObject("Lcom/mopub/mobileads/MoPubErrorCode;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubErrorCode;->NO_FILL:Lcom/mopub/mobileads/MoPubErrorCode;");
        MoPubErrorCode moPubErrorCode = MoPubErrorCode.NO_FILL;
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubErrorCode;->NO_FILL:Lcom/mopub/mobileads/MoPubErrorCode;");
        return moPubErrorCode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MopubInterstitial(Interstitial interstitial, MopubType type) {
        super();
        interstitial.getClass();
        this.lock = new ReentrantLock();
        this.cond = this.lock.newCondition();
        this.mType = MopubType.NORMAL;
        this.mInterstitial = interstitial;
        this.mType = type;
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.BaseAd, com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public void init() {
        super.init();
        if (getId(false) == null) {
            throw new MissingAdProviderIdException(this);
        }
        if (this.mType.is13plus) {
            this.mInterstitial.getAdManagerCallback().getAdManager();
            if (!AdManager.canUseOver13AdPositions()) {
                throw new AgeGateNotPassedException(this);
            }
        }
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public BaseInterstitial.Ads newInstance() throws Throwable {
        if (this.mMopub != null) {
            safedk_MoPubInterstitial_destroy_1a9a50238563544dbb094486c595f961(this.mMopub);
        }
        if (mInstalledApps == null) {
            try {
                String gridData = Util.retrieveData(this.mInterstitial.adManagerCallback.getActivity(), "gridData");
                mInstalledApps = Util.getIas(this.mInterstitial.adManagerCallback.getActivity(), gridData);
            } catch (IOException e) {
            }
        }
        this.mAdInfo = AdManager.getAdInfo(getActivity());
        return new MopubInterstitial(this.mInterstitial, this.mType).copyGridParams(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean canUseTwitter() {
        this.mInterstitial.adManagerCallback.getAdManager();
        return AdManager.canUseOver13AdPositions();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getKeywords() {
        return MoPubAdProvider.stringifyKeywordParams(MoPubAdProvider.getKeywordParams(this.mType.is13plus));
    }

    private String getId(boolean isTestMode) {
        if (!isTestMode && getGridParams().placement != null) {
            return getGridParams().placement;
        }
        switch (this.mType) {
            case FIRST:
                if (!isTestMode) {
                    String id = AdParams.MoPub.interstitialMopubFirstUnitID;
                    return id;
                }
                String id2 = AdParams.MoPub.testInterstitialUnitID;
                return id2;
            case NORMAL:
                if (!isTestMode) {
                    String id3 = AdParams.MoPub.interstitialUnitID;
                    return id3;
                }
                String id4 = AdParams.MoPub.testInterstitialUnitID;
                return id4;
            case VIDEO:
                if (!isTestMode) {
                    String id5 = AdParams.MoPub.interstitialVideoUnitID;
                    return id5;
                }
                String id6 = AdParams.MoPub.testInterstitialVideoUnitID;
                return id6;
            case TWITTER:
                if (!isTestMode) {
                    String id7 = AdParams.MoPub.twitterInterstitialUnitID;
                    return id7;
                }
                String id8 = AdParams.MoPub.testInterstitialUnitID;
                return id8;
            case TWITTER_VIDEO:
                if (isTestMode) {
                    String id9 = AdParams.MoPub.testInterstitialVideoUnitID;
                    return id9;
                }
                String id10 = AdParams.MoPub.twitterInterstitialVideoUnitID;
                return id10;
            default:
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void setup() {
        if (this.mMopub == null) {
            Activity activity = this.mInterstitial.adManagerCallback.getActivity();
            this.mMopub = safedk_MoPubInterstitial_init_a7393241585667bb96ace3f6a2ae0e64(activity, getId(isInTestMode()));
            String name = "mopub" + (MopubType.NORMAL != this.mType ? "-" + this.mType.name().toLowerCase(Locale.US) : "");
            if (this.mType == MopubType.TWITTER_VIDEO) {
                name = "mopub-twitter-video";
            }
            MopubInterstitial adProvider = (MopubInterstitial) Interstitial.getAdProviderList().get(name);
            adProvider.mMopub = this.mMopub;
            safedk_MoPubInterstitial_setInterstitialAdListener_3fc04eca56567ef92d1126b8a1593674(this.mMopub, this);
        }
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public void fetchAd() {
        new Thread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.interstitials.MopubInterstitial.1
            @Override // java.lang.Runnable
            public void run() {
                MopubInterstitial.this.mInterstitial.adManagerCallback.getAdManager();
                final O7AdInfo o7AdInfo = AdManager.getAdInfo(MopubInterstitial.this.mInterstitial.adManagerCallback.getActivity());
                final String mopubKwd = MopubInterstitial.this.getKeywords();
                MopubInterstitial.this.getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.interstitials.MopubInterstitial.1.1
                    public static void safedk_MoPubInterstitial_load_2d285f37c11a6505bdc36c5b4e45ef92(MoPubInterstitial p0) {
                        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubInterstitial;->load()V");
                        if (DexBridge.isSDKEnabled("com.mopub")) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubInterstitial;->load()V");
                            p0.load();
                            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubInterstitial;->load()V");
                        }
                    }

                    public static void safedk_MoPubInterstitial_setKeywords_adf87a81909a4c92fa41fa790d529516(MoPubInterstitial p0, String p1) {
                        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubInterstitial;->setKeywords(Ljava/lang/String;)V");
                        if (DexBridge.isSDKEnabled("com.mopub")) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubInterstitial;->setKeywords(Ljava/lang/String;)V");
                            p0.setKeywords(p1);
                            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubInterstitial;->setKeywords(Ljava/lang/String;)V");
                        }
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        if (!MopubInterstitial.this.mType.is13plus || (MopubInterstitial.this.canUseTwitter() && !o7AdInfo.isLAT)) {
                            MopubInterstitial.this.setup();
                            Logger.debug(MopubInterstitial.TAG, "fetchAd() mopub keywords for type %s are %s", MopubInterstitial.this.mType, mopubKwd);
                            safedk_MoPubInterstitial_setKeywords_adf87a81909a4c92fa41fa790d529516(MopubInterstitial.this.mMopub, mopubKwd);
                            safedk_MoPubInterstitial_load_2d285f37c11a6505bdc36c5b4e45ef92(MopubInterstitial.this.mMopub);
                            return;
                        }
                        Logger.debug(MopubInterstitial.TAG, "can't use twitter");
                        MopubInterstitial.this.adFailed(3);
                    }
                });
            }
        }).start();
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public boolean showAd() {
        Logger.debug(TAG, "showAd()");
        if (this.mMopub == null) {
            Logger.error(TAG, "showAd: %s mMopub object is null", (Object) TAG);
            return false;
        }
        if (!safedk_MoPubInterstitial_isReady_b313eebbe60f521cfc945f4f94b2c55b(this.mMopub)) {
            Logger.error(TAG, "showAd: %s SDK says we have no ad to show", (Object) TAG);
            return false;
        }
        int i = this.adShown;
        this.adShown = i + 1;
        if (i > 0) {
            Logger.debug(TAG, "%s showAd() adShown count is bigger than 0 returning: %s", TAG, Integer.valueOf(this.adShown - 1));
            return false;
        }
        getAdManager().checkIfInterstitialWillBeShown(getName());
        safedk_MoPubInterstitial_show_8d1fd2b3f1ea47f767dc0c1b8bee43bb(this.mMopub);
        this.mInterstitial.adManagerCallback.logEvent("FullPageAdShown", "adProvider", "mopub");
        return true;
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public boolean haveAd() {
        return this.mMopub != null && safedk_MoPubInterstitial_isReady_b313eebbe60f521cfc945f4f94b2c55b(this.mMopub) && this.adShown <= 0;
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.BaseAd, com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public String getName() {
        String name = super.getName() + (MopubType.NORMAL != this.mType ? "-" + this.mType.name().toLowerCase(Locale.US) : "");
        return name;
    }

    @Override // com.mopub.mobileads.MoPubInterstitial.InterstitialAdListener
    public void onInterstitialLoaded(MoPubInterstitial interstitial) {
        Logger.debug(TAG, "onInterstitialLoaded");
        adLoaded();
    }

    @Override // com.mopub.mobileads.MoPubInterstitial.InterstitialAdListener
    public void onInterstitialFailed(MoPubInterstitial interstitial, MoPubErrorCode errorCode) {
        Logger.debug(TAG, "onInterstitialFailed = %s", (Object) errorCode);
        adFailed(errorCode == safedk_getSField_MoPubErrorCode_NO_FILL_1fbe3a1acae7fea251c1430eaafa7ed8() ? 1 : 3);
    }

    @Override // com.mopub.mobileads.MoPubInterstitial.InterstitialAdListener
    public void onInterstitialShown(MoPubInterstitial interstitial) {
        Logger.debug(TAG, "onInterstitialShown");
    }

    @Override // com.mopub.mobileads.MoPubInterstitial.InterstitialAdListener
    public void onInterstitialClicked(MoPubInterstitial interstitial) {
        Logger.debug(TAG, "onInterstitialClicked");
        logClickedEvent();
    }

    @Override // com.mopub.mobileads.MoPubInterstitial.InterstitialAdListener
    public void onInterstitialDismissed(MoPubInterstitial interstitial) {
        Logger.debug(TAG, "onInterstitialDismissed");
        logClosedEvent();
    }

    public enum MopubType {
        FIRST,
        VIDEO,
        NORMAL,
        TWITTER(true),
        TWITTER_VIDEO(true);

        private final boolean is13plus;

        MopubType() {
            this(false);
        }

        MopubType(boolean is13plus) {
            this.is13plus = is13plus;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class GridParams extends BaseAdManager.GridParams implements NonObfuscatable {
        public String placement;

        @Override // com.outfit7.talkingfriends.ad.BaseAdManager.GridParams
        protected String getParams() {
            return "placement=" + this.placement;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.BaseAd
    public GridParams newGridParams() {
        return new GridParams();
    }
}
