package com.outfit7.talkingfriends.clips;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.widget.ProgressBar;
import android.widget.Toast;
import com.ironsource.sdk.constants.Constants;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.mopub.common.AdType;
import com.outfit7.ads.utils.preferences.AdsPreferenceUtil;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.ui.dialog.ImmersiveDialog;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.InterstitialTransitionScene;
import com.outfit7.talkingfriends.ad.AdManager;
import com.outfit7.talkingfriends.ad.AdProviderBase;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.outfit7.talkingfriends.ad.EventLogger;
import com.outfit7.talkingfriends.event.EventBus;
import com.outfit7.talkingfriends.event.EventListener;
import com.outfit7.talkingfriends.exceptions.AgeGateNotPassedException;
import com.outfit7.talkingfriends.exceptions.MissingAdProviderIdException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import org.codehaus.jackson.annotate.JsonProperty;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public abstract class BaseClipManager implements EventListener, EventLogger {
    static final String ALL_AVAILABLE = "All available";
    static final String GRID_ORDER = "Grid defined";
    private static List<String> _s2sProviders;
    private static final Handler handler;
    private static final HandlerThread handlerThread;
    private volatile boolean isResumed;
    private JSONResponse jsonResponse;
    private ClipProvider lastShown;
    private int loadCount;
    private Dialog mDialog;
    private long tmShown;
    private long tmStopLoading;
    private Toast toast;
    private static final String TAG = Logger.createTag(BaseClipManager.class, "BaseClipManager");
    public static long S2S_CLIP_LOAD_TIMEOUT_MILLISECONDS = 0;
    protected static int defaultClipPoints = 0;
    static Map<String, ClipProvider> availableProviders = new HashMap();
    protected boolean checkForZeroPoints = true;
    private boolean checkPointsOnLoadClip = false;
    private List<ClipProvider> providers = new LinkedList();
    private Queue<ClipProvider> availableClips = new LinkedList();
    private Queue<ClipProvider> availableClipsAsync = new LinkedList();
    private Object availableClipsMonitor = new Object();

    static /* synthetic */ int access$1506(BaseClipManager x0) {
        int i = x0.loadCount - 1;
        x0.loadCount = i;
        return i;
    }

    static {
        availableProviders.put("NoClips", new NoClips());
        _s2sProviders = new ArrayList(Arrays.asList("s2s:ironsource:12:{ }", "s2s:o7:4:{ }", "s2s:smaato:10:{ }", "s2s:smaato_13plus:10:{ }", "s2s:spotx:2:{ }", "s2s:inmobi:2:{ }", "s2s:pokkt:5:{ }", "s2s:pokkt_2nd:4:{ }", "s2s:superawesome:4:{ }", "s2s:smartstream_13plus:4:{ }", "s2s:aerserv:2:{ }", "s2s:zplay:4:{ }", "s2s:mytarget:3:{ }", "s2s:fyber:2:{ }", "s2s:machinezone_13plus:2:{ }", "s2s:loopme:4:{ }", "s2s:aerserv_13plus:2:{ }", "s2s:pokkt_13plus:4:{ }", "s2s:mpoint:2:{ }"));
        handlerThread = new HandlerThread("ClipManagerHandlerThread");
        handlerThread.start();
        handler = new Handler(handlerThread.getLooper());
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class JSONResponse implements NonObfuscatable {
        public Ad ad = new Ad();
        public List<String> adRewardsProviders;

        private JSONResponse() {
        }

        /* JADX INFO: loaded from: classes.dex */
        public static class Ad implements NonObfuscatable {
            public boolean useVideoClipPreloading = false;
            public Map<String, Cap> rewardedClipsCaps = new HashMap();
            public boolean s2sRewardedClipsInLandscape = true;

            @JsonProperty("rCLTS")
            public long rewardedClipLoadTimeoutSeconds = 10;

            @JsonProperty("rCPDS")
            public long rewardedClipPreloadDelaySeconds = 3;

            @JsonProperty("rCRWAVC")
            public boolean rewardedClipRestartWaterfallAfterVolatileClip = true;

            @JsonProperty("rCUVC")
            public boolean rewardedClipUseVolatileClips = true;

            @JsonProperty("rCVWS")
            public long rewardedClipVolatileWaitSeconds = 5;

            /* JADX INFO: loaded from: classes4.dex */
            public static class Cap implements NonObfuscatable {
                public float intervalHours;
                public int maxImpressions;

                public String toString() {
                    return "" + this.maxImpressions + "/" + this.intervalHours + "h(" + intervalAsMillis() + "ms)";
                }

                long intervalAsMillis() {
                    return (long) (this.intervalHours * 60.0f * 60.0f * 1000.0f);
                }
            }
        }

        String toJson() {
            try {
                return Util.ObjToJSONString(this);
            } catch (IOException e) {
                return null;
            }
        }
    }

    public BaseClipManager() {
        EventBus.getInstance().addListener(-13, this);
    }

    public static String[] getAvailableProviders() {
        Set<String> providerSet = new HashSet<>(availableProviders.keySet());
        for (String s : _s2sProviders) {
            BaseAdManager.DynamicAdParams nameParts = AdManager.dynamicSdkSetup(s);
            if (nameParts.isS2S) {
                providerSet.add("s2s:" + nameParts.name);
            }
        }
        List<String> providers = new LinkedList<>(providerSet);
        Collections.sort(providers, new Comparator<String>() { // from class: com.outfit7.talkingfriends.clips.BaseClipManager.1
            @Override // java.util.Comparator
            public int compare(String l, String r) {
                if (l.equalsIgnoreCase("NoClips")) {
                    return -1;
                }
                if (r.equalsIgnoreCase("NoClips")) {
                    return 1;
                }
                if (l.startsWith("s2s") && !r.startsWith("s2s")) {
                    return 1;
                }
                if (l.startsWith("s2s") || !r.startsWith("s2s")) {
                    return l.compareToIgnoreCase(r);
                }
                return -1;
            }
        });
        providers.add(0, "All available");
        providers.add(0, "Grid defined");
        providers.remove("FBClips");
        return (String[]) providers.toArray(new String[0]);
    }

    @Deprecated
    private void setCheckPointsOnLoadClip(boolean checkPointsOnLoadClip) {
        this.checkPointsOnLoadClip = checkPointsOnLoadClip;
    }

    private void setupS2S(List<String> ads) {
        if (ads != null) {
            for (String adProviderName : ads) {
                BaseAdManager.DynamicAdParams nameParts = AdManager.dynamicSdkSetup(adProviderName);
                if (nameParts.isS2S) {
                    S2SClips cp = (S2SClips) availableProviders.get("s2s:" + nameParts.name);
                    if (cp != null) {
                        if (nameParts.s2sVersion.equals(cp.getVersion()) && nameParts.params.equals(cp.getParams())) {
                            Logger.debug("==1600==", "Same params, not resetting %s", (Object) adProviderName);
                        } else {
                            Logger.debug("==1600==", "Cleaning up %s", (Object) adProviderName);
                            cp.cleanUp();
                        }
                    }
                    availableProviders.put("s2s:" + nameParts.name, new S2SClips(nameParts.name, nameParts.s2sVersion, nameParts.params).setVolatileWaitSeconds(this.jsonResponse.ad.rewardedClipVolatileWaitSeconds).setEventLogger(this));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loseBadProviders() {
    }

    private void addProvider(String provider) {
        if (provider != null) {
            BaseAdManager.DynamicAdParams params = AdManager.dynamicSdkSetup(provider);
            String provider2 = params.name;
            Logger.debug("==234==", "params = %s", (Object) params);
            ClipProvider cp = availableProviders.get((params.isS2S ? "s2s:" : "") + provider2);
            if (cp == null) {
                Logger.error(TAG, "addProvider(): clipProvider is null. Name: %s", (Object) provider2);
                return;
            }
            try {
                if (!cp.setupDone()) {
                    cp.setTimeout(this.jsonResponse.ad.rewardedClipLoadTimeoutSeconds * 1000);
                    cp.setClipManager(this);
                    cp.setGridParams(params.params);
                    cp.setup();
                    cp.setCheckPointsOnLoadClip(this.checkPointsOnLoadClip);
                    cp.setGridName((params.isS2S ? "s2s:" : "") + provider2);
                    cp.markSetupDone();
                }
                this.providers.add(cp);
            } catch (AgeGateNotPassedException e) {
                showMsg(e.getMessage());
                Logger.error(TAG, "", (Throwable) e);
            } catch (MissingAdProviderIdException e2) {
                showMsg(e2.getMessage());
                Logger.error(TAG, "", (Throwable) e2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupProviders(JSONResponse json) {
        try {
            BaseAdManager.AdManagerCallback adManagerCallback = AdManager.getAdManagerCallback();
            if (adManagerCallback.isInDebugMode()) {
                if (json.adRewardsProviders == null) {
                    json.adRewardsProviders = new ArrayList();
                }
                AdManager.addOrReplaceProviders(_s2sProviders, json.adRewardsProviders);
            }
            setupS2S(json.adRewardsProviders);
            SharedPreferences settings = AdManager.getAdManagerCallback().getPreferences();
            String selectedProvider = settings.getString(AdsPreferenceUtil.KEY_REWARDED_PREFERENCES, "Grid defined");
            Logger.debug(TAG, "Selected clip provider:%s", (Object) selectedProvider);
            if (!"Grid defined".equalsIgnoreCase(selectedProvider)) {
                if ("All available".equalsIgnoreCase(selectedProvider)) {
                    json.adRewardsProviders = new ArrayList(availableProviders.keySet());
                } else {
                    String selectedProvider2 = adManagerCallback.getAdManager().matchDebugAdproviderNameWithGridName(json.adRewardsProviders, selectedProvider);
                    json.adRewardsProviders = new ArrayList();
                    json.adRewardsProviders.add(AdManager.getHardcodedProviderInfo(selectedProvider2, _s2sProviders));
                    boolean useClipFallback = settings.getBoolean("useClipFallback", false);
                    if (useClipFallback) {
                        json.adRewardsProviders.add(AdManager.getHardcodedProviderInfo("s2s:smaato", _s2sProviders));
                    }
                }
            }
            if (json.adRewardsProviders != null) {
                this.providers.clear();
                Logger.debug(TAG, "Clip providers to be used:%s", (Object) json.adRewardsProviders);
                Logger.debug("==090==", "Clip providers to be used:%s", (Object) json.adRewardsProviders);
                for (String provider : json.adRewardsProviders) {
                    addProvider(provider);
                }
                Logger.debug("==090==", "Final clip providers to be used:%s", (Object) this.providers);
            }
        } catch (Exception e) {
            Logger.error(TAG, "setupProviders()", (Throwable) e);
        }
    }

    public void setup() {
        handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.clips.BaseClipManager.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    BaseClipManager.this.loseBadProviders();
                    BaseClipManager.this.providers = new LinkedList();
                    BaseClipManager.this.jsonResponse = (JSONResponse) Util.JSONToObj(AdManager.getAdManagerCallback().getActivity(), GridManager.FILE_JSON_RESPONSE, JSONResponse.class);
                    JSONResponse periodicAdResponse = (JSONResponse) AdManager.usePeriodicAdsOverGridAds(AdManager.getAdManagerCallback().getActivity(), JSONResponse.class);
                    if (periodicAdResponse != null) {
                        BaseClipManager.this.jsonResponse.adRewardsProviders = periodicAdResponse.adRewardsProviders;
                    }
                    BaseClipManager.S2S_CLIP_LOAD_TIMEOUT_MILLISECONDS = BaseClipManager.this.jsonResponse.ad.rewardedClipLoadTimeoutSeconds * 1000;
                    Logger.debug("==1010==", "setupProviders from jsonResponse");
                    BaseClipManager.this.setupProviders(BaseClipManager.this.jsonResponse);
                    if (Logger.isDebugEnabled()) {
                        Logger.debug("==000==", "setup():: we are using VideoClip preloading: %s", (Object) Boolean.valueOf(BaseClipManager.this.canUseVideoClipPreloading()));
                    }
                } catch (Exception e) {
                    Logger.error(BaseClipManager.TAG, "[setup()]", (Throwable) e);
                }
            }
        });
    }

    public void onResume() {
        this.isResumed = true;
        handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.clips.BaseClipManager.3
            @Override // java.lang.Runnable
            public void run() {
                for (ClipProvider cp : BaseClipManager.this.providers) {
                    cp.onResume();
                }
            }
        });
    }

    public void onPause() {
        this.isResumed = false;
        handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.clips.BaseClipManager.4
            @Override // java.lang.Runnable
            public void run() {
                for (ClipProvider cp : BaseClipManager.this.providers) {
                    cp.onPause();
                }
            }
        });
    }

    public void shouldCheckForZeroPoints(boolean checkForZeroPoints) {
        this.checkForZeroPoints = checkForZeroPoints;
    }

    public void setDefaultClipPoints(int clipPoints) {
        defaultClipPoints = clipPoints;
    }

    public int getDefaultClipPoints() {
        return defaultClipPoints;
    }

    public ClipProvider getCurrentProvider() {
        synchronized (this.availableClipsMonitor) {
            for (ClipProvider cp : this.availableClips) {
                if (cp.haveClip() && !cp.isVolatile()) {
                    return cp;
                }
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean clipAvailable() {
        for (ClipProvider cp : this.availableClips) {
            if (cp.haveClip() && !cp.isVolatile()) {
                return true;
            }
        }
        return false;
    }

    public boolean haveClip() {
        if (!Util.isOnline(AdManager.getAdManagerCallback().getActivity()) || !AdManager.getAdManagerCallback().useOffers()) {
            return false;
        }
        final C1C c = new C1C();
        synchronized (c) {
            handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.clips.BaseClipManager.5
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (c) {
                        for (ClipProvider cp : BaseClipManager.this.availableClips) {
                            C1C c1c = c;
                            boolean z = cp.haveClip() && !cp.isVolatile();
                            c1c.haveClip = z;
                            if (z) {
                                break;
                            }
                        }
                        c.notify();
                    }
                }
            });
            try {
                c.wait();
            } catch (InterruptedException e) {
            }
        }
        return c.haveClip;
    }

    /* JADX INFO: renamed from: com.outfit7.talkingfriends.clips.BaseClipManager$1C, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    class C1C {
        boolean haveClip;

        C1C() {
        }
    }

    public boolean haveClipASync() {
        boolean z = false;
        if (Util.isOnline(AdManager.getAdManagerCallback().getActivity()) && AdManager.getAdManagerCallback().useOffers() && this.loadCount <= 0) {
            synchronized (this.availableClipsAsync) {
                for (ClipProvider cp : this.availableClipsAsync) {
                    if (cp.haveClip() && !cp.isVolatile()) {
                        z = true;
                    }
                }
            }
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateAvailableClipsAsync() {
        synchronized (this.availableClipsMonitor) {
            synchronized (this.availableClipsAsync) {
                this.availableClipsAsync.clear();
                this.availableClipsAsync.addAll(this.availableClips);
                Logger.debug("==1430==", "availableClipsAsync = %s", (Object) this.availableClipsAsync);
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class CapData implements NonObfuscatable {
        private Set<String> applied = new HashSet();
        public Map<String, List<Long>> capData = new HashMap();
        private boolean ignoreSoftCaps;

        public String toString() {
            return "" + this.capData;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean shouldClearTms(String cp) {
            return (this.applied.contains(cp) || this.ignoreSoftCaps) ? false : true;
        }

        private void update(String cp, long tm) throws Throwable {
            update(cp, tm, shouldClearTms(cp));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void update(String cp, long tm, boolean shouldClearTms) throws Throwable {
            List<Long> tms = this.capData.get(cp);
            if (tms == null) {
                tms = new LinkedList<>();
                this.capData.put(cp, tms);
            }
            if (shouldClearTms) {
                tms.clear();
            }
            tms.add(Long.valueOf(tm));
            try {
                Util.ObjToJSON(AdManager.getAdManagerCallback().getActivity(), getClass().getName(), this);
                Logger.debug("==1430==", "Updating caps = %s", (Object) this);
            } catch (IOException e) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean apply(String cp, JSONResponse.Ad.Cap cap, long now) {
            return apply(cp, cap, now, 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean apply(String cp, JSONResponse.Ad.Cap cap, long now, int boost) {
            Logger.debug("==1430==", "id = %s", (Object) cp);
            if (cap == null) {
                return false;
            }
            this.applied.add(cp);
            List<Long> tms = this.capData.get(cp);
            Logger.debug("==1430==", "tms = %s", (Object) tms);
            if (tms == null || tms.isEmpty()) {
                return false;
            }
            long intervalStart = now - cap.intervalAsMillis();
            Logger.debug("==1430==", "+ tms = %s", (Object) tms);
            Iterator<Long> i = tms.iterator();
            while (i.hasNext()) {
                long tm = i.next().longValue();
                if (tm < intervalStart) {
                    i.remove();
                }
            }
            Logger.debug("==1430==", "- tms = %s", (Object) tms);
            Logger.debug("==1430==", "tms.size()     = %s", (Object) Integer.valueOf(tms.size()));
            Logger.debug("==1430==", "maxImpressions = %s", (Object) Integer.valueOf(cap.maxImpressions));
            Logger.debug("==1430==", "boost          = %s", (Object) Integer.valueOf(boost));
            return tms.size() >= cap.maxImpressions + boost;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CapData getCapData() {
        CapData capData = new CapData();
        if (!AdManager.getAdManagerCallback().isInDebugMode()) {
            try {
                capData = (CapData) Util.JSONToObj(AdManager.getAdManagerCallback().getActivity(), CapData.class.getName(), CapData.class);
                Logger.debug("==1430==", "capData = %s", (Object) capData);
                return capData;
            } catch (IOException e) {
                return capData;
            }
        }
        return capData;
    }

    /* JADX INFO: loaded from: classes5.dex */
    private class AdProviderSelector implements Runnable {
        private CapData capData;
        boolean forceVolatiles;
        boolean ignoreSoftCaps;
        private List<ClipProvider> initialProviders;
        int nProvidersInTheLastRun;
        long tm = System.currentTimeMillis();

        AdProviderSelector(boolean forceVolatiles) {
            this.forceVolatiles = forceVolatiles && BaseClipManager.this.jsonResponse.ad.rewardedClipRestartWaterfallAfterVolatileClip && BaseClipManager.this.jsonResponse.ad.rewardedClipUseVolatileClips;
        }

        private void setup() {
            this.capData = BaseClipManager.this.getCapData();
            this.initialProviders = new LinkedList(BaseClipManager.this.providers);
            Iterator<ClipProvider> i = this.initialProviders.iterator();
            while (i.hasNext()) {
                ClipProvider cp = i.next();
                String id = cp.getO7CallProviderID();
                Logger.debug("==1430==", "hard caps check, id = %s", (Object) id);
                JSONResponse.Ad.Cap cap = BaseClipManager.this.jsonResponse.ad.rewardedClipsCaps.get("!" + id);
                if (cap == null) {
                    cap = BaseClipManager.this.jsonResponse.ad.rewardedClipsCaps.get("!*");
                    Logger.debug("==1430==", "def hard cap = %s", (Object) cap);
                } else {
                    Logger.debug("==1430==", "hard cap = %s", (Object) cap);
                }
                if (cap != null && this.capData.apply(id, cap, this.tm)) {
                    Logger.debug("==1430==", "hard cap applies");
                    i.remove();
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            List<ClipProvider> providers;
            Logger.debug("==000==", "loadClip() +++ 000");
            Logger.debug("==1430==", "forceVolatiles = %s", (Object) Boolean.valueOf(this.forceVolatiles));
            if (BaseClipManager.this.clipAvailable() && !this.forceVolatiles) {
                String clipLoadedMsg = "Clip already available: " + BaseClipManager.this.getCurrentProvider().getProviderID();
                BaseClipManager.this.showMsg(clipLoadedMsg);
                Logger.debug(BaseClipManager.TAG, clipLoadedMsg);
                AdManager.getAdManagerCallback().clipLoaded(BaseClipManager.this.getCurrentProvider().getProviderID());
                Logger.debug("==000==", "loadClip(): Clip already available >>>");
                return;
            }
            if (!this.ignoreSoftCaps) {
                if (BaseClipManager.this.providers.isEmpty()) {
                    Logger.warning("==000==", "loadClip() :: Provider list is empty, returning. >>>");
                    return;
                }
                Logger.debug("==881==", "start clip waterfall");
                AdManager.getAdManagerCallback().getAdManager().logEvent("video-waterfall-started", CampaignUnit.JSON_KEY_ADS, new String[0]);
                BaseAdManager.AdManagerCallback adManagerCallback = AdManager.getAdManagerCallback();
                JSONResponse periodicAdResponse = (JSONResponse) AdManager.usePeriodicAdsOverGridAds(adManagerCallback.getActivity(), JSONResponse.class);
                if (periodicAdResponse != null) {
                    Logger.debug("==1010==", "setupProviders from periodicAdResponse");
                    BaseClipManager.this.setupProviders(periodicAdResponse);
                }
                setup();
                if (this.initialProviders.isEmpty()) {
                    Logger.warning("==000==", "loadClip() :: Hard capped provider list is empty, returning. >>>");
                    return;
                }
            }
            this.capData.ignoreSoftCaps = this.ignoreSoftCaps;
            int boost = 0;
            while (true) {
                providers = new LinkedList<>(this.initialProviders);
                Iterator<ClipProvider> i = providers.iterator();
                while (i.hasNext()) {
                    String id = i.next().getO7CallProviderID();
                    Logger.debug("==1430==", "soft caps check, id = %s", (Object) id);
                    JSONResponse.Ad.Cap cap = BaseClipManager.this.jsonResponse.ad.rewardedClipsCaps.get(id);
                    if (cap == null) {
                        cap = BaseClipManager.this.jsonResponse.ad.rewardedClipsCaps.get(InterstitialTransitionScene.SCENE_WILDCARD);
                        Logger.debug("==1430==", "def soft cap = %s", (Object) cap);
                    } else {
                        Logger.debug("==1430==", "soft cap = %s", (Object) cap);
                    }
                    if (cap != null && this.capData.apply(id, cap, this.tm, boost)) {
                        Logger.debug("==1430==", "soft cap applies");
                        i.remove();
                    }
                }
                if (providers.size() == this.initialProviders.size() || providers.size() > this.nProvidersInTheLastRun) {
                    break;
                } else {
                    boost++;
                }
            }
            Logger.debug("==000==", "loadClip() +++ 010");
            for (ClipProvider cp : providers) {
                if (cp.haveClip()) {
                    break;
                } else {
                    cp.setSubmitTime(this.tm);
                }
            }
            int position = 0;
            Queue<ClipProvider> candidates = new LinkedList<>();
            for (ClipProvider cp2 : providers) {
                boolean alreadyAvailable = cp2.haveClip() && BaseClipManager.this.availableClips.contains(cp2);
                boolean alreadyHadClip = cp2.haveClip();
                if (!alreadyHadClip) {
                    cp2.setPosition(position);
                    BaseClipManager.this.log("requested", cp2.getGridName(), cp2.getPosition());
                    BaseClipManager.this.showMsg("Try clip: " + cp2.getProviderID());
                    Logger.debug("==1430==", "Try clip: %s", (Object) cp2.getProviderID());
                } else {
                    Logger.debug("==1430==", "Clip = %s alreadyAvailable 010", (Object) cp2);
                }
                position++;
                long loadStartMillis = System.currentTimeMillis();
                if (alreadyAvailable || cp2.loadClipAndCheckIfDisabled()) {
                    if (!alreadyHadClip) {
                        Logger.debug("==1430==", "loadClip() Loaded clip: %s", (Object) cp2.getProviderID());
                        cp2.setShouldClearTms(this.capData.shouldClearTms(cp2.getO7CallProviderID()));
                        BaseClipManager.this.log(Constants.ParametersKeys.LOADED, cp2.getGridName(), cp2.getPosition(), System.currentTimeMillis() - loadStartMillis);
                        String clipLoadedMsg2 = "loadClip() Loaded clip: " + cp2.getProviderID();
                        BaseClipManager.this.showMsg(clipLoadedMsg2);
                        Logger.debug(BaseClipManager.TAG, clipLoadedMsg2);
                    } else {
                        Logger.debug("==1430==", "Clip = %s alreadyAvailable 020", (Object) cp2);
                    }
                    if (cp2.isVolatile()) {
                        if (BaseClipManager.this.jsonResponse.ad.rewardedClipUseVolatileClips) {
                            if (candidates.isEmpty()) {
                                candidates.offer(cp2);
                                Logger.debug("==1430==", "Appending a volatile clip = %s", (Object) cp2);
                            } else {
                                Logger.debug("==1430==", "Not appending a volatile clip = %s, already have one", (Object) cp2);
                            }
                        } else {
                            Logger.debug("==1430==", "Not appending a volatile clip = %s, feature not enabled via grid", (Object) cp2);
                        }
                    } else {
                        if (!alreadyAvailable) {
                            candidates.offer(cp2);
                            Logger.debug("==1430==", "Appending a non-volatile clip = %s", (Object) cp2);
                            Logger.debug("==000==", "loadClip() +++ 030 loaded %s", (Object) cp2.getProviderID());
                        } else {
                            Logger.debug("==1430==", "Clip = %s alreadyAvailable 030", (Object) cp2);
                        }
                        AdManager.getAdManagerCallback().clipLoaded(cp2.getProviderID());
                        candidates.addAll(BaseClipManager.this.availableClips);
                        synchronized (BaseClipManager.this.availableClipsMonitor) {
                            BaseClipManager.this.availableClips = candidates;
                            BaseClipManager.this.updateAvailableClipsAsync();
                        }
                        Logger.debug("==1430==", "Final clip list = %s", (Object) BaseClipManager.this.availableClips);
                        return;
                    }
                } else {
                    Logger.debug("==1430==", "Failed clip: %s", (Object) cp2.getProviderID());
                    BaseClipManager.this.log("load-failed", cp2.getGridName(), cp2.getPosition(), System.currentTimeMillis() - loadStartMillis);
                    BaseClipManager.this.showMsg("Failed clip: " + cp2.getProviderID());
                    Logger.warning(BaseClipManager.TAG, "Failed clip: %s", (Object) cp2.getProviderID());
                    Logger.debug("==000==", "loadClip() +++ 040 failed to load: %s %s", cp2.getProviderID(), Integer.valueOf(cp2.getPosition()));
                }
            }
            Logger.debug("==1430==", "No ad");
            int size = providers.size();
            this.nProvidersInTheLastRun = size;
            if (size != this.initialProviders.size()) {
                this.ignoreSoftCaps = true;
                Logger.debug("==1430==", "Retry with relaxed soft caps");
                run();
                return;
            }
            Logger.debug("==1430==", "No ad even without soft caps");
        }
    }

    public void loadClip() {
        loadClip(false);
    }

    void loadClip(final boolean forceVolatiles) {
        Logger.debug("==000==", "loadClip() <<<");
        Logger.debug(TAG, "loadClip()");
        if (!Util.isOnline(AdManager.getAdManagerCallback().getActivity())) {
            Logger.warning(TAG, "[clipManager] returning, as we are not online");
        } else {
            if (!AdManager.getAdManagerCallback().useOffers()) {
                Logger.warning(TAG, "[clipManager] returning, as offers are disabled");
                return;
            }
            this.loadCount++;
            Logger.debug("==1430==", "+ loadCount = %s", (Object) Integer.valueOf(this.loadCount));
            handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.clips.BaseClipManager.6
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        long dt = AdManager.getAdManagerCallback().getAdManager().timeToWaitForAdToShowSeconds() * 1000;
                        if (System.currentTimeMillis() - BaseClipManager.this.tmShown < dt) {
                            Logger.debug("==966==", "Load - show < %s", (Object) Long.valueOf(dt));
                        } else {
                            BaseClipManager.this.new AdProviderSelector(forceVolatiles).run();
                        }
                    } finally {
                        BaseClipManager.access$1506(BaseClipManager.this);
                        Logger.debug("==1430==", "- loadCount = %s", (Object) Integer.valueOf(BaseClipManager.this.loadCount));
                    }
                }
            });
        }
    }

    public void loadClipDelayed() {
        loadClipDelayed(false);
    }

    public void loadClipDelayed(final boolean forceVolatiles) {
        if (this.jsonResponse != null) {
            handler.postDelayed(new Runnable() { // from class: com.outfit7.talkingfriends.clips.BaseClipManager.7
                @Override // java.lang.Runnable
                public void run() {
                    BaseClipManager.this.loadClip(forceVolatiles);
                }
            }, this.jsonResponse.ad.rewardedClipPreloadDelaySeconds * 1000);
        }
    }

    public long getTmStopLoading() {
        return this.tmStopLoading;
    }

    public void stopLoadingClip() {
        this.tmStopLoading = System.currentTimeMillis();
    }

    public boolean showClip() {
        Util.ensureNotUiThread();
        if (!Util.isOnline(AdManager.getAdManagerCallback().getActivity()) || !AdManager.getAdManagerCallback().useOffers()) {
            return false;
        }
        if (this.loadCount > 0) {
            Logger.debug("==1430==", "Load in progress, won't queue show request");
            log(Constants.ParametersKeys.FAILED, null, -1);
            return false;
        }
        final C2C c = new C2C();
        synchronized (c) {
            handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.clips.BaseClipManager.8
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (c) {
                        try {
                            if (!BaseClipManager.this.availableClips.isEmpty()) {
                                ClipProvider cp = null;
                                while (!BaseClipManager.this.availableClips.isEmpty() && !c.haveClip) {
                                    synchronized (BaseClipManager.this.availableClipsMonitor) {
                                        cp = (ClipProvider) BaseClipManager.this.availableClips.poll();
                                        BaseClipManager.this.updateAvailableClipsAsync();
                                    }
                                    c.haveClip = cp.showClip();
                                    Logger.debug("==090==", "showClip() name: %s was shown: %s", cp.getProviderID(), Boolean.valueOf(c.haveClip));
                                }
                                if (c.haveClip) {
                                    BaseClipManager.this.tmShown = System.currentTimeMillis();
                                    BaseClipManager.this.log("shown", cp.getGridName(), cp.getPosition());
                                    BaseClipManager.this.lastShown = cp;
                                    CapData capData = BaseClipManager.this.getCapData();
                                    capData.update(cp.getO7CallProviderID(), System.currentTimeMillis(), cp.shouldClearTms());
                                    Bundle bundle = new Bundle();
                                    bundle.putString("item_id", "rew_v_play");
                                    bundle.putString("item_name", "play");
                                    bundle.putString("item_category", AdType.REWARDED_VIDEO);
                                    AdManager.getAdManagerCallback().logFirebaseEvent("present_offer_video", bundle);
                                } else {
                                    BaseClipManager.this.log(Constants.ParametersKeys.FAILED, null, -1);
                                }
                            }
                            c.notify();
                        } catch (Throwable th) {
                            c.notify();
                            throw th;
                        }
                    }
                }
            });
            try {
                c.wait();
            } catch (InterruptedException e) {
            }
        }
        return c.haveClip;
    }

    /* JADX INFO: renamed from: com.outfit7.talkingfriends.clips.BaseClipManager$2C, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    class C2C {
        boolean haveClip;

        C2C() {
        }
    }

    void showProgressDialog() {
        final Activity activity = AdManager.getAdManagerCallback().getActivity();
        activity.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.clips.BaseClipManager.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Dialog dialog = new ImmersiveDialog(activity);
                    BaseClipManager.this.mDialog = dialog;
                    dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
                    ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleLarge);
                    dialog.requestWindowFeature(1);
                    dialog.setContentView(progressBar);
                    dialog.setCancelable(false);
                    dialog.setOwnerActivity(activity);
                    dialog.show();
                } catch (Exception e) {
                    Logger.error("==090==", "clips show progress dialog", (Throwable) e);
                }
            }
        });
    }

    void dismissProgressDialog() {
        if (this.mDialog != null) {
            this.mDialog.dismiss();
            this.mDialog = null;
        }
    }

    public void checkPoints() {
    }

    public int getClipAmount() {
        synchronized (this.availableClipsMonitor) {
            for (ClipProvider cp : this.availableClips) {
                if (cp.haveClip() && !cp.isVolatile()) {
                    return cp.getAmount();
                }
            }
            return 0;
        }
    }

    public boolean canOnlyGiveGC() {
        synchronized (this.availableClipsMonitor) {
            for (ClipProvider cp : this.availableClips) {
                if (cp.haveClip() && !cp.isVolatile()) {
                    return cp.canOnlyGiveGC();
                }
            }
            return false;
        }
    }

    protected void showMsg(String msg) {
        showMsg(msg, 0);
    }

    protected void showMsg(final String msg, final int length) {
        final BaseAdManager.AdManagerCallback adManagerCallback = AdManager.getAdManagerCallback();
        if (adManagerCallback.isInDebugMode()) {
            adManagerCallback.getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.clips.BaseClipManager.10
                @Override // java.lang.Runnable
                public void run() {
                    if (BaseClipManager.this.toast == null) {
                        BaseClipManager.this.toast = Toast.makeText(adManagerCallback.getActivity().getApplicationContext(), "", length);
                        BaseClipManager.this.toast.setGravity(17, 0, 0);
                    }
                    BaseClipManager.this.toast.setText(msg);
                    BaseClipManager.this.toast.show();
                }
            });
        }
    }

    @Override // com.outfit7.talkingfriends.event.EventListener
    public void onEvent(int eventId, Object eventData) {
        Logger.debug(TAG, "onEvent");
        if (eventId == -13 && this.providers != null) {
            handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.clips.BaseClipManager.11
                @Override // java.lang.Runnable
                public void run() {
                    if (BaseClipManager.this.lastShown != null) {
                        BaseClipManager.this.lastShown.onNewIntent();
                    }
                }
            });
        }
    }

    void log(String event, String provider, int index) {
        log(event, provider, index, 0L);
    }

    void log(String event, String provider, int index, long duration) {
        String event2 = "video-" + event;
        List<String> events = new ArrayList<>();
        String carrier = AdProviderBase.getCarrier();
        if (carrier.length() > 0) {
            events.add("p1");
            events.add(carrier);
        }
        if (provider != null) {
            events.add("p2");
            events.add(provider);
        }
        if (duration > 0) {
            events.add("p3");
            events.add("" + duration);
        }
        events.add("p4");
        events.add("" + index);
        AdManager.getAdManagerCallback().getAdManager().logEvent(event2, CampaignUnit.JSON_KEY_ADS, (String[]) events.toArray(new String[0]));
        Logger.debug("==880==", "event = %s", (Object) event2);
        Logger.debug("==880==", "provider = %s", (Object) provider);
        Logger.debug("==880==", "index = %s", (Object) Integer.valueOf(index));
        Logger.debug("==880==", "duration = %s", (Object) Long.valueOf(duration));
    }

    boolean canUseVideoClipPreloading() {
        BaseAdManager.AdManagerCallback adManagerCallback = AdManager.getAdManagerCallback();
        if (adManagerCallback.isInDebugMode()) {
            return true;
        }
        if (this.jsonResponse == null) {
            return false;
        }
        return this.jsonResponse.ad.useVideoClipPreloading;
    }

    boolean s2sInLandscape() {
        if (this.jsonResponse == null) {
            return true;
        }
        return this.jsonResponse.ad.s2sRewardedClipsInLandscape;
    }

    @Override // com.outfit7.talkingfriends.ad.EventLogger
    public void logClickedEvent() {
        Logger.debug("==827==", "logClickedEvent");
    }

    @Override // com.outfit7.talkingfriends.ad.EventLogger
    public void logClosedEvent() {
        Logger.debug("==827==", "logClosedEvent");
    }

    @Override // com.outfit7.talkingfriends.ad.EventLogger
    public void logEvent(String event, String provider, int index) {
        logEvent(event, provider, index, null);
    }

    @Override // com.outfit7.talkingfriends.ad.EventLogger
    public void logEvent(String event, String provider, int index, String jsonData) {
        logSimpleEvent(event, provider, index, jsonData);
    }

    private void logSimpleEvent(String event, String provider, int index, String jsonData) {
        Logger.debug("==827==", "logEvent = %s, provider = %s, index = %s, jsonData = %s", event, provider, Integer.valueOf(index), jsonData);
        List<String> events = new ArrayList<>();
        events.add("p1");
        events.add(event);
        events.add("p2");
        events.add(provider);
        events.add("p3");
        events.add("" + index);
        if (jsonData != null) {
            events.add("data");
            events.add(jsonData);
        }
        AdManager.getAdManagerCallback().getAdManager().logEvent("interstitial-custom-event", CampaignUnit.JSON_KEY_ADS, (String[]) events.toArray(new String[0]));
    }
}
