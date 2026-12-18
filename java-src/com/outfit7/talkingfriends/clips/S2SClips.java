package com.outfit7.talkingfriends.clips;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.widget.LinearLayout;
import com.outfit7.ads.barcode.AdBarcodePainter;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.funnetworks.util.RESTClient;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.ad.AdManager;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.outfit7.talkingfriends.ad.EventLogger;
import com.outfit7.talkingfriends.ad.S2SAdProvider;
import com.outfit7.talkingfriends.ad.S2SProtocol;
import com.outfit7.talkingfriends.ad.S2STemplate;
import com.outfit7.talkingfriends.ad.S2SVideoManager;
import com.outfit7.talkingfriends.ad.video.Comm;
import com.outfit7.talkingfriends.ad.video.O7VideoAdActivity;
import com.outfit7.talkingfriends.ad.video.O7VpaidAdActivity;
import com.safedk.android.internal.DexBridge;
import com.tonyodev.fetch.FetchService;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import o7.org.nexage.sourcekit.VideoType;
import o7.org.nexage.sourcekit.mraid.MRAIDInterstitial;
import o7.org.nexage.sourcekit.mraid.MRAIDInterstitialListener;
import o7.org.nexage.sourcekit.mraid.MRAIDNativeFeatureListener;
import o7.org.nexage.sourcekit.mraid.internal.MRAIDHtmlProcessor;
import o7.org.nexage.sourcekit.mraid.internal.MRAIDNativeFeatureManager;
import o7.org.nexage.sourcekit.mraid.nativefeature.MRAIDNativeFeatureProvider;
import o7.org.nexage.sourcekit.vast.VASTPlayer;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes4.dex */
public class S2SClips extends ClipProvider implements S2SProtocol.JSCallback {
    private static final int MAX_REDIRECTS = 10;
    private static final String TAG = Logger.createTag(S2SClips.class);
    private String adProvider;
    private EventLogger evLog;
    private String params;
    private S2STemplate template;
    private String version;
    private VideoType videoType;
    private long volatileWaitSeconds = 5;
    private boolean isRewarded = true;
    private Queue<LocalCommIF> clips = new LinkedList();

    public interface LocalCommIF extends Comm.CommIF {
        void adStarted();

        void cleanUpJSInterface();

        String getAdParams();

        @Override // com.outfit7.talkingfriends.ad.video.Comm.CommIF
        int getFingerprint();

        String getMediaFile();

        @Override // com.outfit7.talkingfriends.ad.video.Comm.CommIF
        int getPayload();

        Class getPlayerClass();

        float getRatio();

        int getSkippableAfterSeconds();

        @Override // com.outfit7.talkingfriends.ad.video.Comm.CommIF
        long getTimestamp();

        boolean isVolatile();

        void runDelayedClosingRoutine();

        boolean showAsInterstitial();

        boolean willPlay();

        void wontPlay();
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public S2SClips setVolatileWaitSeconds(long seconds) {
        this.volatileWaitSeconds = seconds;
        return this;
    }

