package com.inmobi.ads;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.VisibleForTesting;
import android.view.View;
import android.view.ViewGroup;
import com.integralads.avid.library.inmobi.session.AvidManagedVideoAdSession;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.mopub.common.Constants;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyConstants;
import java.lang.ref.WeakReference;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;

/* JADX INFO: compiled from: NativeVideoAdContainer.java */
/* JADX INFO: loaded from: classes.dex */
@TargetApi(15)
public class ba extends ad {
    private static final String A = null;
    private final AdContainer.a B;
    WeakReference<View> y;
    ae.a z;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/ba;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/ba;-><clinit>()V");
            safedk_ba_clinit_7f2e66c699e464f38c93e047e10e6367();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/ba;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    ba(@NonNull Context context, @NonNull AdContainer.RenderingProperties renderingProperties, @NonNull ak akVar, @NonNull String str, @NonNull String str2, @Nullable Set<bm> set, @NonNull b bVar) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/ba;-><init>(Landroid/content/Context;Lcom/inmobi/ads/AdContainer$RenderingProperties;Lcom/inmobi/ads/ak;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Lcom/inmobi/ads/b;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, renderingProperties, akVar, str, str2, set, bVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/ba;-><init>(Landroid/content/Context;Lcom/inmobi/ads/AdContainer$RenderingProperties;Lcom/inmobi/ads/ak;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Lcom/inmobi/ads/b;)V");
    }

