package com.google.android.exoplayer2.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ControlDispatcher;
import com.google.android.exoplayer2.DefaultControlDispatcher;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.PlaybackPreparer;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.RepeatModeUtil;
import com.google.android.exoplayer2.util.Util;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class PlayerControlView extends FrameLayout {
    public static final int DEFAULT_FAST_FORWARD_MS = 15000;
    public static final int DEFAULT_REPEAT_TOGGLE_MODES = 0;
    public static final int DEFAULT_REWIND_MS = 5000;
    public static final int DEFAULT_SHOW_TIMEOUT_MS = 5000;
    private static final long MAX_POSITION_FOR_SEEK_TO_PREVIOUS = 3000;
    public static final int MAX_WINDOWS_FOR_MULTI_WINDOW_TIME_BAR = 100;
    private long[] adGroupTimesMs;
    private final ComponentListener componentListener;
    private ControlDispatcher controlDispatcher;
    private final TextView durationView;
    private long[] extraAdGroupTimesMs;
    private boolean[] extraPlayedAdGroups;
    private final View fastForwardButton;
    private int fastForwardMs;
    private final StringBuilder formatBuilder;
    private final Formatter formatter;
    private final Runnable hideAction;
    private long hideAtMs;
    private boolean isAttachedToWindow;
    private boolean multiWindowTimeBar;
    private final View nextButton;
    private final View pauseButton;
    private final Timeline.Period period;
    private final View playButton;

    @Nullable
    private PlaybackPreparer playbackPreparer;
    private boolean[] playedAdGroups;
    private Player player;
    private final TextView positionView;
    private final View previousButton;
    private final String repeatAllButtonContentDescription;
    private final Drawable repeatAllButtonDrawable;
    private final String repeatOffButtonContentDescription;
    private final Drawable repeatOffButtonDrawable;
    private final String repeatOneButtonContentDescription;
    private final Drawable repeatOneButtonDrawable;
    private final ImageView repeatToggleButton;
    private int repeatToggleModes;
    private final View rewindButton;
    private int rewindMs;
    private boolean scrubbing;
    private boolean showMultiWindowTimeBar;
    private boolean showShuffleButton;
    private int showTimeoutMs;
    private final View shuffleButton;
    private final TimeBar timeBar;
    private final Runnable updateProgressAction;
    private VisibilityListener visibilityListener;
    private final Timeline.Window window;

    /* JADX INFO: loaded from: classes3.dex */
    public interface VisibilityListener {
        void onVisibilityChange(int i);
    }

    static {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;-><clinit>()V");
            safedk_PlayerControlView_clinit_7f094c2b51bdbe5148b4c1f36cbbb31f();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PlayerControlView(Context context) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PlayerControlView(Context context, AttributeSet attrs) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PlayerControlView(Context context, AttributeSet attrs, int defStyleAttr) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, defStyleAttr, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PlayerControlView(Context context, AttributeSet attrs, int defStyleAttr, AttributeSet playbackAttrs) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;ILandroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, defStyleAttr, playbackAttrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;ILandroid/util/AttributeSet;)V");
    }

    static /* synthetic */ void access$000(PlayerControlView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$000(Lcom/google/android/exoplayer2/ui/PlayerControlView;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$000(Lcom/google/android/exoplayer2/ui/PlayerControlView;)V");
            x0.updateProgress();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$000(Lcom/google/android/exoplayer2/ui/PlayerControlView;)V");
        }
    }

    static /* synthetic */ void access$1000(PlayerControlView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$1000(Lcom/google/android/exoplayer2/ui/PlayerControlView;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$1000(Lcom/google/android/exoplayer2/ui/PlayerControlView;)V");
            x0.updatePlayPauseButton();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$1000(Lcom/google/android/exoplayer2/ui/PlayerControlView;)V");
        }
    }

    static /* synthetic */ void access$1100(PlayerControlView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$1100(Lcom/google/android/exoplayer2/ui/PlayerControlView;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$1100(Lcom/google/android/exoplayer2/ui/PlayerControlView;)V");
            x0.updateRepeatModeButton();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$1100(Lcom/google/android/exoplayer2/ui/PlayerControlView;)V");
        }
    }

    static /* synthetic */ void access$1200(PlayerControlView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$1200(Lcom/google/android/exoplayer2/ui/PlayerControlView;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$1200(Lcom/google/android/exoplayer2/ui/PlayerControlView;)V");
            x0.updateNavigation();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$1200(Lcom/google/android/exoplayer2/ui/PlayerControlView;)V");
        }
    }

    static /* synthetic */ void access$1300(PlayerControlView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$1300(Lcom/google/android/exoplayer2/ui/PlayerControlView;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$1300(Lcom/google/android/exoplayer2/ui/PlayerControlView;)V");
            x0.updateShuffleButton();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$1300(Lcom/google/android/exoplayer2/ui/PlayerControlView;)V");
        }
    }

    static /* synthetic */ void access$1400(PlayerControlView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$1400(Lcom/google/android/exoplayer2/ui/PlayerControlView;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$1400(Lcom/google/android/exoplayer2/ui/PlayerControlView;)V");
            x0.updateTimeBarMode();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$1400(Lcom/google/android/exoplayer2/ui/PlayerControlView;)V");
        }
    }

    static /* synthetic */ View access$1500(PlayerControlView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$1500(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$1500(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Landroid/view/View;");
        View view = x0.nextButton;
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$1500(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Landroid/view/View;");
        return view;
    }

    static /* synthetic */ void access$1600(PlayerControlView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$1600(Lcom/google/android/exoplayer2/ui/PlayerControlView;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$1600(Lcom/google/android/exoplayer2/ui/PlayerControlView;)V");
            x0.next();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$1600(Lcom/google/android/exoplayer2/ui/PlayerControlView;)V");
        }
    }

    static /* synthetic */ View access$1700(PlayerControlView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$1700(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$1700(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Landroid/view/View;");
        View view = x0.previousButton;
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$1700(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Landroid/view/View;");
        return view;
    }

    static /* synthetic */ void access$1800(PlayerControlView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$1800(Lcom/google/android/exoplayer2/ui/PlayerControlView;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$1800(Lcom/google/android/exoplayer2/ui/PlayerControlView;)V");
            x0.previous();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$1800(Lcom/google/android/exoplayer2/ui/PlayerControlView;)V");
        }
    }

    static /* synthetic */ View access$1900(PlayerControlView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$1900(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$1900(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Landroid/view/View;");
        View view = x0.fastForwardButton;
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$1900(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Landroid/view/View;");
        return view;
    }

    static /* synthetic */ Runnable access$200(PlayerControlView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$200(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Ljava/lang/Runnable;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return (Runnable) DexBridge.generateEmptyObject("Ljava/lang/Runnable;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$200(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Ljava/lang/Runnable;");
        Runnable runnable = x0.hideAction;
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$200(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Ljava/lang/Runnable;");
        return runnable;
    }

    static /* synthetic */ void access$2000(PlayerControlView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$2000(Lcom/google/android/exoplayer2/ui/PlayerControlView;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$2000(Lcom/google/android/exoplayer2/ui/PlayerControlView;)V");
            x0.fastForward();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$2000(Lcom/google/android/exoplayer2/ui/PlayerControlView;)V");
        }
    }

    static /* synthetic */ View access$2100(PlayerControlView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$2100(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$2100(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Landroid/view/View;");
        View view = x0.rewindButton;
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$2100(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Landroid/view/View;");
        return view;
    }

    static /* synthetic */ void access$2200(PlayerControlView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$2200(Lcom/google/android/exoplayer2/ui/PlayerControlView;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$2200(Lcom/google/android/exoplayer2/ui/PlayerControlView;)V");
            x0.rewind();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$2200(Lcom/google/android/exoplayer2/ui/PlayerControlView;)V");
        }
    }

    static /* synthetic */ View access$2300(PlayerControlView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$2300(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$2300(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Landroid/view/View;");
        View view = x0.playButton;
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$2300(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Landroid/view/View;");
        return view;
    }

    static /* synthetic */ PlaybackPreparer access$2400(PlayerControlView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$2400(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Lcom/google/android/exoplayer2/PlaybackPreparer;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$2400(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Lcom/google/android/exoplayer2/PlaybackPreparer;");
        PlaybackPreparer playbackPreparer = x0.playbackPreparer;
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$2400(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Lcom/google/android/exoplayer2/PlaybackPreparer;");
        return playbackPreparer;
    }

    static /* synthetic */ ControlDispatcher access$2500(PlayerControlView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$2500(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Lcom/google/android/exoplayer2/ControlDispatcher;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$2500(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Lcom/google/android/exoplayer2/ControlDispatcher;");
        ControlDispatcher controlDispatcher = x0.controlDispatcher;
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$2500(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Lcom/google/android/exoplayer2/ControlDispatcher;");
        return controlDispatcher;
    }

    static /* synthetic */ View access$2600(PlayerControlView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$2600(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$2600(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Landroid/view/View;");
        View view = x0.pauseButton;
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$2600(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Landroid/view/View;");
        return view;
    }

    static /* synthetic */ ImageView access$2700(PlayerControlView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$2700(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Landroid/widget/ImageView;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return new ImageView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$2700(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Landroid/widget/ImageView;");
        ImageView imageView = x0.repeatToggleButton;
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$2700(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Landroid/widget/ImageView;");
        return imageView;
    }

    static /* synthetic */ int access$2800(PlayerControlView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$2800(Lcom/google/android/exoplayer2/ui/PlayerControlView;)I");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$2800(Lcom/google/android/exoplayer2/ui/PlayerControlView;)I");
        int i = x0.repeatToggleModes;
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$2800(Lcom/google/android/exoplayer2/ui/PlayerControlView;)I");
        return i;
    }

    static /* synthetic */ View access$2900(PlayerControlView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$2900(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$2900(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Landroid/view/View;");
        View view = x0.shuffleButton;
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$2900(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Landroid/view/View;");
        return view;
    }

    static /* synthetic */ boolean access$302(PlayerControlView x0, boolean x1) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$302(Lcom/google/android/exoplayer2/ui/PlayerControlView;Z)Z");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$302(Lcom/google/android/exoplayer2/ui/PlayerControlView;Z)Z");
        boolean z = x0.scrubbing = x1;
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$302(Lcom/google/android/exoplayer2/ui/PlayerControlView;Z)Z");
        return z;
    }

    static /* synthetic */ TextView access$400(PlayerControlView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$400(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$400(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Landroid/widget/TextView;");
        TextView textView = x0.positionView;
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$400(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Landroid/widget/TextView;");
        return textView;
    }

    static /* synthetic */ StringBuilder access$500(PlayerControlView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$500(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Ljava/lang/StringBuilder;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return (StringBuilder) DexBridge.generateEmptyObject("Ljava/lang/StringBuilder;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$500(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Ljava/lang/StringBuilder;");
        StringBuilder sb = x0.formatBuilder;
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$500(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Ljava/lang/StringBuilder;");
        return sb;
    }

    static /* synthetic */ Formatter access$600(PlayerControlView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$600(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Ljava/util/Formatter;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return (Formatter) DexBridge.generateEmptyObject("Ljava/util/Formatter;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$600(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Ljava/util/Formatter;");
        Formatter formatter = x0.formatter;
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$600(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Ljava/util/Formatter;");
        return formatter;
    }

    static /* synthetic */ Player access$700(PlayerControlView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$700(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Lcom/google/android/exoplayer2/Player;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$700(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Lcom/google/android/exoplayer2/Player;");
        Player player = x0.player;
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$700(Lcom/google/android/exoplayer2/ui/PlayerControlView;)Lcom/google/android/exoplayer2/Player;");
        return player;
    }

    static /* synthetic */ void access$800(PlayerControlView x0, long x1) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$800(Lcom/google/android/exoplayer2/ui/PlayerControlView;J)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$800(Lcom/google/android/exoplayer2/ui/PlayerControlView;J)V");
            x0.seekToTimeBarPosition(x1);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$800(Lcom/google/android/exoplayer2/ui/PlayerControlView;J)V");
        }
    }

    static /* synthetic */ void access$900(PlayerControlView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$900(Lcom/google/android/exoplayer2/ui/PlayerControlView;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$900(Lcom/google/android/exoplayer2/ui/PlayerControlView;)V");
            x0.hideAfterTimeout();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->access$900(Lcom/google/android/exoplayer2/ui/PlayerControlView;)V");
        }
    }

    private static boolean canShowMultiWindowTimeBar(Timeline timeline, Timeline.Window window) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->canShowMultiWindowTimeBar(Lcom/google/android/exoplayer2/Timeline;Lcom/google/android/exoplayer2/Timeline$Window;)Z");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->canShowMultiWindowTimeBar(Lcom/google/android/exoplayer2/Timeline;Lcom/google/android/exoplayer2/Timeline$Window;)Z");
        boolean zSafedk_PlayerControlView_canShowMultiWindowTimeBar_eb846631e44d7209ae7ecd47a8948abc = safedk_PlayerControlView_canShowMultiWindowTimeBar_eb846631e44d7209ae7ecd47a8948abc(timeline, window);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->canShowMultiWindowTimeBar(Lcom/google/android/exoplayer2/Timeline;Lcom/google/android/exoplayer2/Timeline$Window;)Z");
        return zSafedk_PlayerControlView_canShowMultiWindowTimeBar_eb846631e44d7209ae7ecd47a8948abc;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fastForward() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->fastForward()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->fastForward()V");
            safedk_PlayerControlView_fastForward_5467b0c9ecdd9d17363c10b7bd0a4276();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->fastForward()V");
        }
    }

    private static int getRepeatToggleModes(TypedArray a, int repeatToggleModes) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->getRepeatToggleModes(Landroid/content/res/TypedArray;I)I");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->getRepeatToggleModes(Landroid/content/res/TypedArray;I)I");
        int iSafedk_PlayerControlView_getRepeatToggleModes_a6fb04af6e4001f93c9320164d004bdd = safedk_PlayerControlView_getRepeatToggleModes_a6fb04af6e4001f93c9320164d004bdd(a, repeatToggleModes);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->getRepeatToggleModes(Landroid/content/res/TypedArray;I)I");
        return iSafedk_PlayerControlView_getRepeatToggleModes_a6fb04af6e4001f93c9320164d004bdd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideAfterTimeout() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->hideAfterTimeout()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->hideAfterTimeout()V");
            safedk_PlayerControlView_hideAfterTimeout_e277571f2e5ad72f7298b4cd7a0a1d05();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->hideAfterTimeout()V");
        }
    }

    @SuppressLint({"InlinedApi"})
    private static boolean isHandledMediaKey(int keyCode) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->isHandledMediaKey(I)Z");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->isHandledMediaKey(I)Z");
        boolean zSafedk_PlayerControlView_isHandledMediaKey_1686089b3d420b8a78db223f06a1ec29 = safedk_PlayerControlView_isHandledMediaKey_1686089b3d420b8a78db223f06a1ec29(keyCode);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->isHandledMediaKey(I)Z");
        return zSafedk_PlayerControlView_isHandledMediaKey_1686089b3d420b8a78db223f06a1ec29;
    }

    private boolean isPlaying() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->isPlaying()Z");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->isPlaying()Z");
        boolean zSafedk_PlayerControlView_isPlaying_15daed36de13fbbf5fff2b23033d4526 = safedk_PlayerControlView_isPlaying_15daed36de13fbbf5fff2b23033d4526();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->isPlaying()Z");
        return zSafedk_PlayerControlView_isPlaying_15daed36de13fbbf5fff2b23033d4526;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void next() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->next()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->next()V");
            safedk_PlayerControlView_next_f2dde830fd48d658797bb0a642d45fb8();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->next()V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void previous() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->previous()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->previous()V");
            safedk_PlayerControlView_previous_a96e153359fcec33357dadcc38e86aab();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->previous()V");
        }
    }

    private void requestPlayPauseFocus() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->requestPlayPauseFocus()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->requestPlayPauseFocus()V");
            safedk_PlayerControlView_requestPlayPauseFocus_10bae60e8f14cee4ba5f6ad20d4fafdb();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->requestPlayPauseFocus()V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rewind() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->rewind()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->rewind()V");
            safedk_PlayerControlView_rewind_bef6996af5d8aee75bd1790e24e89703();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->rewind()V");
        }
    }

    private void seekTo(int windowIndex, long positionMs) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->seekTo(IJ)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->seekTo(IJ)V");
            safedk_PlayerControlView_seekTo_12ad26677a3cb2ded866b1f6e93dc412(windowIndex, positionMs);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->seekTo(IJ)V");
        }
    }

    private void seekTo(long positionMs) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->seekTo(J)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->seekTo(J)V");
            safedk_PlayerControlView_seekTo_8fa4e8d1387d95ead2423631df4923f2(positionMs);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->seekTo(J)V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void seekToTimeBarPosition(long positionMs) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->seekToTimeBarPosition(J)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->seekToTimeBarPosition(J)V");
            safedk_PlayerControlView_seekToTimeBarPosition_67dd314423a54523b89c3ae629732849(positionMs);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->seekToTimeBarPosition(J)V");
        }
    }

    private void setButtonEnabled(boolean enabled, View view) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->setButtonEnabled(ZLandroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->setButtonEnabled(ZLandroid/view/View;)V");
            safedk_PlayerControlView_setButtonEnabled_ae26f3cf737f5bb3f4954083d7319c3c(enabled, view);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->setButtonEnabled(ZLandroid/view/View;)V");
        }
    }

    private void updateAll() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->updateAll()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->updateAll()V");
            safedk_PlayerControlView_updateAll_e7797509275d3ebb76f14063a14d4a23();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->updateAll()V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateNavigation() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->updateNavigation()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->updateNavigation()V");
            safedk_PlayerControlView_updateNavigation_0b8269ecba15d44b352235c0f842ef21();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->updateNavigation()V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePlayPauseButton() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->updatePlayPauseButton()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->updatePlayPauseButton()V");
            safedk_PlayerControlView_updatePlayPauseButton_0e5ecdae6622fee65e6506700c24f39a();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->updatePlayPauseButton()V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateProgress() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->updateProgress()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->updateProgress()V");
            safedk_PlayerControlView_updateProgress_b6e19b35d6174184bb751045f46904b9();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->updateProgress()V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRepeatModeButton() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->updateRepeatModeButton()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->updateRepeatModeButton()V");
            safedk_PlayerControlView_updateRepeatModeButton_46db6b03e0ea39984a4a01a0a40d2035();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->updateRepeatModeButton()V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateShuffleButton() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->updateShuffleButton()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->updateShuffleButton()V");
            safedk_PlayerControlView_updateShuffleButton_7c8704bcca8f5e27d4335ae87f1330c8();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->updateShuffleButton()V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTimeBarMode() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->updateTimeBarMode()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->updateTimeBarMode()V");
            safedk_PlayerControlView_updateTimeBarMode_08c3522f1557cb91da05e88e6a50cad2();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->updateTimeBarMode()V");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent event) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            super.dispatchKeyEvent(event);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z");
        boolean zSafedk_PlayerControlView_dispatchKeyEvent_3fa31378f90b455a15af131a858e2800 = safedk_PlayerControlView_dispatchKeyEvent_3fa31378f90b455a15af131a858e2800(event);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z");
        return zSafedk_PlayerControlView_dispatchKeyEvent_3fa31378f90b455a15af131a858e2800;
    }

    public boolean dispatchMediaKeyEvent(KeyEvent event) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->dispatchMediaKeyEvent(Landroid/view/KeyEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->dispatchMediaKeyEvent(Landroid/view/KeyEvent;)Z");
        boolean zSafedk_PlayerControlView_dispatchMediaKeyEvent_f2973ecedfdb9a53106ea866088a0646 = safedk_PlayerControlView_dispatchMediaKeyEvent_f2973ecedfdb9a53106ea866088a0646(event);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->dispatchMediaKeyEvent(Landroid/view/KeyEvent;)Z");
        return zSafedk_PlayerControlView_dispatchMediaKeyEvent_f2973ecedfdb9a53106ea866088a0646;
    }

    public Player getPlayer() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->getPlayer()Lcom/google/android/exoplayer2/Player;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->getPlayer()Lcom/google/android/exoplayer2/Player;");
        Player playerSafedk_PlayerControlView_getPlayer_a7ed28a82cc5c04005a6525ced60678f = safedk_PlayerControlView_getPlayer_a7ed28a82cc5c04005a6525ced60678f();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->getPlayer()Lcom/google/android/exoplayer2/Player;");
        return playerSafedk_PlayerControlView_getPlayer_a7ed28a82cc5c04005a6525ced60678f;
    }

    public int getRepeatToggleModes() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->getRepeatToggleModes()I");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->getRepeatToggleModes()I");
        int iSafedk_PlayerControlView_getRepeatToggleModes_136e16b850d4c3d5e980cf790f12f0b1 = safedk_PlayerControlView_getRepeatToggleModes_136e16b850d4c3d5e980cf790f12f0b1();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->getRepeatToggleModes()I");
        return iSafedk_PlayerControlView_getRepeatToggleModes_136e16b850d4c3d5e980cf790f12f0b1;
    }

    public boolean getShowShuffleButton() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->getShowShuffleButton()Z");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->getShowShuffleButton()Z");
        boolean zSafedk_PlayerControlView_getShowShuffleButton_96faec3674fe04a2cc79ee0119d0c806 = safedk_PlayerControlView_getShowShuffleButton_96faec3674fe04a2cc79ee0119d0c806();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->getShowShuffleButton()Z");
        return zSafedk_PlayerControlView_getShowShuffleButton_96faec3674fe04a2cc79ee0119d0c806;
    }

    public int getShowTimeoutMs() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->getShowTimeoutMs()I");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->getShowTimeoutMs()I");
        int iSafedk_PlayerControlView_getShowTimeoutMs_78f1b940996b937bc59fa19731fba221 = safedk_PlayerControlView_getShowTimeoutMs_78f1b940996b937bc59fa19731fba221();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->getShowTimeoutMs()I");
        return iSafedk_PlayerControlView_getShowTimeoutMs_78f1b940996b937bc59fa19731fba221;
    }

    public void hide() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->hide()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->hide()V");
            safedk_PlayerControlView_hide_77fa8829465d7729f746624a25cc6213();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->hide()V");
        }
    }

    public boolean isVisible() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->isVisible()Z");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->isVisible()Z");
        boolean zSafedk_PlayerControlView_isVisible_bcdf22f436f6f3163b5fd318ecc240c5 = safedk_PlayerControlView_isVisible_bcdf22f436f6f3163b5fd318ecc240c5();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->isVisible()Z");
        return zSafedk_PlayerControlView_isVisible_bcdf22f436f6f3163b5fd318ecc240c5;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->onAttachedToWindow()V");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            super.onAttachedToWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->onAttachedToWindow()V");
        safedk_PlayerControlView_onAttachedToWindow_420ce65415d9aeade1fb4bb29dcfee79();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->onAttachedToWindow()V");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->onDetachedFromWindow()V");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            super.onDetachedFromWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->onDetachedFromWindow()V");
        safedk_PlayerControlView_onDetachedFromWindow_f2a751650c030046ae945e8670361802();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->onDetachedFromWindow()V");
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void setControlDispatcher(@Nullable ControlDispatcher controlDispatcher) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->setControlDispatcher(Lcom/google/android/exoplayer2/ControlDispatcher;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->setControlDispatcher(Lcom/google/android/exoplayer2/ControlDispatcher;)V");
            safedk_PlayerControlView_setControlDispatcher_82ceba8c7bbf9a545461d5def3a2b814(controlDispatcher);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->setControlDispatcher(Lcom/google/android/exoplayer2/ControlDispatcher;)V");
        }
    }

    public void setExtraAdGroupMarkers(@Nullable long[] extraAdGroupTimesMs, @Nullable boolean[] extraPlayedAdGroups) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->setExtraAdGroupMarkers([J[Z)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->setExtraAdGroupMarkers([J[Z)V");
            safedk_PlayerControlView_setExtraAdGroupMarkers_f2f0d2c01b5eee3eacc358fa0454cdba(extraAdGroupTimesMs, extraPlayedAdGroups);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->setExtraAdGroupMarkers([J[Z)V");
        }
    }

    public void setFastForwardIncrementMs(int fastForwardMs) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->setFastForwardIncrementMs(I)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->setFastForwardIncrementMs(I)V");
            safedk_PlayerControlView_setFastForwardIncrementMs_7d908fd658276e9ca1087f8ef2c45e66(fastForwardMs);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->setFastForwardIncrementMs(I)V");
        }
    }

    public void setPlaybackPreparer(@Nullable PlaybackPreparer playbackPreparer) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->setPlaybackPreparer(Lcom/google/android/exoplayer2/PlaybackPreparer;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->setPlaybackPreparer(Lcom/google/android/exoplayer2/PlaybackPreparer;)V");
            safedk_PlayerControlView_setPlaybackPreparer_d4b48ab7ce9976a6be61d2e1f8a65aec(playbackPreparer);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->setPlaybackPreparer(Lcom/google/android/exoplayer2/PlaybackPreparer;)V");
        }
    }

    public void setPlayer(Player player) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->setPlayer(Lcom/google/android/exoplayer2/Player;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->setPlayer(Lcom/google/android/exoplayer2/Player;)V");
            safedk_PlayerControlView_setPlayer_69d545656faaf6e55c46d8ffc0d4aac7(player);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->setPlayer(Lcom/google/android/exoplayer2/Player;)V");
        }
    }

    public void setRepeatToggleModes(int repeatToggleModes) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->setRepeatToggleModes(I)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->setRepeatToggleModes(I)V");
            safedk_PlayerControlView_setRepeatToggleModes_8ba59006b03a0c09481ccb3405614249(repeatToggleModes);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->setRepeatToggleModes(I)V");
        }
    }

    public void setRewindIncrementMs(int rewindMs) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->setRewindIncrementMs(I)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->setRewindIncrementMs(I)V");
            safedk_PlayerControlView_setRewindIncrementMs_b5fc17a7ebdb32ea5cb8a3e7b60cff47(rewindMs);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->setRewindIncrementMs(I)V");
        }
    }

    public void setShowMultiWindowTimeBar(boolean showMultiWindowTimeBar) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->setShowMultiWindowTimeBar(Z)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->setShowMultiWindowTimeBar(Z)V");
            safedk_PlayerControlView_setShowMultiWindowTimeBar_cb3ef8a8fb1685327c31769893162390(showMultiWindowTimeBar);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->setShowMultiWindowTimeBar(Z)V");
        }
    }

    public void setShowShuffleButton(boolean showShuffleButton) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->setShowShuffleButton(Z)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->setShowShuffleButton(Z)V");
            safedk_PlayerControlView_setShowShuffleButton_8a440b5d10c5eb1d2e8f482505b246b3(showShuffleButton);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->setShowShuffleButton(Z)V");
        }
    }

    public void setShowTimeoutMs(int showTimeoutMs) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->setShowTimeoutMs(I)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->setShowTimeoutMs(I)V");
            safedk_PlayerControlView_setShowTimeoutMs_a73248e940fd453d04b0cc5a0d737cc9(showTimeoutMs);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->setShowTimeoutMs(I)V");
        }
    }

    public void setVisibilityListener(VisibilityListener listener) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->setVisibilityListener(Lcom/google/android/exoplayer2/ui/PlayerControlView$VisibilityListener;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->setVisibilityListener(Lcom/google/android/exoplayer2/ui/PlayerControlView$VisibilityListener;)V");
            safedk_PlayerControlView_setVisibilityListener_b3bd0a06527c149cf822d1559221d0f5(listener);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->setVisibilityListener(Lcom/google/android/exoplayer2/ui/PlayerControlView$VisibilityListener;)V");
        }
    }

    public void show() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;->show()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerControlView;->show()V");
            safedk_PlayerControlView_show_c59973edec9917909d3f43ec21ab9a7f();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerControlView;->show()V");
        }
    }

    static void safedk_PlayerControlView_clinit_7f094c2b51bdbe5148b4c1f36cbbb31f() {
        ExoPlayerLibraryInfo.registerModule("goog.exo.ui");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private PlayerControlView(Context p1, StartTimeStats p2) {
        this(p1, (AttributeSet) null);
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/ui/PlayerControlView;-><init>(Landroid/content/Context;)V")) {
            this(p1, (AttributeSet) null);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private PlayerControlView(Context p1, AttributeSet p2, StartTimeStats p3) {
        this(p1, p2, 0);
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/ui/PlayerControlView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            this(p1, p2, 0);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private PlayerControlView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        this(p1, p2, p3, p2);
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/ui/PlayerControlView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            this(p1, p2, p3, p2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private PlayerControlView(Context p1, AttributeSet p2, int p3, AttributeSet p4, StartTimeStats p5) {
        super(p1, p2, p3);
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerControlView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;ILandroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/ui/PlayerControlView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;ILandroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2, p3);
        this.updateProgressAction = new Runnable() { // from class: com.google.android.exoplayer2.ui.PlayerControlView.1
            @Override // java.lang.Runnable
            public void run() {
                PlayerControlView.access$000(PlayerControlView.this);
            }
        };
        this.hideAction = new Runnable() { // from class: com.google.android.exoplayer2.ui.PlayerControlView.2
            @Override // java.lang.Runnable
            public void run() {
                PlayerControlView.this.hide();
            }
        };
        int controllerLayoutId = R.layout.exo_player_control_view;
        this.rewindMs = 5000;
        this.fastForwardMs = 15000;
        this.showTimeoutMs = 5000;
        this.repeatToggleModes = 0;
        this.hideAtMs = C.TIME_UNSET;
        this.showShuffleButton = false;
        if (p4 != null) {
            TypedArray a = p1.getTheme().obtainStyledAttributes(p4, R.styleable.PlayerControlView, 0, 0);
            try {
                this.rewindMs = a.getInt(R.styleable.PlayerControlView_rewind_increment, this.rewindMs);
                this.fastForwardMs = a.getInt(R.styleable.PlayerControlView_fastforward_increment, this.fastForwardMs);
                this.showTimeoutMs = a.getInt(R.styleable.PlayerControlView_show_timeout, this.showTimeoutMs);
                controllerLayoutId = a.getResourceId(R.styleable.PlayerControlView_controller_layout_id, controllerLayoutId);
                this.repeatToggleModes = getRepeatToggleModes(a, this.repeatToggleModes);
                this.showShuffleButton = a.getBoolean(R.styleable.PlayerControlView_show_shuffle_button, this.showShuffleButton);
                a.recycle();
            } catch (Throwable th) {
                a.recycle();
                throw th;
            }
        }
        this.period = new Timeline.Period();
        this.window = new Timeline.Window();
        this.formatBuilder = new StringBuilder();
        this.formatter = new Formatter(this.formatBuilder, Locale.getDefault());
        this.adGroupTimesMs = new long[0];
        this.playedAdGroups = new boolean[0];
        this.extraAdGroupTimesMs = new long[0];
        this.extraPlayedAdGroups = new boolean[0];
        this.componentListener = new ComponentListener();
        this.controlDispatcher = new DefaultControlDispatcher();
        LayoutInflater.from(p1).inflate(controllerLayoutId, this);
        setDescendantFocusability(262144);
        this.durationView = (TextView) findViewById(R.id.exo_duration);
        this.positionView = (TextView) findViewById(R.id.exo_position);
        this.timeBar = (TimeBar) findViewById(R.id.exo_progress);
        if (this.timeBar != null) {
            this.timeBar.addListener(this.componentListener);
        }
        this.playButton = findViewById(R.id.exo_play);
        if (this.playButton != null) {
            this.playButton.setOnClickListener(this.componentListener);
        }
        this.pauseButton = findViewById(R.id.exo_pause);
        if (this.pauseButton != null) {
            this.pauseButton.setOnClickListener(this.componentListener);
        }
        this.previousButton = findViewById(R.id.exo_prev);
        if (this.previousButton != null) {
            this.previousButton.setOnClickListener(this.componentListener);
        }
        this.nextButton = findViewById(R.id.exo_next);
        if (this.nextButton != null) {
            this.nextButton.setOnClickListener(this.componentListener);
        }
        this.rewindButton = findViewById(R.id.exo_rew);
        if (this.rewindButton != null) {
            this.rewindButton.setOnClickListener(this.componentListener);
        }
        this.fastForwardButton = findViewById(R.id.exo_ffwd);
        if (this.fastForwardButton != null) {
            this.fastForwardButton.setOnClickListener(this.componentListener);
        }
        this.repeatToggleButton = (ImageView) findViewById(R.id.exo_repeat_toggle);
        if (this.repeatToggleButton != null) {
            this.repeatToggleButton.setOnClickListener(this.componentListener);
        }
        this.shuffleButton = findViewById(R.id.exo_shuffle);
        if (this.shuffleButton != null) {
            this.shuffleButton.setOnClickListener(this.componentListener);
        }
        Resources resources = p1.getResources();
        this.repeatOffButtonDrawable = resources.getDrawable(R.drawable.exo_controls_repeat_off);
        this.repeatOneButtonDrawable = resources.getDrawable(R.drawable.exo_controls_repeat_one);
        this.repeatAllButtonDrawable = resources.getDrawable(R.drawable.exo_controls_repeat_all);
        this.repeatOffButtonContentDescription = resources.getString(R.string.exo_controls_repeat_off_description);
        this.repeatOneButtonContentDescription = resources.getString(R.string.exo_controls_repeat_one_description);
        this.repeatAllButtonContentDescription = resources.getString(R.string.exo_controls_repeat_all_description);
    }

    private static int safedk_PlayerControlView_getRepeatToggleModes_a6fb04af6e4001f93c9320164d004bdd(TypedArray p0, int p1) {
        return p0.getInt(R.styleable.PlayerControlView_repeat_toggle_modes, p1);
    }

    public Player safedk_PlayerControlView_getPlayer_a7ed28a82cc5c04005a6525ced60678f() {
        return this.player;
    }

    public void safedk_PlayerControlView_setPlayer_69d545656faaf6e55c46d8ffc0d4aac7(Player p0) {
        if (this.player != p0) {
            if (this.player != null) {
                this.player.removeListener(this.componentListener);
            }
            this.player = p0;
            if (p0 != null) {
                p0.addListener(this.componentListener);
            }
            updateAll();
        }
    }

    public void safedk_PlayerControlView_setShowMultiWindowTimeBar_cb3ef8a8fb1685327c31769893162390(boolean p0) {
        this.showMultiWindowTimeBar = p0;
        updateTimeBarMode();
    }

    public void safedk_PlayerControlView_setExtraAdGroupMarkers_f2f0d2c01b5eee3eacc358fa0454cdba(long[] p0, boolean[] p1) {
        if (p0 == null) {
            this.extraAdGroupTimesMs = new long[0];
            this.extraPlayedAdGroups = new boolean[0];
        } else {
            Assertions.checkArgument(p0.length == p1.length);
            this.extraAdGroupTimesMs = p0;
            this.extraPlayedAdGroups = p1;
        }
        updateProgress();
    }

    public void safedk_PlayerControlView_setVisibilityListener_b3bd0a06527c149cf822d1559221d0f5(VisibilityListener p0) {
        this.visibilityListener = p0;
    }

    public void safedk_PlayerControlView_setPlaybackPreparer_d4b48ab7ce9976a6be61d2e1f8a65aec(PlaybackPreparer p0) {
        this.playbackPreparer = p0;
    }

    public void safedk_PlayerControlView_setControlDispatcher_82ceba8c7bbf9a545461d5def3a2b814(ControlDispatcher p0) {
        if (p0 == null) {
            p0 = new DefaultControlDispatcher();
        }
        this.controlDispatcher = p0;
    }

    public void safedk_PlayerControlView_setRewindIncrementMs_b5fc17a7ebdb32ea5cb8a3e7b60cff47(int p0) {
        this.rewindMs = p0;
        updateNavigation();
    }

    public void safedk_PlayerControlView_setFastForwardIncrementMs_7d908fd658276e9ca1087f8ef2c45e66(int p0) {
        this.fastForwardMs = p0;
        updateNavigation();
    }

    public int safedk_PlayerControlView_getShowTimeoutMs_78f1b940996b937bc59fa19731fba221() {
        return this.showTimeoutMs;
    }

    public void safedk_PlayerControlView_setShowTimeoutMs_a73248e940fd453d04b0cc5a0d737cc9(int p0) {
        this.showTimeoutMs = p0;
        if (isVisible()) {
            hideAfterTimeout();
        }
    }

    public int safedk_PlayerControlView_getRepeatToggleModes_136e16b850d4c3d5e980cf790f12f0b1() {
        return this.repeatToggleModes;
    }

    public void safedk_PlayerControlView_setRepeatToggleModes_8ba59006b03a0c09481ccb3405614249(int p0) {
        this.repeatToggleModes = p0;
        if (this.player != null) {
            int currentMode = this.player.getRepeatMode();
            if (p0 == 0 && currentMode != 0) {
                this.controlDispatcher.dispatchSetRepeatMode(this.player, 0);
                return;
            }
            if (p0 == 1 && currentMode == 2) {
                this.controlDispatcher.dispatchSetRepeatMode(this.player, 1);
            } else if (p0 == 2 && currentMode == 1) {
                this.controlDispatcher.dispatchSetRepeatMode(this.player, 2);
            }
        }
    }

    public boolean safedk_PlayerControlView_getShowShuffleButton_96faec3674fe04a2cc79ee0119d0c806() {
        return this.showShuffleButton;
    }

    public void safedk_PlayerControlView_setShowShuffleButton_8a440b5d10c5eb1d2e8f482505b246b3(boolean p0) {
        this.showShuffleButton = p0;
        updateShuffleButton();
    }

    public void safedk_PlayerControlView_show_c59973edec9917909d3f43ec21ab9a7f() {
        if (!isVisible()) {
            setVisibility(0);
            if (this.visibilityListener != null) {
                this.visibilityListener.onVisibilityChange(getVisibility());
            }
            updateAll();
            requestPlayPauseFocus();
        }
        hideAfterTimeout();
    }

    public void safedk_PlayerControlView_hide_77fa8829465d7729f746624a25cc6213() {
        if (isVisible()) {
            setVisibility(8);
            if (this.visibilityListener != null) {
                this.visibilityListener.onVisibilityChange(getVisibility());
            }
            removeCallbacks(this.updateProgressAction);
            removeCallbacks(this.hideAction);
            this.hideAtMs = C.TIME_UNSET;
        }
    }

    public boolean safedk_PlayerControlView_isVisible_bcdf22f436f6f3163b5fd318ecc240c5() {
        return getVisibility() == 0;
    }

    private void safedk_PlayerControlView_hideAfterTimeout_e277571f2e5ad72f7298b4cd7a0a1d05() {
        removeCallbacks(this.hideAction);
        if (this.showTimeoutMs > 0) {
            this.hideAtMs = SystemClock.uptimeMillis() + ((long) this.showTimeoutMs);
            if (this.isAttachedToWindow) {
                postDelayed(this.hideAction, this.showTimeoutMs);
                return;
            }
            return;
        }
        this.hideAtMs = C.TIME_UNSET;
    }

    private void safedk_PlayerControlView_updateAll_e7797509275d3ebb76f14063a14d4a23() {
        updatePlayPauseButton();
        updateNavigation();
        updateRepeatModeButton();
        updateShuffleButton();
        updateProgress();
    }

    private void safedk_PlayerControlView_updatePlayPauseButton_0e5ecdae6622fee65e6506700c24f39a() {
        if (isVisible() && this.isAttachedToWindow) {
            boolean requestPlayPauseFocus = false;
            boolean playing = isPlaying();
            if (this.playButton != null) {
                requestPlayPauseFocus = false | (playing && this.playButton.isFocused());
                this.playButton.setVisibility(playing ? 8 : 0);
            }
            if (this.pauseButton != null) {
                requestPlayPauseFocus |= !playing && this.pauseButton.isFocused();
                this.pauseButton.setVisibility(playing ? 0 : 8);
            }
            if (requestPlayPauseFocus) {
                requestPlayPauseFocus();
            }
        }
    }

    private void safedk_PlayerControlView_updateNavigation_0b8269ecba15d44b352235c0f842ef21() {
        if (isVisible() && this.isAttachedToWindow) {
            Timeline timeline = this.player != null ? this.player.getCurrentTimeline() : null;
            boolean haveNonEmptyTimeline = (timeline == null || timeline.isEmpty()) ? false : true;
            boolean isSeekable = false;
            boolean enablePrevious = false;
            boolean enableNext = false;
            if (haveNonEmptyTimeline && !this.player.isPlayingAd()) {
                int windowIndex = this.player.getCurrentWindowIndex();
                timeline.getWindow(windowIndex, this.window);
                isSeekable = this.window.isSeekable;
                enablePrevious = (!isSeekable && this.window.isDynamic && this.player.getPreviousWindowIndex() == -1) ? false : true;
                enableNext = this.window.isDynamic || this.player.getNextWindowIndex() != -1;
            }
            setButtonEnabled(enablePrevious, this.previousButton);
            setButtonEnabled(enableNext, this.nextButton);
            setButtonEnabled(this.fastForwardMs > 0 && isSeekable, this.fastForwardButton);
            setButtonEnabled(this.rewindMs > 0 && isSeekable, this.rewindButton);
            if (this.timeBar != null) {
                this.timeBar.setEnabled(isSeekable);
            }
        }
    }

    private void safedk_PlayerControlView_updateRepeatModeButton_46db6b03e0ea39984a4a01a0a40d2035() {
        if (isVisible() && this.isAttachedToWindow && this.repeatToggleButton != null) {
            if (this.repeatToggleModes == 0) {
                this.repeatToggleButton.setVisibility(8);
                return;
            }
            if (this.player == null) {
                setButtonEnabled(false, this.repeatToggleButton);
                return;
            }
            setButtonEnabled(true, this.repeatToggleButton);
            switch (this.player.getRepeatMode()) {
                case 0:
                    this.repeatToggleButton.setImageDrawable(this.repeatOffButtonDrawable);
                    this.repeatToggleButton.setContentDescription(this.repeatOffButtonContentDescription);
                    break;
                case 1:
                    this.repeatToggleButton.setImageDrawable(this.repeatOneButtonDrawable);
                    this.repeatToggleButton.setContentDescription(this.repeatOneButtonContentDescription);
                    break;
                case 2:
                    this.repeatToggleButton.setImageDrawable(this.repeatAllButtonDrawable);
                    this.repeatToggleButton.setContentDescription(this.repeatAllButtonContentDescription);
                    break;
            }
            this.repeatToggleButton.setVisibility(0);
        }
    }

    private void safedk_PlayerControlView_updateShuffleButton_7c8704bcca8f5e27d4335ae87f1330c8() {
        if (isVisible() && this.isAttachedToWindow && this.shuffleButton != null) {
            if (!this.showShuffleButton) {
                this.shuffleButton.setVisibility(8);
            } else {
                if (this.player == null) {
                    setButtonEnabled(false, this.shuffleButton);
                    return;
                }
                this.shuffleButton.setAlpha(this.player.getShuffleModeEnabled() ? 1.0f : 0.3f);
                this.shuffleButton.setEnabled(true);
                this.shuffleButton.setVisibility(0);
            }
        }
    }

    private void safedk_PlayerControlView_updateTimeBarMode_08c3522f1557cb91da05e88e6a50cad2() {
        if (this.player != null) {
            this.multiWindowTimeBar = this.showMultiWindowTimeBar && canShowMultiWindowTimeBar(this.player.getCurrentTimeline(), this.window);
        }
    }

    private void safedk_PlayerControlView_updateProgress_b6e19b35d6174184bb751045f46904b9() {
        long delayMs;
        long adGroupTimeInWindowUs;
        if (isVisible() && this.isAttachedToWindow) {
            long position = 0;
            long bufferedPosition = 0;
            long duration = 0;
            if (this.player != null) {
                long currentWindowTimeBarOffsetUs = 0;
                long durationUs = 0;
                int adGroupCount = 0;
                Timeline timeline = this.player.getCurrentTimeline();
                if (!timeline.isEmpty()) {
                    int currentWindowIndex = this.player.getCurrentWindowIndex();
                    int firstWindowIndex = this.multiWindowTimeBar ? 0 : currentWindowIndex;
                    int lastWindowIndex = this.multiWindowTimeBar ? timeline.getWindowCount() - 1 : currentWindowIndex;
                    for (int i = firstWindowIndex; i <= lastWindowIndex; i++) {
                        if (i == currentWindowIndex) {
                            currentWindowTimeBarOffsetUs = durationUs;
                        }
                        timeline.getWindow(i, this.window);
                        if (this.window.durationUs == C.TIME_UNSET) {
                            Assertions.checkState(!this.multiWindowTimeBar);
                            break;
                        }
                        for (int j = this.window.firstPeriodIndex; j <= this.window.lastPeriodIndex; j++) {
                            timeline.getPeriod(j, this.period);
                            int periodAdGroupCount = this.period.getAdGroupCount();
                            for (int adGroupIndex = 0; adGroupIndex < periodAdGroupCount; adGroupIndex++) {
                                long adGroupTimeInPeriodUs = this.period.getAdGroupTimeUs(adGroupIndex);
                                if (adGroupTimeInPeriodUs != Long.MIN_VALUE) {
                                    adGroupTimeInWindowUs = adGroupTimeInPeriodUs + this.period.getPositionInWindowUs();
                                    if (adGroupTimeInWindowUs < 0 && adGroupTimeInWindowUs <= this.window.durationUs) {
                                        if (adGroupCount == this.adGroupTimesMs.length) {
                                            int newLength = this.adGroupTimesMs.length == 0 ? 1 : this.adGroupTimesMs.length * 2;
                                            this.adGroupTimesMs = Arrays.copyOf(this.adGroupTimesMs, newLength);
                                            this.playedAdGroups = Arrays.copyOf(this.playedAdGroups, newLength);
                                        }
                                        this.adGroupTimesMs[adGroupCount] = C.usToMs(durationUs + adGroupTimeInWindowUs);
                                        this.playedAdGroups[adGroupCount] = this.period.hasPlayedAdGroup(adGroupIndex);
                                        adGroupCount++;
                                    }
                                } else if (this.period.durationUs != C.TIME_UNSET) {
                                    adGroupTimeInPeriodUs = this.period.durationUs;
                                    adGroupTimeInWindowUs = adGroupTimeInPeriodUs + this.period.getPositionInWindowUs();
                                    if (adGroupTimeInWindowUs < 0) {
                                    }
                                }
                            }
                        }
                        durationUs += this.window.durationUs;
                    }
                }
                duration = C.usToMs(durationUs);
                long position2 = C.usToMs(currentWindowTimeBarOffsetUs);
                if (this.player.isPlayingAd()) {
                    position = position2 + this.player.getContentPosition();
                    bufferedPosition = position;
                } else {
                    position = position2 + this.player.getCurrentPosition();
                    bufferedPosition = position2 + this.player.getBufferedPosition();
                }
                if (this.timeBar != null) {
                    int extraAdGroupCount = this.extraAdGroupTimesMs.length;
                    int totalAdGroupCount = adGroupCount + extraAdGroupCount;
                    if (totalAdGroupCount > this.adGroupTimesMs.length) {
                        this.adGroupTimesMs = Arrays.copyOf(this.adGroupTimesMs, totalAdGroupCount);
                        this.playedAdGroups = Arrays.copyOf(this.playedAdGroups, totalAdGroupCount);
                    }
                    System.arraycopy(this.extraAdGroupTimesMs, 0, this.adGroupTimesMs, adGroupCount, extraAdGroupCount);
                    System.arraycopy(this.extraPlayedAdGroups, 0, this.playedAdGroups, adGroupCount, extraAdGroupCount);
                    this.timeBar.setAdGroupTimesMs(this.adGroupTimesMs, this.playedAdGroups, totalAdGroupCount);
                }
            }
            if (this.durationView != null) {
                this.durationView.setText(Util.getStringForTime(this.formatBuilder, this.formatter, duration));
            }
            if (this.positionView != null && !this.scrubbing) {
                this.positionView.setText(Util.getStringForTime(this.formatBuilder, this.formatter, position));
            }
            if (this.timeBar != null) {
                this.timeBar.setPosition(position);
                this.timeBar.setBufferedPosition(bufferedPosition);
                this.timeBar.setDuration(duration);
            }
            removeCallbacks(this.updateProgressAction);
            int playbackState = this.player == null ? 1 : this.player.getPlaybackState();
            if (playbackState != 1 && playbackState != 4) {
                if (this.player.getPlayWhenReady() && playbackState == 3) {
                    float playbackSpeed = this.player.getPlaybackParameters().speed;
                    if (playbackSpeed <= 0.1f) {
                        delayMs = 1000;
                    } else if (playbackSpeed <= 5.0f) {
                        long mediaTimeUpdatePeriodMs = 1000 / Math.max(1, Math.round(1.0f / playbackSpeed));
                        long mediaTimeDelayMs = mediaTimeUpdatePeriodMs - (position % mediaTimeUpdatePeriodMs);
                        if (mediaTimeDelayMs < mediaTimeUpdatePeriodMs / 5) {
                            mediaTimeDelayMs += mediaTimeUpdatePeriodMs;
                        }
                        delayMs = playbackSpeed == 1.0f ? mediaTimeDelayMs : (long) (mediaTimeDelayMs / playbackSpeed);
                    } else {
                        delayMs = 200;
                    }
                } else {
                    delayMs = 1000;
                }
                postDelayed(this.updateProgressAction, delayMs);
            }
        }
    }

    private void safedk_PlayerControlView_requestPlayPauseFocus_10bae60e8f14cee4ba5f6ad20d4fafdb() {
        boolean playing = isPlaying();
        if (!playing && this.playButton != null) {
            this.playButton.requestFocus();
        } else if (playing && this.pauseButton != null) {
            this.pauseButton.requestFocus();
        }
    }

    private void safedk_PlayerControlView_setButtonEnabled_ae26f3cf737f5bb3f4954083d7319c3c(boolean p0, View p1) {
        if (p1 != null) {
            p1.setEnabled(p0);
            p1.setAlpha(p0 ? 1.0f : 0.3f);
            p1.setVisibility(0);
        }
    }

    private void safedk_PlayerControlView_previous_a96e153359fcec33357dadcc38e86aab() {
        Timeline timeline = this.player.getCurrentTimeline();
        if (!timeline.isEmpty()) {
            int windowIndex = this.player.getCurrentWindowIndex();
            timeline.getWindow(windowIndex, this.window);
            int previousWindowIndex = this.player.getPreviousWindowIndex();
            if (previousWindowIndex != -1 && (this.player.getCurrentPosition() <= 3000 || (this.window.isDynamic && !this.window.isSeekable))) {
                seekTo(previousWindowIndex, C.TIME_UNSET);
            } else {
                seekTo(0L);
            }
        }
    }

    private void safedk_PlayerControlView_next_f2dde830fd48d658797bb0a642d45fb8() {
        Timeline timeline = this.player.getCurrentTimeline();
        if (!timeline.isEmpty()) {
            int windowIndex = this.player.getCurrentWindowIndex();
            int nextWindowIndex = this.player.getNextWindowIndex();
            if (nextWindowIndex != -1) {
                seekTo(nextWindowIndex, C.TIME_UNSET);
            } else if (timeline.getWindow(windowIndex, this.window, false).isDynamic) {
                seekTo(windowIndex, C.TIME_UNSET);
            }
        }
    }

    private void safedk_PlayerControlView_rewind_bef6996af5d8aee75bd1790e24e89703() {
        if (this.rewindMs > 0) {
            seekTo(Math.max(this.player.getCurrentPosition() - ((long) this.rewindMs), 0L));
        }
    }

    private void safedk_PlayerControlView_fastForward_5467b0c9ecdd9d17363c10b7bd0a4276() {
        if (this.fastForwardMs > 0) {
            long durationMs = this.player.getDuration();
            long seekPositionMs = this.player.getCurrentPosition() + ((long) this.fastForwardMs);
            if (durationMs != C.TIME_UNSET) {
                seekPositionMs = Math.min(seekPositionMs, durationMs);
            }
            seekTo(seekPositionMs);
        }
    }

    private void safedk_PlayerControlView_seekTo_8fa4e8d1387d95ead2423631df4923f2(long p0) {
        seekTo(this.player.getCurrentWindowIndex(), p0);
    }

    private void safedk_PlayerControlView_seekTo_12ad26677a3cb2ded866b1f6e93dc412(int p0, long p1) {
        boolean dispatched = this.controlDispatcher.dispatchSeekTo(this.player, p0, p1);
        if (!dispatched) {
            updateProgress();
        }
    }

    private void safedk_PlayerControlView_seekToTimeBarPosition_67dd314423a54523b89c3ae629732849(long p0) {
        int windowIndex;
        Timeline timeline = this.player.getCurrentTimeline();
        if (this.multiWindowTimeBar && !timeline.isEmpty()) {
            int windowCount = timeline.getWindowCount();
            windowIndex = 0;
            while (true) {
                long windowDurationMs = timeline.getWindow(windowIndex, this.window).getDurationMs();
                if (p0 < windowDurationMs) {
                    break;
                }
                if (windowIndex == windowCount - 1) {
                    p0 = windowDurationMs;
                    break;
                } else {
                    p0 -= windowDurationMs;
                    windowIndex++;
                }
            }
        } else {
            windowIndex = this.player.getCurrentWindowIndex();
        }
        seekTo(windowIndex, p0);
    }

    public void safedk_PlayerControlView_onAttachedToWindow_420ce65415d9aeade1fb4bb29dcfee79() {
        super.onAttachedToWindow();
        this.isAttachedToWindow = true;
        if (this.hideAtMs != C.TIME_UNSET) {
            long delayMs = this.hideAtMs - SystemClock.uptimeMillis();
            if (delayMs <= 0) {
                hide();
            } else {
                postDelayed(this.hideAction, delayMs);
            }
        } else if (isVisible()) {
            hideAfterTimeout();
        }
        updateAll();
    }

    public void safedk_PlayerControlView_onDetachedFromWindow_f2a751650c030046ae945e8670361802() {
        super.onDetachedFromWindow();
        this.isAttachedToWindow = false;
        removeCallbacks(this.updateProgressAction);
        removeCallbacks(this.hideAction);
    }

    public boolean safedk_PlayerControlView_dispatchKeyEvent_3fa31378f90b455a15af131a858e2800(KeyEvent p0) {
        return dispatchMediaKeyEvent(p0) || super.dispatchKeyEvent(p0);
    }

    public boolean safedk_PlayerControlView_dispatchMediaKeyEvent_f2973ecedfdb9a53106ea866088a0646(KeyEvent p0) {
        int keyCode = p0.getKeyCode();
        if (this.player == null || !isHandledMediaKey(keyCode)) {
            return false;
        }
        if (p0.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            fastForward();
            return true;
        }
        if (keyCode == 89) {
            rewind();
            return true;
        }
        if (p0.getRepeatCount() != 0) {
            return true;
        }
        switch (keyCode) {
            case 85:
                this.controlDispatcher.dispatchSetPlayWhenReady(this.player, this.player.getPlayWhenReady() ? false : true);
                return true;
            case 87:
                next();
                return true;
            case 88:
                previous();
                return true;
            case 126:
                this.controlDispatcher.dispatchSetPlayWhenReady(this.player, true);
                return true;
            case 127:
                this.controlDispatcher.dispatchSetPlayWhenReady(this.player, false);
                return true;
            default:
                return true;
        }
    }

    private boolean safedk_PlayerControlView_isPlaying_15daed36de13fbbf5fff2b23033d4526() {
        return (this.player == null || this.player.getPlaybackState() == 4 || this.player.getPlaybackState() == 1 || !this.player.getPlayWhenReady()) ? false : true;
    }

    @SuppressLint({"InlinedApi"})
    private static boolean safedk_PlayerControlView_isHandledMediaKey_1686089b3d420b8a78db223f06a1ec29(int p0) {
        return p0 == 90 || p0 == 89 || p0 == 85 || p0 == 126 || p0 == 127 || p0 == 87 || p0 == 88;
    }

    private static boolean safedk_PlayerControlView_canShowMultiWindowTimeBar_eb846631e44d7209ae7ecd47a8948abc(Timeline p0, Timeline.Window p1) {
        if (p0.getWindowCount() > 100) {
            return false;
        }
        int windowCount = p0.getWindowCount();
        for (int i = 0; i < windowCount; i++) {
            if (p0.getWindow(i, p1).durationUs == C.TIME_UNSET) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: loaded from: classes4.dex */
    private final class ComponentListener extends Player.DefaultEventListener implements TimeBar.OnScrubListener, View.OnClickListener {
        private ComponentListener() {
        }

        @Override // com.google.android.exoplayer2.ui.TimeBar.OnScrubListener
        public void onScrubStart(TimeBar timeBar, long position) {
            PlayerControlView.this.removeCallbacks(PlayerControlView.access$200(PlayerControlView.this));
            PlayerControlView.access$302(PlayerControlView.this, true);
        }

        @Override // com.google.android.exoplayer2.ui.TimeBar.OnScrubListener
        public void onScrubMove(TimeBar timeBar, long position) {
            if (PlayerControlView.access$400(PlayerControlView.this) != null) {
                PlayerControlView.access$400(PlayerControlView.this).setText(Util.getStringForTime(PlayerControlView.access$500(PlayerControlView.this), PlayerControlView.access$600(PlayerControlView.this), position));
            }
        }

        @Override // com.google.android.exoplayer2.ui.TimeBar.OnScrubListener
        public void onScrubStop(TimeBar timeBar, long position, boolean canceled) {
            PlayerControlView.access$302(PlayerControlView.this, false);
            if (!canceled && PlayerControlView.access$700(PlayerControlView.this) != null) {
                PlayerControlView.access$800(PlayerControlView.this, position);
            }
            PlayerControlView.access$900(PlayerControlView.this);
        }

        @Override // com.google.android.exoplayer2.Player.DefaultEventListener, com.google.android.exoplayer2.Player.EventListener
        public void onPlayerStateChanged(boolean playWhenReady, int playbackState) {
            PlayerControlView.access$1000(PlayerControlView.this);
            PlayerControlView.access$000(PlayerControlView.this);
        }

        @Override // com.google.android.exoplayer2.Player.DefaultEventListener, com.google.android.exoplayer2.Player.EventListener
        public void onRepeatModeChanged(int repeatMode) {
            PlayerControlView.access$1100(PlayerControlView.this);
            PlayerControlView.access$1200(PlayerControlView.this);
        }

        @Override // com.google.android.exoplayer2.Player.DefaultEventListener, com.google.android.exoplayer2.Player.EventListener
        public void onShuffleModeEnabledChanged(boolean shuffleModeEnabled) {
            PlayerControlView.access$1300(PlayerControlView.this);
            PlayerControlView.access$1200(PlayerControlView.this);
        }

        @Override // com.google.android.exoplayer2.Player.DefaultEventListener, com.google.android.exoplayer2.Player.EventListener
        public void onPositionDiscontinuity(int reason) {
            PlayerControlView.access$1200(PlayerControlView.this);
            PlayerControlView.access$000(PlayerControlView.this);
        }

        @Override // com.google.android.exoplayer2.Player.DefaultEventListener, com.google.android.exoplayer2.Player.EventListener
        public void onTimelineChanged(Timeline timeline, @Nullable Object manifest, int reason) {
            PlayerControlView.access$1200(PlayerControlView.this);
            PlayerControlView.access$1400(PlayerControlView.this);
            PlayerControlView.access$000(PlayerControlView.this);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PlayerControlView.access$700(PlayerControlView.this) != null) {
                if (PlayerControlView.access$1500(PlayerControlView.this) == view) {
                    PlayerControlView.access$1600(PlayerControlView.this);
                } else if (PlayerControlView.access$1700(PlayerControlView.this) == view) {
                    PlayerControlView.access$1800(PlayerControlView.this);
                } else if (PlayerControlView.access$1900(PlayerControlView.this) == view) {
                    PlayerControlView.access$2000(PlayerControlView.this);
                } else if (PlayerControlView.access$2100(PlayerControlView.this) == view) {
                    PlayerControlView.access$2200(PlayerControlView.this);
                } else if (PlayerControlView.access$2300(PlayerControlView.this) == view) {
                    if (PlayerControlView.access$700(PlayerControlView.this).getPlaybackState() == 1) {
                        if (PlayerControlView.access$2400(PlayerControlView.this) != null) {
                            PlayerControlView.access$2400(PlayerControlView.this).preparePlayback();
                        }
                    } else if (PlayerControlView.access$700(PlayerControlView.this).getPlaybackState() == 4) {
                        PlayerControlView.access$2500(PlayerControlView.this).dispatchSeekTo(PlayerControlView.access$700(PlayerControlView.this), PlayerControlView.access$700(PlayerControlView.this).getCurrentWindowIndex(), C.TIME_UNSET);
                    }
                    PlayerControlView.access$2500(PlayerControlView.this).dispatchSetPlayWhenReady(PlayerControlView.access$700(PlayerControlView.this), true);
                } else if (PlayerControlView.access$2600(PlayerControlView.this) == view) {
                    PlayerControlView.access$2500(PlayerControlView.this).dispatchSetPlayWhenReady(PlayerControlView.access$700(PlayerControlView.this), false);
                } else if (PlayerControlView.access$2700(PlayerControlView.this) == view) {
                    PlayerControlView.access$2500(PlayerControlView.this).dispatchSetRepeatMode(PlayerControlView.access$700(PlayerControlView.this), RepeatModeUtil.getNextRepeatMode(PlayerControlView.access$700(PlayerControlView.this).getRepeatMode(), PlayerControlView.access$2800(PlayerControlView.this)));
                } else if (PlayerControlView.access$2900(PlayerControlView.this) == view) {
                    PlayerControlView.access$2500(PlayerControlView.this).dispatchSetShuffleModeEnabled(PlayerControlView.access$700(PlayerControlView.this), PlayerControlView.access$700(PlayerControlView.this).getShuffleModeEnabled() ? false : true);
                }
            }
            PlayerControlView.access$900(PlayerControlView.this);
        }
    }
}
