package com.avocarrot.sdk.nativead.vast;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.View;
import android.widget.LinearLayout;
import com.avocarrot.sdk.nativead.R;
import com.avocarrot.sdk.vast.player.TinyScheduler;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
class ButtonPanelView extends LinearLayout {

    @NonNull
    private final View fullscreenOff;

    @NonNull
    private final View fullscreenOn;

    @NonNull
    private final View replay;

    @NonNull
    private final View soundOff;

    @NonNull
    private final View soundOn;

    @NonNull
    private final TinyScheduler tinyScheduler;

    /* JADX INFO: loaded from: classes2.dex */
    interface OnFullscreenClickListener {
        void onFullscreenOffClicked();

        void onFullscreenOnClicked();
    }

    /* JADX INFO: loaded from: classes3.dex */
    interface OnReplayClickListener {
        void onReplayClicked();
    }

    /* JADX INFO: loaded from: classes3.dex */
    interface OnSoundClickListener {
        void onSoundOffClicked();

        void onSoundOnClicked();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private ButtonPanelView(@NonNull Context context, @NonNull TinyScheduler tinyScheduler, @Nullable OnSoundClickListener soundClickListener, @Nullable OnFullscreenClickListener fullscreenClickListener, @Nullable OnReplayClickListener replayClickListener) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;-><init>(Landroid/content/Context;Lcom/avocarrot/sdk/vast/player/TinyScheduler;Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView$OnSoundClickListener;Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView$OnFullscreenClickListener;Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView$OnReplayClickListener;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, tinyScheduler, soundClickListener, fullscreenClickListener, replayClickListener, startTimeStats);
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;-><init>(Landroid/content/Context;Lcom/avocarrot/sdk/vast/player/TinyScheduler;Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView$OnSoundClickListener;Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView$OnFullscreenClickListener;Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView$OnReplayClickListener;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* synthetic */ ButtonPanelView(Context x0, TinyScheduler x1, OnSoundClickListener x2, OnFullscreenClickListener x3, OnReplayClickListener x4, AnonymousClass1 x5) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;-><init>(Landroid/content/Context;Lcom/avocarrot/sdk/vast/player/TinyScheduler;Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView$OnSoundClickListener;Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView$OnFullscreenClickListener;Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView$OnReplayClickListener;Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView$1;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(x0, x1, x2, x3, x4, x5, startTimeStats);
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;-><init>(Landroid/content/Context;Lcom/avocarrot/sdk/vast/player/TinyScheduler;Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView$OnSoundClickListener;Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView$OnFullscreenClickListener;Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView$OnReplayClickListener;Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView$1;)V");
    }

    static /* synthetic */ void access$000(ButtonPanelView x0) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;->access$000(Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;->access$000(Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;)V");
            x0.hideWithAnim();
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;->access$000(Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;)V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideWithAnim() {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;->hideWithAnim()V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;->hideWithAnim()V");
            safedk_ButtonPanelView_hideWithAnim_bebd7323fe75ad1e22ef053d9e8c5a3c();
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;->hideWithAnim()V");
        }
    }

    private void showWithAnim() {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;->showWithAnim()V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;->showWithAnim()V");
            safedk_ButtonPanelView_showWithAnim_59e273782e2e82b84b9c0045296a39b3();
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;->showWithAnim()V");
        }
    }

