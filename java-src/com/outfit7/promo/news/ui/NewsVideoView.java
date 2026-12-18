package com.outfit7.promo.news.ui;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.support.annotation.Nullable;
import android.support.constraint.ConstraintLayout;
import android.support.v7.widget.AppCompatImageView;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.ExoPlayerFactory;
import com.google.android.exoplayer2.LoadControl;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.RenderersFactory;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.extractor.DefaultExtractorsFactory;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.source.ExtractorMediaSource;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DefaultDataSourceFactory;
import com.google.android.exoplayer2.util.Util;
import com.outfit7.funnetworks.ui.obstructions.DisplayObstructionsHelper;
import com.outfit7.funnetworks.ui.obstructions.DisplayObstructionsInfo;
import com.outfit7.promo.news.OnNewsVideoController;
import com.outfit7.promo.news.R;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class NewsVideoView extends PlayerView {
    private static final String TAG = "NewsVideoViewNew";
    private static final String VIDEO_NEWS_GROUP = "NewsHelper.VideoNews";
    private static final String VIDEO_NEWS_SOUND_PREF = "soundPreference";
    private OnNewsVideoController onNewsVideoController;
    private SimpleExoPlayer player;
    private SharedPreferences prefs;
    private AppCompatImageView soundToggle;
    private boolean videoCompleted;
    private String videoUri;

    /* JADX WARN: Illegal instructions before constructor call */
    public NewsVideoView(Context context) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/outfit7/promo/news/ui/NewsVideoView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/outfit7/promo/news/ui/NewsVideoView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NewsVideoView(Context context, AttributeSet attrs) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/outfit7/promo/news/ui/NewsVideoView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/outfit7/promo/news/ui/NewsVideoView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NewsVideoView(Context context, AttributeSet attrs, int defStyleAttr) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/outfit7/promo/news/ui/NewsVideoView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, defStyleAttr, startTimeStats);
        startTimeStats.stopMeasure("Lcom/outfit7/promo/news/ui/NewsVideoView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    static /* synthetic */ OnNewsVideoController access$000(NewsVideoView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/outfit7/promo/news/ui/NewsVideoView;->access$000(Lcom/outfit7/promo/news/ui/NewsVideoView;)Lcom/outfit7/promo/news/OnNewsVideoController;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/outfit7/promo/news/ui/NewsVideoView;->access$000(Lcom/outfit7/promo/news/ui/NewsVideoView;)Lcom/outfit7/promo/news/OnNewsVideoController;");
        OnNewsVideoController onNewsVideoController = x0.onNewsVideoController;
        startTimeStats.stopMeasure("Lcom/outfit7/promo/news/ui/NewsVideoView;->access$000(Lcom/outfit7/promo/news/ui/NewsVideoView;)Lcom/outfit7/promo/news/OnNewsVideoController;");
        return onNewsVideoController;
    }

    static /* synthetic */ boolean access$102(NewsVideoView x0, boolean x1) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/outfit7/promo/news/ui/NewsVideoView;->access$102(Lcom/outfit7/promo/news/ui/NewsVideoView;Z)Z");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/outfit7/promo/news/ui/NewsVideoView;->access$102(Lcom/outfit7/promo/news/ui/NewsVideoView;Z)Z");
        boolean z = x0.videoCompleted = x1;
        startTimeStats.stopMeasure("Lcom/outfit7/promo/news/ui/NewsVideoView;->access$102(Lcom/outfit7/promo/news/ui/NewsVideoView;Z)Z");
        return z;
    }

    static /* synthetic */ void access$200(NewsVideoView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/outfit7/promo/news/ui/NewsVideoView;->access$200(Lcom/outfit7/promo/news/ui/NewsVideoView;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/outfit7/promo/news/ui/NewsVideoView;->access$200(Lcom/outfit7/promo/news/ui/NewsVideoView;)V");
            x0.toggleSoundVolume();
            startTimeStats.stopMeasure("Lcom/outfit7/promo/news/ui/NewsVideoView;->access$200(Lcom/outfit7/promo/news/ui/NewsVideoView;)V");
        }
    }

    private MediaSource buildMediaSource(Uri uri) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/outfit7/promo/news/ui/NewsVideoView;->buildMediaSource(Landroid/net/Uri;)Lcom/google/android/exoplayer2/source/MediaSource;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/outfit7/promo/news/ui/NewsVideoView;->buildMediaSource(Landroid/net/Uri;)Lcom/google/android/exoplayer2/source/MediaSource;");
        MediaSource mediaSourceSafedk_NewsVideoView_buildMediaSource_1b5e4da58a0995bbe58d394815ab5a26 = safedk_NewsVideoView_buildMediaSource_1b5e4da58a0995bbe58d394815ab5a26(uri);
        startTimeStats.stopMeasure("Lcom/outfit7/promo/news/ui/NewsVideoView;->buildMediaSource(Landroid/net/Uri;)Lcom/google/android/exoplayer2/source/MediaSource;");
        return mediaSourceSafedk_NewsVideoView_buildMediaSource_1b5e4da58a0995bbe58d394815ab5a26;
    }

    private void handleObstructions() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/outfit7/promo/news/ui/NewsVideoView;->handleObstructions()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/outfit7/promo/news/ui/NewsVideoView;->handleObstructions()V");
            safedk_NewsVideoView_handleObstructions_7458c2fd7d1ef03a38145acb6583aed5();
            startTimeStats.stopMeasure("Lcom/outfit7/promo/news/ui/NewsVideoView;->handleObstructions()V");
        }
    }

    private void initializePlayer() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/outfit7/promo/news/ui/NewsVideoView;->initializePlayer()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/outfit7/promo/news/ui/NewsVideoView;->initializePlayer()V");
            safedk_NewsVideoView_initializePlayer_40f3cba1969d0df6c9abbdfc85bf8ff0();
            startTimeStats.stopMeasure("Lcom/outfit7/promo/news/ui/NewsVideoView;->initializePlayer()V");
        }
    }

    public static DefaultDataSourceFactory safedk_DefaultDataSourceFactory_init_1a5455dbf7b4bfda7d9fb7a648dc5285(Context p0, String p1) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/google/android/exoplayer2/upstream/DefaultDataSourceFactory;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/upstream/DefaultDataSourceFactory;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
        DefaultDataSourceFactory defaultDataSourceFactory = new DefaultDataSourceFactory(p0, p1);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/upstream/DefaultDataSourceFactory;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
        return defaultDataSourceFactory;
    }

    public static DefaultExtractorsFactory safedk_DefaultExtractorsFactory_init_fb7768243ed022ad73f98848e28a8eaf() {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/google/android/exoplayer2/extractor/DefaultExtractorsFactory;-><init>()V");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/extractor/DefaultExtractorsFactory;-><init>()V");
        DefaultExtractorsFactory defaultExtractorsFactory = new DefaultExtractorsFactory();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/extractor/DefaultExtractorsFactory;-><init>()V");
        return defaultExtractorsFactory;
    }

    public static DefaultLoadControl safedk_DefaultLoadControl_init_da21bf9cd8ca30d3501984d667eb3ec1() {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/google/android/exoplayer2/DefaultLoadControl;-><init>()V");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/DefaultLoadControl;-><init>()V");
        DefaultLoadControl defaultLoadControl = new DefaultLoadControl();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/DefaultLoadControl;-><init>()V");
        return defaultLoadControl;
    }

    public static DefaultRenderersFactory safedk_DefaultRenderersFactory_init_fde5476d17dee22daae2525eb19d1ec4(Context p0) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/google/android/exoplayer2/DefaultRenderersFactory;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/DefaultRenderersFactory;-><init>(Landroid/content/Context;)V");
        DefaultRenderersFactory defaultRenderersFactory = new DefaultRenderersFactory(p0);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/DefaultRenderersFactory;-><init>(Landroid/content/Context;)V");
        return defaultRenderersFactory;
    }

    public static DefaultTrackSelector safedk_DefaultTrackSelector_init_dff7bcd71dc1f70aa7c5ea74f2e28d75() {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector;-><init>()V");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector;-><init>()V");
        DefaultTrackSelector defaultTrackSelector = new DefaultTrackSelector();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector;-><init>()V");
        return defaultTrackSelector;
    }

    public static SimpleExoPlayer safedk_ExoPlayerFactory_newSimpleInstance_0f1cde27875d966a8aa4911a0ffd6768(RenderersFactory p0, TrackSelector p1, LoadControl p2) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/google/android/exoplayer2/ExoPlayerFactory;->newSimpleInstance(Lcom/google/android/exoplayer2/RenderersFactory;Lcom/google/android/exoplayer2/trackselection/TrackSelector;Lcom/google/android/exoplayer2/LoadControl;)Lcom/google/android/exoplayer2/SimpleExoPlayer;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ExoPlayerFactory;->newSimpleInstance(Lcom/google/android/exoplayer2/RenderersFactory;Lcom/google/android/exoplayer2/trackselection/TrackSelector;Lcom/google/android/exoplayer2/LoadControl;)Lcom/google/android/exoplayer2/SimpleExoPlayer;");
        SimpleExoPlayer simpleExoPlayerNewSimpleInstance = ExoPlayerFactory.newSimpleInstance(p0, p1, p2);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ExoPlayerFactory;->newSimpleInstance(Lcom/google/android/exoplayer2/RenderersFactory;Lcom/google/android/exoplayer2/trackselection/TrackSelector;Lcom/google/android/exoplayer2/LoadControl;)Lcom/google/android/exoplayer2/SimpleExoPlayer;");
        return simpleExoPlayerNewSimpleInstance;
    }

    public static ExtractorMediaSource safedk_ExtractorMediaSource$Factory_createMediaSource_e8f0bcbca5e785e24374a1b620aceaaf(ExtractorMediaSource.Factory p0, Uri p1) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/google/android/exoplayer2/source/ExtractorMediaSource$Factory;->createMediaSource(Landroid/net/Uri;)Lcom/google/android/exoplayer2/source/ExtractorMediaSource;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return (ExtractorMediaSource) DexBridge.generateEmptyObject("Lcom/google/android/exoplayer2/source/ExtractorMediaSource;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/source/ExtractorMediaSource$Factory;->createMediaSource(Landroid/net/Uri;)Lcom/google/android/exoplayer2/source/ExtractorMediaSource;");
        ExtractorMediaSource extractorMediaSourceCreateMediaSource = p0.createMediaSource(p1);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/source/ExtractorMediaSource$Factory;->createMediaSource(Landroid/net/Uri;)Lcom/google/android/exoplayer2/source/ExtractorMediaSource;");
        return extractorMediaSourceCreateMediaSource;
    }

    public static ExtractorMediaSource.Factory safedk_ExtractorMediaSource$Factory_init_daa5c3c861e8cc0c1f1e52876e9eda74(DataSource.Factory p0) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/google/android/exoplayer2/source/ExtractorMediaSource$Factory;-><init>(Lcom/google/android/exoplayer2/upstream/DataSource$Factory;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/source/ExtractorMediaSource$Factory;-><init>(Lcom/google/android/exoplayer2/upstream/DataSource$Factory;)V");
        ExtractorMediaSource.Factory factory = new ExtractorMediaSource.Factory(p0);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/source/ExtractorMediaSource$Factory;-><init>(Lcom/google/android/exoplayer2/upstream/DataSource$Factory;)V");
        return factory;
    }

    public static ExtractorMediaSource.Factory safedk_ExtractorMediaSource$Factory_setExtractorsFactory_c67e2472ef74771136e4607cca7b1c8e(ExtractorMediaSource.Factory p0, ExtractorsFactory p1) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/google/android/exoplayer2/source/ExtractorMediaSource$Factory;->setExtractorsFactory(Lcom/google/android/exoplayer2/extractor/ExtractorsFactory;)Lcom/google/android/exoplayer2/source/ExtractorMediaSource$Factory;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/source/ExtractorMediaSource$Factory;->setExtractorsFactory(Lcom/google/android/exoplayer2/extractor/ExtractorsFactory;)Lcom/google/android/exoplayer2/source/ExtractorMediaSource$Factory;");
        ExtractorMediaSource.Factory extractorsFactory = p0.setExtractorsFactory(p1);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/source/ExtractorMediaSource$Factory;->setExtractorsFactory(Lcom/google/android/exoplayer2/extractor/ExtractorsFactory;)Lcom/google/android/exoplayer2/source/ExtractorMediaSource$Factory;");
        return extractorsFactory;
    }

    public static void safedk_SimpleExoPlayer_addListener_26a21635c089ff47c311dba779e49ee6(SimpleExoPlayer p0, Player.EventListener p1) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/google/android/exoplayer2/SimpleExoPlayer;->addListener(Lcom/google/android/exoplayer2/Player$EventListener;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/SimpleExoPlayer;->addListener(Lcom/google/android/exoplayer2/Player$EventListener;)V");
            p0.addListener(p1);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/SimpleExoPlayer;->addListener(Lcom/google/android/exoplayer2/Player$EventListener;)V");
        }
    }

    public static long safedk_SimpleExoPlayer_getCurrentPosition_b7e44e2e4f12c0b72ada2c9beb02b8ae(SimpleExoPlayer p0) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/google/android/exoplayer2/SimpleExoPlayer;->getCurrentPosition()J");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/SimpleExoPlayer;->getCurrentPosition()J");
        long currentPosition = p0.getCurrentPosition();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/SimpleExoPlayer;->getCurrentPosition()J");
        return currentPosition;
    }

    public static long safedk_SimpleExoPlayer_getDuration_e099cb886720ac1bc9cca5bea3ccb607(SimpleExoPlayer p0) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/google/android/exoplayer2/SimpleExoPlayer;->getDuration()J");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/SimpleExoPlayer;->getDuration()J");
        long duration = p0.getDuration();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/SimpleExoPlayer;->getDuration()J");
        return duration;
    }

    public static void safedk_SimpleExoPlayer_prepare_ed4360c854f5df2e84c035783d8bef89(SimpleExoPlayer p0, MediaSource p1, boolean p2, boolean p3) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/google/android/exoplayer2/SimpleExoPlayer;->prepare(Lcom/google/android/exoplayer2/source/MediaSource;ZZ)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/SimpleExoPlayer;->prepare(Lcom/google/android/exoplayer2/source/MediaSource;ZZ)V");
            p0.prepare(p1, p2, p3);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/SimpleExoPlayer;->prepare(Lcom/google/android/exoplayer2/source/MediaSource;ZZ)V");
        }
    }

    public static void safedk_SimpleExoPlayer_release_31f828c108e194faf9352d1faaf0c2f4(SimpleExoPlayer p0) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/google/android/exoplayer2/SimpleExoPlayer;->release()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/SimpleExoPlayer;->release()V");
            p0.release();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/SimpleExoPlayer;->release()V");
        }
    }

    public static void safedk_SimpleExoPlayer_setPlayWhenReady_698be7f7722ad6d4b9e9630987ca2f81(SimpleExoPlayer p0, boolean p1) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/google/android/exoplayer2/SimpleExoPlayer;->setPlayWhenReady(Z)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/SimpleExoPlayer;->setPlayWhenReady(Z)V");
            p0.setPlayWhenReady(p1);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/SimpleExoPlayer;->setPlayWhenReady(Z)V");
        }
    }

    public static void safedk_SimpleExoPlayer_setVolume_d30ec9e2539929626e32e79e850b7fdd(SimpleExoPlayer p0, float p1) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/google/android/exoplayer2/SimpleExoPlayer;->setVolume(F)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/SimpleExoPlayer;->setVolume(F)V");
            p0.setVolume(p1);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/SimpleExoPlayer;->setVolume(F)V");
        }
    }

    public static void safedk_SimpleExoPlayer_stop_8f2504ff9a5165bdd6e9f28507e15880(SimpleExoPlayer p0) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/google/android/exoplayer2/SimpleExoPlayer;->stop()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/SimpleExoPlayer;->stop()V");
            p0.stop();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/SimpleExoPlayer;->stop()V");
        }
    }

    public static String safedk_Util_getUserAgent_157c7c91b8b6684eff616c05e8708cb5(Context p0, String p1) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/google/android/exoplayer2/util/Util;->getUserAgent(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/util/Util;->getUserAgent(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;");
        String userAgent = Util.getUserAgent(p0, p1);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/util/Util;->getUserAgent(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;");
        return userAgent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toggleSoundVolume() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/outfit7/promo/news/ui/NewsVideoView;->toggleSoundVolume()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/outfit7/promo/news/ui/NewsVideoView;->toggleSoundVolume()V");
            safedk_NewsVideoView_toggleSoundVolume_6a25bf7608fddd591c237e4c7a9f02f9();
            startTimeStats.stopMeasure("Lcom/outfit7/promo/news/ui/NewsVideoView;->toggleSoundVolume()V");
        }
    }

    public float getPlayerCompleteRate() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/outfit7/promo/news/ui/NewsVideoView;->getPlayerCompleteRate()F");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/outfit7/promo/news/ui/NewsVideoView;->getPlayerCompleteRate()F");
        float fSafedk_NewsVideoView_getPlayerCompleteRate_70ac704b34cc0893c63b54c263c15a13 = safedk_NewsVideoView_getPlayerCompleteRate_70ac704b34cc0893c63b54c263c15a13();
        startTimeStats.stopMeasure("Lcom/outfit7/promo/news/ui/NewsVideoView;->getPlayerCompleteRate()F");
        return fSafedk_NewsVideoView_getPlayerCompleteRate_70ac704b34cc0893c63b54c263c15a13;
    }

    @Override // com.google.android.exoplayer2.ui.PlayerView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void releasePlayer() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/outfit7/promo/news/ui/NewsVideoView;->releasePlayer()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/outfit7/promo/news/ui/NewsVideoView;->releasePlayer()V");
            safedk_NewsVideoView_releasePlayer_899050ff350364fd2c8da6364e15f3e5();
            startTimeStats.stopMeasure("Lcom/outfit7/promo/news/ui/NewsVideoView;->releasePlayer()V");
        }
    }

    public void setPlayWhenReady(boolean autoPlay) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/outfit7/promo/news/ui/NewsVideoView;->setPlayWhenReady(Z)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/outfit7/promo/news/ui/NewsVideoView;->setPlayWhenReady(Z)V");
            safedk_NewsVideoView_setPlayWhenReady_12857ffef09010d23dd3015e3360cf6f(autoPlay);
            startTimeStats.stopMeasure("Lcom/outfit7/promo/news/ui/NewsVideoView;->setPlayWhenReady(Z)V");
        }
    }

    public void start(String videoUrl, OnNewsVideoController onNewsVideoController) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/outfit7/promo/news/ui/NewsVideoView;->start(Ljava/lang/String;Lcom/outfit7/promo/news/OnNewsVideoController;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/outfit7/promo/news/ui/NewsVideoView;->start(Ljava/lang/String;Lcom/outfit7/promo/news/OnNewsVideoController;)V");
            safedk_NewsVideoView_start_a3fa4440ad45e5aee7bee6d006b4166f(videoUrl, onNewsVideoController);
            startTimeStats.stopMeasure("Lcom/outfit7/promo/news/ui/NewsVideoView;->start(Ljava/lang/String;Lcom/outfit7/promo/news/OnNewsVideoController;)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NewsVideoView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/outfit7/promo/news/ui/NewsVideoView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/outfit7/promo/news/ui/NewsVideoView;-><init>(Landroid/content/Context;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NewsVideoView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/outfit7/promo/news/ui/NewsVideoView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/outfit7/promo/news/ui/NewsVideoView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            super(p1, p2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NewsVideoView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/outfit7/promo/news/ui/NewsVideoView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/outfit7/promo/news/ui/NewsVideoView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            super(p1, p2, p3);
        }
    }

    public void safedk_NewsVideoView_start_a3fa4440ad45e5aee7bee6d006b4166f(String p0, OnNewsVideoController p1) {
        this.videoUri = p0;
        this.onNewsVideoController = p1;
        initializePlayer();
    }

    private void safedk_NewsVideoView_initializePlayer_40f3cba1969d0df6c9abbdfc85bf8ff0() {
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Initializing video view player");
        this.prefs = getContext().getSharedPreferences(VIDEO_NEWS_GROUP, 0);
        setKeepContentOnPlayerReset(true);
        this.soundToggle = (AppCompatImageView) findViewById(R.id.news_image_sound);
        this.player = safedk_ExoPlayerFactory_newSimpleInstance_0f1cde27875d966a8aa4911a0ffd6768(safedk_DefaultRenderersFactory_init_fde5476d17dee22daae2525eb19d1ec4(getContext()), safedk_DefaultTrackSelector_init_dff7bcd71dc1f70aa7c5ea74f2e28d75(), safedk_DefaultLoadControl_init_da21bf9cd8ca30d3501984d667eb3ec1());
        if (this.prefs.getBoolean(VIDEO_NEWS_SOUND_PREF, true)) {
            this.soundToggle.setImageResource(R.drawable.news_sound_on);
        } else {
            this.soundToggle.setImageResource(R.drawable.news_sound_off);
            safedk_SimpleExoPlayer_setVolume_d30ec9e2539929626e32e79e850b7fdd(this.player, 0.0f);
        }
        safedk_SimpleExoPlayer_addListener_26a21635c089ff47c311dba779e49ee6(this.player, new Player.EventListener() { // from class: com.outfit7.promo.news.ui.NewsVideoView.1
            public static OnNewsVideoController safedk_NewsVideoView_access$000_c183e86c282e96de2cf9aa4b6198afda(NewsVideoView p0) {
                Logger.d("ExoPlayer|SafeDK: Call> Lcom/outfit7/promo/news/ui/NewsVideoView;->access$000(Lcom/outfit7/promo/news/ui/NewsVideoView;)Lcom/outfit7/promo/news/OnNewsVideoController;");
                if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/outfit7/promo/news/ui/NewsVideoView;->access$000(Lcom/outfit7/promo/news/ui/NewsVideoView;)Lcom/outfit7/promo/news/OnNewsVideoController;");
                OnNewsVideoController onNewsVideoControllerAccess$000 = NewsVideoView.access$000(p0);
                startTimeStats.stopMeasure("Lcom/outfit7/promo/news/ui/NewsVideoView;->access$000(Lcom/outfit7/promo/news/ui/NewsVideoView;)Lcom/outfit7/promo/news/OnNewsVideoController;");
                return onNewsVideoControllerAccess$000;
            }

            public static boolean safedk_NewsVideoView_access$102_07f18128514bd9081faf89f17c180bae(NewsVideoView p0, boolean p1) {
                Logger.d("ExoPlayer|SafeDK: Call> Lcom/outfit7/promo/news/ui/NewsVideoView;->access$102(Lcom/outfit7/promo/news/ui/NewsVideoView;Z)Z");
                if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
                    return false;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/outfit7/promo/news/ui/NewsVideoView;->access$102(Lcom/outfit7/promo/news/ui/NewsVideoView;Z)Z");
                boolean zAccess$102 = NewsVideoView.access$102(p0, p1);
                startTimeStats.stopMeasure("Lcom/outfit7/promo/news/ui/NewsVideoView;->access$102(Lcom/outfit7/promo/news/ui/NewsVideoView;Z)Z");
                return zAccess$102;
            }

            public static float safedk_NewsVideoView_getPlayerCompleteRate_70ac704b34cc0893c63b54c263c15a13(NewsVideoView p0) {
                Logger.d("ExoPlayer|SafeDK: Call> Lcom/outfit7/promo/news/ui/NewsVideoView;->getPlayerCompleteRate()F");
                if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
                    return 0.0f;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/outfit7/promo/news/ui/NewsVideoView;->getPlayerCompleteRate()F");
                float playerCompleteRate = p0.getPlayerCompleteRate();
                startTimeStats.stopMeasure("Lcom/outfit7/promo/news/ui/NewsVideoView;->getPlayerCompleteRate()F");
                return playerCompleteRate;
            }

            public static void safedk_NewsVideoView_releasePlayer_899050ff350364fd2c8da6364e15f3e5(NewsVideoView p0) {
                Logger.d("ExoPlayer|SafeDK: Call> Lcom/outfit7/promo/news/ui/NewsVideoView;->releasePlayer()V");
                if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/outfit7/promo/news/ui/NewsVideoView;->releasePlayer()V");
                    p0.releasePlayer();
                    startTimeStats.stopMeasure("Lcom/outfit7/promo/news/ui/NewsVideoView;->releasePlayer()V");
                }
            }

            @Override // com.google.android.exoplayer2.Player.EventListener
            public void onTimelineChanged(Timeline timeline, @Nullable Object manifest, int reason) {
            }

            @Override // com.google.android.exoplayer2.Player.EventListener
            public void onTracksChanged(TrackGroupArray trackGroups, TrackSelectionArray trackSelections) {
            }

            @Override // com.google.android.exoplayer2.Player.EventListener
            public void onLoadingChanged(boolean isLoading) {
            }

            @Override // com.google.android.exoplayer2.Player.EventListener
            public void onPlayerStateChanged(boolean playWhenReady, int playbackState) {
                if (playWhenReady && playbackState == 3) {
                    if (safedk_NewsVideoView_getPlayerCompleteRate_70ac704b34cc0893c63b54c263c15a13(NewsVideoView.this) == 0.0f) {
                        safedk_NewsVideoView_access$000_c183e86c282e96de2cf9aa4b6198afda(NewsVideoView.this).onVideoStarted();
                    }
                } else if (playbackState == 4) {
                    safedk_NewsVideoView_access$000_c183e86c282e96de2cf9aa4b6198afda(NewsVideoView.this).onVideoCompleted(safedk_NewsVideoView_getPlayerCompleteRate_70ac704b34cc0893c63b54c263c15a13(NewsVideoView.this));
                    safedk_NewsVideoView_access$102_07f18128514bd9081faf89f17c180bae(NewsVideoView.this, true);
                    safedk_NewsVideoView_releasePlayer_899050ff350364fd2c8da6364e15f3e5(NewsVideoView.this);
                }
            }

            @Override // com.google.android.exoplayer2.Player.EventListener
            public void onRepeatModeChanged(int repeatMode) {
            }

            @Override // com.google.android.exoplayer2.Player.EventListener
            public void onShuffleModeEnabledChanged(boolean shuffleModeEnabled) {
            }

            @Override // com.google.android.exoplayer2.Player.EventListener
            public void onPlayerError(ExoPlaybackException error) {
            }

            @Override // com.google.android.exoplayer2.Player.EventListener
            public void onPositionDiscontinuity(int reason) {
            }

            @Override // com.google.android.exoplayer2.Player.EventListener
            public void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
            }

            @Override // com.google.android.exoplayer2.Player.EventListener
            public void onSeekProcessed() {
            }
        });
        this.soundToggle.setOnClickListener(new View.OnClickListener() { // from class: com.outfit7.promo.news.ui.NewsVideoView.2
            public static void safedk_NewsVideoView_access$200_09b806d14e4511393e6f79d905df139b(NewsVideoView p0) {
                Logger.d("ExoPlayer|SafeDK: Call> Lcom/outfit7/promo/news/ui/NewsVideoView;->access$200(Lcom/outfit7/promo/news/ui/NewsVideoView;)V");
                if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/outfit7/promo/news/ui/NewsVideoView;->access$200(Lcom/outfit7/promo/news/ui/NewsVideoView;)V");
                    NewsVideoView.access$200(p0);
                    startTimeStats.stopMeasure("Lcom/outfit7/promo/news/ui/NewsVideoView;->access$200(Lcom/outfit7/promo/news/ui/NewsVideoView;)V");
                }
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                safedk_NewsVideoView_access$200_09b806d14e4511393e6f79d905df139b(NewsVideoView.this);
            }
        });
        setPlayer(this.player);
        setControllerShowTimeoutMs(0);
        handleObstructions();
        MediaSource mediaSource = buildMediaSource(Uri.parse(this.videoUri));
        safedk_SimpleExoPlayer_prepare_ed4360c854f5df2e84c035783d8bef89(this.player, mediaSource, true, true);
    }

    private MediaSource safedk_NewsVideoView_buildMediaSource_1b5e4da58a0995bbe58d394815ab5a26(Uri p0) {
        return safedk_ExtractorMediaSource$Factory_createMediaSource_e8f0bcbca5e785e24374a1b620aceaaf(safedk_ExtractorMediaSource$Factory_setExtractorsFactory_c67e2472ef74771136e4607cca7b1c8e(safedk_ExtractorMediaSource$Factory_init_daa5c3c861e8cc0c1f1e52876e9eda74(safedk_DefaultDataSourceFactory_init_1a5455dbf7b4bfda7d9fb7a648dc5285(getContext(), safedk_Util_getUserAgent_157c7c91b8b6684eff616c05e8708cb5(getContext(), "videoNewsPlayer"))), safedk_DefaultExtractorsFactory_init_fb7768243ed022ad73f98848e28a8eaf()), p0);
    }

    private void safedk_NewsVideoView_handleObstructions_7458c2fd7d1ef03a38145acb6583aed5() {
        DisplayObstructionsInfo displayObstructionsInfo = DisplayObstructionsHelper.getDisplayObstructionsInfo();
        if (displayObstructionsInfo != null && displayObstructionsInfo.hasObstructions()) {
            int topOffset = DisplayObstructionsHelper.getSafeAreaTop();
            ConstraintLayout.LayoutParams lp = (ConstraintLayout.LayoutParams) this.soundToggle.getLayoutParams();
            lp.setMargins(lp.leftMargin, topOffset, lp.rightMargin, lp.bottomMargin);
            this.soundToggle.setLayoutParams(lp);
        }
    }

    private void safedk_NewsVideoView_toggleSoundVolume_6a25bf7608fddd591c237e4c7a9f02f9() {
        SharedPreferences prefs = getContext().getSharedPreferences(VIDEO_NEWS_GROUP, 0);
        boolean soundPreference = prefs.getBoolean(VIDEO_NEWS_SOUND_PREF, true);
        if (this.player != null) {
            if (soundPreference) {
                safedk_SimpleExoPlayer_setVolume_d30ec9e2539929626e32e79e850b7fdd(this.player, 0.0f);
                prefs.edit().putBoolean(VIDEO_NEWS_SOUND_PREF, false).apply();
                this.soundToggle.setImageResource(R.drawable.news_sound_off);
            } else {
                safedk_SimpleExoPlayer_setVolume_d30ec9e2539929626e32e79e850b7fdd(this.player, 0.8f);
                prefs.edit().putBoolean(VIDEO_NEWS_SOUND_PREF, true).apply();
                this.soundToggle.setImageResource(R.drawable.news_sound_on);
            }
        }
    }

    public float safedk_NewsVideoView_getPlayerCompleteRate_70ac704b34cc0893c63b54c263c15a13() {
        if (this.player == null) {
            return !this.videoCompleted ? 0.0f : 100.0f;
        }
        long duration = safedk_SimpleExoPlayer_getDuration_e099cb886720ac1bc9cca5bea3ccb607(this.player);
        long position = safedk_SimpleExoPlayer_getCurrentPosition_b7e44e2e4f12c0b72ada2c9beb02b8ae(this.player);
        return 100.0f * ((1.0f * position) / duration);
    }

    public void safedk_NewsVideoView_releasePlayer_899050ff350364fd2c8da6364e15f3e5() {
        if (this.player != null) {
            safedk_SimpleExoPlayer_stop_8f2504ff9a5165bdd6e9f28507e15880(this.player);
            safedk_SimpleExoPlayer_release_31f828c108e194faf9352d1faaf0c2f4(this.player);
            this.player = null;
        }
    }

    public void safedk_NewsVideoView_setPlayWhenReady_12857ffef09010d23dd3015e3360cf6f(boolean p0) {
        if (this.player != null) {
            safedk_SimpleExoPlayer_setPlayWhenReady_698be7f7722ad6d4b9e9630987ca2f81(this.player, p0);
        }
    }
}
