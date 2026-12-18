package com.facebook.ads.internal.view.i.d;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.MediaController;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.ExoPlayerFactory;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.LoadControl;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.extractor.DefaultExtractorsFactory;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.source.ExtractorMediaSource;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DefaultBandwidthMeter;
import com.google.android.exoplayer2.upstream.DefaultDataSourceFactory;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Util;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(14)
public class a extends TextureView implements TextureView.SurfaceTextureListener, c, ExoPlayer.EventListener, SimpleExoPlayer.VideoListener {
    private static final String a = null;
    private Uri b;

    @Nullable
    private String c;
    private e d;
    private Surface e;

    @Nullable
    private SimpleExoPlayer f;
    private MediaController g;
    private d h;
    private d i;
    private d j;
    private boolean k;
    private View l;
    private boolean m;
    private boolean n;
    private long o;
    private long p;
    private long q;
    private int r;
    private int s;
    private float t;
    private int u;
    private boolean v;
    private boolean w;
    private com.facebook.ads.internal.view.i.a.a x;
    private boolean y;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;-><clinit>()V");
            safedk_a_clinit_4b902b926af68b956582b38856749f37();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Context context, AttributeSet attributeSet) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Context context, AttributeSet attributeSet, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @TargetApi(21)
    public a(Context context, AttributeSet attributeSet, int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, i2, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private a(Context p1, AttributeSet p2, int p3, int p4, StartTimeStats p5) {
        super(p1, p2, p3, p4);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/d/a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V")) {
            return;
        }
        super(p1, p2, p3, p4);
        this.h = d.a;
        this.i = d.a;
        this.j = d.a;
        this.k = false;
        this.m = false;
        this.n = false;
        this.t = 1.0f;
        this.u = -1;
        this.v = false;
        this.w = false;
        this.x = com.facebook.ads.internal.view.i.a.a.a;
        this.y = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private a(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/d/a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.h = d.a;
        this.i = d.a;
        this.j = d.a;
        this.k = false;
        this.m = false;
        this.n = false;
        this.t = 1.0f;
        this.u = -1;
        this.v = false;
        this.w = false;
        this.x = com.facebook.ads.internal.view.i.a.a.a;
        this.y = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private a(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/d/a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.h = d.a;
        this.i = d.a;
        this.j = d.a;
        this.k = false;
        this.m = false;
        this.n = false;
        this.t = 1.0f;
        this.u = -1;
        this.v = false;
        this.w = false;
        this.x = com.facebook.ads.internal.view.i.a.a.a;
        this.y = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private a(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/d/a;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.h = d.a;
        this.i = d.a;
        this.j = d.a;
        this.k = false;
        this.m = false;
        this.n = false;
        this.t = 1.0f;
        this.u = -1;
        this.v = false;
        this.w = false;
        this.x = com.facebook.ads.internal.view.i.a.a.a;
        this.y = false;
    }

    static /* synthetic */ SimpleExoPlayer a(a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->a(Lcom/facebook/ads/internal/view/i/d/a;)Lcom/google/android/exoplayer2/SimpleExoPlayer;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->a(Lcom/facebook/ads/internal/view/i/d/a;)Lcom/google/android/exoplayer2/SimpleExoPlayer;");
        SimpleExoPlayer simpleExoPlayerSafedk_a_a_b7230d45cc7f78aeae073fec548673a7 = safedk_a_a_b7230d45cc7f78aeae073fec548673a7(aVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->a(Lcom/facebook/ads/internal/view/i/d/a;)Lcom/google/android/exoplayer2/SimpleExoPlayer;");
        return simpleExoPlayerSafedk_a_a_b7230d45cc7f78aeae073fec548673a7;
    }

    static /* synthetic */ MediaController b(a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->b(Lcom/facebook/ads/internal/view/i/d/a;)Landroid/widget/MediaController;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return new MediaController(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->b(Lcom/facebook/ads/internal/view/i/d/a;)Landroid/widget/MediaController;");
        MediaController mediaControllerSafedk_a_b_1fc39026e2f58cd3d20b7c448266c53d = safedk_a_b_1fc39026e2f58cd3d20b7c448266c53d(aVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->b(Lcom/facebook/ads/internal/view/i/d/a;)Landroid/widget/MediaController;");
        return mediaControllerSafedk_a_b_1fc39026e2f58cd3d20b7c448266c53d;
    }

    private void f() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->f()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->f()V");
            safedk_a_f_f3e36c094949c310608d92ef15560a19();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->f()V");
        }
    }

    public static AdaptiveTrackSelection.Factory safedk_AdaptiveTrackSelection$Factory_init_97e65f80c0b93be872f8ac1849a54b75(BandwidthMeter p0) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/google/android/exoplayer2/trackselection/AdaptiveTrackSelection$Factory;-><init>(Lcom/google/android/exoplayer2/upstream/BandwidthMeter;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/trackselection/AdaptiveTrackSelection$Factory;-><init>(Lcom/google/android/exoplayer2/upstream/BandwidthMeter;)V");
        AdaptiveTrackSelection.Factory factory = new AdaptiveTrackSelection.Factory(p0);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/trackselection/AdaptiveTrackSelection$Factory;-><init>(Lcom/google/android/exoplayer2/upstream/BandwidthMeter;)V");
        return factory;
    }

    public static DefaultBandwidthMeter safedk_DefaultBandwidthMeter_init_ecbf0bab937fe5ad2d2ef4aec1450e19() {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/google/android/exoplayer2/upstream/DefaultBandwidthMeter;-><init>()V");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/upstream/DefaultBandwidthMeter;-><init>()V");
        DefaultBandwidthMeter defaultBandwidthMeter = new DefaultBandwidthMeter();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/upstream/DefaultBandwidthMeter;-><init>()V");
        return defaultBandwidthMeter;
    }

    public static DefaultDataSourceFactory safedk_DefaultDataSourceFactory_init_8961234a3e4f16f0d2f84afea4bc20bd(Context p0, String p1, TransferListener p2) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/google/android/exoplayer2/upstream/DefaultDataSourceFactory;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/google/android/exoplayer2/upstream/TransferListener;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/upstream/DefaultDataSourceFactory;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/google/android/exoplayer2/upstream/TransferListener;)V");
        DefaultDataSourceFactory defaultDataSourceFactory = new DefaultDataSourceFactory(p0, p1, (TransferListener<? super DataSource>) p2);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/upstream/DefaultDataSourceFactory;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/google/android/exoplayer2/upstream/TransferListener;)V");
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

    public static DefaultTrackSelector safedk_DefaultTrackSelector_init_62732cd7470b552352b80467862591cb(TrackSelection.Factory p0) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector;-><init>(Lcom/google/android/exoplayer2/trackselection/TrackSelection$Factory;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector;-><init>(Lcom/google/android/exoplayer2/trackselection/TrackSelection$Factory;)V");
        DefaultTrackSelector defaultTrackSelector = new DefaultTrackSelector(p0);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector;-><init>(Lcom/google/android/exoplayer2/trackselection/TrackSelection$Factory;)V");
        return defaultTrackSelector;
    }

    public static SimpleExoPlayer safedk_ExoPlayerFactory_newSimpleInstance_4309617a45d9f772e9d1af0da3e72590(Context p0, TrackSelector p1, LoadControl p2) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/google/android/exoplayer2/ExoPlayerFactory;->newSimpleInstance(Landroid/content/Context;Lcom/google/android/exoplayer2/trackselection/TrackSelector;Lcom/google/android/exoplayer2/LoadControl;)Lcom/google/android/exoplayer2/SimpleExoPlayer;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ExoPlayerFactory;->newSimpleInstance(Landroid/content/Context;Lcom/google/android/exoplayer2/trackselection/TrackSelector;Lcom/google/android/exoplayer2/LoadControl;)Lcom/google/android/exoplayer2/SimpleExoPlayer;");
        SimpleExoPlayer simpleExoPlayerNewSimpleInstance = ExoPlayerFactory.newSimpleInstance(p0, p1, p2);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ExoPlayerFactory;->newSimpleInstance(Landroid/content/Context;Lcom/google/android/exoplayer2/trackselection/TrackSelector;Lcom/google/android/exoplayer2/LoadControl;)Lcom/google/android/exoplayer2/SimpleExoPlayer;");
        return simpleExoPlayerNewSimpleInstance;
    }

    public static ExtractorMediaSource safedk_ExtractorMediaSource_init_e370baef817d20fce6e479b1a509d6b4(Uri p0, DataSource.Factory p1, ExtractorsFactory p2, Handler p3, ExtractorMediaSource.EventListener p4) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/google/android/exoplayer2/source/ExtractorMediaSource;-><init>(Landroid/net/Uri;Lcom/google/android/exoplayer2/upstream/DataSource$Factory;Lcom/google/android/exoplayer2/extractor/ExtractorsFactory;Landroid/os/Handler;Lcom/google/android/exoplayer2/source/ExtractorMediaSource$EventListener;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/source/ExtractorMediaSource;-><init>(Landroid/net/Uri;Lcom/google/android/exoplayer2/upstream/DataSource$Factory;Lcom/google/android/exoplayer2/extractor/ExtractorsFactory;Landroid/os/Handler;Lcom/google/android/exoplayer2/source/ExtractorMediaSource$EventListener;)V");
        ExtractorMediaSource extractorMediaSource = new ExtractorMediaSource(p0, p1, p2, p3, p4);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/source/ExtractorMediaSource;-><init>(Landroid/net/Uri;Lcom/google/android/exoplayer2/upstream/DataSource$Factory;Lcom/google/android/exoplayer2/extractor/ExtractorsFactory;Landroid/os/Handler;Lcom/google/android/exoplayer2/source/ExtractorMediaSource$EventListener;)V");
        return extractorMediaSource;
    }

    public static void safedk_SimpleExoPlayer_addListener_322dc5f095b901d2d3cf31aa83b61a2b(SimpleExoPlayer p0, ExoPlayer.EventListener p1) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/google/android/exoplayer2/SimpleExoPlayer;->addListener(Lcom/google/android/exoplayer2/ExoPlayer$EventListener;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/SimpleExoPlayer;->addListener(Lcom/google/android/exoplayer2/ExoPlayer$EventListener;)V");
            p0.addListener(p1);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/SimpleExoPlayer;->addListener(Lcom/google/android/exoplayer2/ExoPlayer$EventListener;)V");
        }
    }

    public static Format safedk_SimpleExoPlayer_getAudioFormat_477d7499634c0dbf0deddde7aae593ea(SimpleExoPlayer p0) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/google/android/exoplayer2/SimpleExoPlayer;->getAudioFormat()Lcom/google/android/exoplayer2/Format;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/SimpleExoPlayer;->getAudioFormat()Lcom/google/android/exoplayer2/Format;");
        Format audioFormat = p0.getAudioFormat();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/SimpleExoPlayer;->getAudioFormat()Lcom/google/android/exoplayer2/Format;");
        return audioFormat;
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

    public static void safedk_SimpleExoPlayer_prepare_e80269276f640dd06cd0becc294fd503(SimpleExoPlayer p0, MediaSource p1) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/google/android/exoplayer2/SimpleExoPlayer;->prepare(Lcom/google/android/exoplayer2/source/MediaSource;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/SimpleExoPlayer;->prepare(Lcom/google/android/exoplayer2/source/MediaSource;)V");
            p0.prepare(p1);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/SimpleExoPlayer;->prepare(Lcom/google/android/exoplayer2/source/MediaSource;)V");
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

    public static void safedk_SimpleExoPlayer_seekToDefaultPosition_467875842d63770ffc91829acb6cb957(SimpleExoPlayer p0) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/google/android/exoplayer2/SimpleExoPlayer;->seekToDefaultPosition()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/SimpleExoPlayer;->seekToDefaultPosition()V");
            p0.seekToDefaultPosition();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/SimpleExoPlayer;->seekToDefaultPosition()V");
        }
    }

    public static void safedk_SimpleExoPlayer_seekTo_69cada84a8fae198fcc7105023acede1(SimpleExoPlayer p0, long p1) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/google/android/exoplayer2/SimpleExoPlayer;->seekTo(J)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/SimpleExoPlayer;->seekTo(J)V");
            p0.seekTo(p1);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/SimpleExoPlayer;->seekTo(J)V");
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

    public static void safedk_SimpleExoPlayer_setVideoListener_15f32962c9cc0da35437c47d0b2aaad4(SimpleExoPlayer p0, SimpleExoPlayer.VideoListener p1) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/google/android/exoplayer2/SimpleExoPlayer;->setVideoListener(Lcom/google/android/exoplayer2/SimpleExoPlayer$VideoListener;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/SimpleExoPlayer;->setVideoListener(Lcom/google/android/exoplayer2/SimpleExoPlayer$VideoListener;)V");
            p0.setVideoListener(p1);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/SimpleExoPlayer;->setVideoListener(Lcom/google/android/exoplayer2/SimpleExoPlayer$VideoListener;)V");
        }
    }

    public static void safedk_SimpleExoPlayer_setVideoSurface_35fe94d604225f25094ce28c9a5972df(SimpleExoPlayer p0, Surface p1) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/google/android/exoplayer2/SimpleExoPlayer;->setVideoSurface(Landroid/view/Surface;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/SimpleExoPlayer;->setVideoSurface(Landroid/view/Surface;)V");
            p0.setVideoSurface(p1);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/SimpleExoPlayer;->setVideoSurface(Landroid/view/Surface;)V");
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

    static SimpleExoPlayer safedk_a_a_b7230d45cc7f78aeae073fec548673a7(a p0) {
        return p0.f;
    }

    static MediaController safedk_a_b_1fc39026e2f58cd3d20b7c448266c53d(a p0) {
        return p0.g;
    }

    static void safedk_a_clinit_4b902b926af68b956582b38856749f37() {
        a = a.class.getSimpleName();
    }

    private void safedk_a_f_f3e36c094949c310608d92ef15560a19() {
        if (this.e != null) {
            this.e.release();
            this.e = null;
        }
        if (this.f != null) {
            safedk_SimpleExoPlayer_release_31f828c108e194faf9352d1faaf0c2f4(this.f);
            this.f = null;
        }
        this.g = null;
        this.m = false;
        setVideoState(d.a);
    }

    private void safedk_a_setVideoState_2715b515543daea40fbb6f8db512d8a8(d p0) {
        if (p0 != this.h) {
            this.h = p0;
            if (this.h == d.d) {
                this.m = true;
            }
            if (this.d != null) {
                this.d.a(p0);
            }
        }
    }

    private void setVideoState(d dVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->setVideoState(Lcom/facebook/ads/internal/view/i/d/d;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->setVideoState(Lcom/facebook/ads/internal/view/i/d/d;)V");
            safedk_a_setVideoState_2715b515543daea40fbb6f8db512d8a8(dVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->setVideoState(Lcom/facebook/ads/internal/view/i/d/d;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public void a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->a()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->a()V");
            safedk_a_a_271c4ff16e05f02930bfcc67a5d791f3();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->a()V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public void a(int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->a(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->a(I)V");
            safedk_a_a_19ca34ae921703814f8d590ed260fd2d(i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->a(I)V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public void a(com.facebook.ads.internal.view.i.a.a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->a(Lcom/facebook/ads/internal/view/i/a/a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->a(Lcom/facebook/ads/internal/view/i/a/a;)V");
            safedk_a_a_bea7d9171849aa2d887a05004a2722d2(aVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->a(Lcom/facebook/ads/internal/view/i/a/a;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public void a(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->a(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->a(Z)V");
            safedk_a_a_ef4f35ec05557f6d107f357a8d834274(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->a(Z)V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public void b() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->b()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->b()V");
            safedk_a_b_9a4a668b7e47e2ef469d1f4db7019288();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->b()V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public void c() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->c()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->c()V");
            safedk_a_c_f5df0ccb9948e13e5e3c0ad171aa04c0();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->c()V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public boolean d() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->d()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->d()Z");
        boolean zSafedk_a_d_fe6066ae49ffb2898f12c9685c829554 = safedk_a_d_fe6066ae49ffb2898f12c9685c829554();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->d()Z");
        return zSafedk_a_d_fe6066ae49ffb2898f12c9685c829554;
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public void e() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->e()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->e()V");
            safedk_a_e_d25bd46971f9ba8058687d0bc86555c3();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->e()V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public int getCurrentPosition() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->getCurrentPosition()I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->getCurrentPosition()I");
        int iSafedk_a_getCurrentPosition_0a047afb999876e91ac5982b012b6c0d = safedk_a_getCurrentPosition_0a047afb999876e91ac5982b012b6c0d();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->getCurrentPosition()I");
        return iSafedk_a_getCurrentPosition_0a047afb999876e91ac5982b012b6c0d;
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public int getDuration() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->getDuration()I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->getDuration()I");
        int iSafedk_a_getDuration_5fb3e9cafe7734ba679e2bc3ff5ff00c = safedk_a_getDuration_5fb3e9cafe7734ba679e2bc3ff5ff00c();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->getDuration()I");
        return iSafedk_a_getDuration_5fb3e9cafe7734ba679e2bc3ff5ff00c;
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public long getInitialBufferTime() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->getInitialBufferTime()J");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->getInitialBufferTime()J");
        long jSafedk_a_getInitialBufferTime_1f64dad564a6a8d8751544e99e51cb23 = safedk_a_getInitialBufferTime_1f64dad564a6a8d8751544e99e51cb23();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->getInitialBufferTime()J");
        return jSafedk_a_getInitialBufferTime_1f64dad564a6a8d8751544e99e51cb23;
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public com.facebook.ads.internal.view.i.a.a getStartReason() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->getStartReason()Lcom/facebook/ads/internal/view/i/a/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.i.a.a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/a/a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->getStartReason()Lcom/facebook/ads/internal/view/i/a/a;");
        com.facebook.ads.internal.view.i.a.a aVarSafedk_a_getStartReason_e4cca7236f9a82bbe232531fe67bc607 = safedk_a_getStartReason_e4cca7236f9a82bbe232531fe67bc607();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->getStartReason()Lcom/facebook/ads/internal/view/i/a/a;");
        return aVarSafedk_a_getStartReason_e4cca7236f9a82bbe232531fe67bc607;
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public d getState() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->getState()Lcom/facebook/ads/internal/view/i/d/d;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (d) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/d/d;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->getState()Lcom/facebook/ads/internal/view/i/d/d;");
        d dVarSafedk_a_getState_7459d811efcd266c1d030bb81c40e936 = safedk_a_getState_7459d811efcd266c1d030bb81c40e936();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->getState()Lcom/facebook/ads/internal/view/i/d/d;");
        return dVarSafedk_a_getState_7459d811efcd266c1d030bb81c40e936;
    }

    public d getTargetState() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->getTargetState()Lcom/facebook/ads/internal/view/i/d/d;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (d) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/d/d;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->getTargetState()Lcom/facebook/ads/internal/view/i/d/d;");
        d dVarSafedk_a_getTargetState_0df324b7c1269180ec2b612694253e35 = safedk_a_getTargetState_0df324b7c1269180ec2b612694253e35();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->getTargetState()Lcom/facebook/ads/internal/view/i/d/d;");
        return dVarSafedk_a_getTargetState_0df324b7c1269180ec2b612694253e35;
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public int getVideoHeight() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->getVideoHeight()I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->getVideoHeight()I");
        int iSafedk_a_getVideoHeight_05931975cc277fccc800d71b7a856780 = safedk_a_getVideoHeight_05931975cc277fccc800d71b7a856780();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->getVideoHeight()I");
        return iSafedk_a_getVideoHeight_05931975cc277fccc800d71b7a856780;
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public int getVideoWidth() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->getVideoWidth()I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->getVideoWidth()I");
        int iSafedk_a_getVideoWidth_89d50b37d4306c822385a74791bf91cb = safedk_a_getVideoWidth_89d50b37d4306c822385a74791bf91cb();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->getVideoWidth()I");
        return iSafedk_a_getVideoWidth_89d50b37d4306c822385a74791bf91cb;
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public View getView() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->getView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->getView()Landroid/view/View;");
        View viewSafedk_a_getView_8f7a5bc5c3d908644d6142f7dc9ed56c = safedk_a_getView_8f7a5bc5c3d908644d6142f7dc9ed56c();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->getView()Landroid/view/View;");
        return viewSafedk_a_getView_8f7a5bc5c3d908644d6142f7dc9ed56c;
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public float getVolume() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->getVolume()F");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->getVolume()F");
        float fSafedk_a_getVolume_8b65de6453c4d884f2fdf382fc4ff53a = safedk_a_getVolume_8b65de6453c4d884f2fdf382fc4ff53a();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->getVolume()F");
        return fSafedk_a_getVolume_8b65de6453c4d884f2fdf382fc4ff53a;
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onLoadingChanged(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->onLoadingChanged(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->onLoadingChanged(Z)V");
            safedk_a_onLoadingChanged_fd051c8db4da99ca1bc81eeff7b60549(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->onLoadingChanged(Z)V");
        }
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->onPlaybackParametersChanged(Lcom/google/android/exoplayer2/PlaybackParameters;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->onPlaybackParametersChanged(Lcom/google/android/exoplayer2/PlaybackParameters;)V");
            safedk_a_onPlaybackParametersChanged_abc514366438f5b53134361e202fe84d(playbackParameters);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->onPlaybackParametersChanged(Lcom/google/android/exoplayer2/PlaybackParameters;)V");
        }
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onPlayerError(ExoPlaybackException exoPlaybackException) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->onPlayerError(Lcom/google/android/exoplayer2/ExoPlaybackException;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->onPlayerError(Lcom/google/android/exoplayer2/ExoPlaybackException;)V");
            safedk_a_onPlayerError_9b45d532612fb109bd1d098d5a2b2641(exoPlaybackException);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->onPlayerError(Lcom/google/android/exoplayer2/ExoPlaybackException;)V");
        }
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onPlayerStateChanged(boolean z, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->onPlayerStateChanged(ZI)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->onPlayerStateChanged(ZI)V");
            safedk_a_onPlayerStateChanged_560c31cbfc95698a99e6202e24873976(z, i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->onPlayerStateChanged(ZI)V");
        }
    }

    public void onPositionDiscontinuity() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->onPositionDiscontinuity()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->onPositionDiscontinuity()V");
            safedk_a_onPositionDiscontinuity_a4c93e69bb908b472c7148b05d3be90c();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->onPositionDiscontinuity()V");
        }
    }

    @Override // com.google.android.exoplayer2.video.VideoListener
    public void onRenderedFirstFrame() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->onRenderedFirstFrame()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->onRenderedFirstFrame()V");
            safedk_a_onRenderedFirstFrame_bbdd8902647501c72d2254021de3760b();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->onRenderedFirstFrame()V");
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->onSurfaceTextureAvailable(Landroid/graphics/SurfaceTexture;II)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->onSurfaceTextureAvailable(Landroid/graphics/SurfaceTexture;II)V");
            safedk_a_onSurfaceTextureAvailable_592a7000b8c2827f798ebfc3097ee677(surfaceTexture, i, i2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->onSurfaceTextureAvailable(Landroid/graphics/SurfaceTexture;II)V");
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->onSurfaceTextureDestroyed(Landroid/graphics/SurfaceTexture;)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->onSurfaceTextureDestroyed(Landroid/graphics/SurfaceTexture;)Z");
        boolean zSafedk_a_onSurfaceTextureDestroyed_03f4b51d22e6d21a29f5222cbf6ecc4f = safedk_a_onSurfaceTextureDestroyed_03f4b51d22e6d21a29f5222cbf6ecc4f(surfaceTexture);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->onSurfaceTextureDestroyed(Landroid/graphics/SurfaceTexture;)Z");
        return zSafedk_a_onSurfaceTextureDestroyed_03f4b51d22e6d21a29f5222cbf6ecc4f;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->onSurfaceTextureSizeChanged(Landroid/graphics/SurfaceTexture;II)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->onSurfaceTextureSizeChanged(Landroid/graphics/SurfaceTexture;II)V");
            safedk_a_onSurfaceTextureSizeChanged_d55359c6786dc19255ed35c34d47c305(surfaceTexture, i, i2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->onSurfaceTextureSizeChanged(Landroid/graphics/SurfaceTexture;II)V");
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->onSurfaceTextureUpdated(Landroid/graphics/SurfaceTexture;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->onSurfaceTextureUpdated(Landroid/graphics/SurfaceTexture;)V");
            safedk_a_onSurfaceTextureUpdated_e8add905d72961de2f815c7934049a66(surfaceTexture);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->onSurfaceTextureUpdated(Landroid/graphics/SurfaceTexture;)V");
        }
    }

    public void onTimelineChanged(Timeline timeline, Object obj) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->onTimelineChanged(Lcom/google/android/exoplayer2/Timeline;Ljava/lang/Object;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->onTimelineChanged(Lcom/google/android/exoplayer2/Timeline;Ljava/lang/Object;)V");
            safedk_a_onTimelineChanged_9d931e1d76deb1f4617ac8681ed30c72(timeline, obj);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->onTimelineChanged(Lcom/google/android/exoplayer2/Timeline;Ljava/lang/Object;)V");
        }
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onTracksChanged(TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->onTracksChanged(Lcom/google/android/exoplayer2/source/TrackGroupArray;Lcom/google/android/exoplayer2/trackselection/TrackSelectionArray;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->onTracksChanged(Lcom/google/android/exoplayer2/source/TrackGroupArray;Lcom/google/android/exoplayer2/trackselection/TrackSelectionArray;)V");
            safedk_a_onTracksChanged_a56f6b325839639d5d0092a9a74ac710(trackGroupArray, trackSelectionArray);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->onTracksChanged(Lcom/google/android/exoplayer2/source/TrackGroupArray;Lcom/google/android/exoplayer2/trackselection/TrackSelectionArray;)V");
        }
    }

    @Override // com.google.android.exoplayer2.video.VideoListener
    public void onVideoSizeChanged(int i, int i2, int i3, float f) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->onVideoSizeChanged(IIIF)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->onVideoSizeChanged(IIIF)V");
            safedk_a_onVideoSizeChanged_ef146f66adb2980c42f7c320640f6645(i, i2, i3, f);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->onVideoSizeChanged(IIIF)V");
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->onWindowFocusChanged(Z)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onWindowFocusChanged(z);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->onWindowFocusChanged(Z)V");
        safedk_a_onWindowFocusChanged_c172e1a5fcfbf8ddfb44ed1113ec408e(z);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->onWindowFocusChanged(Z)V");
    }

    public void safedk_a_a_19ca34ae921703814f8d590ed260fd2d(int p0) {
        if (this.f == null) {
            this.q = p0;
        } else {
            this.u = getCurrentPosition();
            safedk_SimpleExoPlayer_seekTo_69cada84a8fae198fcc7105023acede1(this.f, p0);
        }
    }

    public void safedk_a_a_271c4ff16e05f02930bfcc67a5d791f3() {
        if (this.w) {
            return;
        }
        a(false);
    }

    public void safedk_a_a_bea7d9171849aa2d887a05004a2722d2(com.facebook.ads.internal.view.i.a.a p0) {
        this.i = d.d;
        this.x = p0;
        if (this.f == null) {
            setup(this.b);
        } else if (this.h == d.c || this.h == d.e || this.h == d.g) {
            safedk_SimpleExoPlayer_setPlayWhenReady_698be7f7722ad6d4b9e9630987ca2f81(this.f, true);
            setVideoState(d.d);
        }
    }

    public void safedk_a_a_ef4f35ec05557f6d107f357a8d834274(boolean p0) {
        if (this.f != null) {
            safedk_SimpleExoPlayer_setPlayWhenReady_698be7f7722ad6d4b9e9630987ca2f81(this.f, false);
        } else {
            setVideoState(d.a);
        }
    }

    public void safedk_a_b_9a4a668b7e47e2ef469d1f4db7019288() {
        setVideoState(d.g);
        c();
        this.q = 0L;
    }

    public void safedk_a_c_f5df0ccb9948e13e5e3c0ad171aa04c0() {
        this.i = d.a;
        if (this.f != null) {
            safedk_SimpleExoPlayer_stop_8f2504ff9a5165bdd6e9f28507e15880(this.f);
            safedk_SimpleExoPlayer_release_31f828c108e194faf9352d1faaf0c2f4(this.f);
            this.f = null;
        }
        setVideoState(d.a);
    }

    public boolean safedk_a_d_fe6066ae49ffb2898f12c9685c829554() {
        return (this.f == null || safedk_SimpleExoPlayer_getAudioFormat_477d7499634c0dbf0deddde7aae593ea(this.f) == null) ? false : true;
    }

    public void safedk_a_e_d25bd46971f9ba8058687d0bc86555c3() {
        f();
    }

    public int safedk_a_getCurrentPosition_0a047afb999876e91ac5982b012b6c0d() {
        if (this.f != null) {
            return (int) safedk_SimpleExoPlayer_getCurrentPosition_b7e44e2e4f12c0b72ada2c9beb02b8ae(this.f);
        }
        return 0;
    }

    public int safedk_a_getDuration_5fb3e9cafe7734ba679e2bc3ff5ff00c() {
        if (this.f == null) {
            return 0;
        }
        return (int) safedk_SimpleExoPlayer_getDuration_e099cb886720ac1bc9cca5bea3ccb607(this.f);
    }

    public long safedk_a_getInitialBufferTime_1f64dad564a6a8d8751544e99e51cb23() {
        return this.p;
    }

    public com.facebook.ads.internal.view.i.a.a safedk_a_getStartReason_e4cca7236f9a82bbe232531fe67bc607() {
        return this.x;
    }

    public d safedk_a_getState_7459d811efcd266c1d030bb81c40e936() {
        return this.h;
    }

    public d safedk_a_getTargetState_0df324b7c1269180ec2b612694253e35() {
        return this.i;
    }

    public int safedk_a_getVideoHeight_05931975cc277fccc800d71b7a856780() {
        return this.s;
    }

    public int safedk_a_getVideoWidth_89d50b37d4306c822385a74791bf91cb() {
        return this.r;
    }

    public View safedk_a_getView_8f7a5bc5c3d908644d6142f7dc9ed56c() {
        return this;
    }

    public float safedk_a_getVolume_8b65de6453c4d884f2fdf382fc4ff53a() {
        return this.t;
    }

    public void safedk_a_onLoadingChanged_fd051c8db4da99ca1bc81eeff7b60549(boolean p0) {
    }

    public void safedk_a_onPlaybackParametersChanged_abc514366438f5b53134361e202fe84d(PlaybackParameters p0) {
    }

    public void safedk_a_onPlayerError_9b45d532612fb109bd1d098d5a2b2641(ExoPlaybackException p0) {
        setVideoState(d.h);
        p0.printStackTrace();
        com.facebook.ads.internal.o.b.a(com.facebook.ads.internal.o.a.a(p0, "[ExoPlayer] Error during playback of ExoPlayer"));
    }

    public void safedk_a_onPlayerStateChanged_560c31cbfc95698a99e6202e24873976(boolean p0, int p1) {
        switch (p1) {
            case 1:
                setVideoState(d.a);
                break;
            case 2:
                if (this.u >= 0) {
                    int i = this.u;
                    this.u = -1;
                    this.d.a(i, getCurrentPosition());
                }
                break;
            case 3:
                if (this.o != 0) {
                    this.p = System.currentTimeMillis() - this.o;
                }
                setRequestedVolume(this.t);
                if (this.q > 0 && this.q < safedk_SimpleExoPlayer_getDuration_e099cb886720ac1bc9cca5bea3ccb607(this.f)) {
                    safedk_SimpleExoPlayer_seekTo_69cada84a8fae198fcc7105023acede1(this.f, this.q);
                    this.q = 0L;
                }
                if (safedk_SimpleExoPlayer_getCurrentPosition_b7e44e2e4f12c0b72ada2c9beb02b8ae(this.f) != 0 && !p0 && this.m) {
                    setVideoState(d.e);
                    break;
                } else if (!p0 && this.h != d.g) {
                    setVideoState(d.c);
                    if (this.i == d.d) {
                        a(this.x);
                        this.i = d.a;
                    }
                    break;
                }
                break;
            case 4:
                if (p0) {
                    setVideoState(d.g);
                }
                if (this.f != null) {
                    safedk_SimpleExoPlayer_setPlayWhenReady_698be7f7722ad6d4b9e9630987ca2f81(this.f, false);
                    if (!p0) {
                        safedk_SimpleExoPlayer_seekToDefaultPosition_467875842d63770ffc91829acb6cb957(this.f);
                    }
                }
                this.m = false;
                break;
        }
    }

    public void safedk_a_onPositionDiscontinuity_a4c93e69bb908b472c7148b05d3be90c() {
    }

    public void safedk_a_onRenderedFirstFrame_bbdd8902647501c72d2254021de3760b() {
    }

    public void safedk_a_onSurfaceTextureAvailable_592a7000b8c2827f798ebfc3097ee677(SurfaceTexture p0, int p1, int p2) {
        if (this.e != null) {
            this.e.release();
        }
        this.e = new Surface(p0);
        if (this.f == null) {
            return;
        }
        safedk_SimpleExoPlayer_setVideoSurface_35fe94d604225f25094ce28c9a5972df(this.f, this.e);
        this.k = false;
        if (this.h != d.e || this.j == d.e) {
            return;
        }
        a(this.x);
    }

    public boolean safedk_a_onSurfaceTextureDestroyed_03f4b51d22e6d21a29f5222cbf6ecc4f(SurfaceTexture p0) {
        if (this.e != null) {
            this.e.release();
            this.e = null;
            if (this.f != null) {
                safedk_SimpleExoPlayer_setVideoSurface_35fe94d604225f25094ce28c9a5972df(this.f, null);
            }
        }
        if (!this.k) {
            this.j = this.n ? d.d : this.h;
            this.k = true;
        }
        if (this.h != d.e) {
            a(false);
        }
        return true;
    }

    public void safedk_a_onSurfaceTextureSizeChanged_d55359c6786dc19255ed35c34d47c305(SurfaceTexture p0, int p1, int p2) {
    }

    public void safedk_a_onSurfaceTextureUpdated_e8add905d72961de2f815c7934049a66(SurfaceTexture p0) {
    }

    public void safedk_a_onTimelineChanged_9d931e1d76deb1f4617ac8681ed30c72(Timeline p0, Object p1) {
    }

    public void safedk_a_onTracksChanged_a56f6b325839639d5d0092a9a74ac710(TrackGroupArray p0, TrackSelectionArray p1) {
    }

    public void safedk_a_onVideoSizeChanged_ef146f66adb2980c42f7c320640f6645(int p0, int p1, int p2, float p3) {
        this.r = p0;
        this.s = p1;
        if (this.r == 0 || this.s == 0) {
            return;
        }
        requestLayout();
    }

    public void safedk_a_onWindowFocusChanged_c172e1a5fcfbf8ddfb44ed1113ec408e(boolean p0) {
        super.onWindowFocusChanged(p0);
        if (this.f == null) {
            return;
        }
        if (this.g == null || !this.g.isShowing()) {
            if (p0) {
                this.k = false;
                if (this.h != d.e || this.j == d.e) {
                    return;
                }
                a(this.x);
                return;
            }
            if (!this.k) {
                this.j = this.n ? d.d : this.h;
                this.k = true;
            }
            if (this.h != d.e) {
                a();
            }
        }
    }

    public void safedk_a_setBackgroundDrawable_80da810d64a4cc1a69c60431aa223895(Drawable p0) {
        if (Build.VERSION.SDK_INT < 24) {
            super.setBackgroundDrawable(p0);
        } else if (AdInternalSettings.isDebugBuild()) {
            Log.w(a, "Google always throw an exception with setBackgroundDrawable on Nougat above. so we silently ignore it.");
        }
    }

    public void safedk_a_setBackgroundPlaybackEnabled_5f201398eae946d5ac3358f961edfeb1(boolean p0) {
        this.w = p0;
    }

    public void safedk_a_setControlsAnchorView_044c6d3f8410f4c8c5dfffa011b68c8d(View p0) {
        this.l = p0;
        p0.setOnTouchListener(new View.OnTouchListener() { // from class: com.facebook.ads.internal.view.i.d.a.3
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (a.b(a.this) != null && motionEvent.getAction() == 1) {
                    if (a.b(a.this).isShowing()) {
                        a.b(a.this).hide();
                    } else {
                        a.b(a.this).show();
                    }
                }
                return true;
            }
        });
    }

    public void safedk_a_setForeground_94eb65ce1aed3a197fd17bf971de1d70(Drawable p0) {
        if (Build.VERSION.SDK_INT < 24) {
            super.setForeground(p0);
        } else if (AdInternalSettings.isDebugBuild()) {
            Log.w(a, "Google always throw an exception with setForeground on Nougat above. so we silently ignore it.");
        }
    }

    public void safedk_a_setFullScreen_4cabc6056cc9a8de582d9b51c5f2b4bd(boolean p0) {
        this.n = p0;
        if (!p0 || this.v) {
            return;
        }
        setOnTouchListener(new View.OnTouchListener() { // from class: com.facebook.ads.internal.view.i.d.a.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (a.b(a.this) != null && motionEvent.getAction() == 1) {
                    if (a.b(a.this).isShowing()) {
                        a.b(a.this).hide();
                    } else {
                        a.b(a.this).show();
                    }
                }
                return true;
            }
        });
    }

    public void safedk_a_setRequestedVolume_6fed364b96ac5205567b89060d3ccc6c(float p0) {
        this.t = p0;
        if (this.f == null || this.h == d.b || this.h == d.a) {
            return;
        }
        safedk_SimpleExoPlayer_setVolume_d30ec9e2539929626e32e79e850b7fdd(this.f, p0);
    }

    public void safedk_a_setTestMode_29f2e53e98a6099ad028aaaa64c03070(boolean p0) {
        this.y = p0;
    }

    public void safedk_a_setVideoMPD_6e37a7fffccbac15421c4d954865fb13(String p0) {
        this.c = p0;
    }

    public void safedk_a_setVideoStateChangeListener_0e5ccacd673b2acc1bb0f15a0c15fd78(e p0) {
        this.d = p0;
    }

    public void safedk_a_setup_d073e05fe0e6650156075db9a9ba8cd6(Uri p0) {
        if (this.f != null) {
            f();
        }
        this.b = p0;
        setSurfaceTextureListener(this);
        DefaultBandwidthMeter defaultBandwidthMeterSafedk_DefaultBandwidthMeter_init_ecbf0bab937fe5ad2d2ef4aec1450e19 = safedk_DefaultBandwidthMeter_init_ecbf0bab937fe5ad2d2ef4aec1450e19();
        this.f = safedk_ExoPlayerFactory_newSimpleInstance_4309617a45d9f772e9d1af0da3e72590(getContext(), safedk_DefaultTrackSelector_init_62732cd7470b552352b80467862591cb(safedk_AdaptiveTrackSelection$Factory_init_97e65f80c0b93be872f8ac1849a54b75(defaultBandwidthMeterSafedk_DefaultBandwidthMeter_init_ecbf0bab937fe5ad2d2ef4aec1450e19)), safedk_DefaultLoadControl_init_da21bf9cd8ca30d3501984d667eb3ec1());
        safedk_SimpleExoPlayer_setVideoListener_15f32962c9cc0da35437c47d0b2aaad4(this.f, this);
        safedk_SimpleExoPlayer_addListener_322dc5f095b901d2d3cf31aa83b61a2b(this.f, this);
        safedk_SimpleExoPlayer_setPlayWhenReady_698be7f7722ad6d4b9e9630987ca2f81(this.f, false);
        if (this.n && !this.v) {
            this.g = new MediaController(getContext());
            this.g.setAnchorView(this.l == null ? this : this.l);
            this.g.setMediaPlayer(new MediaController.MediaPlayerControl() { // from class: com.facebook.ads.internal.view.i.d.a.1
                public static int safedk_SimpleExoPlayer_getAudioSessionId_4d9a596f57ab7ba785fb027031451282(SimpleExoPlayer p1) {
                    Logger.d("ExoPlayer|SafeDK: Call> Lcom/google/android/exoplayer2/SimpleExoPlayer;->getAudioSessionId()I");
                    if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
                        return 0;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/SimpleExoPlayer;->getAudioSessionId()I");
                    int audioSessionId = p1.getAudioSessionId();
                    startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/SimpleExoPlayer;->getAudioSessionId()I");
                    return audioSessionId;
                }

                public static int safedk_SimpleExoPlayer_getBufferedPercentage_a52907ab22c73f57eb726ea8378ae6a6(SimpleExoPlayer p1) {
                    Logger.d("ExoPlayer|SafeDK: Call> Lcom/google/android/exoplayer2/SimpleExoPlayer;->getBufferedPercentage()I");
                    if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
                        return 0;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/SimpleExoPlayer;->getBufferedPercentage()I");
                    int bufferedPercentage = p1.getBufferedPercentage();
                    startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/SimpleExoPlayer;->getBufferedPercentage()I");
                    return bufferedPercentage;
                }

                public static boolean safedk_SimpleExoPlayer_getPlayWhenReady_b98fe984d89293933304c7317f438161(SimpleExoPlayer p1) {
                    Logger.d("ExoPlayer|SafeDK: Call> Lcom/google/android/exoplayer2/SimpleExoPlayer;->getPlayWhenReady()Z");
                    if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
                        return false;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/SimpleExoPlayer;->getPlayWhenReady()Z");
                    boolean playWhenReady = p1.getPlayWhenReady();
                    startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/SimpleExoPlayer;->getPlayWhenReady()Z");
                    return playWhenReady;
                }

                @Override // android.widget.MediaController.MediaPlayerControl
                public boolean canPause() {
                    return true;
                }

                @Override // android.widget.MediaController.MediaPlayerControl
                public boolean canSeekBackward() {
                    return true;
                }

                @Override // android.widget.MediaController.MediaPlayerControl
                public boolean canSeekForward() {
                    return true;
                }

                @Override // android.widget.MediaController.MediaPlayerControl
                public int getAudioSessionId() {
                    if (a.a(a.this) != null) {
                        return safedk_SimpleExoPlayer_getAudioSessionId_4d9a596f57ab7ba785fb027031451282(a.a(a.this));
                    }
                    return 0;
                }

                @Override // android.widget.MediaController.MediaPlayerControl
                public int getBufferPercentage() {
                    if (a.a(a.this) != null) {
                        return safedk_SimpleExoPlayer_getBufferedPercentage_a52907ab22c73f57eb726ea8378ae6a6(a.a(a.this));
                    }
                    return 0;
                }

                @Override // android.widget.MediaController.MediaPlayerControl
                public int getCurrentPosition() {
                    return a.this.getCurrentPosition();
                }

                @Override // android.widget.MediaController.MediaPlayerControl
                public int getDuration() {
                    return a.this.getDuration();
                }

                @Override // android.widget.MediaController.MediaPlayerControl
                public boolean isPlaying() {
                    return a.a(a.this) != null && safedk_SimpleExoPlayer_getPlayWhenReady_b98fe984d89293933304c7317f438161(a.a(a.this));
                }

                @Override // android.widget.MediaController.MediaPlayerControl
                public void pause() {
                    a.this.a(true);
                }

                @Override // android.widget.MediaController.MediaPlayerControl
                public void seekTo(int i) {
                    a.this.a(i);
                }

                @Override // android.widget.MediaController.MediaPlayerControl
                public void start() {
                    a.this.a(com.facebook.ads.internal.view.i.a.a.b);
                }
            });
            this.g.setEnabled(true);
        }
        if (this.c == null || this.c.length() == 0 || this.y) {
            safedk_SimpleExoPlayer_prepare_e80269276f640dd06cd0becc294fd503(this.f, safedk_ExtractorMediaSource_init_e370baef817d20fce6e479b1a509d6b4(this.b, safedk_DefaultDataSourceFactory_init_8961234a3e4f16f0d2f84afea4bc20bd(getContext(), safedk_Util_getUserAgent_157c7c91b8b6684eff616c05e8708cb5(getContext(), CampaignUnit.JSON_KEY_ADS), defaultBandwidthMeterSafedk_DefaultBandwidthMeter_init_ecbf0bab937fe5ad2d2ef4aec1450e19), safedk_DefaultExtractorsFactory_init_fb7768243ed022ad73f98848e28a8eaf(), null, null));
        }
        setVideoState(d.b);
        if (isAvailable()) {
            onSurfaceTextureAvailable(getSurfaceTexture(), 0, 0);
        }
    }

    @Override // android.view.TextureView, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V");
        safedk_a_setBackgroundDrawable_80da810d64a4cc1a69c60431aa223895(drawable);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V");
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public void setBackgroundPlaybackEnabled(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->setBackgroundPlaybackEnabled(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->setBackgroundPlaybackEnabled(Z)V");
            safedk_a_setBackgroundPlaybackEnabled_5f201398eae946d5ac3358f961edfeb1(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->setBackgroundPlaybackEnabled(Z)V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public void setControlsAnchorView(View view) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->setControlsAnchorView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->setControlsAnchorView(Landroid/view/View;)V");
            safedk_a_setControlsAnchorView_044c6d3f8410f4c8c5dfffa011b68c8d(view);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->setControlsAnchorView(Landroid/view/View;)V");
        }
    }

    @Override // android.view.TextureView, android.view.View
    public void setForeground(Drawable drawable) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->setForeground(Landroid/graphics/drawable/Drawable;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.setForeground(drawable);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->setForeground(Landroid/graphics/drawable/Drawable;)V");
        safedk_a_setForeground_94eb65ce1aed3a197fd17bf971de1d70(drawable);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->setForeground(Landroid/graphics/drawable/Drawable;)V");
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public void setFullScreen(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->setFullScreen(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->setFullScreen(Z)V");
            safedk_a_setFullScreen_4cabc6056cc9a8de582d9b51c5f2b4bd(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->setFullScreen(Z)V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public void setRequestedVolume(float f) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->setRequestedVolume(F)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->setRequestedVolume(F)V");
            safedk_a_setRequestedVolume_6fed364b96ac5205567b89060d3ccc6c(f);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->setRequestedVolume(F)V");
        }
    }

    public void setTestMode(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->setTestMode(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->setTestMode(Z)V");
            safedk_a_setTestMode_29f2e53e98a6099ad028aaaa64c03070(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->setTestMode(Z)V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public void setVideoMPD(@Nullable String str) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->setVideoMPD(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->setVideoMPD(Ljava/lang/String;)V");
            safedk_a_setVideoMPD_6e37a7fffccbac15421c4d954865fb13(str);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->setVideoMPD(Ljava/lang/String;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public void setVideoStateChangeListener(e eVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->setVideoStateChangeListener(Lcom/facebook/ads/internal/view/i/d/e;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->setVideoStateChangeListener(Lcom/facebook/ads/internal/view/i/d/e;)V");
            safedk_a_setVideoStateChangeListener_0e5ccacd673b2acc1bb0f15a0c15fd78(eVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->setVideoStateChangeListener(Lcom/facebook/ads/internal/view/i/d/e;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public void setup(Uri uri) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/a;->setup(Landroid/net/Uri;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/a;->setup(Landroid/net/Uri;)V");
            safedk_a_setup_d073e05fe0e6650156075db9a9ba8cd6(uri);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/a;->setup(Landroid/net/Uri;)V");
        }
    }
}