    void adjustSoundButton(boolean isSoundOn) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;->adjustSoundButton(Z)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;->adjustSoundButton(Z)V");
            safedk_ButtonPanelView_adjustSoundButton_a51ddff31fc56d9b714892f9f5248a9b(isSoundOn);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;->adjustSoundButton(Z)V");
        }
    }

    void completed(boolean isSoundOn) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;->completed(Z)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;->completed(Z)V");
            safedk_ButtonPanelView_completed_18f808d26a8c40b66b22fb29112c5041(isSoundOn);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;->completed(Z)V");
        }
    }

    void hide() {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;->hide()V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;->hide()V");
            safedk_ButtonPanelView_hide_8016b3473df43301fe06a19a6fb60ba7();
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;->hide()V");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;->onDetachedFromWindow()V");
        if (!DexBridge.isSDKEnabled("com.avocarrot")) {
            super.onDetachedFromWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;->onDetachedFromWindow()V");
        safedk_ButtonPanelView_onDetachedFromWindow_a3ff9ce56245228c6641d8527ed07cb4();
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;->onDetachedFromWindow()V");
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    void playing(boolean isSoundOn, boolean isFullscreen) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;->playing(ZZ)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;->playing(ZZ)V");
            safedk_ButtonPanelView_playing_43f50ab116d1ebe90409a985a461e54c(isSoundOn, isFullscreen);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;->playing(ZZ)V");
        }
    }

    void show() {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;->show()V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;->show()V");
            safedk_ButtonPanelView_show_a101911d6590cf39b88421d3fe550ed1();
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;->show()V");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private ButtonPanelView(Context p1, TinyScheduler p2, OnSoundClickListener p3, OnFullscreenClickListener p4, OnReplayClickListener p5, AnonymousClass1 p6, StartTimeStats p7) {
        this(p1, p2, p3, p4, p5);
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;-><init>(Landroid/content/Context;Lcom/avocarrot/sdk/vast/player/TinyScheduler;Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView$OnSoundClickListener;Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView$OnFullscreenClickListener;Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView$OnReplayClickListener;Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView$1;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.avocarrot|Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;-><init>(Landroid/content/Context;Lcom/avocarrot/sdk/vast/player/TinyScheduler;Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView$OnSoundClickListener;Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView$OnFullscreenClickListener;Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView$OnReplayClickListener;Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView$1;)V")) {
            this(p1, p2, p3, p4, p5);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ButtonPanelView(Context p1, TinyScheduler p2, final OnSoundClickListener p3, final OnFullscreenClickListener p4, final OnReplayClickListener p5, StartTimeStats p6) {
        super(p1);
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;-><init>(Landroid/content/Context;Lcom/avocarrot/sdk/vast/player/TinyScheduler;Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView$OnSoundClickListener;Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView$OnFullscreenClickListener;Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView$OnReplayClickListener;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.avocarrot|Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView;-><init>(Landroid/content/Context;Lcom/avocarrot/sdk/vast/player/TinyScheduler;Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView$OnSoundClickListener;Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView$OnFullscreenClickListener;Lcom/avocarrot/sdk/nativead/vast/ButtonPanelView$OnReplayClickListener;)V")) {
            return;
        }
        super(p1);
        inflate(p1, R.layout.avo_nativead_vast_button_panel, this);
        this.tinyScheduler = p2;
        p2.setListener(new TinyScheduler.Listener() { // from class: com.avocarrot.sdk.nativead.vast.ButtonPanelView.1
            public void doStuff() {
                ButtonPanelView.access$000(ButtonPanelView.this);
            }
        });
        this.replay = findViewById(R.id.avo_nativead_vast_replay);
        this.replay.setOnClickListener(new View.OnClickListener() { // from class: com.avocarrot.sdk.nativead.vast.ButtonPanelView.2
            @Override // android.view.View.OnClickListener
            public void onClick(@NonNull View view) {
                if (p5 != null) {
                    p5.onReplayClicked();
                }
            }
        });
        this.soundOn = findViewById(R.id.avo_nativead_vast_sound_on);
        this.soundOn.setOnClickListener(new View.OnClickListener() { // from class: com.avocarrot.sdk.nativead.vast.ButtonPanelView.3
            @Override // android.view.View.OnClickListener
            public void onClick(@NonNull View view) {
                if (p3 != null) {
                    p3.onSoundOffClicked();
                }
            }
        });
        this.soundOff = findViewById(R.id.avo_nativead_vast_sound_off);
        this.soundOff.setOnClickListener(new View.OnClickListener() { // from class: com.avocarrot.sdk.nativead.vast.ButtonPanelView.4
            @Override // android.view.View.OnClickListener
            public void onClick(@NonNull View view) {
                if (p3 != null) {
                    p3.onSoundOnClicked();
                }
            }
        });
        this.fullscreenOn = findViewById(R.id.avo_nativead_vast_fullscreen_on);
        this.fullscreenOn.setOnClickListener(new View.OnClickListener() { // from class: com.avocarrot.sdk.nativead.vast.ButtonPanelView.5
            @Override // android.view.View.OnClickListener
            public void onClick(@NonNull View view) {
                if (p4 != null) {
                    p4.onFullscreenOnClicked();
                }
            }
        });
        this.fullscreenOff = findViewById(R.id.avo_nativead_vast_fullscreen_off);
        this.fullscreenOff.setOnClickListener(new View.OnClickListener() { // from class: com.avocarrot.sdk.nativead.vast.ButtonPanelView.6
            @Override // android.view.View.OnClickListener
            public void onClick(@NonNull View view) {
                if (p4 != null) {
                    p4.onFullscreenOffClicked();
                }
            }
        });
    }

    protected void safedk_ButtonPanelView_onDetachedFromWindow_a3ff9ce56245228c6641d8527ed07cb4() {
        super.onDetachedFromWindow();
        this.tinyScheduler.stop();
        this.tinyScheduler.destroy();
    }

    void safedk_ButtonPanelView_show_a101911d6590cf39b88421d3fe550ed1() {
        showWithAnim();
        this.tinyScheduler.start();
    }

    void safedk_ButtonPanelView_hide_8016b3473df43301fe06a19a6fb60ba7() {
        hideWithAnim();
        this.tinyScheduler.stop();
    }

    void safedk_ButtonPanelView_playing_43f50ab116d1ebe90409a985a461e54c(boolean p0, boolean p1) {
        this.replay.setVisibility(4);
        adjustSoundButton(p0);
        if (p1) {
            this.fullscreenOn.setVisibility(8);
            this.fullscreenOff.setVisibility(0);
        } else {
            this.fullscreenOn.setVisibility(0);
            this.fullscreenOff.setVisibility(8);
        }
        show();
    }

    void safedk_ButtonPanelView_completed_18f808d26a8c40b66b22fb29112c5041(boolean p0) {
        this.tinyScheduler.stop();
        adjustSoundButton(p0);
        this.replay.setVisibility(0);
        showWithAnim();
    }

    void safedk_ButtonPanelView_adjustSoundButton_a51ddff31fc56d9b714892f9f5248a9b(boolean p0) {
        if (p0) {
            this.soundOn.setVisibility(0);
            this.soundOff.setVisibility(8);
        } else {
            this.soundOn.setVisibility(8);
            this.soundOff.setVisibility(0);
        }
    }

    private void safedk_ButtonPanelView_showWithAnim_59e273782e2e82b84b9c0045296a39b3() {
        animate().alpha(1.0f).setDuration(200L).setListener(new AnimatorListenerAdapter() { // from class: com.avocarrot.sdk.nativead.vast.ButtonPanelView.7
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NonNull Animator animation) {
                this.setVisibility(0);
            }
        }).start();
    }

    private void safedk_ButtonPanelView_hideWithAnim_bebd7323fe75ad1e22ef053d9e8c5a3c() {
        animate().alpha(0.0f).setDuration(500L).setListener(new AnimatorListenerAdapter() { // from class: com.avocarrot.sdk.nativead.vast.ButtonPanelView.8
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NonNull Animator animation) {
                this.setVisibility(8);
            }
        }).start();
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class Builder {
        private static final long HIDE_DELAY_MILLIS = 3000;

        @Nullable
        private OnFullscreenClickListener fullscreenClickListener;

        @Nullable
        private OnReplayClickListener replayClickListener;

        @Nullable
        private OnSoundClickListener soundClickListener;

        Builder() {
        }

        @NonNull
        Builder setSoundClickListener(@Nullable OnSoundClickListener soundClickListener) {
            this.soundClickListener = soundClickListener;
            return this;
        }

        @NonNull
        Builder setFullscreenClickListener(@Nullable OnFullscreenClickListener fullscreenClickListener) {
            this.fullscreenClickListener = fullscreenClickListener;
            return this;
        }

        @NonNull
        Builder setReplayClickListener(@Nullable OnReplayClickListener replayClickListener) {
            this.replayClickListener = replayClickListener;
            return this;
        }

        @NonNull
        ButtonPanelView build(@NonNull Context context) {
            ButtonPanelView buttonPanelView = new ButtonPanelView(context, new TinyScheduler(new Handler(Looper.getMainLooper()), 3000L), this.soundClickListener, this.fullscreenClickListener, this.replayClickListener, (AnonymousClass1) null);
            buttonPanelView.setOrientation(0);
            buttonPanelView.setBaselineAligned(false);
            return buttonPanelView;
        }
    }
}