    static void safedk_ba_clinit_7f2e66c699e464f38c93e047e10e6367() {
        A = ba.class.getSimpleName();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ba(Context p1, AdContainer.RenderingProperties p2, ak p3, String p4, String p5, Set p6, b p7, StartTimeStats p8) {
        super(p1, p2, p3, p4, p5, p6, p7);
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/ba;-><init>(Landroid/content/Context;Lcom/inmobi/ads/AdContainer$RenderingProperties;Lcom/inmobi/ads/ak;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Lcom/inmobi/ads/b;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/ads/ba;-><init>(Landroid/content/Context;Lcom/inmobi/ads/AdContainer$RenderingProperties;Lcom/inmobi/ads/ak;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Lcom/inmobi/ads/b;)V")) {
            return;
        }
        super(p1, p2, p3, p4, p5, p6, p7);
        this.B = new AdContainer.a() { // from class: com.inmobi.ads.ba.1
            @Override // com.inmobi.ads.AdContainer.a
            public final void a() {
                String unused = ba.A;
                ad.c cVarE = ba.this.e();
                if (cVarE != null) {
                    cVarE.a();
                }
            }

            @Override // com.inmobi.ads.AdContainer.a
            public final void a(@NonNull Object obj) {
                if (ba.this.l() != null) {
                    bb bbVar = (bb) obj;
                    String unused = ba.A;
                    bbVar.v.put("didRequestFullScreen", true);
                    bbVar.v.put("isFullScreen", true);
                    bbVar.v.put("shouldAutoPlay", true);
                    if (bbVar.y != null) {
                        bbVar.y.v.put("didRequestFullScreen", true);
                        bbVar.y.v.put("isFullScreen", true);
                        bbVar.y.v.put("shouldAutoPlay", true);
                    }
                    if (AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_INLINE == ba.this.b.a) {
                        ba.this.getViewableAd().a(1);
                        bbVar.a(NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_FULLSCREEN, ba.this.g(bbVar));
                    }
                    ad.c cVarE = ba.this.e();
                    if (cVarE != null) {
                        cVarE.b();
                    }
                }
            }

            @Override // com.inmobi.ads.AdContainer.a
            public final void b(@NonNull Object obj) {
                String unused = ba.A;
                bb bbVar = (bb) obj;
                bbVar.v.put("didRequestFullScreen", false);
                bbVar.v.put("isFullScreen", false);
                if (bbVar.y != null) {
                    bbVar.y.v.put("didRequestFullScreen", false);
                    bbVar.y.v.put("isFullScreen", false);
                    bbVar.y.y = null;
                }
                bbVar.y = null;
                if (ba.this.b.a == AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_INLINE) {
                    ba.this.getViewableAd().a(2);
                    if (ba.this.k != null) {
                        ba.this.k.getViewableAd().a(16);
                    }
                    bbVar.a(NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_EXIT_FULLSCREEN, ba.this.g(bbVar));
                } else {
                    ba.this.getViewableAd().a(3);
                }
                ad.c cVarE = ba.this.e();
                if (cVarE != null) {
                    cVarE.f();
                }
            }
        };
        this.z = new ae.a() { // from class: com.inmobi.ads.ba.2
            @Override // com.inmobi.ads.ae.a
            public final void a(View view, boolean z) {
                ba.this.a(z);
                ba.a(ba.this, view, z);
            }
        };
        this.a = p3;
    }

    @Override // com.inmobi.ads.ad
    final void a(View view) {
        if (!k() && !this.i && (view instanceof NativeVideoView)) {
            NativeVideoView nativeVideoView = (NativeVideoView) view;
            this.h = true;
            HashMap map = new HashMap();
            map.put("type", AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_FULLSCREEN == getRenderingProperties().a ? SchemaSymbols.ATTVAL_INT : TapjoyConstants.TJC_PLUGIN_NATIVE);
            map.put("clientRequestId", this.e);
            map.put("impId", this.d);
            com.inmobi.commons.core.e.b.a();
            com.inmobi.commons.core.e.b.a(CampaignUnit.JSON_KEY_ADS, "ViewableBeaconFired", map);
            f((bb) nativeVideoView.getTag());
        }
    }

    @Override // com.inmobi.ads.ad
    final boolean i() {
        return AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_INLINE == this.b.a && l() != null;
    }

    @Override // com.inmobi.ads.ad, com.inmobi.ads.AdContainer
    @SuppressLint({"SwitchIntDef"})
    public bw getViewableAd() {
        Context contextJ = j();
        if (this.g == null && contextJ != null) {
            g();
            this.g = new w(this, new bz(this));
            if (this.f != null) {
                if (contextJ instanceof Activity) {
                    try {
                        Activity activity = (Activity) contextJ;
                        for (bm bmVar : this.f) {
                            switch (bmVar.a) {
                                case 1:
                                    bw bwVar = this.g;
                                    Map<String, Object> map = bmVar.b;
                                    bb bbVar = (bb) this.a.c("VIDEO").get(0);
                                    StringBuilder sb = new StringBuilder();
                                    for (NativeTracker nativeTracker : bbVar.u) {
                                        if (NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_MOAT == nativeTracker.b) {
                                            sb.append(nativeTracker.a);
                                        }
                                    }
                                    if (sb.length() > 0) {
                                        map.put("zMoatVASTIDs", sb.toString());
                                    }
                                    this.g = new ab(activity, bwVar, this, map);
                                    break;
                                case 3:
                                    AvidManagedVideoAdSession avidManagedVideoAdSession = (AvidManagedVideoAdSession) bmVar.b.get("avidAdSession");
                                    if (avidManagedVideoAdSession != null) {
                                        this.g = new r(activity, this.g, this, avidManagedVideoAdSession);
                                    }
                                    break;
                            }
                        }
                    } catch (Exception e) {
                        new StringBuilder("Exception occurred while creating the video viewable ad : ").append(e.getMessage());
                        com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
                    }
                } else {
                    HashMap map2 = new HashMap();
                    map2.put("type", TapjoyConstants.TJC_PLUGIN_NATIVE);
                    map2.put("impId", this.d);
                    com.inmobi.commons.core.e.b.a();
                    com.inmobi.commons.core.e.b.a(CampaignUnit.JSON_KEY_ADS, "TrackersForService", map2);
                }
            }
        }
        return this.g;
    }

    @Override // com.inmobi.ads.ad, com.inmobi.ads.AdContainer
    @NonNull
    public AdContainer.a getFullScreenEventsListener() {
        return this.B;
    }

    @Override // com.inmobi.ads.ad, com.inmobi.ads.AdContainer
    @Nullable
    public View getVideoContainerView() {
        if (this.y == null) {
            return null;
        }
        return this.y.get();
    }

    @Override // com.inmobi.ads.ad
    final boolean n() {
        return !this.o;
    }

    final void w() {
        this.g.a(5);
    }

    final void e(bb bbVar) {
        new StringBuilder("Firing Q4 beacons for completion at ").append(bbVar.E);
        bbVar.v.put("didQ4Fire", true);
        bbVar.a(NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_Q4, g(bbVar));
        this.g.a(12);
        HashMap map = new HashMap();
        map.put("url", bbVar.b().b());
        map.put("isCached", "1");
        map.put("completeAfter", Integer.valueOf(bbVar.E));
        a("VideoQ4Completed", map);
    }

    @Override // com.inmobi.ads.ad
    final void q() {
        super.q();
        NativeVideoWrapper nativeVideoWrapper = (NativeVideoWrapper) getVideoContainerView();
        if (nativeVideoWrapper != null) {
            nativeVideoWrapper.getVideoView().pause();
        }
    }

    @VisibleForTesting
    private static String y() {
        SecureRandom secureRandom = new SecureRandom();
        StringBuilder sb = new StringBuilder();
        int iNextInt = 0;
        while (iNextInt == 0) {
            iNextInt = (secureRandom.nextInt() & Integer.MAX_VALUE) % 10;
        }
        sb.append(iNextInt);
        for (int i = 1; i < 8; i++) {
            sb.append((secureRandom.nextInt() & Integer.MAX_VALUE) % 10);
        }
        return sb.toString();
    }

    @Override // com.inmobi.ads.ad, com.inmobi.ads.AdContainer
    public void destroy() {
        NativeVideoWrapper nativeVideoWrapper;
        if (!this.i) {
            if (getVideoContainerView() != null && (nativeVideoWrapper = (NativeVideoWrapper) getVideoContainerView()) != null) {
                nativeVideoWrapper.getVideoView().c();
            }
            super.destroy();
        }
    }

    private void f(@NonNull bb bbVar) {
        if (((Boolean) bbVar.v.get("didImpressionFire")).booleanValue()) {
            return;
        }
        List<NativeTracker> list = bbVar.u;
        Map<String, String> mapG = g(bbVar);
        List arrayList = new ArrayList();
        for (NativeTracker nativeTracker : list) {
            if (NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_VIDEO_RENDER == nativeTracker.b) {
                if (nativeTracker.a.startsWith(Constants.HTTP)) {
                    bb.a(nativeTracker, mapG);
                }
                arrayList = (List) nativeTracker.d.get("referencedEvents");
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    bbVar.a((NativeTracker.TrackerEventType) it.next(), mapG);
                }
            }
        }
        if (arrayList.isEmpty()) {
            bbVar.a(NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_PLAY, mapG);
            bbVar.a(NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_RENDER, mapG);
        }
        this.a.d.a(NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_RENDER, g(bbVar));
        bbVar.v.put("didImpressionFire", true);
        this.g.a(0);
        if (this.b.a == AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_INLINE) {
            HashMap map = new HashMap();
            map.put("type", TapjoyConstants.TJC_PLUGIN_NATIVE);
            map.put("clientRequestId", this.e);
            map.put("impId", this.d);
            a("AdRendered", map);
        }
        if (e() != null) {
            e().d();
        }
    }

