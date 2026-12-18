package com.inmobi.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.squareup.picasso.Picasso;
import com.tapjoy.TapjoyConstants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class InMobiNative {
    private static final String TAG = null;
    private static ConcurrentHashMap<af, WeakReference<NativeAdRequestListener>> prefetchAdUnitMap;
    private a mClientCallbackHandler;
    private WeakReference<Context> mContextRef;
    private boolean mDownloaderEnabled;
    private Map<String, String> mExtras;
    private String mKeywords;
    private LockScreenListener mLockScreenListener;
    private final j.b mNativeAdListener;
    private af mNativeAdUnit;
    private Downloader mNativeDownloader;
    private NativeAdListener mNativeListener;
    private long mPlacementId;
    private WeakReference<View> mPrimaryView;
    private boolean mPrimaryViewReturned;

    public interface LockScreenListener {
        void onActionRequired(InMobiNative inMobiNative);
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface NativeAdListener {
        void onAdClicked(@NonNull InMobiNative inMobiNative);

        void onAdFullScreenDismissed(InMobiNative inMobiNative);

        void onAdFullScreenDisplayed(InMobiNative inMobiNative);

        void onAdFullScreenWillDisplay(InMobiNative inMobiNative);

        void onAdImpressed(@NonNull InMobiNative inMobiNative);

        void onAdLoadFailed(@NonNull InMobiNative inMobiNative, @NonNull InMobiAdRequestStatus inMobiAdRequestStatus);

        void onAdLoadSucceeded(@NonNull InMobiNative inMobiNative);

        void onAdStatusChanged(@NonNull InMobiNative inMobiNative);

        void onMediaPlaybackComplete(@NonNull InMobiNative inMobiNative);

        void onUserSkippedMedia(@NonNull InMobiNative inMobiNative);

        void onUserWillLeaveApplication(InMobiNative inMobiNative);
    }

    /* JADX INFO: loaded from: classes3.dex */
    public interface NativeAdRequestListener {
        void onAdRequestCompleted(InMobiAdRequestStatus inMobiAdRequestStatus, InMobiNative inMobiNative);
    }

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/InMobiNative;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/InMobiNative;-><clinit>()V");
            safedk_InMobiNative_clinit_90890702c41772eadf5d9054f1cadcf1();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiNative;-><clinit>()V");
        }
    }

    static void safedk_InMobiNative_clinit_90890702c41772eadf5d9054f1cadcf1() {
        TAG = InMobiNative.class.getSimpleName();
        prefetchAdUnitMap = new ConcurrentHashMap<>(5, 0.9f, 3);
    }

    public InMobiNative(Context context, long j, NativeAdListener nativeAdListener) {
        this.mDownloaderEnabled = true;
        this.mNativeAdListener = new j.b() { // from class: com.inmobi.ads.InMobiNative.2
            @Override // com.inmobi.ads.j.b
            public final void a() {
                InMobiNative.this.fireTRC("AR", "");
                InMobiNative.this.mClientCallbackHandler.sendEmptyMessage(1);
            }

            @Override // com.inmobi.ads.j.b
            public final void a(boolean z) {
            }

            @Override // com.inmobi.ads.j.b
            public final void a(j jVar) {
            }

            @Override // com.inmobi.ads.j.b
            public final void a(InMobiAdRequestStatus inMobiAdRequestStatus) {
                switch (AnonymousClass3.a[inMobiAdRequestStatus.getStatusCode().ordinal()]) {
                    case 1:
                        InMobiNative.this.fireTRC("ART", "NetworkNotAvailable");
                        break;
                    case 2:
                    case 3:
                        InMobiNative.this.fireTRC("ART", "LoadInProgress");
                        break;
                    case 4:
                        InMobiNative.this.fireTRC("ART", "FrequentRequests");
                        break;
                    case 5:
                        InMobiNative.this.fireTRC("ART", "MissingRequiredDependencies");
                        break;
                    case 6:
                        InMobiNative.this.fireTRC("ART", "ReloadNotPermitted");
                        break;
                    default:
                        InMobiNative.this.fireTRC("AF", "");
                        break;
                }
                Message messageObtain = Message.obtain();
                messageObtain.what = 2;
                messageObtain.obj = inMobiAdRequestStatus;
                InMobiNative.this.mClientCallbackHandler.sendMessage(messageObtain);
            }

            @Override // com.inmobi.ads.j.b
            public final void b() {
                String unused = InMobiNative.TAG;
            }

            @Override // com.inmobi.ads.j.b
            public final void c() {
                InMobiNative.this.mClientCallbackHandler.sendEmptyMessage(3);
            }

            @Override // com.inmobi.ads.j.b
            public final void d() {
                InMobiNative.this.fireTRC("AVE", "");
                InMobiNative.this.mClientCallbackHandler.sendEmptyMessage(4);
            }

            @Override // com.inmobi.ads.j.b
            public final void e() {
                InMobiNative.this.fireTRC("AVCO", "");
                InMobiNative.this.mClientCallbackHandler.sendEmptyMessage(5);
            }

            @Override // com.inmobi.ads.j.b
            public final void a(@NonNull Map<Object, Object> map) {
                InMobiNative.this.fireTRC("AVCL", "");
                InMobiNative.this.mClientCallbackHandler.sendEmptyMessage(7);
            }

            @Override // com.inmobi.ads.j.b
            public final void f() {
                InMobiNative.this.mClientCallbackHandler.sendEmptyMessage(8);
            }

            @Override // com.inmobi.ads.j.b
            public final void b(@NonNull Map<Object, Object> map) {
            }

            @Override // com.inmobi.ads.j.b
            public final void g() {
                InMobiNative.this.mClientCallbackHandler.sendEmptyMessage(6);
            }

            @Override // com.inmobi.ads.j.b
            public final void h() {
                InMobiNative.this.mClientCallbackHandler.sendEmptyMessage(9);
            }

            @Override // com.inmobi.ads.j.b
            public final boolean i() {
                return true;
            }

            @Override // com.inmobi.ads.j.b
            public final void j() {
                InMobiNative.this.mClientCallbackHandler.sendEmptyMessage(11);
            }
        };
        if (!com.inmobi.commons.a.a.a()) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Please initialize the SDK before creating a Native ad");
            return;
        }
        if (context == null) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Context is null, Native ad cannot be created.");
            return;
        }
        if (nativeAdListener == null) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Listener supplied is null, the Native ad cannot be created.");
            return;
        }
        this.mPlacementId = j;
        this.mContextRef = new WeakReference<>(context);
        this.mNativeListener = nativeAdListener;
        this.mNativeDownloader = new Downloader();
        this.mClientCallbackHandler = new a(this);
    }

    private InMobiNative(Context context, bf bfVar) {
        this.mDownloaderEnabled = true;
        this.mNativeAdListener = new j.b() { // from class: com.inmobi.ads.InMobiNative.2
            @Override // com.inmobi.ads.j.b
            public final void a() {
                InMobiNative.this.fireTRC("AR", "");
                InMobiNative.this.mClientCallbackHandler.sendEmptyMessage(1);
            }

            @Override // com.inmobi.ads.j.b
            public final void a(boolean z) {
            }

            @Override // com.inmobi.ads.j.b
            public final void a(j jVar) {
            }

            @Override // com.inmobi.ads.j.b
            public final void a(InMobiAdRequestStatus inMobiAdRequestStatus) {
                switch (AnonymousClass3.a[inMobiAdRequestStatus.getStatusCode().ordinal()]) {
                    case 1:
                        InMobiNative.this.fireTRC("ART", "NetworkNotAvailable");
                        break;
                    case 2:
                    case 3:
                        InMobiNative.this.fireTRC("ART", "LoadInProgress");
                        break;
                    case 4:
                        InMobiNative.this.fireTRC("ART", "FrequentRequests");
                        break;
                    case 5:
                        InMobiNative.this.fireTRC("ART", "MissingRequiredDependencies");
                        break;
                    case 6:
                        InMobiNative.this.fireTRC("ART", "ReloadNotPermitted");
                        break;
                    default:
                        InMobiNative.this.fireTRC("AF", "");
                        break;
                }
                Message messageObtain = Message.obtain();
                messageObtain.what = 2;
                messageObtain.obj = inMobiAdRequestStatus;
                InMobiNative.this.mClientCallbackHandler.sendMessage(messageObtain);
            }

            @Override // com.inmobi.ads.j.b
            public final void b() {
                String unused = InMobiNative.TAG;
            }

            @Override // com.inmobi.ads.j.b
            public final void c() {
                InMobiNative.this.mClientCallbackHandler.sendEmptyMessage(3);
            }

            @Override // com.inmobi.ads.j.b
            public final void d() {
                InMobiNative.this.fireTRC("AVE", "");
                InMobiNative.this.mClientCallbackHandler.sendEmptyMessage(4);
            }

            @Override // com.inmobi.ads.j.b
            public final void e() {
                InMobiNative.this.fireTRC("AVCO", "");
                InMobiNative.this.mClientCallbackHandler.sendEmptyMessage(5);
            }

            @Override // com.inmobi.ads.j.b
            public final void a(@NonNull Map<Object, Object> map) {
                InMobiNative.this.fireTRC("AVCL", "");
                InMobiNative.this.mClientCallbackHandler.sendEmptyMessage(7);
            }

            @Override // com.inmobi.ads.j.b
            public final void f() {
                InMobiNative.this.mClientCallbackHandler.sendEmptyMessage(8);
            }

            @Override // com.inmobi.ads.j.b
            public final void b(@NonNull Map<Object, Object> map) {
            }

            @Override // com.inmobi.ads.j.b
            public final void g() {
                InMobiNative.this.mClientCallbackHandler.sendEmptyMessage(6);
            }

            @Override // com.inmobi.ads.j.b
            public final void h() {
                InMobiNative.this.mClientCallbackHandler.sendEmptyMessage(9);
            }

            @Override // com.inmobi.ads.j.b
            public final boolean i() {
                return true;
            }

            @Override // com.inmobi.ads.j.b
            public final void j() {
                InMobiNative.this.mClientCallbackHandler.sendEmptyMessage(11);
            }
        };
        if (!com.inmobi.commons.a.a.a()) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Please initialize the SDK before creating an InMobiNative ad");
        } else if (context == null) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Context is null, Native ad cannot be created.");
        } else {
            this.mNativeAdUnit = af.a.a(context, bfVar, this.mNativeAdListener, 0);
            this.mClientCallbackHandler = new a(this);
        }
    }

    public final void setNativeAdListener(NativeAdListener nativeAdListener) {
        this.mNativeListener = nativeAdListener;
    }

    private void prepareAdUnit() {
        Context context = this.mContextRef == null ? null : this.mContextRef.get();
        if (context != null) {
            if (this.mNativeAdUnit == null) {
                bf bfVarA = bf.a(this.mPlacementId, this.mExtras, TapjoyConstants.TJC_PLUGIN_NATIVE, this.mKeywords);
                bfVarA.f = context instanceof Activity ? InMobiAdRequest.MonetizationContext.MONETIZATION_CONTEXT_ACTIVITY : InMobiAdRequest.MonetizationContext.MONETIZATION_CONTEXT_OTHER;
                this.mNativeAdUnit = af.a.a(context, bfVarA, this.mNativeAdListener, 0);
            } else {
                this.mNativeAdUnit.a(context);
                this.mNativeAdUnit.a(context instanceof Activity ? InMobiAdRequest.MonetizationContext.MONETIZATION_CONTEXT_ACTIVITY : InMobiAdRequest.MonetizationContext.MONETIZATION_CONTEXT_OTHER);
            }
            if (this.mNativeAdUnit == null) {
                return;
            }
            this.mNativeAdUnit.m = false;
            this.mNativeAdUnit.c = this.mKeywords;
            this.mNativeAdUnit.d = this.mExtras;
        }
    }

    public final void load() {
        try {
            if (!com.inmobi.commons.a.a.a()) {
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "InMobiNative is not initialized. Ignoring InMobiNative.load()");
            } else {
                this.mClientCallbackHandler.a = false;
                if (this.mPrimaryViewReturned) {
                    fireTRC("ARR", "");
                    this.mNativeAdListener.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD));
                    com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "You can call load() on an instance of InMobiNative only once if the ad request has been successful. Ignoring InMobiNative.load()");
                } else {
                    prepareAdUnit();
                    if (this.mNativeAdUnit != null) {
                        fireTRC("ARR", "");
                        bf bfVarA = bf.a(this.mPlacementId, this.mExtras, TapjoyConstants.TJC_PLUGIN_NATIVE, this.mKeywords);
                        bfVarA.f = this.mNativeAdUnit.k();
                        this.mNativeAdUnit.l();
                        as.d().c(bfVarA);
                    }
                }
            }
        } catch (Exception e) {
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, BaseAdManager.AD_PROVIDER_INMOBI, "Could not load ad; SDK encountered an unexpected error");
            new StringBuilder("SDK encountered unexpected error in loading ad; ").append(e.getMessage());
        }
    }

    public final void load(Context context) {
        if (!com.inmobi.commons.a.a.a()) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "InMobiNative is not initialized. Ignoring InMobiNative.load()");
            return;
        }
        if (context == null) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Context is null, InMobiNative cannot be loaded.");
        } else if (this.mNativeAdListener == null) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Listener supplied is null, the InMobiNative cannot be loaded.");
        } else {
            this.mContextRef = new WeakReference<>(context);
            load();
        }
    }

    public static void requestAd(@NonNull Context context, @NonNull InMobiAdRequest inMobiAdRequest, @NonNull NativeAdRequestListener nativeAdRequestListener) {
        if (!com.inmobi.commons.a.a.a()) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Please initialize the SDK before calling requestAd. Ignoring request");
            return;
        }
        if (nativeAdRequestListener == null) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Please supply a non null NativeAdRequestListener. Ignoring request");
            return;
        }
        if (inMobiAdRequest == null) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Please supply a non null InMobiAdRequest. Ignoring request");
            return;
        }
        if (inMobiAdRequest.getMonetizationContext() == null) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Please supply a MonetizationContext type. Ignoring request");
            return;
        }
        if (context == null) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Please supply a non null Context. Ignoring request");
            return;
        }
        try {
            RecyclerView.class.getName();
            Picasso.class.getName();
            final bf bfVarA = bf.a(inMobiAdRequest.getPlacementId(), inMobiAdRequest.getExtras(), TapjoyConstants.TJC_PLUGIN_NATIVE, inMobiAdRequest.getKeywords());
            bfVarA.f = inMobiAdRequest.getMonetizationContext();
            j.d dVar = new j.d() { // from class: com.inmobi.ads.InMobiNative.1
                @Override // com.inmobi.ads.j.d
                public final void a(@NonNull j jVar) {
                    if (jVar instanceof af) {
                        try {
                            g.a.remove(bfVarA);
                            WeakReference weakReference = (WeakReference) InMobiNative.prefetchAdUnitMap.get(jVar);
                            if (weakReference != null) {
                                InMobiNative.prefetchAdUnitMap.remove(jVar);
                                NativeAdRequestListener nativeAdRequestListener2 = (NativeAdRequestListener) weakReference.get();
                                if (nativeAdRequestListener2 != null) {
                                    bf bfVarA2 = bf.a(jVar.b, jVar.d, TapjoyConstants.TJC_PLUGIN_NATIVE, jVar.c);
                                    bfVarA2.f = jVar.k();
                                    InMobiNative inMobiNative = new InMobiNative(jVar.a(), bfVarA2);
                                    inMobiNative.setKeywords(jVar.c);
                                    inMobiNative.setExtras(jVar.d);
                                    nativeAdRequestListener2.onAdRequestCompleted(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NO_ERROR), inMobiNative);
                                }
                            }
                        } catch (Exception e) {
                            String unused = InMobiNative.TAG;
                            new StringBuilder("SDK encountered unexpected error in onAdPrefetchSucceeded ").append(e.getMessage());
                        }
                    }
                }

                @Override // com.inmobi.ads.j.d
                public final void a(@NonNull j jVar, @NonNull InMobiAdRequestStatus inMobiAdRequestStatus) {
                    if (jVar instanceof af) {
                        try {
                            g.a.remove(bfVarA);
                            WeakReference weakReference = (WeakReference) InMobiNative.prefetchAdUnitMap.get(jVar);
                            if (weakReference != null) {
                                InMobiNative.prefetchAdUnitMap.remove(jVar);
                                NativeAdRequestListener nativeAdRequestListener2 = (NativeAdRequestListener) weakReference.get();
                                if (nativeAdRequestListener2 != null) {
                                    nativeAdRequestListener2.onAdRequestCompleted(inMobiAdRequestStatus, null);
                                }
                            }
                        } catch (Exception e) {
                            String unused = InMobiNative.TAG;
                            new StringBuilder("SDK encountered unexpected error in onAdPrefetchFailed ").append(e.getMessage());
                        }
                    }
                }
            };
            try {
                af afVarA = af.a.a(context.getApplicationContext(), bfVarA, null, 2);
                if (afVarA == null) {
                    com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "SDK encountered an internal error while pre-fetching ad.");
                } else {
                    afVarA.d = inMobiAdRequest.getExtras();
                    afVarA.c = inMobiAdRequest.getKeywords();
                    afVarA.p = dVar;
                    afVarA.m = true;
                    prefetchAdUnitMap.put(afVarA, new WeakReference<>(nativeAdRequestListener));
                    afVarA.n();
                }
            } catch (Exception e) {
                new StringBuilder("SDK encountered unexpected error in requestAd").append(e.getMessage());
            }
        } catch (NoClassDefFoundError e2) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Some of the dependency libraries for InMobiNative not found. Ignoring request");
            nativeAdRequestListener.onAdRequestCompleted(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fireTRC(String str, String str2) {
        if (this.mNativeAdUnit != null) {
            this.mNativeAdUnit.a(this.mNativeAdListener, str, str2);
        }
    }

    public final void showOnLockScreen(@NonNull LockScreenListener lockScreenListener) {
        if (!com.inmobi.commons.a.a.a()) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Please initialize the SDK before calling showOnLockScreen.");
            return;
        }
        if (lockScreenListener == null) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Please provided non null LockScreenListener. Ignoring showOnLockScreen");
            return;
        }
        if (this.mContextRef == null || this.mContextRef.get() == null) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "InMobiNative is not initialized. Provided context is null. Ignoring showOnLockScreen");
            return;
        }
        try {
            if (this.mNativeAdUnit == null) {
                this.mNativeAdUnit = af.a.a(this.mContextRef.get(), bf.a(this.mPlacementId, this.mExtras, TapjoyConstants.TJC_PLUGIN_NATIVE, this.mKeywords), this.mNativeAdListener, 0);
            }
            this.mNativeAdUnit.z = true;
            this.mLockScreenListener = lockScreenListener;
        } catch (Exception e) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "SDK encountered unexpected error in showOnLockScreen");
        }
    }

    public final void takeAction() {
        if (!com.inmobi.commons.a.a.a()) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Please initialize the SDK before calling takeAction.");
            return;
        }
        try {
            if (this.mNativeAdUnit != null) {
                af afVar = this.mNativeAdUnit;
                if (afVar.n != null) {
                    afVar.n.r();
                }
            } else {
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "InMobiNative is not initialized. Ignoring takeAction");
            }
        } catch (Exception e) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "SDK encountered unexpected error in takeAction");
        }
    }

    public final void pause() {
        AdContainer adContainerI;
        try {
            if (this.mNativeAdUnit != null) {
                af afVar = this.mNativeAdUnit;
                if (afVar.a != 5 || (afVar.a() instanceof Activity) || (adContainerI = afVar.i()) == null) {
                    return;
                }
                ((ad) adContainerI).q();
            }
        } catch (Exception e) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Could not pause ad; SDK encountered an unexpected error");
            new StringBuilder("SDK encountered unexpected error in pausing ad; ").append(e.getMessage());
        }
    }

    public final void resume() {
        AdContainer adContainerI;
        try {
            if (this.mNativeAdUnit != null) {
                af afVar = this.mNativeAdUnit;
                if (afVar.a != 5 || (afVar.a() instanceof Activity) || (adContainerI = afVar.i()) == null) {
                    return;
                }
                ((ad) adContainerI).p();
            }
        } catch (Exception e) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Could not resume ad; SDK encountered an unexpected error");
            new StringBuilder("SDK encountered unexpected error in resuming ad; ").append(e.getMessage());
        }
    }

    public final View getPrimaryViewOfWidth(Context context, View view, ViewGroup viewGroup, int i) {
        View viewA;
        View view2;
        try {
            if (!com.inmobi.commons.a.a.a()) {
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "InMobiSdk is not initialized. Ignoring InMobiNative.getPrimaryView()");
                return null;
            }
            if (context == null) {
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "View can not be rendered using null context");
                return null;
            }
            if (this.mNativeAdUnit == null) {
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "InMobiNative is not initialized. Ignoring InMobiNative.getPrimaryView()");
                return null;
            }
            this.mContextRef = new WeakReference<>(context);
            this.mNativeAdUnit.a(context);
            final af afVar = this.mNativeAdUnit;
            boolean z = this.mDownloaderEnabled;
            if (Looper.myLooper() == Looper.getMainLooper()) {
                if (!com.inmobi.commons.core.utilities.b.e.e()) {
                    afVar.J();
                    viewA = null;
                } else if (!afVar.K() && afVar.a != 7) {
                    com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, af.x, "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling getPrimaryView().");
                    if (afVar.y == null || (view2 = afVar.y.get()) == null) {
                        viewA = null;
                    } else {
                        View view3 = new View(com.inmobi.commons.a.a.b());
                        view3.setLayoutParams(view2.getLayoutParams());
                        viewA = view3;
                    }
                } else {
                    ad adVar = afVar.n;
                    if (adVar != null) {
                        adVar.r = afVar.z;
                        adVar.p = i;
                        adVar.q = z;
                        final bw viewableAd = adVar.getViewableAd();
                        viewA = viewableAd.a(view, viewGroup, true);
                        afVar.y = new WeakReference<>(viewA);
                        if (afVar.q == 0 && !afVar.s) {
                            afVar.r.post(new Runnable() { // from class: com.inmobi.ads.af.2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    viewableAd.a(new View[0]);
                                }
                            });
                        } else {
                            viewableAd.a(new View[0]);
                        }
                    } else {
                        viewA = null;
                    }
                }
            } else {
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiNative.class.getSimpleName(), "Please ensure that you call getPrimaryView() on the UI thread");
                viewA = null;
            }
            this.mPrimaryView = new WeakReference<>(viewA);
            View view4 = this.mPrimaryView.get();
            fireTRC("AVR", "");
            if (view4 == null) {
                if (this.mNativeAdUnit.K()) {
                    fireTRC("AVFB", "");
                } else {
                    fireTRC("AVRR", "");
                }
                com.inmobi.commons.core.e.b.a();
                com.inmobi.commons.core.e.b.a(CampaignUnit.JSON_KEY_ADS, "PrimaryViewInflationFailed", new HashMap());
                return null;
            }
            fireTRC("AVD", "");
            this.mPrimaryViewReturned = true;
            return view4;
        } catch (Exception e) {
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, BaseAdManager.AD_PROVIDER_INMOBI, "Could not pause ad; SDK encountered an unexpected error");
            new StringBuilder("SDK encountered unexpected error in pausing ad; ").append(e.getMessage());
            return null;
        }
    }

    @Deprecated
    public final View getPrimaryViewOfWidth(View view, ViewGroup viewGroup, int i) {
        if (this.mContextRef != null && this.mContextRef.get() != null) {
            return getPrimaryViewOfWidth(this.mContextRef.get(), view, viewGroup, i);
        }
        com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "InMobiNative is not initialized or provided context is null.");
        return null;
    }

    public final JSONObject getCustomAdContent() {
        ak akVar;
        if (!com.inmobi.commons.a.a.a()) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "InMobiNative is not initialized.Ignoring InMobiNative.setExtras()");
            return null;
        }
        try {
            if (this.mNativeAdUnit != null) {
                AdContainer adContainerI = this.mNativeAdUnit.i();
                if (adContainerI == null || (akVar = (ak) adContainerI.getDataModel()) == null) {
                    return null;
                }
                return akVar.i.a;
            }
        } catch (Exception e) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Could not get the ad customJson ; SDK encountered unexpected error");
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        }
        return null;
    }

    public final String getAdTitle() {
        ak akVar;
        if (!com.inmobi.commons.a.a.a()) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "InMobiNative is not initialized.Ignoring InMobiNative.getAdTitle()");
            return null;
        }
        try {
            if (this.mNativeAdUnit != null) {
                AdContainer adContainerI = this.mNativeAdUnit.i();
                if (adContainerI == null || (akVar = (ak) adContainerI.getDataModel()) == null) {
                    return null;
                }
                return akVar.i.b.a;
            }
        } catch (Exception e) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Could not get the ad title; SDK encountered unexpected error");
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        }
        return null;
    }

    public final String getAdDescription() {
        ak akVar;
        if (!com.inmobi.commons.a.a.a()) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "InMobiNative is not initialized.Ignoring InMobiNative.getAdDescription()");
            return null;
        }
        try {
            if (this.mNativeAdUnit != null) {
                AdContainer adContainerI = this.mNativeAdUnit.i();
                if (adContainerI == null || (akVar = (ak) adContainerI.getDataModel()) == null) {
                    return null;
                }
                return akVar.i.b.b;
            }
        } catch (Exception e) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Could not get the description; SDK encountered unexpected error");
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        }
        return null;
    }

    public final String getAdIconUrl() {
        ak akVar;
        if (!com.inmobi.commons.a.a.a()) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "InMobiNative is not initialized.Ignoring InMobiNative.getAdIconUrl()");
            return null;
        }
        try {
            if (this.mNativeAdUnit != null) {
                AdContainer adContainerI = this.mNativeAdUnit.i();
                if (adContainerI == null || (akVar = (ak) adContainerI.getDataModel()) == null) {
                    return null;
                }
                return akVar.i.b.c;
            }
        } catch (Exception e) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Could not get the iconUrl; SDK encountered unexpected error");
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        }
        return null;
    }

    public final String getAdLandingPageUrl() {
        ak akVar;
        if (!com.inmobi.commons.a.a.a()) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "InMobiNative is not initialized.Ignoring InMobiNative.getAdLandingPageUrl()");
            return null;
        }
        try {
            if (this.mNativeAdUnit != null) {
                AdContainer adContainerI = this.mNativeAdUnit.i();
                if (adContainerI == null || (akVar = (ak) adContainerI.getDataModel()) == null) {
                    return null;
                }
                return akVar.i.b.f;
            }
        } catch (Exception e) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Could not get the adLandingPageUrl; SDK encountered unexpected error");
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        }
        return null;
    }

    public final String getAdCtaText() {
        ak akVar;
        if (!com.inmobi.commons.a.a.a()) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "InMobiNative is not initialized.Ignoring InMobiNative.getAdCtaText()");
            return null;
        }
        try {
            if (this.mNativeAdUnit != null) {
                AdContainer adContainerI = this.mNativeAdUnit.i();
                if (adContainerI == null || (akVar = (ak) adContainerI.getDataModel()) == null) {
                    return null;
                }
                return akVar.i.b.d;
            }
        } catch (Exception e) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Could not get the ctaText; SDK encountered unexpected error");
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        }
        return null;
    }

    public final float getAdRating() {
        ak akVar;
        if (!com.inmobi.commons.a.a.a()) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "InMobiNative is not initialized.Ignoring InMobiNative.getAdRating()");
            return 0.0f;
        }
        try {
            if (this.mNativeAdUnit != null) {
                AdContainer adContainerI = this.mNativeAdUnit.i();
                if (adContainerI == null || (akVar = (ak) adContainerI.getDataModel()) == null) {
                    return 0.0f;
                }
                return akVar.i.b.e;
            }
        } catch (Exception e) {
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, BaseAdManager.AD_PROVIDER_INMOBI, "Could not get rating; SDK encountered an unexpected error");
            new StringBuilder("SDK encountered unexpected error in getAdRating(); ").append(e.getMessage());
        }
        return 0.0f;
    }

    public final boolean isAppDownload() {
        ak akVar;
        if (!com.inmobi.commons.a.a.a()) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "InMobiNative is not initialized.Ignoring InMobiNative.isAppDownload()");
            return false;
        }
        try {
            if (this.mNativeAdUnit != null) {
                AdContainer adContainerI = this.mNativeAdUnit.i();
                if (adContainerI == null || (akVar = (ak) adContainerI.getDataModel()) == null) {
                    return false;
                }
                return akVar.i.b.g;
            }
        } catch (Exception e) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Could not get isAppDownload; SDK encountered unexpected error");
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        }
        return false;
    }

    public final void reportAdClickAndOpenLandingPage() {
        AdContainer adContainerI;
        ad adVar;
        ak akVarH;
        if (!com.inmobi.commons.a.a.a()) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "InMobiNative is not initialized.Ignoring InMobiNative.reportAdClickAndOpenLandingPage()");
            return;
        }
        try {
            if (this.mNativeAdUnit == null || (adContainerI = this.mNativeAdUnit.i()) == null || (akVarH = (adVar = (ad) adContainerI).h()) == null) {
                return;
            }
            adVar.a((View) null, akVarH.i.c);
            adVar.a(akVarH.i.c, true);
        } catch (Exception e) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "reportAdClickAndOpenLandingPage failed; SDK encountered unexpected error");
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        }
    }

    public final boolean isReady() {
        if (!com.inmobi.commons.a.a.a()) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "InMobiNative is not initialized.Ignoring InMobiNative.isReady()");
            return false;
        }
        if (this.mNativeAdUnit != null) {
            return this.mNativeAdUnit.K();
        }
        return false;
    }

    public final JSONObject getAdMetaInfo() {
        return (!com.inmobi.commons.a.a.a() || this.mNativeAdUnit == null) ? new JSONObject() : this.mNativeAdUnit.g;
    }

    public final void setExtras(Map<String, String> map) {
        if (!com.inmobi.commons.a.a.a()) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "InMobiNative is not initialized.Ignoring InMobiNative.setExtras()");
            return;
        }
        try {
            if (this.mNativeAdUnit != null) {
                this.mNativeAdUnit.d = map;
            }
            this.mExtras = map;
        } catch (Exception e) {
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, BaseAdManager.AD_PROVIDER_INMOBI, "Could not set extras; SDK encountered an unexpected error");
            new StringBuilder("SDK encountered unexpected error in setting extras ").append(e.getMessage());
        }
    }

    public final void setKeywords(String str) {
        if (!com.inmobi.commons.a.a.a()) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "InMobiNative is not initialized.Ignoring InMobiNative.setKeywords()");
            return;
        }
        try {
            if (this.mNativeAdUnit != null) {
                this.mNativeAdUnit.c = str;
            }
            this.mKeywords = str;
        } catch (Exception e) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Could not set keywords on Native ad; SDK encountered unexpected error");
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            new StringBuilder("SDK encountered unexpected error in setting keywords; ").append(e.getMessage());
        }
    }

    public final void destroy() {
        try {
            if (!com.inmobi.commons.a.a.a()) {
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "InMobiNative is not initialized. Ignoring InMobiNative.destroy()");
            }
            if (this.mClientCallbackHandler != null) {
                this.mClientCallbackHandler.removeMessages(0);
            }
            View view = this.mPrimaryView != null ? this.mPrimaryView.get() : null;
            if (view != null) {
                ((ViewGroup) view).removeAllViews();
            }
            if (this.mNativeAdUnit != null) {
                this.mNativeAdUnit.J();
            }
            this.mNativeAdUnit = null;
            this.mNativeListener = null;
            this.mNativeDownloader = null;
            this.mPrimaryViewReturned = false;
        } catch (Exception e) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Failed to destroy ad; SDK encountered an unexpected error");
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        }
    }

    public final void setDownloaderEnabled(boolean z) {
        this.mDownloaderEnabled = z;
    }

    public final Downloader getDownloader() {
        Downloader downloader = null;
        try {
            if (!com.inmobi.commons.a.a.a()) {
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "InMobiNative is not initialized. Ignoring InMobiNative.getDownloader()");
            } else {
                downloader = this.mNativeDownloader;
            }
        } catch (Exception e) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Failed to get Downloader; SDK encountered an unexpected error");
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        }
        return downloader;
    }

    public final String getCreativeId() {
        if (!com.inmobi.commons.a.a.a() || this.mNativeAdUnit == null) {
            return "";
        }
        return this.mNativeAdUnit.w;
    }

    /* JADX INFO: loaded from: classes2.dex */
    public final class Downloader {
        public static final int STATE_DOWNLOADED = 1;
        public static final int STATE_DOWNLOADING = 0;
        public static final int STATE_ERROR = 2;
        public static final int STATE_INITIALIZING = -1;
        public static final int STATE_UNINITIALIZED = -2;

        public Downloader() {
        }

        public final int getDownloadProgress() {
            AdContainer adContainerI;
            if (!com.inmobi.commons.a.a.a()) {
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiNative.TAG, "InMobiNative is not initialized.Ignoring getDownloadProgress()");
            } else {
                try {
                    if (InMobiNative.this.mNativeAdUnit == null || (adContainerI = InMobiNative.this.mNativeAdUnit.i()) == null || ((ad) adContainerI).getApkDownloader() != null) {
                    }
                } catch (Exception e) {
                    com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiNative.TAG, "Encountered unexpected error in getting download progress");
                }
            }
            return 0;
        }

        public final int getDownloadStatus() {
            AdContainer adContainerI;
            if (!com.inmobi.commons.a.a.a()) {
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiNative.TAG, "InMobiNative is not initialized.Ignoring getDownloadStatus()");
            } else {
                try {
                    if (InMobiNative.this.mNativeAdUnit == null || (adContainerI = InMobiNative.this.mNativeAdUnit.i()) == null || ((ad) adContainerI).getApkDownloader() != null) {
                    }
                } catch (Exception e) {
                    com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiNative.TAG, "Encountered unexpected error in getting download progress");
                }
            }
            return -2;
        }
    }

    /* JADX INFO: renamed from: com.inmobi.ads.InMobiNative$3, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/InMobiNative$3;-><clinit>()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/InMobiNative$3;-><clinit>()V");
                safedk_InMobiNative$3_clinit_9c8855153571b57b4b9db8f44ef667b5();
                startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiNative$3;-><clinit>()V");
            }
        }

        static void safedk_InMobiNative$3_clinit_9c8855153571b57b4b9db8f44ef667b5() {
            a = new int[InMobiAdRequestStatus.StatusCode.values().length];
            try {
                a[InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[InMobiAdRequestStatus.StatusCode.REQUEST_PENDING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[InMobiAdRequestStatus.StatusCode.AD_ACTIVE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                a[InMobiAdRequestStatus.StatusCode.EARLY_REFRESH_REQUEST.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                a[InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                a[InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class a extends Handler {
        boolean a;
        private WeakReference<InMobiNative> b;

        public a(InMobiNative inMobiNative) {
            super(Looper.getMainLooper());
            this.a = true;
            this.b = new WeakReference<>(inMobiNative);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            InMobiNative inMobiNative = this.b.get();
            if (inMobiNative == null) {
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiNative.TAG, "Lost reference to InMobiNative! callback cannot be given");
            }
            NativeAdListener nativeAdListener = inMobiNative.mNativeListener;
            if (nativeAdListener == null) {
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiNative.TAG, "InMobiNative is already destroyed! Callback cannot be given");
                return;
            }
            switch (message.what) {
                case 1:
                    try {
                        if (!this.a) {
                            this.a = true;
                            nativeAdListener.onAdLoadSucceeded(inMobiNative);
                        }
                    } catch (Exception e) {
                        com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiNative.TAG, "Publisher handler caused unexpected error");
                        String unused = InMobiNative.TAG;
                        new StringBuilder("onAdLoadSucceeded callback threw unexpected error: ").append(e.getMessage());
                        return;
                    }
                    break;
                case 2:
                    try {
                        if (!this.a) {
                            this.a = true;
                            nativeAdListener.onAdLoadFailed(inMobiNative, (InMobiAdRequestStatus) message.obj);
                        }
                    } catch (Exception e2) {
                        com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiNative.TAG, "Publisher handler caused unexpected error");
                        String unused2 = InMobiNative.TAG;
                        new StringBuilder("onAdLoadFailed callback threw unexpected error: ").append(e2.getMessage());
                        return;
                    }
                    break;
                case 3:
                    try {
                        if (inMobiNative.mLockScreenListener != null) {
                            inMobiNative.mLockScreenListener.onActionRequired(inMobiNative);
                        }
                        nativeAdListener.onAdFullScreenWillDisplay(inMobiNative);
                    } catch (Exception e3) {
                        com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiNative.TAG, "Publisher handler caused unexpected error");
                        String unused3 = InMobiNative.TAG;
                        new StringBuilder("OnAdFullScreenDisplayed callback threw unexpected error: ").append(e3.getMessage());
                        return;
                    }
                    break;
                case 4:
                    try {
                        nativeAdListener.onAdFullScreenDisplayed(inMobiNative);
                    } catch (Exception e4) {
                        com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiNative.TAG, "Publisher handler caused unexpected error");
                        String unused4 = InMobiNative.TAG;
                        new StringBuilder("OnAdFullScreenDisplayed callback threw unexpected error: ").append(e4.getMessage());
                        return;
                    }
                    break;
                case 5:
                    try {
                        nativeAdListener.onAdFullScreenDismissed(inMobiNative);
                    } catch (Exception e5) {
                        com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiNative.TAG, "Publisher handler caused unexpected error");
                        String unused5 = InMobiNative.TAG;
                        new StringBuilder("OnAdFullScreenDismissed callback threw unexpected error: ").append(e5.getMessage());
                        return;
                    }
                    break;
                case 6:
                    try {
                        nativeAdListener.onAdImpressed(inMobiNative);
                    } catch (Exception e6) {
                        com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiNative.TAG, "Publisher handler caused unexpected error");
                        String unused6 = InMobiNative.TAG;
                        new StringBuilder("onAdImpressed callback threw unexpected error: ").append(e6.getMessage());
                        return;
                    }
                    break;
                case 7:
                    try {
                        nativeAdListener.onAdClicked(inMobiNative);
                    } catch (Exception e7) {
                        com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiNative.TAG, "Publisher handler caused unexpected error");
                        String unused7 = InMobiNative.TAG;
                        new StringBuilder("onAdClicked callback threw unexpected error: ").append(e7.getMessage());
                        return;
                    }
                    break;
                case 8:
                    try {
                        if (inMobiNative.mLockScreenListener != null) {
                            inMobiNative.mLockScreenListener.onActionRequired(inMobiNative);
                        }
                        nativeAdListener.onUserWillLeaveApplication(inMobiNative);
                    } catch (Exception e8) {
                        com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiNative.TAG, "Publisher handler caused unexpected error");
                        String unused8 = InMobiNative.TAG;
                        new StringBuilder("onUserWillLeaveApplication callback threw unexpected error: ").append(e8.getMessage());
                        return;
                    }
                    break;
                case 9:
                    try {
                        nativeAdListener.onMediaPlaybackComplete(inMobiNative);
                    } catch (Exception e9) {
                        com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiNative.TAG, "Publisher handler caused unexpected error");
                        String unused9 = InMobiNative.TAG;
                        new StringBuilder("onMediaPlaybackComplete callback threw unexpected error: ").append(e9.getMessage());
                        return;
                    }
                    break;
                case 10:
                    try {
                        nativeAdListener.onAdStatusChanged(inMobiNative);
                    } catch (Exception e10) {
                        com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiNative.TAG, "Publisher handler caused unexpected error");
                        String unused10 = InMobiNative.TAG;
                        new StringBuilder("onAdStatusChanged callback threw unexpected error: ").append(e10.getMessage());
                        return;
                    }
                    break;
                case 11:
                    try {
                        nativeAdListener.onUserSkippedMedia(inMobiNative);
                    } catch (Exception e11) {
                        com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiNative.TAG, "Publisher handler caused unexpected error");
                        String unused11 = InMobiNative.TAG;
                        new StringBuilder("onUserSkippedMedia callback threw unexpected error: ").append(e11.getMessage());
                        return;
                    }
                    break;
                default:
                    String unused12 = InMobiNative.TAG;
                    break;
            }
        }
    }
}
