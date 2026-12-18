package com.avocarrot.sdk.nativead.vast;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.MotionEvent;
import android.view.View;
import com.avocarrot.sdk.nativead.listeners.NativeAdVastPlayerViewListener;
import com.avocarrot.sdk.vast.domain.VastModel;
import com.avocarrot.sdk.vast.player.VastEventReceiver;
import com.avocarrot.sdk.vast.player.VastPlayer;
import com.avocarrot.sdk.vast.player.tracking.EventTracker;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AvocarrotCameraBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class FullscreenActivity extends Activity implements NativeAdVastPlayerViewListener {

    @NonNull
    private static final String EXTRA_POSITION_MILLIS = "com.avocarrot.sdk.nativead.vast.extra.POSITION_MILLIS";

    @NonNull
    private static final String EXTRA_VOLUME = "com.avocarrot.sdk.nativead.vast.extra.VOLUME";

    @Nullable
    private NativeVastPlayerView vastPlayerView;

    /* JADX WARN: Illegal instructions before constructor call */
    public FullscreenActivity() {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/vast/FullscreenActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/vast/FullscreenActivity;-><init>()V");
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.avocarrot");
        AvocarrotCameraBridge.activityStartActivity(p0, p1);
    }

    public static float safedk_Intent_getFloatExtra_e855f62ed43fa0b5b213b2136fb02449(Intent p0, String p1, float p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getFloatExtra(Ljava/lang/String;F)F");
        if (p0 == null) {
            return 0.0f;
        }
        return p0.getFloatExtra(p1, p2);
    }

    public static long safedk_Intent_getLongExtra_e0064dfd30fdda4d5f10e3342cf55d2f(Intent p0, String p1, long p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getLongExtra(Ljava/lang/String;J)J");
        if (p0 == null) {
            return 0L;
        }
        return p0.getLongExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_ad707b6bcb8b49b09b20ad9d93017407(Intent p0, String p1, float p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;F)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(Intent p0, String p1, long p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setFlags(p1);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.avocarrot");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/vast/FullscreenActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.avocarrot")) {
            super.onCreate(savedInstanceState);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/vast/FullscreenActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_FullscreenActivity_onCreate_ce306a1846e1b4d5c939b5d781525c3f(savedInstanceState);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/vast/FullscreenActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/vast/FullscreenActivity;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.avocarrot")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/vast/FullscreenActivity;->onDestroy()V");
        safedk_FullscreenActivity_onDestroy_b815ceb4c9bbfc4a649dbf7df47b7c26();
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/vast/FullscreenActivity;->onDestroy()V");
    }

    private FullscreenActivity(StartTimeStats p1) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/vast/FullscreenActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.avocarrot|Lcom/avocarrot/sdk/nativead/vast/FullscreenActivity;-><init>()V")) {
        }
    }

    static void start(@NonNull Activity context, long position, float volume, @NonNull FullscreenCallback callback) {
        VastEventReceiver.subscribe(new VastEventReceiverCallback(callback));
        Intent intent = safedk_Intent_putExtra_ad707b6bcb8b49b09b20ad9d93017407(safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(new Intent(context, (Class<?>) FullscreenActivity.class), 536870912), EXTRA_POSITION_MILLIS, position), EXTRA_VOLUME, volume);
        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(context, intent);
    }

    protected void safedk_FullscreenActivity_onCreate_ce306a1846e1b4d5c939b5d781525c3f(Bundle p0) {
        super.onCreate(p0);
        FullscreenState.In state = FullscreenState.getInstance().getIn();
        if (state != null) {
            VastModel vastModel = state.vastModel;
            Intent intent = getIntent();
            this.vastPlayerView = (NativeVastPlayerView) ((NativeVastPlayerView.Builder) ((NativeVastPlayerView.Builder) ((NativeVastPlayerView.Builder) new NativeVastPlayerView.Builder().setVastPlayer(VastPlayer.buildDefault(this))).setTracker(EventTracker.buildDefault(vastModel))).setVastModel(vastModel)).setPlaybackState(new PlaybackState(safedk_Intent_getLongExtra_e0064dfd30fdda4d5f10e3342cf55d2f(intent, EXTRA_POSITION_MILLIS, 0L), safedk_Intent_getFloatExtra_e855f62ed43fa0b5b213b2136fb02449(intent, EXTRA_VOLUME, 0.0f))).build(this);
            if (this.vastPlayerView != null) {
                this.vastPlayerView.setListener((NativeAdVastPlayerViewListener) this);
                setContentView((View) this.vastPlayerView);
            }
        }
    }

    protected void safedk_FullscreenActivity_onDestroy_b815ceb4c9bbfc4a649dbf7df47b7c26() {
        super.onDestroy();
        if (this.vastPlayerView != null) {
            this.vastPlayerView.clear();
            this.vastPlayerView.setListener((NativeAdVastPlayerViewListener) null);
        }
        if (!isChangingConfigurations()) {
            FullscreenState.getInstance().setIn(null);
            VastEventReceiver.unsubscribe();
        }
    }

    @Override // com.avocarrot.sdk.nativead.listeners.NativeAdVastPlayerViewListener
    public void onClick() {
        VastEventReceiver.sendClicked(this);
    }

    @Override // com.avocarrot.sdk.nativead.listeners.NativeAdVastPlayerViewListener
    public void onError() {
        VastEventReceiver.sendError(this);
    }

    @Override // com.avocarrot.sdk.nativead.listeners.NativeAdVastPlayerViewListener
    public void onCompleted() {
        VastEventReceiver.sendCompleted(this);
    }

    @Override // com.avocarrot.sdk.nativead.listeners.NativeAdVastPlayerViewListener
    public void onStarted() {
        VastEventReceiver.sendStarted(this);
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class VastEventReceiverCallback implements VastEventReceiver.Callback {

        @NonNull
        private final FullscreenCallback callback;

        private VastEventReceiverCallback(@NonNull FullscreenCallback callback) {
            this.callback = callback;
        }

        public void clicked() {
            this.callback.onClick();
        }

        public void completed() {
            this.callback.onCompleted();
        }

        public void started() {
            this.callback.onStarted();
        }

        public void closed() {
        }

        public void error() {
            this.callback.onError();
        }
    }
}