    @Override // com.inmobi.ads.ad
    protected final void b(@NonNull ag agVar) {
        NativeVideoWrapper nativeVideoWrapper;
        switch (agVar.l) {
            case 0:
                break;
            case 1:
                super.b(agVar);
                break;
            case 2:
            default:
                try {
                    if (AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_FULLSCREEN == this.b.a) {
                        super.b(agVar);
                        if (!"VIDEO".equals(agVar.b)) {
                            new StringBuilder("Action 2 not valid for asset of type: ").append(agVar.b);
                        } else {
                            NativeVideoWrapper nativeVideoWrapper2 = (NativeVideoWrapper) getVideoContainerView();
                            if (nativeVideoWrapper2 != null) {
                                nativeVideoWrapper2.getVideoView().d();
                                NativeVideoView videoView = nativeVideoWrapper2.getVideoView();
                                if (videoView.b() && videoView.c.isPlaying()) {
                                    videoView.c.pause();
                                    videoView.c.seekTo(0);
                                    if (videoView.getTag() != null) {
                                        bb bbVar = (bb) videoView.getTag();
                                        bbVar.v.put("didPause", true);
                                        bbVar.v.put("seekPosition", 0);
                                        bbVar.v.put("didCompleteQ4", true);
                                    }
                                    videoView.c.a = 4;
                                    videoView.getPlaybackEventListener().a(4);
                                }
                                if (videoView.c != null) {
                                    videoView.c.b = 4;
                                }
                            }
                        }
                    } else {
                        ad.c cVarE = e();
                        if (cVarE != null) {
                            cVarE.i();
                        }
                    }
                } catch (Exception e) {
                    new StringBuilder("Action 2 not valid for asset of type: ").append(agVar.b);
                    com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
                    return;
                }
                break;
            case 3:
                try {
                    if (this.t != null) {
                        this.t.c("window.imraid.broadcastEvent('replay');");
                    }
                    if (f() != null) {
                        View viewF = f();
                        NativeTimerView nativeTimerViewB = ad.b(viewF);
                        if (nativeTimerViewB != null) {
                            nativeTimerViewB.a();
                        }
                        ViewGroup viewGroup = (ViewGroup) viewF.getParent();
                        if (viewGroup != null) {
                            viewGroup.removeView(viewF);
                        }
                    }
                    if (!"VIDEO".equals(agVar.b)) {
                        new StringBuilder("Action 3 not valid for asset of type: ").append(agVar.b);
                    } else {
                        NativeVideoWrapper nativeVideoWrapper3 = (NativeVideoWrapper) getVideoContainerView();
                        if (nativeVideoWrapper3 != null) {
                            nativeVideoWrapper3.getVideoView().e();
                            nativeVideoWrapper3.getVideoView().start();
                        }
                    }
                } catch (Exception e2) {
                    new StringBuilder("Encountered unexpected error in handling replay action on video: ").append(e2.getMessage());
                    com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, BaseAdManager.AD_PROVIDER_INMOBI, "SDK encountered unexpected error in replaying video");
                    com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e2));
                    return;
                }
                break;
            case 4:
                try {
                    if (AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_INLINE == this.b.a && (nativeVideoWrapper = (NativeVideoWrapper) getVideoContainerView()) != null) {
                        NativeVideoView videoView2 = nativeVideoWrapper.getVideoView();
                        bb bbVar2 = (bb) videoView2.getTag();
                        if (videoView2.getState() != 1) {
                            try {
                                if (!this.i && this.m.get() != null && !((Boolean) bbVar2.v.get("didRequestFullScreen")).booleanValue()) {
                                    bbVar2.v.put("didRequestFullScreen", true);
                                    bbVar2.v.put("seekPosition", Integer.valueOf(videoView2.getCurrentPosition()));
                                    bbVar2.v.put("lastMediaVolume", Integer.valueOf(videoView2.getVolume()));
                                    if (videoView2.getMediaPlayer().isPlaying()) {
                                        videoView2.getMediaPlayer().pause();
                                    }
                                    videoView2.getMediaPlayer().a = 4;
                                    bbVar2.v.put("isFullScreen", true);
                                    bbVar2.v.put("seekPosition", Integer.valueOf(videoView2.getMediaPlayer().getCurrentPosition()));
                                    m();
                                    break;
                                }
                            } catch (Exception e3) {
                                new StringBuilder("SDK encountered unexpected error in handling the onVideoRequestedFullScreen event; ").append(e3.getMessage());
                                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e3));
                                return;
                            }
                            new StringBuilder("Encountered unexpected error in handling fullscreen action on video: ").append(e.getMessage());
                            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, BaseAdManager.AD_PROVIDER_INMOBI, "SDK encountered unexpected error in expanding video to fullscreen");
                            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
                        }
                    }
                } catch (Exception e4) {
                    new StringBuilder("Encountered unexpected error in handling fullscreen action on video: ").append(e4.getMessage());
                    com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, BaseAdManager.AD_PROVIDER_INMOBI, "SDK encountered unexpected error in expanding video to fullscreen");
                    com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e4));
                    return;
                }
                break;
            case 5:
                try {
                    NativeVideoWrapper nativeVideoWrapper4 = (NativeVideoWrapper) getVideoContainerView();
                    if (nativeVideoWrapper4 != null) {
                        bb bbVar3 = (bb) nativeVideoWrapper4.getVideoView().getTag();
                        bbVar3.v.put("shouldAutoPlay", true);
                        if (bbVar3.y != null) {
                            bbVar3.y.v.put("shouldAutoPlay", true);
                        }
                        nativeVideoWrapper4.getVideoView().start();
                    }
                } catch (Exception e5) {
                    new StringBuilder("Encountered unexpected error in handling play action on video: ").append(e5.getMessage());
                    com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, BaseAdManager.AD_PROVIDER_INMOBI, "SDK encountered unexpected error in playing video");
                    com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e5));
                    return;
                }
                break;
        }
    }

    final void a(bb bbVar, int i) {
        if (!this.i) {
            HashMap map = new HashMap();
            map.put(IronSourceConstants.ERROR_CODE_KEY, String.valueOf(i));
            map.put("reason", "Video Player Error");
            map.put("url", bbVar.b().b());
            a("VideoError", map);
            bbVar.a(NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_ERROR, g(bbVar));
            this.g.a(17);
        }
    }

    final void a(bb bbVar) {
        if (!this.i) {
            c(f());
            bbVar.a(NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_PAUSE, g(bbVar));
            this.g.a(7);
        }
    }

    final void b(bb bbVar) {
        if (!this.i) {
            d(f());
            bbVar.a(NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_RESUME, g(bbVar));
            this.g.a(8);
        }
    }

    final void c(bb bbVar) {
        if (!this.i) {
            bbVar.v.put("lastMediaVolume", 0);
            bbVar.a(NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_MUTE, g(bbVar));
            this.g.a(13);
        }
    }

    final void d(bb bbVar) {
        if (!this.i) {
            bbVar.v.put("lastMediaVolume", 15);
            bbVar.a(NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_UNMUTE, g(bbVar));
            this.g.a(14);
        }
    }

    final void b(bb bbVar, int i) {
        if (!this.i) {
            switch (i) {
                case 0:
                    bbVar.a(NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_Q1, g(bbVar));
                    HashMap map = new HashMap();
                    map.put("url", bbVar.b().b());
                    map.put("isCached", "1");
                    a("VideoQ1Completed", map);
                    this.g.a(9);
                    break;
                case 1:
                    bbVar.a(NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_Q2, g(bbVar));
                    HashMap map2 = new HashMap();
                    map2.put("url", bbVar.b().b());
                    map2.put("isCached", "1");
                    a("VideoQ2Completed", map2);
                    this.g.a(10);
                    break;
                case 2:
                    bbVar.a(NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_Q3, g(bbVar));
                    HashMap map3 = new HashMap();
                    map3.put("url", bbVar.b().b());
                    map3.put("isCached", "1");
                    a("VideoQ3Completed", map3);
                    this.g.a(11);
                    break;
                case 3:
                    if (!((Boolean) bbVar.v.get("didQ4Fire")).booleanValue()) {
                        e(bbVar);
                    }
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> g(@NonNull bb bbVar) {
        ai aiVar = (ai) bbVar.t;
        HashMap map = new HashMap(4);
        NativeVideoWrapper nativeVideoWrapper = (NativeVideoWrapper) this.y.get();
        if (nativeVideoWrapper != null) {
            map.put("$MD", String.valueOf((int) Math.round((((double) nativeVideoWrapper.getVideoView().getDuration()) * 1.0d) / 1000.0d)));
        }
        map.put("[ERRORCODE]", "405");
        int iIntValue = ((Integer) bbVar.v.get("seekPosition")).intValue();
        map.put("[CONTENTPLAYHEAD]", String.format(Locale.US, "%02d:%02d:%02d.%03d", Long.valueOf(TimeUnit.MILLISECONDS.toHours(iIntValue)), Long.valueOf(TimeUnit.MILLISECONDS.toMinutes(iIntValue) - TimeUnit.HOURS.toMinutes(TimeUnit.MILLISECONDS.toHours(iIntValue))), Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(iIntValue) - TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(iIntValue))), Long.valueOf(((long) iIntValue) - (TimeUnit.MILLISECONDS.toSeconds(iIntValue) * 1000))));
        map.put("[CACHEBUSTING]", y());
        map.put("[ASSETURI]", bbVar.b().b());
        map.put("$TS", String.valueOf(System.currentTimeMillis()));
        map.put("$LTS", String.valueOf(this.a.d.z));
        if (aiVar != null) {
            map.put("$STS", String.valueOf(aiVar.z));
        }
        return map;
    }

    static /* synthetic */ void a(ba baVar, View view, final boolean z) {
        final bb bbVar;
        final NativeVideoView nativeVideoView = (NativeVideoView) view.findViewById(Integer.MAX_VALUE);
        if (nativeVideoView == null || (bbVar = (bb) nativeVideoView.getTag()) == null) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.inmobi.ads.ba.3
            @Override // java.lang.Runnable
            public final void run() {
                bbVar.v.put(TJAdUnitConstants.String.VISIBLE, Boolean.valueOf(z));
                if (z && !ba.this.j) {
                    bbVar.v.put("lastVisibleTimestamp", Long.valueOf(SystemClock.uptimeMillis()));
                    if (nativeVideoView.i && nativeVideoView.getMediaPlayer() != null) {
                        if (bbVar.a()) {
                            nativeVideoView.e();
                        } else {
                            nativeVideoView.d();
                        }
                    }
                    NativeVideoView nativeVideoView2 = nativeVideoView;
                    if (nativeVideoView2.h != null) {
                        nativeVideoView2.h.removeMessages(0);
                    }
                    nativeVideoView2.i = false;
                    if (1 != nativeVideoView.getState()) {
                        if (2 == nativeVideoView.getState() || 4 == nativeVideoView.getState() || (5 == nativeVideoView.getState() && bbVar.C)) {
                            nativeVideoView.start();
                            return;
                        }
                        return;
                    }
                    nativeVideoView.getMediaPlayer().b = 3;
                    return;
                }
                NativeVideoView nativeVideoView3 = nativeVideoView;
                int i = bbVar.F;
                if (!nativeVideoView3.i && 4 != nativeVideoView3.getState()) {
                    if (nativeVideoView3.h == null) {
                        nativeVideoView3.h = new Handler(Looper.getMainLooper());
                    }
                    if (i > 0) {
                        nativeVideoView3.i = true;
                        nativeVideoView3.d();
                        nativeVideoView3.h.postDelayed(new Runnable() { // from class: com.inmobi.ads.NativeVideoView.8
                            AnonymousClass8() {
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                NativeVideoView.this.pause();
                            }
                        }, i * 1000);
                        return;
                    }
                    nativeVideoView3.pause();
                }
            }
        });
    }
}
