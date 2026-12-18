package com.mopub.mobileads;

import android.app.Activity;
import android.content.Context;
import android.location.Location;
import android.os.Handler;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.mopub.common.AdFormat;
import com.mopub.common.Preconditions;
import com.mopub.common.VisibleForTesting;
import com.mopub.common.logging.MoPubLog;
import com.mopub.mobileads.factories.CustomEventInterstitialAdapterFactory;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class MoPubInterstitial implements CustomEventInterstitialAdapter.CustomEventInterstitialAdapterListener {

    @NonNull
    private Activity mActivity;

    @NonNull
    private final Runnable mAdExpiration;

    @NonNull
    private volatile InterstitialState mCurrentInterstitialState;

    @Nullable
    private CustomEventInterstitialAdapter mCustomEventInterstitialAdapter;

    @NonNull
    private Handler mHandler;

    @Nullable
    private InterstitialAdListener mInterstitialAdListener;

    @NonNull
    private MoPubInterstitialView mInterstitialView;

    /* JADX INFO: loaded from: classes3.dex */
    public interface InterstitialAdListener {
        void onInterstitialClicked(MoPubInterstitial moPubInterstitial);

        void onInterstitialDismissed(MoPubInterstitial moPubInterstitial);

        void onInterstitialFailed(MoPubInterstitial moPubInterstitial, MoPubErrorCode moPubErrorCode);

        void onInterstitialLoaded(MoPubInterstitial moPubInterstitial);

        void onInterstitialShown(MoPubInterstitial moPubInterstitial);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    @VisibleForTesting
    static final class InterstitialState {
        private static final /* synthetic */ InterstitialState[] $VALUES = null;
        public static final InterstitialState DESTROYED = null;
        public static final InterstitialState IDLE = null;
        public static final InterstitialState LOADING = null;
        public static final InterstitialState READY = null;
        public static final InterstitialState SHOWING = null;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubInterstitial$InterstitialState;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubInterstitial$InterstitialState;-><clinit>()V");
            safedk_MoPubInterstitial$InterstitialState_clinit_ecf8c660f996fe61b662424197c7cdb9();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubInterstitial$InterstitialState;-><clinit>()V");
        }

        public static InterstitialState valueOf(String name) {
            return (InterstitialState) Enum.valueOf(InterstitialState.class, name);
        }

        public static InterstitialState[] values() {
            return (InterstitialState[]) $VALUES.clone();
        }

        private InterstitialState(String str, int i) {
            super(str, i);
        }

        static void safedk_MoPubInterstitial$InterstitialState_clinit_ecf8c660f996fe61b662424197c7cdb9() {
            IDLE = new InterstitialState("IDLE", 0);
            LOADING = new InterstitialState("LOADING", 1);
            READY = new InterstitialState("READY", 2);
            SHOWING = new InterstitialState("SHOWING", 3);
            DESTROYED = new InterstitialState("DESTROYED", 4);
            $VALUES = new InterstitialState[]{IDLE, LOADING, READY, SHOWING, DESTROYED};
        }
    }

    public MoPubInterstitial(@NonNull Activity activity, @NonNull String adUnitId) {
        this.mActivity = activity;
        this.mInterstitialView = new MoPubInterstitialView(this, this.mActivity);
        this.mInterstitialView.setAdUnitId(adUnitId);
        this.mCurrentInterstitialState = InterstitialState.IDLE;
        this.mHandler = new Handler();
        this.mAdExpiration = new Runnable() { // from class: com.mopub.mobileads.MoPubInterstitial.1
            @Override // java.lang.Runnable
            public void run() {
                MoPubLog.d("Expiring unused Interstitial ad.");
                MoPubInterstitial.this.attemptStateTransition(InterstitialState.IDLE, true);
                if (!InterstitialState.SHOWING.equals(MoPubInterstitial.this.mCurrentInterstitialState) && !InterstitialState.DESTROYED.equals(MoPubInterstitial.this.mCurrentInterstitialState)) {
                    MoPubInterstitial.this.mInterstitialView.adFailed(MoPubErrorCode.EXPIRED);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean attemptStateTransition(@NonNull InterstitialState endState) {
        return attemptStateTransition(endState, false);
    }

    @VisibleForTesting
    synchronized boolean attemptStateTransition(@NonNull InterstitialState endState, boolean force) {
        boolean z = true;
        synchronized (this) {
            Preconditions.checkNotNull(endState);
            InterstitialState startState = this.mCurrentInterstitialState;
            switch (AnonymousClass2.$SwitchMap$com$mopub$mobileads$MoPubInterstitial$InterstitialState[startState.ordinal()]) {
                case 1:
                    switch (AnonymousClass2.$SwitchMap$com$mopub$mobileads$MoPubInterstitial$InterstitialState[endState.ordinal()]) {
                        case 1:
                            if (!force) {
                                MoPubLog.d("Already loading an interstitial.");
                            }
                            z = false;
                            break;
                        case 2:
                            MoPubLog.d("Interstitial is not ready to be shown yet.");
                            z = false;
                            break;
                        case 3:
                            setInterstitialStateDestroyed();
                            break;
                        case 4:
                            invalidateInterstitialAdapter();
                            this.mCurrentInterstitialState = InterstitialState.IDLE;
                            break;
                        case 5:
                            this.mCurrentInterstitialState = InterstitialState.READY;
                            if (AdTypeTranslator.CustomEventType.isMoPubSpecific(this.mInterstitialView.getCustomEventClassName())) {
                                this.mHandler.postDelayed(this.mAdExpiration, 14400000L);
                            }
                            break;
                        default:
                            z = false;
                            break;
                    }
                    break;
                case 2:
                    switch (AnonymousClass2.$SwitchMap$com$mopub$mobileads$MoPubInterstitial$InterstitialState[endState.ordinal()]) {
                        case 1:
                            if (!force) {
                                MoPubLog.d("Interstitial already showing. Not loading another.");
                            }
                            z = false;
                            break;
                        case 2:
                            MoPubLog.d("Already showing an interstitial. Cannot show it again.");
                            z = false;
                            break;
                        case 3:
                            setInterstitialStateDestroyed();
                            break;
                        case 4:
                            if (force) {
                                MoPubLog.d("Cannot force refresh while showing an interstitial.");
                                z = false;
                            } else {
                                invalidateInterstitialAdapter();
                                this.mCurrentInterstitialState = InterstitialState.IDLE;
                            }
                            break;
                        default:
                            z = false;
                            break;
                    }
                    break;
                case 3:
                    MoPubLog.d("MoPubInterstitial destroyed. Ignoring all requests.");
                    z = false;
                    break;
                case 4:
                    switch (AnonymousClass2.$SwitchMap$com$mopub$mobileads$MoPubInterstitial$InterstitialState[endState.ordinal()]) {
                        case 1:
                            invalidateInterstitialAdapter();
                            this.mCurrentInterstitialState = InterstitialState.LOADING;
                            if (force) {
                                this.mInterstitialView.forceRefresh();
                            } else {
                                this.mInterstitialView.loadAd();
                            }
                            break;
                        case 2:
                            MoPubLog.d("No interstitial loading or loaded.");
                            z = false;
                            break;
                        case 3:
                            setInterstitialStateDestroyed();
                            break;
                        default:
                            z = false;
                            break;
                    }
                    break;
                case 5:
                    switch (AnonymousClass2.$SwitchMap$com$mopub$mobileads$MoPubInterstitial$InterstitialState[endState.ordinal()]) {
                        case 1:
                            MoPubLog.d("Interstitial already loaded. Not loading another.");
                            if (this.mInterstitialAdListener != null) {
                                this.mInterstitialAdListener.onInterstitialLoaded(this);
                            }
                            z = false;
                            break;
                        case 2:
                            showCustomEventInterstitial();
                            this.mCurrentInterstitialState = InterstitialState.SHOWING;
                            this.mHandler.removeCallbacks(this.mAdExpiration);
                            break;
                        case 3:
                            setInterstitialStateDestroyed();
                            break;
                        case 4:
                            if (!force) {
                                z = false;
                            } else {
                                invalidateInterstitialAdapter();
                                this.mCurrentInterstitialState = InterstitialState.IDLE;
                            }
                            break;
                        default:
                            z = false;
                            break;
                    }
                    break;
                default:
                    z = false;
                    break;
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: com.mopub.mobileads.MoPubInterstitial$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$mopub$mobileads$MoPubInterstitial$InterstitialState = null;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubInterstitial$2;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.mopub")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubInterstitial$2;-><clinit>()V");
                safedk_MoPubInterstitial$2_clinit_4fc4e1b5103a63ef35e2750dae48f50d();
                startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubInterstitial$2;-><clinit>()V");
            }
        }

        static void safedk_MoPubInterstitial$2_clinit_4fc4e1b5103a63ef35e2750dae48f50d() {
            $SwitchMap$com$mopub$mobileads$MoPubInterstitial$InterstitialState = new int[InterstitialState.values().length];
            try {
                $SwitchMap$com$mopub$mobileads$MoPubInterstitial$InterstitialState[InterstitialState.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$mopub$mobileads$MoPubInterstitial$InterstitialState[InterstitialState.SHOWING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$mopub$mobileads$MoPubInterstitial$InterstitialState[InterstitialState.DESTROYED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$mopub$mobileads$MoPubInterstitial$InterstitialState[InterstitialState.IDLE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$mopub$mobileads$MoPubInterstitial$InterstitialState[InterstitialState.READY.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
        }
    }

    private void setInterstitialStateDestroyed() {
        invalidateInterstitialAdapter();
        this.mInterstitialView.setBannerAdListener(null);
        this.mInterstitialView.destroy();
        this.mHandler.removeCallbacks(this.mAdExpiration);
        this.mCurrentInterstitialState = InterstitialState.DESTROYED;
    }

    public void load() {
        attemptStateTransition(InterstitialState.LOADING);
    }

    public boolean show() {
        return attemptStateTransition(InterstitialState.SHOWING);
    }

    public void forceRefresh() {
        attemptStateTransition(InterstitialState.IDLE, true);
        attemptStateTransition(InterstitialState.LOADING, true);
    }

    public boolean isReady() {
        return this.mCurrentInterstitialState == InterstitialState.READY;
    }

    boolean isDestroyed() {
        return this.mCurrentInterstitialState == InterstitialState.DESTROYED;
    }

    Integer getAdTimeoutDelay() {
        return this.mInterstitialView.getAdTimeoutDelay();
    }

    @NonNull
    MoPubInterstitialView getMoPubInterstitialView() {
        return this.mInterstitialView;
    }

    private void showCustomEventInterstitial() {
        if (this.mCustomEventInterstitialAdapter != null) {
            this.mCustomEventInterstitialAdapter.showInterstitial();
        }
    }

    private void invalidateInterstitialAdapter() {
        if (this.mCustomEventInterstitialAdapter != null) {
            this.mCustomEventInterstitialAdapter.invalidate();
            this.mCustomEventInterstitialAdapter = null;
        }
    }

    public void setKeywords(@Nullable String keywords) {
        this.mInterstitialView.setKeywords(keywords);
    }

    @Nullable
    public String getKeywords() {
        return this.mInterstitialView.getKeywords();
    }

    @NonNull
    public Activity getActivity() {
        return this.mActivity;
    }

    @Nullable
    public Location getLocation() {
        return this.mInterstitialView.getLocation();
    }

    public void destroy() {
        attemptStateTransition(InterstitialState.DESTROYED);
    }

    public void setInterstitialAdListener(@Nullable InterstitialAdListener listener) {
        this.mInterstitialAdListener = listener;
    }

    @Nullable
    public InterstitialAdListener getInterstitialAdListener() {
        return this.mInterstitialAdListener;
    }

    public void setTesting(boolean testing) {
        this.mInterstitialView.setTesting(testing);
    }

    public boolean getTesting() {
        return this.mInterstitialView.getTesting();
    }

    public void setLocalExtras(Map<String, Object> extras) {
        this.mInterstitialView.setLocalExtras(extras);
    }

    @NonNull
    public Map<String, Object> getLocalExtras() {
        return this.mInterstitialView.getLocalExtras();
    }

    @Override // com.mopub.mobileads.CustomEventInterstitialAdapter.CustomEventInterstitialAdapterListener
    public void onCustomEventInterstitialLoaded() {
        if (!isDestroyed()) {
            attemptStateTransition(InterstitialState.READY);
            if (this.mInterstitialAdListener != null) {
                this.mInterstitialAdListener.onInterstitialLoaded(this);
            }
        }
    }

    @Override // com.mopub.mobileads.CustomEventInterstitialAdapter.CustomEventInterstitialAdapterListener
    public void onCustomEventInterstitialFailed(@NonNull MoPubErrorCode errorCode) {
        if (!isDestroyed() && !this.mInterstitialView.loadFailUrl(errorCode)) {
            attemptStateTransition(InterstitialState.IDLE);
        }
    }

    @Override // com.mopub.mobileads.CustomEventInterstitialAdapter.CustomEventInterstitialAdapterListener
    public void onCustomEventInterstitialShown() {
        if (!isDestroyed()) {
            this.mInterstitialView.trackImpression();
            if (this.mInterstitialAdListener != null) {
                this.mInterstitialAdListener.onInterstitialShown(this);
            }
        }
    }

    @Override // com.mopub.mobileads.CustomEventInterstitialAdapter.CustomEventInterstitialAdapterListener
    public void onCustomEventInterstitialClicked() {
        if (!isDestroyed()) {
            this.mInterstitialView.registerClick();
            if (this.mInterstitialAdListener != null) {
                this.mInterstitialAdListener.onInterstitialClicked(this);
            }
        }
    }

    @Override // com.mopub.mobileads.CustomEventInterstitialAdapter.CustomEventInterstitialAdapterListener
    public void onCustomEventInterstitialDismissed() {
        if (!isDestroyed()) {
            attemptStateTransition(InterstitialState.IDLE);
            if (this.mInterstitialAdListener != null) {
                this.mInterstitialAdListener.onInterstitialDismissed(this);
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public class MoPubInterstitialView extends MoPubView {
        final /* synthetic */ MoPubInterstitial this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        public MoPubInterstitialView(MoPubInterstitial this$0, Context context) {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubInterstitial$MoPubInterstitialView;-><init>(Lcom/mopub/mobileads/MoPubInterstitial;Landroid/content/Context;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(this$0, context, startTimeStats);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubInterstitial$MoPubInterstitialView;-><init>(Lcom/mopub/mobileads/MoPubInterstitial;Landroid/content/Context;)V");
        }

        @Override // com.mopub.mobileads.MoPubView
        protected void adFailed(MoPubErrorCode errorCode) {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubInterstitial$MoPubInterstitialView;->adFailed(Lcom/mopub/mobileads/MoPubErrorCode;)V");
            if (!DexBridge.isSDKEnabled("com.mopub")) {
                super.adFailed(errorCode);
                return;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubInterstitial$MoPubInterstitialView;->adFailed(Lcom/mopub/mobileads/MoPubErrorCode;)V");
            safedk_MoPubInterstitial$MoPubInterstitialView_adFailed_88b1f2710f33b66768a87b8186442005(errorCode);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubInterstitial$MoPubInterstitialView;->adFailed(Lcom/mopub/mobileads/MoPubErrorCode;)V");
        }

        @Override // com.mopub.mobileads.MoPubView
        public AdFormat getAdFormat() {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubInterstitial$MoPubInterstitialView;->getAdFormat()Lcom/mopub/common/AdFormat;");
            if (!DexBridge.isSDKEnabled("com.mopub")) {
                super.getAdFormat();
                return (AdFormat) DexBridge.generateEmptyObject("Lcom/mopub/common/AdFormat;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubInterstitial$MoPubInterstitialView;->getAdFormat()Lcom/mopub/common/AdFormat;");
            AdFormat adFormatSafedk_MoPubInterstitial$MoPubInterstitialView_getAdFormat_76bb97a8fe77529d050d31b1ad4e6b15 = safedk_MoPubInterstitial$MoPubInterstitialView_getAdFormat_76bb97a8fe77529d050d31b1ad4e6b15();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubInterstitial$MoPubInterstitialView;->getAdFormat()Lcom/mopub/common/AdFormat;");
            return adFormatSafedk_MoPubInterstitial$MoPubInterstitialView_getAdFormat_76bb97a8fe77529d050d31b1ad4e6b15;
        }

        @Nullable
        String getCustomEventClassName() {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubInterstitial$MoPubInterstitialView;->getCustomEventClassName()Ljava/lang/String;");
            if (!DexBridge.isSDKEnabled("com.mopub")) {
                return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubInterstitial$MoPubInterstitialView;->getCustomEventClassName()Ljava/lang/String;");
            String strSafedk_MoPubInterstitial$MoPubInterstitialView_getCustomEventClassName_0ba0cff2d3cf7f13e9d0ca67d42276f5 = safedk_MoPubInterstitial$MoPubInterstitialView_getCustomEventClassName_0ba0cff2d3cf7f13e9d0ca67d42276f5();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubInterstitial$MoPubInterstitialView;->getCustomEventClassName()Ljava/lang/String;");
            return strSafedk_MoPubInterstitial$MoPubInterstitialView_getCustomEventClassName_0ba0cff2d3cf7f13e9d0ca67d42276f5;
        }

        @Override // com.mopub.mobileads.MoPubView
        protected void loadCustomEvent(String customEventClassName, Map<String, String> map) {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubInterstitial$MoPubInterstitialView;->loadCustomEvent(Ljava/lang/String;Ljava/util/Map;)V");
            if (!DexBridge.isSDKEnabled("com.mopub")) {
                super.loadCustomEvent(customEventClassName, map);
                return;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubInterstitial$MoPubInterstitialView;->loadCustomEvent(Ljava/lang/String;Ljava/util/Map;)V");
            safedk_MoPubInterstitial$MoPubInterstitialView_loadCustomEvent_43b9cc671512cd8512ba5ceba4396f28(customEventClassName, map);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubInterstitial$MoPubInterstitialView;->loadCustomEvent(Ljava/lang/String;Ljava/util/Map;)V");
        }

        @Override // com.mopub.mobileads.MoPubView, android.widget.FrameLayout, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            if (DexBridge.isSDKEnabled("com.mopub")) {
                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            } else {
                setMeasuredDimension(0, 0);
            }
        }

        protected void trackImpression() {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubInterstitial$MoPubInterstitialView;->trackImpression()V");
            if (DexBridge.isSDKEnabled("com.mopub")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubInterstitial$MoPubInterstitialView;->trackImpression()V");
                safedk_MoPubInterstitial$MoPubInterstitialView_trackImpression_3c5b8e32aa7e9055b59e7cf99d86211d();
                startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubInterstitial$MoPubInterstitialView;->trackImpression()V");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private MoPubInterstitialView(MoPubInterstitial p1, Context p2, StartTimeStats p3) {
            super(p2);
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubInterstitial$MoPubInterstitialView;-><init>(Lcom/mopub/mobileads/MoPubInterstitial;Landroid/content/Context;)V");
            if (!DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/mobileads/MoPubInterstitial$MoPubInterstitialView;-><init>(Lcom/mopub/mobileads/MoPubInterstitial;Landroid/content/Context;)V")) {
                this.this$0 = p1;
            } else {
                this.this$0 = p1;
                super(p2);
                setAutorefreshEnabled(false);
            }
        }

        @Nullable
        String safedk_MoPubInterstitial$MoPubInterstitialView_getCustomEventClassName_0ba0cff2d3cf7f13e9d0ca67d42276f5() {
            return this.mAdViewController.getCustomEventClassName();
        }

        public AdFormat safedk_MoPubInterstitial$MoPubInterstitialView_getAdFormat_76bb97a8fe77529d050d31b1ad4e6b15() {
            return AdFormat.INTERSTITIAL;
        }

        protected void safedk_MoPubInterstitial$MoPubInterstitialView_loadCustomEvent_43b9cc671512cd8512ba5ceba4396f28(String p0, Map<String, String> serverExtras) {
            if (this.mAdViewController != null) {
                if (!TextUtils.isEmpty(p0)) {
                    if (this.this$0.mCustomEventInterstitialAdapter != null) {
                        this.this$0.mCustomEventInterstitialAdapter.invalidate();
                    }
                    MoPubLog.d("Loading custom event interstitial adapter.");
                    this.this$0.mCustomEventInterstitialAdapter = CustomEventInterstitialAdapterFactory.create(this.this$0, p0, serverExtras, this.mAdViewController.getBroadcastIdentifier(), this.mAdViewController.getAdReport());
                    this.this$0.mCustomEventInterstitialAdapter.setAdapterListener(this.this$0);
                    this.this$0.mCustomEventInterstitialAdapter.loadInterstitial();
                    return;
                }
                MoPubLog.d("Couldn't invoke custom event because the server did not specify one.");
                loadFailUrl(MoPubErrorCode.ADAPTER_NOT_FOUND);
            }
        }

        protected void safedk_MoPubInterstitial$MoPubInterstitialView_trackImpression_3c5b8e32aa7e9055b59e7cf99d86211d() {
            MoPubLog.d("Tracking impression for interstitial.");
            if (this.mAdViewController != null) {
                this.mAdViewController.trackImpression();
            }
        }

        protected void safedk_MoPubInterstitial$MoPubInterstitialView_adFailed_88b1f2710f33b66768a87b8186442005(MoPubErrorCode p0) {
            this.this$0.attemptStateTransition(InterstitialState.IDLE);
            if (this.this$0.mInterstitialAdListener != null) {
                this.this$0.mInterstitialAdListener.onInterstitialFailed(this.this$0, p0);
            }
        }
    }

    @VisibleForTesting
    @Deprecated
    void setHandler(@NonNull Handler handler) {
        this.mHandler = handler;
    }

    @VisibleForTesting
    @Deprecated
    void setInterstitialView(@NonNull MoPubInterstitialView interstitialView) {
        this.mInterstitialView = interstitialView;
    }

    @VisibleForTesting
    @Deprecated
    void setCurrentInterstitialState(@NonNull InterstitialState interstitialState) {
        this.mCurrentInterstitialState = interstitialState;
    }

    @NonNull
    @VisibleForTesting
    @Deprecated
    InterstitialState getCurrentInterstitialState() {
        return this.mCurrentInterstitialState;
    }

    @VisibleForTesting
    @Deprecated
    void setCustomEventInterstitialAdapter(@NonNull CustomEventInterstitialAdapter customEventInterstitialAdapter) {
        this.mCustomEventInterstitialAdapter = customEventInterstitialAdapter;
    }
}