    public void setIsRewarded(boolean isRewarded) {
        this.isRewarded = isRewarded;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Activity getContext() {
        return AdManager.getAdManagerCallback().getActivity();
    }

    public S2SClips(String adProvider, String version, String params) {
        this.adProvider = adProvider;
        this.params = params;
        this.version = version;
        try {
            this.template = S2STemplate.makeS2STemplate("clip", adProvider, version);
        } catch (IOException e) {
            Logger.error(TAG, "", (Throwable) e);
        }
        this.videoType = new VideoType(0);
    }

    String getParams() {
        return this.params;
    }

    String getVersion() {
        return this.version;
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public String getProviderID() {
        return "S2SClips-" + this.adProvider;
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public String getIAPUID() {
        return getO7CallProviderID();
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public String getO7CallProviderID() {
        return "s2s:" + this.adProvider;
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public boolean haveClip() {
        boolean z;
        synchronized (this.clips) {
            Logger.debug("==1600==", "? clips = %s", (Object) this.clips);
            z = !this.clips.isEmpty();
        }
        return z;
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public boolean isVolatile() {
        LocalCommIF clip = peekClip();
        if (clip == null) {
            return false;
        }
        return clip.isVolatile();
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public boolean showClip() {
        LocalCommIF clip = fetchClip();
        if (clip == null) {
            return false;
        }
        if (clip.showAsInterstitial()) {
            return true;
        }
        long showStartMillis = System.currentTimeMillis();
        Logger.debug("==888==", "showClip 020");
        Intent i = new Intent(getContext(), (Class<?>) clip.getPlayerClass());
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(i, "adInstance", "" + clip.hashCode());
        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(getContext(), i);
        boolean willPlay = clip.willPlay();
        if (willPlay) {
            preloadVideoDelayed(clip.isVolatile());
        } else if (clip.isVolatile() && this.clipManager != null) {
            this.clipManager.log("vpaid-failed", getGridName(), getPosition(), System.currentTimeMillis() - showStartMillis);
        }
        Logger.debug("==888==", "showClip 040");
        return willPlay;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void storeClip(LocalCommIF clip) {
        synchronized (this.clips) {
            this.clips.offer(clip);
            Logger.debug("==1600==", "+ clips = %s", (Object) this.clips);
        }
    }

    private LocalCommIF fetchClip() {
        LocalCommIF clip;
        synchronized (this.clips) {
            setTimestampAndPayload();
            clip = this.clips.poll();
            Logger.debug("==1600==", "- clips = %s", (Object) this.clips);
        }
        return clip;
    }

    private LocalCommIF peekClip() {
        LocalCommIF clip;
        synchronized (this.clips) {
            clip = this.clips.peek();
        }
        return clip;
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public void cleanUp() {
        Logger.debug("==1600==", "cleanUp for %s", (Object) this.adProvider);
        synchronized (this.clips) {
            while (true) {
                LocalCommIF clip = this.clips.poll();
                if (clip != null) {
                    Logger.debug("==1600==", "cleaning, clip = %s", (Object) clip);
                    clip.cleanUpJSInterface();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void imitateClick(String url, String userAgent) {
        imitateClick(url, 0, userAgent, new HashSet());
    }

    private static void imitateClick(String url, int nRedirect, String userAgent, Set<String> urlsVisited) {
        Header location;
        String locationUrl;
        if (nRedirect <= 10 && url != null && urlsVisited.add(url)) {
            String url2 = url.replaceAll("\\{", "%7B").replaceAll("\\}", "%7D");
            HttpClient httpClient = new DefaultHttpClient();
            try {
                HttpParams params = httpClient.getParams();
                params.setParameter("http.protocol.handle-redirects", true);
                if (userAgent != null) {
                    params.setParameter("http.useragent", userAgent);
                    Logger.debug("==800==", "Setting user agent to %s", (Object) userAgent);
                }
                Logger.debug("==800==", "fetch url = %s", (Object) url2);
                Logger.debug("==800==", "fetch nRedirect = %s", (Object) Integer.valueOf(nRedirect));
                HttpUriRequest request = new HttpGet(url2);
                request.setHeader("Accept-Encoding", RESTClient.GZIP);
                HttpResponse response = httpClient.execute(request);
                StatusLine statusLine = response.getStatusLine();
                Logger.debug("==800==", "statusLine = %s", (Object) statusLine);
                if (statusLine.getStatusCode() >= 300 && statusLine.getStatusCode() < 400 && (location = response.getFirstHeader("Location")) != null && (locationUrl = location.getValue()) != null) {
                    imitateClick(locationUrl, nRedirect + 1, userAgent, urlsVisited);
                }
            } catch (Exception e) {
                Logger.debug("==800==", "", (Throwable) e);
            } finally {
                httpClient.getConnectionManager().shutdown();
            }
        }
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public boolean loadClip() {
        Logger.debug("==800==", "loadClip");
        if (haveClip()) {
            return true;
        }
        long tmStartLoadingTemplate = System.currentTimeMillis();
        if (this.timeout <= 0) {
            this.timeout = BaseClipManager.S2S_CLIP_LOAD_TIMEOUT_MILLISECONDS;
        }
        String setup = S2SVideoManager.getTemplateContent(this.timeout, this.template);
        if (setup == null) {
            return false;
        }
        long tmLeft = this.timeout - (System.currentTimeMillis() - tmStartLoadingTemplate);
        Logger.debug("==800==", "tmLeft = %s", (Object) Long.valueOf(tmLeft));
        if (tmLeft <= 0) {
            return false;
        }
        C1C c = new C1C();
        Lock lock = new ReentrantLock();
        Condition cond = lock.newCondition();
        lock.lock();
        try {
            S2SProtocol.execJS(getContext(), setup, new AnonymousClass1(this, c, lock, cond));
            if (cond.await(tmLeft, TimeUnit.MILLISECONDS) && c.loaded) {
                lock.unlock();
                return true;
            }
            return false;
        } catch (InterruptedException e) {
        } finally {
            lock.unlock();
        }
    }

    /* JADX INFO: renamed from: com.outfit7.talkingfriends.clips.S2SClips$1C, reason: invalid class name */
    class C1C {
        boolean loaded;

        C1C() {
        }
    }

    /* JADX INFO: renamed from: com.outfit7.talkingfriends.clips.S2SClips$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes.dex */
    class AnonymousClass1 extends S2SProtocol.JSInterface {
        private String baseUrl;
        private InstanceData comm;
        private String[] endCardClickTrackers;
        private String[] endCardImpressionTrackers;
        private O7MraidInterstitial endCardInterstitial;
        private boolean failed;
        private String[] interstitialClickTrackers;
        private String[] interstitialImpressionTrackers;
        private boolean isVideo;
        private int nRewardCalls;
        private int showInterstitialCloseDelayedSeconds;
        final /* synthetic */ C1C val$c;
        final /* synthetic */ Condition val$cond;
        final /* synthetic */ Lock val$lock;

        /* JADX INFO: renamed from: com.outfit7.talkingfriends.clips.S2SClips$1$InstanceData */
        /* JADX INFO: loaded from: classes4.dex */
        class InstanceData implements LocalCommIF {
            private String adParams;
            private String clickUrl;
            private boolean closeUponCompletion;
            private String content;
            private int fingerprint;
            private boolean isVolatile;
            private String mediaFile;
            private VASTPlayer player;
            private float ratio;
            private int skippableAfterSeconds;
            private Comm.O7VideoAdActivityInterface target;
            private boolean willPlay;
            private Class playerClass = O7VideoAdActivity.class;
            private Lock waitForVolatileVideoLock = new ReentrantLock();
            private Condition waitForVolatileVideoCond = this.waitForVolatileVideoLock.newCondition();
            boolean interstitialRewardIssued = false;

            InstanceData() {
            }

            public void setFingerprint(int fingerprint) {
                this.fingerprint = fingerprint;
            }

            @Override // com.outfit7.talkingfriends.clips.S2SClips.LocalCommIF
            public void cleanUpJSInterface() {
                AnonymousClass1.this.cleanUp();
            }

            @Override // com.outfit7.talkingfriends.clips.S2SClips.LocalCommIF, com.outfit7.talkingfriends.ad.video.Comm.CommIF
            public int getFingerprint() {
                return this.fingerprint;
            }

            @Override // com.outfit7.talkingfriends.ad.video.Comm.CommIF
            public boolean getUseExtendedBarcode() {
                return S2SClips.this.getAdManager().getUseExtendedBarcode();
            }

            @Override // com.outfit7.talkingfriends.clips.S2SClips.LocalCommIF, com.outfit7.talkingfriends.ad.video.Comm.CommIF
            public long getTimestamp() {
                return S2SClips.this.getTimestamp();
            }

            @Override // com.outfit7.talkingfriends.clips.S2SClips.LocalCommIF, com.outfit7.talkingfriends.ad.video.Comm.CommIF
            public int getPayload() {
                return S2SClips.this.getPayload();
            }

            @Override // com.outfit7.talkingfriends.ad.video.Comm.CommIF
            public boolean isRewarded() {
                return S2SClips.this.isRewarded;
            }

            @Override // com.outfit7.talkingfriends.ad.video.Comm.CommIF
            public VASTPlayer getVastPlayer() {
                return this.player;
            }

            @Override // com.outfit7.talkingfriends.ad.video.Comm.CommIF
            public void execJS(String js) {
                Logger.debug("==1250==", "execJS = %s", (Object) js);
                Logger.debug("==1250==", "jsInterface = %s", (Object) this);
                AnonymousClass1.this.exec(js);
            }

            @Override // com.outfit7.talkingfriends.ad.video.Comm.CommIF
            public void registerTarget(Comm.O7VideoAdActivityInterface target) {
                this.target = target;
            }

            @Override // com.outfit7.talkingfriends.ad.video.Comm.CommIF
            public boolean closeUponCompletion() {
                return this.closeUponCompletion;
            }

            @Override // com.outfit7.talkingfriends.ad.video.Comm.CommIF
            public String getClickUrl() {
                return this.clickUrl;
            }

            @Override // com.outfit7.talkingfriends.clips.S2SClips.LocalCommIF
            public Class getPlayerClass() {
                return this.playerClass;
            }

            @Override // com.outfit7.talkingfriends.clips.S2SClips.LocalCommIF
            public String getAdParams() {
                return this.adParams;
            }

            @Override // com.outfit7.talkingfriends.clips.S2SClips.LocalCommIF
            public String getMediaFile() {
                return this.mediaFile;
            }

            @Override // com.outfit7.talkingfriends.clips.S2SClips.LocalCommIF
            public float getRatio() {
                return this.ratio;
            }

            @Override // com.outfit7.talkingfriends.clips.S2SClips.LocalCommIF
            public void runDelayedClosingRoutine() {
                this.waitForVolatileVideoLock.lock();
                try {
                    this.waitForVolatileVideoCond.signal();
                    this.waitForVolatileVideoLock.unlock();
                    if (AnonymousClass1.this.endCardInterstitial != null) {
                        AnonymousClass1.this.endCardInterstitial.runDelayedClosingRoutine();
                    }
                } catch (Throwable th) {
                    this.waitForVolatileVideoLock.unlock();
                    throw th;
                }
            }

            @Override // com.outfit7.talkingfriends.clips.S2SClips.LocalCommIF
            public int getSkippableAfterSeconds() {
                return this.skippableAfterSeconds;
            }

            @Override // com.outfit7.talkingfriends.clips.S2SClips.LocalCommIF
            public boolean isVolatile() {
                return this.isVolatile;
            }

            @Override // com.outfit7.talkingfriends.clips.S2SClips.LocalCommIF
            public boolean willPlay() {
                if (!this.isVolatile) {
                    Logger.debug("==1234==", "!isVolatile, willPlay = true");
                    return true;
                }
                this.waitForVolatileVideoLock.lock();
                try {
                    if (!this.waitForVolatileVideoCond.await(S2SClips.this.volatileWaitSeconds, TimeUnit.SECONDS)) {
                        AnonymousClass1.this.comm.target.close();
                    }
                } catch (InterruptedException e) {
                } finally {
                    this.waitForVolatileVideoLock.unlock();
                }
                Logger.debug("==1234==", "isVolatile, willPlay = %s", (Object) Boolean.valueOf(this.willPlay));
                return this.willPlay;
            }

            @Override // com.outfit7.talkingfriends.clips.S2SClips.LocalCommIF
            public void adStarted() {
                this.willPlay = true;
                this.waitForVolatileVideoLock.lock();
                try {
                    this.waitForVolatileVideoCond.signal();
                } finally {
                    this.waitForVolatileVideoLock.unlock();
                }
            }

            @Override // com.outfit7.talkingfriends.clips.S2SClips.LocalCommIF
            public void wontPlay() {
                this.waitForVolatileVideoLock.lock();
                try {
                    this.waitForVolatileVideoCond.signal();
                } finally {
                    this.waitForVolatileVideoLock.unlock();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void issueInterstitialReward() {
                if (!this.interstitialRewardIssued) {
                    this.interstitialRewardIssued = true;
                    AnonymousClass1.this.issueReward();
                }
            }

            @Override // com.outfit7.talkingfriends.clips.S2SClips.LocalCommIF
            public boolean showAsInterstitial() throws Throwable {
                if (this.playerClass != null) {
                    return false;
                }
                new O7MraidInterstitial(new O7MraidInterstitial.DefaultCallback() { // from class: com.outfit7.talkingfriends.clips.S2SClips.1.InstanceData.1
                    private int h;
                    private int w;

                    {
                        this.w = S2SClips.this.getScreenWidth() >= 768 ? 768 : FetchService.ACTION_LOGGING;
                        this.h = this.w == 768 ? 1024 : 480;
                    }

                    @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                    public Context getContext() {
                        return S2SClips.this.getContext();
                    }

                    @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                    public void loadCancelled() {
                        InstanceData.this.issueInterstitialReward();
                    }

                    @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                    public void adHidden() {
                        InstanceData.this.issueInterstitialReward();
                    }

                    @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                    public void adShown() {
                        S2SAdProvider.fireImpressionTrackers(AnonymousClass1.this.interstitialImpressionTrackers, AnonymousClass1.this.userAgent);
                    }

                    @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                    public void setupBrowser(O7MraidInterstitial.O7MRAIDNativeFeatureProvider featureProvider) {
                        featureProvider.setFingerprint(getFingerprint());
                        featureProvider.setTimestamp(getTimestamp());
                        featureProvider.setPayload(getPayload());
                        featureProvider.setUseExtendedBarcode(InstanceData.this.getUseExtendedBarcode());
                        featureProvider.setAdType(3);
                        featureProvider.setDebugMode(S2SClips.this.getAdManager().isInDebugMode());
                    }

                    @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                    public void openBrowser() {
                        S2SAdProvider.fireClickTrackers(AnonymousClass1.this.interstitialClickTrackers, AnonymousClass1.this.userAgent);
                        AnonymousClass1.this.logClickedEvent();
                    }

                    @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                    public int getPayload() {
                        return InstanceData.this.getPayload();
                    }

                    @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                    public long getTimestamp() {
                        return InstanceData.this.getTimestamp();
                    }

                    @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                    public int getFingerprint() {
                        return InstanceData.this.getFingerprint();
                    }

                    @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                    public int getInterstitialType() {
                        return 3;
                    }

                    @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                    public int getWidth() {
                        return (int) (this.w * S2SClips.this.getDPI());
                    }

                    @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                    public int getHeight() {
                        return (int) (this.h * S2SClips.this.getDPI());
                    }

                    @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                    public String getBaseUrl() {
                        return AnonymousClass1.this.baseUrl;
                    }

                    @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                    public String getContent() {
                        return InstanceData.this.content;
                    }

                    @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                    public String getClickUrl() {
                        return InstanceData.this.getClickUrl();
                    }

                    @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                    public int getShowInterstitialCloseDelayedSeconds() {
                        return AnonymousClass1.this.showInterstitialCloseDelayedSeconds;
                    }

                    @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                    public boolean getIsVideo() {
                        return AnonymousClass1.this.isVideo;
                    }
                }, S2SClips.this.getAdManager().isInDebugMode()).showAd();
                return true;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(S2SProtocol.JSCallback adProvider, C1C c1c, Lock lock, Condition condition) {
            super(adProvider);
            this.val$c = c1c;
            this.val$lock = lock;
            this.val$cond = condition;
            S2SProtocol.pinJSInterface(this);
            InstanceData instanceData = new InstanceData();
            this.comm = instanceData;
            Comm.addInstanceMapping(instanceData);
            this.isVideo = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void loadActualAd(String content) {
            Logger.debug("==1250==", "loadActualAd = %s", (Object) content);
            this.comm.player = new VASTPlayer(S2SClips.this.getContext(), new VASTPlayer.VASTPlayerListener() { // from class: com.outfit7.talkingfriends.clips.S2SClips.1.1
                @Override // o7.org.nexage.sourcekit.vast.VASTPlayer.VASTPlayerListener
                public void vastReady() {
                    Logger.debug("==1250==", "vastReady");
                    AnonymousClass1.this.val$c.loaded = true;
                    Logger.debug("==800==", "IsVpaid %s", (Object) Boolean.valueOf(AnonymousClass1.this.comm.player.getVastModel().isVpaid()));
                    if (AnonymousClass1.this.comm.player.getVastModel().isVpaid() && !S2SClips.this.videoType.vpaidRestricted()) {
                        AnonymousClass1.this.comm.playerClass = O7VpaidAdActivity.class;
                        AnonymousClass1.this.comm.adParams = AnonymousClass1.this.comm.player.getVastModel().getAdParameters();
                        if (AnonymousClass1.this.comm.adParams == null) {
                            AnonymousClass1.this.comm.adParams = "{ }";
                        }
                        AnonymousClass1.this.comm.adParams = AnonymousClass1.this.comm.adParams.replaceAll("\n", "");
                        AnonymousClass1.this.comm.mediaFile = AnonymousClass1.this.comm.player.getVastModel().getPickedMediaFileURL();
                        AnonymousClass1.this.comm.ratio = AnonymousClass1.this.comm.player.getVastModel().getRatio();
                        AnonymousClass1.this.comm.isVolatile = true;
                        Logger.debug("==1250==", "adParams = %s", (Object) AnonymousClass1.this.comm.adParams);
                        Logger.debug("==1250==", "mediaFile = %s", (Object) AnonymousClass1.this.comm.mediaFile);
                    }
                    S2SClips.this.storeClip(AnonymousClass1.this.comm);
                    AnonymousClass1.this.val$lock.lock();
                    try {
                        AnonymousClass1.this.val$cond.signal();
                    } finally {
                        AnonymousClass1.this.val$lock.unlock();
                    }
                }

                @Override // o7.org.nexage.sourcekit.vast.VASTPlayer.VASTPlayerListener
                public void vastError(int error) {
                    Logger.debug("==1250==", "vastError = %s", (Object) Integer.valueOf(error));
                    AnonymousClass1.this.cleanUp();
                    AnonymousClass1.this.val$lock.lock();
                    try {
                        AnonymousClass1.this.val$cond.signal();
                    } finally {
                        AnonymousClass1.this.val$lock.unlock();
                    }
                }

                @Override // o7.org.nexage.sourcekit.vast.VASTPlayer.VASTPlayerListener
                public void vastClick() {
                }

                @Override // o7.org.nexage.sourcekit.vast.VASTPlayer.VASTPlayerListener
                public void vastComplete() {
                }

                @Override // o7.org.nexage.sourcekit.vast.VASTPlayer.VASTPlayerListener
                public void vastDismiss() {
                }
            }, S2SClips.this.videoType);
            this.comm.player.loadVideoWithData(content);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void loadInterstitial(String content) {
            Logger.debug("==1250==", "loadInterstitial = %s", (Object) content);
            if (MRAIDHtmlProcessor.processRawHtml(content) != null) {
                this.comm.playerClass = null;
                this.comm.content = content;
                S2SClips.this.storeClip(this.comm);
                this.val$c.loaded = true;
            } else {
                cleanUp();
            }
            this.val$lock.lock();
            try {
                this.val$cond.signal();
            } finally {
                this.val$lock.unlock();
            }
        }

        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
        @JavascriptInterface
        public void loadAd(final String content) {
            this.qhandler.post(new Runnable() { // from class: com.outfit7.talkingfriends.clips.S2SClips.1.2
                @Override // java.lang.Runnable
                public void run() {
                    if (AnonymousClass1.this.isVideo) {
                        AnonymousClass1.this.loadActualAd(content);
                    } else {
                        AnonymousClass1.this.loadInterstitial(content);
                    }
                }
            });
        }

        @JavascriptInterface
        public void loadVpaidAd(String content) {
            loadAd(content);
        }

        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
        @JavascriptInterface
        public void fail() {
            this.failed = true;
            this.val$lock.lock();
            try {
                this.val$cond.signal();
            } finally {
                this.val$lock.unlock();
            }
        }

        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
        @JavascriptInterface
        public String getParams() {
            return S2SClips.this.getParams();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void cleanUp() {
            Comm.removeInstanceMapping("" + this.comm.hashCode());
            S2SProtocol.unpinJSInterface(this);
        }

        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
        protected void destroy() {
            super.destroy();
            cleanUp();
        }

        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
        @JavascriptInterface
        public void setFingerPrint(int fingerPrint) {
            Logger.debug("==800==", "setFingerPrint = %s", (Object) Integer.valueOf(fingerPrint));
            this.comm.setFingerprint(fingerPrint);
        }

        @JavascriptInterface
        public String loadFromResource(String id, String packageName) {
            return getResourceAsString(S2SClips.this.getContext().getResources().getIdentifier(id, null, packageName));
        }

        private String getResourceAsString(int resource) {
            StringBuilder sb = new StringBuilder();
            BufferedReader br = new BufferedReader(new InputStreamReader(S2SClips.this.getContext().getResources().openRawResource(resource)));
            while (true) {
                try {
                    try {
                        String line = br.readLine();
                        if (line != null) {
                            sb.append(line);
                        } else {
                            try {
                                break;
                            } catch (IOException e) {
                                Logger.error("==100==", "", (Throwable) e);
                            }
                        }
                    } catch (IOException e2) {
                        Logger.error("==100==", "", (Throwable) e2);
                        try {
                            br.close();
                        } catch (IOException e3) {
                            Logger.error("==100==", "", (Throwable) e3);
                        }
                    }
                } catch (Throwable th) {
                    try {
                        br.close();
                    } catch (IOException e4) {
                        Logger.error("==100==", "", (Throwable) e4);
                    }
                    throw th;
                }
            }
            br.close();
            return sb.toString();
        }

        @JavascriptInterface
        public String decodeBase64(String encoded) throws UnsupportedEncodingException {
            return new String(Base64.decode(encoded, 0), "UTF-8");
        }

        @JavascriptInterface
        public void issueReward() {
            S2SClips.this.videoCompleted();
            this.nRewardCalls++;
        }

        @JavascriptInterface
        public void enableCloseButton() {
            this.comm.target.enableCloseButton();
        }

        @JavascriptInterface
        public void setSkippableAfterSeconds(int seconds) {
            this.comm.skippableAfterSeconds = seconds;
        }

        @JavascriptInterface
        public void enableReplayButton() {
            this.comm.target.enableReplayButton();
        }

        @JavascriptInterface
        public void disableReplayButton() {
            this.comm.target.disableReplayButton();
        }

        @JavascriptInterface
        public void enableClick() {
            this.comm.target.enableClick();
        }

        @JavascriptInterface
        public String getO7Url() {
            String url = FunNetworks.getGridUrl(0L, 0L, FunNetworks.getBaseUrl(S2SClips.this.getContext()), S2SClips.this.getContext(), false, false, null);
            return url;
        }

        @JavascriptInterface
        public void enableMuteButton() {
            this.comm.target.enableMuteButton();
        }

        @JavascriptInterface
        public void disableMuteButton() {
            this.comm.target.disableMuteButton();
        }

        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
        @JavascriptInterface
        public void finish() {
            super.finish();
            if (!this.failed) {
                int i = this.nRewardCalls;
                this.nRewardCalls = i + 1;
                if (i == 0) {
                    S2SClips.this.videoCompleted(0, false);
                }
                logClosedEvent();
            }
        }

        @JavascriptInterface
        public void setCloseUponCompletion(boolean close) {
            this.comm.closeUponCompletion = close;
        }

        @JavascriptInterface
        public void close() {
            this.comm.target.close();
        }

        @JavascriptInterface
        public void setVideoType(int type) {
            switch (type) {
                case 0:
                    S2SClips.this.videoType.setVideoTypeSetup(0);
                    break;
                case 1:
                    S2SClips.this.videoType.setVideoTypeSetup(1);
                    break;
                case 2:
                    S2SClips.this.videoType.setVideoTypeSetup(2);
                    break;
                default:
                    S2SClips.this.videoType.setVideoTypeSetup(0);
                    break;
            }
        }

        @JavascriptInterface
        public void showEndCard(final String endCard, final String endCardWidth, final String endCardHeight) {
            Logger.debug("==800==", "showEndCard = %s", (Object) endCard);
            new O7MraidInterstitial(new O7MraidInterstitial.DefaultCallback() { // from class: com.outfit7.talkingfriends.clips.S2SClips.1.3
                private float height;
                private float width;

                {
                    try {
                        int w = Integer.parseInt(endCardWidth);
                        int h = Integer.parseInt(endCardHeight);
                        Logger.debug("==800==", "w = %s", (Object) Integer.valueOf(w));
                        Logger.debug("==800==", "h = %s", (Object) Integer.valueOf(h));
                        if (w > 0 && h > 0) {
                            float wr = S2SClips.this.getScreenWidth() / w;
                            float hr = S2SClips.this.getScreenHeight() / h;
                            float r = wr > hr ? hr : wr;
                            this.width = w * r;
                            this.height = h * r;
                        }
                    } catch (Throwable e) {
                        Logger.error("==800==", "", e);
                    }
                }

                @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                public Context getContext() {
                    return AnonymousClass1.this.comm.target.getContext();
                }

                @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                public void loadCancelled() {
                    AnonymousClass1.this.comm.target.close();
                }

                @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                public void adHidden() {
                    AnonymousClass1.this.comm.target.close();
                }

                @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                public void adShown() {
                    AnonymousClass1.this.comm.target.makeBlank();
                    S2SAdProvider.fireImpressionTrackers(AnonymousClass1.this.endCardImpressionTrackers, AnonymousClass1.this.userAgent);
                }

                @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                public void setupBrowser(O7MraidInterstitial.O7MRAIDNativeFeatureProvider featureProvider) {
                    featureProvider.setFingerprint(getFingerprint());
                    featureProvider.setTimestamp(getTimestamp());
                    featureProvider.setPayload(getPayload());
                    featureProvider.setUseExtendedBarcode(AnonymousClass1.this.comm.getUseExtendedBarcode());
                    featureProvider.setDebugMode(S2SClips.this.getAdManager().isInDebugMode());
                    boolean isVpaid = AnonymousClass1.this.comm.player.getVastModel().isVpaid();
                    boolean isRewarded = AnonymousClass1.this.comm.isRewarded();
                    if (!isVpaid) {
                        if (isRewarded) {
                            featureProvider.setAdType(3);
                            return;
                        } else {
                            featureProvider.setAdType(2);
                            return;
                        }
                    }
                    if (isRewarded) {
                        featureProvider.setAdType(5);
                    } else {
                        featureProvider.setAdType(4);
                    }
                }

                @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                public void openBrowser() {
                    S2SAdProvider.fireClickTrackers(AnonymousClass1.this.endCardClickTrackers, AnonymousClass1.this.userAgent);
                    AnonymousClass1.this.logClickedEvent();
                }

                @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                public int getPayload() {
                    return AnonymousClass1.this.comm.getPayload();
                }

                @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                public long getTimestamp() {
                    return AnonymousClass1.this.comm.getTimestamp();
                }

                @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                public int getFingerprint() {
                    return AnonymousClass1.this.comm.getFingerprint();
                }

                @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                public int getInterstitialType() {
                    return 3;
                }

                @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                public int getWidth() {
                    return (int) (this.width * S2SClips.this.getDPI());
                }

                @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                public int getHeight() {
                    return (int) (this.height * S2SClips.this.getDPI());
                }

                @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                public String getBaseUrl() {
                    return AnonymousClass1.this.baseUrl;
                }

                @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                public String getContent() {
                    return endCard;
                }

                @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                public void setRootColour(MRAIDInterstitial ad) {
                    ad.setRootColour(-16777216);
                }

                @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                public boolean getEnableDelayedClosing() {
                    return true;
                }

                @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                public String getClickUrl() {
                    return AnonymousClass1.this.comm.getClickUrl();
                }

                @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                public int getShowInterstitialCloseDelayedSeconds() {
                    return AnonymousClass1.this.showInterstitialCloseDelayedSeconds;
                }

                @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.DefaultCallback, com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
                public boolean getIsVideo() {
                    return AnonymousClass1.this.isVideo;
                }
            }, S2SClips.this.getAdManager().isInDebugMode()) { // from class: com.outfit7.talkingfriends.clips.S2SClips.1.4
                {
                    AnonymousClass1.this.endCardInterstitial = this;
                }
            }.showAd();
        }

        @JavascriptInterface
        public void setClickUrl(String clickUrl) {
            this.comm.clickUrl = clickUrl;
            Logger.debug("==800==", "setClickUrl = %s", (Object) clickUrl);
        }

        @JavascriptInterface
        public boolean isRewarded() {
            return S2SClips.this.isRewarded;
        }

        @JavascriptInterface
        public String getName() {
            return S2SClips.this.adProvider;
        }

        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
        @JavascriptInterface
        public String getTimestampAndPayload() {
            return S2SClips.this.getTimestamp() + "_" + S2SClips.this.getPayload();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void logClickedEvent() {
            if (S2SClips.this.evLog != null) {
                S2SClips.this.evLog.logClickedEvent();
            }
        }

        private void logClosedEvent() {
            if (S2SClips.this.evLog != null) {
                S2SClips.this.evLog.logClosedEvent();
            }
        }

        @JavascriptInterface
        public void click() {
            logClickedEvent();
        }

        @JavascriptInterface
        public void setEndCardClickTrackers(String[] trackers) {
            if (Logger.isDebugEnabled()) {
                Logger.debug("==800==", "setEndCardClickTrackers = %s", trackers == null ? "null" : Arrays.asList(trackers));
            }
            this.endCardClickTrackers = trackers;
        }

        @JavascriptInterface
        public void setEndCardImpressionTrackers(String[] trackers) {
            if (Logger.isDebugEnabled()) {
                Logger.debug("==800==", "setEndCardImpressionTrackers = %s", trackers == null ? "null" : Arrays.asList(trackers));
            }
            this.endCardImpressionTrackers = trackers;
        }

        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
        @JavascriptInterface
        public void setBaseUrl(String url) {
            this.baseUrl = url;
        }

        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
        @JavascriptInterface
        public void logEvent(String event) {
            if (S2SClips.this.evLog != null) {
                S2SClips.this.evLog.logEvent(event, S2SClips.this.getGridName(), S2SClips.this.getPosition());
            }
        }

        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
        @JavascriptInterface
        public void logEventData(String event, String data) {
            if (S2SClips.this.evLog != null) {
                S2SClips.this.evLog.logEvent(event, S2SClips.this.getGridName(), S2SClips.this.getPosition(), data);
            }
        }

        @JavascriptInterface
        public void markAsNonVideo() {
            this.isVideo = false;
        }

        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
        @JavascriptInterface
        public void setClickTrackers(String[] trackers) {
            if (Logger.isDebugEnabled()) {
                Logger.debug("==800==", "setClickTrackers = %s", trackers == null ? "null" : Arrays.asList(trackers));
            }
            this.interstitialClickTrackers = trackers;
        }

        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
        @JavascriptInterface
        public void setImpressionTrackers(String[] trackers) {
            if (Logger.isDebugEnabled()) {
                Logger.debug("==800==", "setImpressionTrackers = %s", trackers == null ? "null" : Arrays.asList(trackers));
            }
            this.interstitialImpressionTrackers = trackers;
        }

        @JavascriptInterface
        public void setShowInterstitialCloseDelayedSeconds(int showInterstitialCloseDelayedSeconds) {
            this.showInterstitialCloseDelayedSeconds = showInterstitialCloseDelayedSeconds;
        }
    }

    @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSCallback
    public int getAdWidth() {
        throw new RuntimeException("Not applicable to clips.");
    }

    @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSCallback
    public int getAdHeight() {
        throw new RuntimeException("Not applicable to clips.");
    }

    @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSCallback
    public int getScreenWidth() {
        return getAdManager().getScreenWidthLP();
    }

    @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSCallback
    public int getScreenHeight() {
        return getAdManager().getScreenHeightLP();
    }

    @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSCallback
    public float getDPI() {
        return getAdManager().getDPI();
    }

    public S2SClips setEventLogger(EventLogger evLog) {
        this.evLog = evLog;
        return this;
    }

    private static class S2SParams implements NonObfuscatable {
        public Ad ad;

        /* JADX INFO: loaded from: classes2.dex */
        public static class Ad implements NonObfuscatable {
            public long s2sWebViewLoadWaitTimeSeconds = 5;
        }

        private S2SParams() {
            this.ad = new Ad();
        }

        /* synthetic */ S2SParams(AnonymousClass1 x0) {
            this();
        }
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    protected BaseAdManager.GridParams newGridParams() {
        return new BaseAdManager.GridParams() { // from class: com.outfit7.talkingfriends.clips.S2SClips.2
        };
    }

    public static class O7MraidInterstitial {
        private String baseUrl;
        private Callback callback;
        private String content;
        private boolean isDebugMode;
        private MRAIDInterstitial mraidInterstitial;

        /* JADX INFO: loaded from: classes3.dex */
        public interface Callback {
            void adHidden();

            void adShown();

            String getBaseUrl();

            String getClickUrl();

            String getContent();

            Context getContext();

            boolean getEnableDelayedClosing();

            int getFingerprint();

            int getHeight();

            int getInterstitialType();

            boolean getIsVideo();

            int getPayload();

            int getShowInterstitialCloseDelayedSeconds();

            long getTimestamp();

            int getWidth();

            void loadCancelled();

            void openBrowser();

            void setRootColour(MRAIDInterstitial mRAIDInterstitial);

            void setupBrowser(O7MRAIDNativeFeatureProvider o7MRAIDNativeFeatureProvider);
        }

        public static class DefaultCallback implements Callback {
            @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
            public Context getContext() {
                return null;
            }

            @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
            public void loadCancelled() {
            }

            @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
            public void adHidden() {
            }

            @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
            public void adShown() {
            }

            @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
            public void setupBrowser(O7MRAIDNativeFeatureProvider featureProvider) {
            }

            @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
            public void openBrowser() {
            }

            @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
            public int getPayload() {
                return 0;
            }

            @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
            public long getTimestamp() {
                return 0L;
            }

            @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
            public int getFingerprint() {
                return 0;
            }

            @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
            public int getInterstitialType() {
                return 0;
            }

            @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
            public int getWidth() {
                return 0;
            }

            @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
            public int getHeight() {
                return 0;
            }

            @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
            public String getBaseUrl() {
                return null;
            }

            @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
            public String getContent() {
                return null;
            }

            @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
            public void setRootColour(MRAIDInterstitial ad) {
            }

            @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
            public boolean getEnableDelayedClosing() {
                return false;
            }

            @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
            public String getClickUrl() {
                return null;
            }

            @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
            public int getShowInterstitialCloseDelayedSeconds() {
                return 0;
            }

            @Override // com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Callback
            public boolean getIsVideo() {
                return true;
            }
        }

        public O7MraidInterstitial(Callback callback, boolean isDebugMode) {
            this.callback = callback;
            this.isDebugMode = isDebugMode;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Context getContext() {
            return this.callback.getContext();
        }

        /* JADX INFO: loaded from: classes2.dex */
        public static class O7MRAIDNativeFeatureProvider extends MRAIDNativeFeatureProvider {
            public O7MRAIDNativeFeatureProvider(Context context, MRAIDNativeFeatureManager nativeFeatureManager) {
                super(context, nativeFeatureManager);
            }

            public void setFingerprint(long fingerPrint) {
                this.fingerPrint = fingerPrint;
            }

            public void setAdType(int adType) {
                this.adType = adType;
            }

            public void setTimestamp(long timestamp) {
                this.timestamp = timestamp;
            }

            public void setPayload(int payload) {
                this.payload = payload;
            }

            public void setUseExtendedBarcode(boolean useExtendedBarcode) {
                this.useExtendedBarcode = useExtendedBarcode;
            }

            public void setDebugMode(boolean isInDebugMode) {
                this.isInDebugMode = isInDebugMode;
            }
        }

        /* JADX INFO: loaded from: classes3.dex */
        private class Listener implements MRAIDInterstitialListener, MRAIDNativeFeatureListener {
            private boolean loadCancelled;
            MRAIDNativeFeatureManager nativeFeatureManager;
            O7MRAIDNativeFeatureProvider nativeFeatureProvider;

            private Listener() {
                this.nativeFeatureManager = new MRAIDNativeFeatureManager(O7MraidInterstitial.this.getContext(), new ArrayList(Arrays.asList(S2SAdProvider.SUPPORTED_NATIVE_FEATURES)));
                this.nativeFeatureProvider = new O7MRAIDNativeFeatureProvider(O7MraidInterstitial.this.getContext(), this.nativeFeatureManager) { // from class: com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Listener.1
                    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                        if (p1 == null) {
                            return;
                        }
                        p0.startActivity(p1);
                    }

                    /* JADX WARN: Type inference failed for: r0v20, types: [com.outfit7.talkingfriends.clips.S2SClips$O7MraidInterstitial$Listener$1$1] */
                    @Override // o7.org.nexage.sourcekit.mraid.nativefeature.MRAIDNativeFeatureProvider
                    public void openBrowser(final String url) {
                        Logger.debug("==800==", "callback.getClickUrl() = %s", (Object) O7MraidInterstitial.this.callback.getClickUrl());
                        if (O7MraidInterstitial.this.callback.getClickUrl() != null) {
                            new Thread() { // from class: com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.Listener.1.1
                                @Override // java.lang.Thread, java.lang.Runnable
                                public void run() {
                                    S2SClips.imitateClick(url, O7MraidInterstitial.this.mraidInterstitial.getUserAgent());
                                }
                            }.start();
                        }
                        if (S2SAdProvider.useBuiltInBrowser()) {
                            O7MraidInterstitial.this.callback.setupBrowser(this);
                            if (O7MraidInterstitial.this.callback.getClickUrl() != null) {
                                url = O7MraidInterstitial.this.callback.getClickUrl();
                            }
                            super.openBrowser(url);
                            return;
                        }
                        try {
                            Context context = O7MraidInterstitial.this.getContext();
                            if (O7MraidInterstitial.this.callback.getClickUrl() != null) {
                                url = O7MraidInterstitial.this.callback.getClickUrl();
                            }
                            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, new Intent("android.intent.action.VIEW", Uri.parse(url)));
                        } catch (Throwable th) {
                        }
                    }
                };
            }

            /* synthetic */ Listener(O7MraidInterstitial x0, AnonymousClass1 x1) {
                this();
            }

            @Override // o7.org.nexage.sourcekit.mraid.MRAIDInterstitialListener
            public void loadCancelled() {
                Logger.debug("==800==", "loadCancelled");
                this.loadCancelled = true;
                O7MraidInterstitial.this.callback.loadCancelled();
            }

            @Override // o7.org.nexage.sourcekit.mraid.MRAIDInterstitialListener
            public void mraidInterstitialHide(MRAIDInterstitial mraidInterstitial) {
                Logger.debug("==800==", "mraidInterstitialHide");
                BaseAdManager.AdManagerCallback main = AdManager.getAdManagerCallback();
                main.decMenuDisabled();
                main.softResume();
                O7MraidInterstitial.this.callback.adHidden();
            }

            @Override // o7.org.nexage.sourcekit.mraid.MRAIDInterstitialListener
            public void mraidInterstitialShow(MRAIDInterstitial mraidInterstitial) {
                Logger.debug("==800==", "mraidInterstitialShow");
                BaseAdManager.AdManagerCallback main = AdManager.getAdManagerCallback();
                main.incMenuDisabled();
                main.softPause();
                O7MraidInterstitial.this.callback.adShown();
            }

            @Override // o7.org.nexage.sourcekit.mraid.MRAIDInterstitialListener
            public void mraidInterstitialLoaded(MRAIDInterstitial mraidInterstitial, String url) {
                Logger.debug("==800==", "mraidInterstitialLoaded = %s", (Object) url);
                if (!this.loadCancelled) {
                    mraidInterstitial.show();
                }
            }

            @Override // o7.org.nexage.sourcekit.mraid.MRAIDNativeFeatureListener
            public void mraidNativeFeatureCallTel(String url) {
                Logger.debug("==800==", "mraidNativeFeatureCallTel %s", (Object) url);
                this.nativeFeatureProvider.callTel(url);
            }

            @Override // o7.org.nexage.sourcekit.mraid.MRAIDNativeFeatureListener
            public void mraidNativeFeatureCreateCalendarEvent(String eventJSON) {
                Logger.debug("==800==", "mraidNativeFeatureCreateCalendarEvent %s", (Object) eventJSON);
                this.nativeFeatureProvider.createCalendarEvent(eventJSON);
            }

            @Override // o7.org.nexage.sourcekit.mraid.MRAIDNativeFeatureListener
            public void mraidNativeFeaturePlayVideo(String url) {
                Logger.debug("==800==", "mraidNativeFeaturePlayVideo %s", (Object) url);
                this.nativeFeatureProvider.playVideo(url);
            }

            @Override // o7.org.nexage.sourcekit.mraid.MRAIDNativeFeatureListener
            public void mraidNativeFeatureOpenBrowser(String url) {
                Logger.debug("==800==", "mraidNativeFeatureOpenBrowser %s", (Object) url);
                O7MraidInterstitial.this.callback.openBrowser();
                this.nativeFeatureProvider.openBrowser(url);
                O7MraidInterstitial.this.mraidInterstitial.hide();
            }

            @Override // o7.org.nexage.sourcekit.mraid.MRAIDNativeFeatureListener
            public void mraidNativeFeatureStorePicture(String url) {
                Logger.debug("==800==", "mraidNativeFeatureStorePicture %s", (Object) url);
                this.nativeFeatureProvider.storePicture(url);
            }

            @Override // o7.org.nexage.sourcekit.mraid.MRAIDNativeFeatureListener
            public void mraidNativeFeatureSendSms(String url) {
                Logger.debug("==800==", "mraidNativeFeatureSendSms %s", (Object) url);
                this.nativeFeatureProvider.sendSms(url);
            }
        }

        public void showAd() throws Throwable {
            final Listener listener = new Listener(this, null);
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.1
                @Override // java.lang.Runnable
                public void run() {
                    O7MraidInterstitial.this.mraidInterstitial = new MRAIDInterstitial(O7MraidInterstitial.this.getContext(), O7MraidInterstitial.this.callback.getBaseUrl(), O7MraidInterstitial.this.callback.getContent(), S2SAdProvider.SUPPORTED_NATIVE_FEATURES, listener, listener, listener, O7MraidInterstitial.this.callback.getShowInterstitialCloseDelayedSeconds(), !O7MraidInterstitial.this.callback.getIsVideo(), O7MraidInterstitial.this.isDebugMode);
                    LinearLayout barCodeLayout = AdManager.getAdManagerCallback().getAdManager().getUseExtendedBarcode() ? AdBarcodePainter.setupExtendedBarCode(O7MraidInterstitial.this.getContext(), O7MraidInterstitial.this.callback.getFingerprint(), O7MraidInterstitial.this.callback.getInterstitialType(), O7MraidInterstitial.this.callback.getPayload(), O7MraidInterstitial.this.callback.getTimestamp()) : AdBarcodePainter.setupShortBarCode(O7MraidInterstitial.this.getContext(), O7MraidInterstitial.this.callback.getFingerprint());
                    O7MraidInterstitial.this.mraidInterstitial.setBarCodeLayout(barCodeLayout);
                    if (O7MraidInterstitial.this.callback.getEnableDelayedClosing()) {
                        O7MraidInterstitial.this.mraidInterstitial.enableDelayedClosing();
                    }
                    O7MraidInterstitial.this.callback.setRootColour(O7MraidInterstitial.this.mraidInterstitial);
                    if (O7MraidInterstitial.this.callback.getWidth() > 0 && O7MraidInterstitial.this.callback.getHeight() > 0) {
                        O7MraidInterstitial.this.mraidInterstitial.setWidth(O7MraidInterstitial.this.callback.getWidth());
                        O7MraidInterstitial.this.mraidInterstitial.setHeight(O7MraidInterstitial.this.callback.getHeight());
                    }
                    O7MraidInterstitial.this.mraidInterstitial.setupDlg();
                }
            });
            startProgressBarTimer();
        }

        private void startProgressBarTimer() throws Throwable {
            long waitTime = getLoadWaitTime();
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.outfit7.talkingfriends.clips.S2SClips.O7MraidInterstitial.2
                @Override // java.lang.Runnable
                public void run() {
                    if (O7MraidInterstitial.this.mraidInterstitial != null) {
                        O7MraidInterstitial.this.mraidInterstitial.cancelLoad();
                    }
                }
            }, waitTime);
        }

        private long getLoadWaitTime() throws Throwable {
            Context main = getContext();
            S2SParams jsonResponse = new S2SParams(null);
            try {
                Util.JSONToExistingObj(main, GridManager.FILE_JSON_RESPONSE, jsonResponse);
            } catch (IOException e) {
            }
            return jsonResponse.ad.s2sWebViewLoadWaitTimeSeconds * 1000;
        }

        public void runDelayedClosingRoutine() {
            if (this.mraidInterstitial != null) {
                this.mraidInterstitial.runDelayedClosingRoutine();
            }
        }
    }
}
