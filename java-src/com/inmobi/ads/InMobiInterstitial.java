package com.inmobi.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.squareup.picasso.Picasso;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class InMobiInterstitial {
    private static final String DEFAULT_CREATIVE_ID = "";
    private static final String TAG = null;
    private static ConcurrentHashMap<x, ArrayList<WeakReference<InterstitialAdRequestListener>>> prefetchAdUnitMap;
    private a mClientCallbackHandler;
    private Context mContext;
    private String mCreativeId;
    private boolean mDidPubCalledLoad;
    private Map<String, String> mExtras;
    private final j.b mInterstitialAdListener;
    private x mInterstitialAdUnit;
    private boolean mIsHardwareAccelerationDisabled;
    private boolean mIsInitialized;
    private String mKeywords;
    private InterstitialAdListener2 mListener2;
    private long mPlacementId;

    /* JADX INFO: loaded from: classes4.dex */
    public interface InterstitialAdListener2 {
        void onAdDismissed(InMobiInterstitial inMobiInterstitial);

        void onAdDisplayFailed(InMobiInterstitial inMobiInterstitial);

        void onAdDisplayed(InMobiInterstitial inMobiInterstitial);

        void onAdInteraction(InMobiInterstitial inMobiInterstitial, Map<Object, Object> map);

        void onAdLoadFailed(InMobiInterstitial inMobiInterstitial, InMobiAdRequestStatus inMobiAdRequestStatus);

        void onAdLoadSucceeded(InMobiInterstitial inMobiInterstitial);

        void onAdReceived(InMobiInterstitial inMobiInterstitial);

        void onAdRewardActionCompleted(InMobiInterstitial inMobiInterstitial, Map<Object, Object> map);

        void onAdWillDisplay(InMobiInterstitial inMobiInterstitial);

        void onUserLeftApplication(InMobiInterstitial inMobiInterstitial);
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface InterstitialAdRequestListener {
        void onAdRequestCompleted(InMobiAdRequestStatus inMobiAdRequestStatus, InMobiInterstitial inMobiInterstitial);
    }

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/InMobiInterstitial;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/InMobiInterstitial;-><clinit>()V");
            safedk_InMobiInterstitial_clinit_0beb7bf22a8dc5ca01caf637aef53c36();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiInterstitial;-><clinit>()V");
        }
    }

    static void safedk_InMobiInterstitial_clinit_0beb7bf22a8dc5ca01caf637aef53c36() {
        TAG = InMobiInterstitial.class.getSimpleName();
        prefetchAdUnitMap = new ConcurrentHashMap<>(2, 0.9f, 3);
    }

    public InMobiInterstitial(Context context, long j, InterstitialAdListener2 interstitialAdListener2) {
        this.mIsInitialized = false;
        this.mDidPubCalledLoad = false;
        this.mCreativeId = "";
        this.mInterstitialAdListener = new j.b() { // from class: com.inmobi.ads.InMobiInterstitial.2
            @Override // com.inmobi.ads.j.b
            public final void a(boolean z) {
                if (z) {
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 2;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean(Constants.ParametersKeys.AVAILABLE, true);
                    messageObtain.setData(bundle);
                    InMobiInterstitial.this.mClientCallbackHandler.sendMessage(messageObtain);
                    return;
                }
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 2;
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean(Constants.ParametersKeys.AVAILABLE, false);
                messageObtain2.setData(bundle2);
                InMobiInterstitial.this.mClientCallbackHandler.sendMessage(messageObtain2);
            }

            @Override // com.inmobi.ads.j.b
            public final void a() {
            }

            @Override // com.inmobi.ads.j.b
            public final void a(j jVar) {
                InMobiInterstitial.this.fireTRC("AR", "");
                InMobiInterstitial.this.setCreativeId(jVar.w);
                InMobiInterstitial.this.mClientCallbackHandler.sendEmptyMessage(3);
            }

            @Override // com.inmobi.ads.j.b
            public final void a(InMobiAdRequestStatus inMobiAdRequestStatus) {
                switch (AnonymousClass3.a[inMobiAdRequestStatus.getStatusCode().ordinal()]) {
                    case 1:
                        InMobiInterstitial.this.fireTRC("ART", "NetworkNotAvailable");
                        break;
                    case 2:
                    case 3:
                        InMobiInterstitial.this.fireTRC("ART", "LoadInProgress");
                        break;
                    case 4:
                        InMobiInterstitial.this.fireTRC("ART", "FrequentRequests");
                        break;
                    case 5:
                        InMobiInterstitial.this.fireTRC("ART", "MissingRequiredDependencies");
                        break;
                    default:
                        InMobiInterstitial.this.fireTRC("AF", "");
                        break;
                }
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                messageObtain.obj = inMobiAdRequestStatus;
                InMobiInterstitial.this.mClientCallbackHandler.sendMessage(messageObtain);
            }

            @Override // com.inmobi.ads.j.b
            public final void b() {
                InMobiInterstitial.this.mClientCallbackHandler.sendEmptyMessage(5);
            }

            @Override // com.inmobi.ads.j.b
            public final void c() {
                InMobiInterstitial.this.mClientCallbackHandler.sendEmptyMessage(6);
            }

            @Override // com.inmobi.ads.j.b
            public final void d() {
                InMobiInterstitial.this.fireTRC("AVD", "");
                InMobiInterstitial.this.mClientCallbackHandler.sendEmptyMessage(7);
            }

            @Override // com.inmobi.ads.j.b
            public final void e() {
                InMobiInterstitial.this.fireTRC("AVCD", "");
                InMobiInterstitial.this.mClientCallbackHandler.sendEmptyMessage(10);
                y.d().b(bf.a(InMobiInterstitial.this.mPlacementId, InMobiInterstitial.this.mExtras, SchemaSymbols.ATTVAL_INT, InMobiInterstitial.this.mKeywords));
            }

            @Override // com.inmobi.ads.j.b
            public final void a(@NonNull Map<Object, Object> map) {
                InMobiInterstitial.this.fireTRC("AVCL", "");
                Message messageObtain = Message.obtain();
                messageObtain.what = 9;
                messageObtain.obj = map;
                InMobiInterstitial.this.mClientCallbackHandler.sendMessage(messageObtain);
            }

            @Override // com.inmobi.ads.j.b
            public final void f() {
                InMobiInterstitial.this.mClientCallbackHandler.sendEmptyMessage(11);
            }

            @Override // com.inmobi.ads.j.b
            public final void b(@NonNull Map<Object, Object> map) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 4;
                messageObtain.obj = map;
                InMobiInterstitial.this.mClientCallbackHandler.sendMessage(messageObtain);
            }

            @Override // com.inmobi.ads.j.b
            public final void g() {
            }

            @Override // com.inmobi.ads.j.b
            public final void h() {
            }

            @Override // com.inmobi.ads.j.b
            public final boolean i() {
                return true;
            }

            @Override // com.inmobi.ads.j.b
            public final void j() {
            }
        };
        if (!com.inmobi.commons.a.a.a()) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Please initialize the SDK before creating an Interstitial ad");
            return;
        }
        if (interstitialAdListener2 == null) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "The Interstitial ad cannot be created as no event listener was supplied. Please attach a listener to proceed");
            return;
        }
        if (context == null) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Unable to create Interstitial ad with null context object.");
            return;
        }
        this.mIsInitialized = true;
        this.mContext = context.getApplicationContext();
        this.mPlacementId = j;
        this.mListener2 = interstitialAdListener2;
        this.mClientCallbackHandler = new a(this, this.mListener2);
    }

    private InMobiInterstitial(Context context, long j) {
        this.mIsInitialized = false;
        this.mDidPubCalledLoad = false;
        this.mCreativeId = "";
        this.mInterstitialAdListener = new j.b() { // from class: com.inmobi.ads.InMobiInterstitial.2
            @Override // com.inmobi.ads.j.b
            public final void a(boolean z) {
                if (z) {
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 2;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean(Constants.ParametersKeys.AVAILABLE, true);
                    messageObtain.setData(bundle);
                    InMobiInterstitial.this.mClientCallbackHandler.sendMessage(messageObtain);
                    return;
                }
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 2;
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean(Constants.ParametersKeys.AVAILABLE, false);
                messageObtain2.setData(bundle2);
                InMobiInterstitial.this.mClientCallbackHandler.sendMessage(messageObtain2);
            }

            @Override // com.inmobi.ads.j.b
            public final void a() {
            }

            @Override // com.inmobi.ads.j.b
            public final void a(j jVar) {
                InMobiInterstitial.this.fireTRC("AR", "");
                InMobiInterstitial.this.setCreativeId(jVar.w);
                InMobiInterstitial.this.mClientCallbackHandler.sendEmptyMessage(3);
            }

            @Override // com.inmobi.ads.j.b
            public final void a(InMobiAdRequestStatus inMobiAdRequestStatus) {
                switch (AnonymousClass3.a[inMobiAdRequestStatus.getStatusCode().ordinal()]) {
                    case 1:
                        InMobiInterstitial.this.fireTRC("ART", "NetworkNotAvailable");
                        break;
                    case 2:
                    case 3:
                        InMobiInterstitial.this.fireTRC("ART", "LoadInProgress");
                        break;
                    case 4:
                        InMobiInterstitial.this.fireTRC("ART", "FrequentRequests");
                        break;
                    case 5:
                        InMobiInterstitial.this.fireTRC("ART", "MissingRequiredDependencies");
                        break;
                    default:
                        InMobiInterstitial.this.fireTRC("AF", "");
                        break;
                }
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                messageObtain.obj = inMobiAdRequestStatus;
                InMobiInterstitial.this.mClientCallbackHandler.sendMessage(messageObtain);
            }

            @Override // com.inmobi.ads.j.b
            public final void b() {
                InMobiInterstitial.this.mClientCallbackHandler.sendEmptyMessage(5);
            }

            @Override // com.inmobi.ads.j.b
            public final void c() {
                InMobiInterstitial.this.mClientCallbackHandler.sendEmptyMessage(6);
            }

            @Override // com.inmobi.ads.j.b
            public final void d() {
                InMobiInterstitial.this.fireTRC("AVD", "");
                InMobiInterstitial.this.mClientCallbackHandler.sendEmptyMessage(7);
            }

            @Override // com.inmobi.ads.j.b
            public final void e() {
                InMobiInterstitial.this.fireTRC("AVCD", "");
                InMobiInterstitial.this.mClientCallbackHandler.sendEmptyMessage(10);
                y.d().b(bf.a(InMobiInterstitial.this.mPlacementId, InMobiInterstitial.this.mExtras, SchemaSymbols.ATTVAL_INT, InMobiInterstitial.this.mKeywords));
            }

            @Override // com.inmobi.ads.j.b
            public final void a(@NonNull Map<Object, Object> map) {
                InMobiInterstitial.this.fireTRC("AVCL", "");
                Message messageObtain = Message.obtain();
                messageObtain.what = 9;
                messageObtain.obj = map;
                InMobiInterstitial.this.mClientCallbackHandler.sendMessage(messageObtain);
            }

            @Override // com.inmobi.ads.j.b
            public final void f() {
                InMobiInterstitial.this.mClientCallbackHandler.sendEmptyMessage(11);
            }

            @Override // com.inmobi.ads.j.b
            public final void b(@NonNull Map<Object, Object> map) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 4;
                messageObtain.obj = map;
                InMobiInterstitial.this.mClientCallbackHandler.sendMessage(messageObtain);
            }

            @Override // com.inmobi.ads.j.b
            public final void g() {
            }

            @Override // com.inmobi.ads.j.b
            public final void h() {
            }

            @Override // com.inmobi.ads.j.b
            public final boolean i() {
                return true;
            }

            @Override // com.inmobi.ads.j.b
            public final void j() {
            }
        };
        this.mIsInitialized = true;
        this.mContext = context;
        this.mPlacementId = j;
    }

    public final void setInterstitialAdListener(InterstitialAdListener2 interstitialAdListener2) {
        this.mListener2 = interstitialAdListener2;
        this.mClientCallbackHandler = new a(this, interstitialAdListener2);
    }

    public final void setKeywords(String str) {
        if (this.mIsInitialized) {
            this.mKeywords = str;
        }
    }

    public final void load() {
        try {
            if (!com.inmobi.commons.a.a.a()) {
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "InMobiInterstitial is not initialized. Ignoring InMobiInterstitial.load()");
                return;
            }
            if (this.mListener2 == null) {
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Listener supplied is null, the InMobiInterstitial cannot be loaded.");
                return;
            }
            if (this.mIsInitialized && this.mContext != null) {
                y yVarD = y.d();
                bf bfVarA = bf.a(this.mPlacementId, this.mExtras, SchemaSymbols.ATTVAL_INT, this.mKeywords);
                j jVarA = yVarD.a(bfVarA);
                this.mDidPubCalledLoad = true;
                if (jVarA != null) {
                    this.mInterstitialAdUnit = (x) jVarA;
                } else {
                    this.mInterstitialAdUnit = x.a.a(this.mContext, bfVarA, this.mInterstitialAdListener);
                }
                fireTRC("ARR", "");
                setupAdUnit();
                loadAdUnit();
            }
        } catch (Exception e) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Unable to load ad; SDK encountered an unexpected error");
            new StringBuilder("Load failed with unexpected error: ").append(e.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fireTRC(String str, String str2) {
        if (this.mInterstitialAdUnit != null) {
            this.mInterstitialAdUnit.a(this.mInterstitialAdListener, str, str2);
        }
    }

    public static void requestAd(@NonNull Context context, @NonNull InMobiAdRequest inMobiAdRequest, @NonNull InterstitialAdRequestListener interstitialAdRequestListener) {
        x key;
        if (!com.inmobi.commons.a.a.a()) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Please initialize the SDK before calling requestAd. Ignoring request");
            return;
        }
        if (interstitialAdRequestListener == null) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Please supply a non null InterstitialAdRequestListener. Ignoring request");
            return;
        }
        if (inMobiAdRequest == null) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Please supply a non null InMobiAdRequest. Ignoring request");
            return;
        }
        if (context == null) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Please supply a non null Context. Ignoring request");
            return;
        }
        try {
            RecyclerView.class.getName();
            Picasso.class.getName();
            j.d dVar = new j.d() { // from class: com.inmobi.ads.InMobiInterstitial.1
                @Override // com.inmobi.ads.j.d
                public final void a(@NonNull j jVar) {
                    final InterstitialAdRequestListener interstitialAdRequestListener2;
                    if (jVar != null) {
                        try {
                            ArrayList<WeakReference> arrayList = (ArrayList) InMobiInterstitial.prefetchAdUnitMap.get(jVar);
                            if (arrayList != null) {
                                InMobiInterstitial.prefetchAdUnitMap.remove(jVar);
                                Handler handler = new Handler(Looper.getMainLooper());
                                for (WeakReference weakReference : arrayList) {
                                    if (weakReference != null && (interstitialAdRequestListener2 = (InterstitialAdRequestListener) weakReference.get()) != null) {
                                        final InMobiInterstitial inMobiInterstitial = new InMobiInterstitial(jVar.a(), jVar.b);
                                        inMobiInterstitial.setKeywords(jVar.c);
                                        inMobiInterstitial.setExtras(jVar.d);
                                        handler.post(new Runnable() { // from class: com.inmobi.ads.InMobiInterstitial.1.1
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                try {
                                                    interstitialAdRequestListener2.onAdRequestCompleted(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NO_ERROR), inMobiInterstitial);
                                                } catch (Exception e) {
                                                    com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiInterstitial.TAG, "Publisher handler caused unexpected error");
                                                }
                                            }
                                        });
                                    }
                                }
                            }
                        } catch (Exception e) {
                            String unused = InMobiInterstitial.TAG;
                            new StringBuilder("SDK encountered unexpected error in onAdPrefetchSucceeded ").append(e.getMessage());
                        }
                    }
                }

                @Override // com.inmobi.ads.j.d
                public final void a(@NonNull j jVar, @NonNull final InMobiAdRequestStatus inMobiAdRequestStatus) {
                    WeakReference weakReference;
                    if (jVar != null) {
                        try {
                            ArrayList arrayList = (ArrayList) InMobiInterstitial.prefetchAdUnitMap.get(jVar);
                            if (arrayList != null && arrayList.size() > 0 && (weakReference = (WeakReference) arrayList.get(arrayList.size() - 1)) != null) {
                                arrayList.remove(weakReference);
                                if (arrayList.size() == 0) {
                                    InMobiInterstitial.prefetchAdUnitMap.remove(jVar);
                                }
                                final InterstitialAdRequestListener interstitialAdRequestListener2 = (InterstitialAdRequestListener) weakReference.get();
                                if (interstitialAdRequestListener2 != null) {
                                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.inmobi.ads.InMobiInterstitial.1.2
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            try {
                                                interstitialAdRequestListener2.onAdRequestCompleted(inMobiAdRequestStatus, null);
                                            } catch (Exception e) {
                                                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiInterstitial.TAG, "Publisher handler caused unexpected error");
                                            }
                                        }
                                    });
                                }
                            }
                        } catch (Exception e) {
                            String unused = InMobiInterstitial.TAG;
                            new StringBuilder("SDK encountered unexpected error in onAdPrefetchFailed ").append(e.getMessage());
                        }
                    }
                }
            };
            try {
                Iterator<Map.Entry<x, ArrayList<WeakReference<InterstitialAdRequestListener>>>> it = prefetchAdUnitMap.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        key = null;
                        break;
                    }
                    key = it.next().getKey();
                    if (key != null && key.b == inMobiAdRequest.getPlacementId()) {
                        break;
                    }
                }
                if (key != null) {
                    ArrayList<WeakReference<InterstitialAdRequestListener>> arrayList = prefetchAdUnitMap.get(key);
                    arrayList.add(new WeakReference<>(interstitialAdRequestListener));
                    x prefetchUnit = getPrefetchUnit(context, inMobiAdRequest, dVar);
                    prefetchAdUnitMap.put(prefetchUnit, arrayList);
                    prefetchUnit.n();
                    return;
                }
                setupAndGetInterstitialAdUnit(context, inMobiAdRequest, interstitialAdRequestListener, dVar).n();
            } catch (Exception e) {
                new StringBuilder("SDK encountered unexpected error in requestAd").append(e.getMessage());
            }
        } catch (NoClassDefFoundError e2) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Some of the dependency libraries for Interstitial not found. Ignoring request");
            interstitialAdRequestListener.onAdRequestCompleted(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES), null);
        }
    }

    static x setupAndGetInterstitialAdUnit(Context context, InMobiAdRequest inMobiAdRequest, InterstitialAdRequestListener interstitialAdRequestListener, j.d dVar) {
        x prefetchUnit = getPrefetchUnit(context, inMobiAdRequest, dVar);
        prefetchUnit.p = dVar;
        ArrayList<WeakReference<InterstitialAdRequestListener>> arrayList = new ArrayList<>();
        arrayList.add(new WeakReference<>(interstitialAdRequestListener));
        prefetchAdUnitMap.put(prefetchUnit, arrayList);
        return prefetchUnit;
    }

    private static x getPrefetchUnit(Context context, InMobiAdRequest inMobiAdRequest, j.d dVar) {
        x xVarA = x.a.a(context.getApplicationContext(), bf.a(inMobiAdRequest.getPlacementId(), inMobiAdRequest.getExtras(), SchemaSymbols.ATTVAL_INT, inMobiAdRequest.getKeywords()), null);
        xVarA.d = inMobiAdRequest.getExtras();
        xVarA.c = inMobiAdRequest.getKeywords();
        xVarA.a(InMobiAdRequest.MonetizationContext.MONETIZATION_CONTEXT_ACTIVITY);
        xVarA.m = true;
        xVarA.p = dVar;
        return xVarA;
    }

    private void setupAdUnit() {
        x xVar;
        AdContainer adContainerI;
        this.mInterstitialAdUnit.a(this.mContext);
        this.mInterstitialAdUnit.d = this.mExtras;
        this.mInterstitialAdUnit.c = this.mKeywords;
        this.mInterstitialAdUnit.a(InMobiAdRequest.MonetizationContext.MONETIZATION_CONTEXT_ACTIVITY);
        if (this.mIsHardwareAccelerationDisabled && (adContainerI = (xVar = this.mInterstitialAdUnit).i()) != null) {
            xVar.x = true;
            adContainerI.a();
        }
        this.mInterstitialAdUnit.m = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCreativeId(String str) {
        this.mCreativeId = str;
    }

    private void loadAdUnit() {
        com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, TAG, "Fetching an Interstitial ad for placement id: " + this.mInterstitialAdUnit.b);
        setCreativeId("");
        this.mInterstitialAdUnit.a(this.mInterstitialAdListener);
        this.mInterstitialAdUnit.d(this.mInterstitialAdListener);
    }

    public final void show() {
        try {
            if (!this.mDidPubCalledLoad) {
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "load() must be called before trying to show the ad");
            } else if (this.mIsInitialized && this.mInterstitialAdUnit != null) {
                fireTRC("AVR", "");
                this.mInterstitialAdUnit.e(this.mInterstitialAdListener);
            }
        } catch (Exception e) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Unable to show ad; SDK encountered an unexpected error");
            new StringBuilder("Show failed with unexpected error: ").append(e.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        }
    }

    @Deprecated
    public final void show(int i, int i2) {
        show();
    }

    public final boolean isReady() {
        if (!this.mIsInitialized || this.mInterstitialAdUnit == null) {
            return false;
        }
        return this.mInterstitialAdUnit.J();
    }

    public final JSONObject getAdMetaInfo() {
        return (!this.mIsInitialized || this.mInterstitialAdUnit == null) ? new JSONObject() : this.mInterstitialAdUnit.g;
    }

    public final String getCreativeId() {
        return this.mCreativeId;
    }

    public final void setExtras(Map<String, String> map) {
        if (this.mIsInitialized) {
            this.mExtras = map;
        }
    }

    public final void disableHardwareAcceleration() {
        if (this.mIsInitialized) {
            this.mIsHardwareAccelerationDisabled = true;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static final class a extends Handler {
        private WeakReference<InterstitialAdListener2> a;
        private WeakReference<InMobiInterstitial> b;

        public a(InMobiInterstitial inMobiInterstitial, InterstitialAdListener2 interstitialAdListener2) {
            super(Looper.getMainLooper());
            this.b = new WeakReference<>(inMobiInterstitial);
            this.a = new WeakReference<>(interstitialAdListener2);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            InMobiInterstitial inMobiInterstitial = this.b.get();
            if (this.a != null) {
                InterstitialAdListener2 interstitialAdListener2 = this.a.get();
                if (inMobiInterstitial != null && interstitialAdListener2 != null) {
                    switch (message.what) {
                        case 1:
                            try {
                                interstitialAdListener2.onAdLoadFailed(inMobiInterstitial, (InMobiAdRequestStatus) message.obj);
                            } catch (Exception e) {
                                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiInterstitial.TAG, "Publisher handler caused unexpected error");
                                String unused = InMobiInterstitial.TAG;
                                new StringBuilder("onAdLoadFailed callback threw unexpected error: ").append(e.getMessage());
                                return;
                            }
                            break;
                        case 2:
                            if (message.getData().getBoolean(Constants.ParametersKeys.AVAILABLE)) {
                                try {
                                    interstitialAdListener2.onAdReceived(inMobiInterstitial);
                                } catch (Exception e2) {
                                    com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiInterstitial.TAG, "Publisher handler caused unexpected error");
                                    String unused2 = InMobiInterstitial.TAG;
                                    new StringBuilder("onAdReceived callback threw unexpected error: ").append(e2.getMessage());
                                    return;
                                }
                            }
                            break;
                        case 3:
                            try {
                                interstitialAdListener2.onAdLoadSucceeded(inMobiInterstitial);
                            } catch (Exception e3) {
                                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiInterstitial.TAG, "Publisher handler caused unexpected error");
                                String unused3 = InMobiInterstitial.TAG;
                                new StringBuilder("onAdLoadSucceeded callback threw unexpected error: ").append(e3.getMessage());
                                return;
                            }
                            break;
                        case 4:
                            try {
                                interstitialAdListener2.onAdRewardActionCompleted(inMobiInterstitial, message.obj != null ? (Map) message.obj : null);
                            } catch (Exception e4) {
                                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiInterstitial.TAG, "Publisher handler caused unexpected error");
                                String unused4 = InMobiInterstitial.TAG;
                                new StringBuilder("onAdRewardActionCompleted callback threw unexpected error: ").append(e4.getMessage());
                                return;
                            }
                            break;
                        case 5:
                            try {
                                interstitialAdListener2.onAdDisplayFailed(inMobiInterstitial);
                            } catch (Exception e5) {
                                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiInterstitial.TAG, "Publisher handler caused unexpected error");
                                String unused5 = InMobiInterstitial.TAG;
                                new StringBuilder("onAdDisplayFailed callback threw unexpected error: ").append(e5.getMessage());
                                return;
                            }
                            break;
                        case 6:
                            try {
                                interstitialAdListener2.onAdWillDisplay(inMobiInterstitial);
                            } catch (Exception e6) {
                                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiInterstitial.TAG, "Publisher handler caused unexpected error");
                                String unused6 = InMobiInterstitial.TAG;
                                new StringBuilder("onAdWillDisplay callback threw unexpected error: ").append(e6.getMessage());
                                return;
                            }
                            break;
                        case 7:
                            try {
                                interstitialAdListener2.onAdDisplayed(inMobiInterstitial);
                            } catch (Exception e7) {
                                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiInterstitial.TAG, "Publisher handler caused unexpected error");
                                String unused7 = InMobiInterstitial.TAG;
                                new StringBuilder("onAdDisplayed callback threw unexpected error: ").append(e7.getMessage());
                                return;
                            }
                            break;
                        case 8:
                            break;
                        case 9:
                            try {
                                interstitialAdListener2.onAdInteraction(inMobiInterstitial, message.obj != null ? (Map) message.obj : null);
                            } catch (Exception e8) {
                                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiInterstitial.TAG, "Publisher handler caused unexpected error");
                                String unused8 = InMobiInterstitial.TAG;
                                new StringBuilder("onAdInteraction callback threw unexpected error: ").append(e8.getMessage());
                                return;
                            }
                            break;
                        case 10:
                            try {
                                interstitialAdListener2.onAdDismissed(inMobiInterstitial);
                            } catch (Exception e9) {
                                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiInterstitial.TAG, "Publisher handler caused unexpected error");
                                String unused9 = InMobiInterstitial.TAG;
                                new StringBuilder("onAdDismissed callback threw unexpected error: ").append(e9.getMessage());
                                return;
                            }
                            break;
                        case 11:
                            try {
                                interstitialAdListener2.onUserLeftApplication(inMobiInterstitial);
                            } catch (Exception e10) {
                                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiInterstitial.TAG, "Publisher handler caused unexpected error");
                                String unused10 = InMobiInterstitial.TAG;
                                new StringBuilder("onUserLeftApplication callback threw unexpected error: ").append(e10.getMessage());
                                return;
                            }
                            break;
                        default:
                            String unused11 = InMobiInterstitial.TAG;
                            break;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.inmobi.ads.InMobiInterstitial$3, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/InMobiInterstitial$3;-><clinit>()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/InMobiInterstitial$3;-><clinit>()V");
                safedk_InMobiInterstitial$3_clinit_471e1ca8000b87c6146fe10f00e9fdd7();
                startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiInterstitial$3;-><clinit>()V");
            }
        }

        static void safedk_InMobiInterstitial$3_clinit_471e1ca8000b87c6146fe10f00e9fdd7() {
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
        }
    }
}
