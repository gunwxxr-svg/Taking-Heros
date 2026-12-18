package com.facebook.ads.internal.view.i.d;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.MediaController;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(14)
public class b extends TextureView implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnVideoSizeChangedListener, TextureView.SurfaceTextureListener, c {
    private static final String t = null;
    private Uri a;
    private e b;
    private Surface c;

    @Nullable
    private MediaPlayer d;
    private MediaController e;
    private d f;
    private d g;
    private d h;
    private boolean i;
    private View j;
    private int k;
    private long l;
    private int m;
    private int n;
    private float o;
    private boolean p;
    private int q;
    private boolean r;
    private boolean s;
    private int u;
    private boolean v;
    private com.facebook.ads.internal.view.i.a.a w;
    private final MediaController.MediaPlayerControl x;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;-><clinit>()V");
            safedk_b_clinit_c8fb071875b92d6c521ce459e2a1ad53();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(Context context, AttributeSet attributeSet) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(Context context, AttributeSet attributeSet, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @TargetApi(21)
    public b(Context context, AttributeSet attributeSet, int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, i2, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private b(Context p1, AttributeSet p2, int p3, int p4, StartTimeStats p5) {
        super(p1, p2, p3, p4);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/d/b;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V")) {
            return;
        }
        super(p1, p2, p3, p4);
        this.f = d.a;
        this.g = d.a;
        this.h = d.a;
        this.i = false;
        this.k = 0;
        this.m = 0;
        this.n = 0;
        this.o = 1.0f;
        this.p = false;
        this.q = 3;
        this.r = false;
        this.s = false;
        this.u = 0;
        this.v = false;
        this.w = com.facebook.ads.internal.view.i.a.a.a;
        this.x = new MediaController.MediaPlayerControl() { // from class: com.facebook.ads.internal.view.i.d.b.1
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
                if (b.a(b.this) != null) {
                    return b.a(b.this).getAudioSessionId();
                }
                return 0;
            }

            @Override // android.widget.MediaController.MediaPlayerControl
            public int getBufferPercentage() {
                return 0;
            }

            @Override // android.widget.MediaController.MediaPlayerControl
            public int getCurrentPosition() {
                return b.this.getCurrentPosition();
            }

            @Override // android.widget.MediaController.MediaPlayerControl
            public int getDuration() {
                return b.this.getDuration();
            }

            @Override // android.widget.MediaController.MediaPlayerControl
            public boolean isPlaying() {
                return b.a(b.this) != null && b.a(b.this).isPlaying();
            }

            @Override // android.widget.MediaController.MediaPlayerControl
            public void pause() {
                b.this.a(true);
            }

            @Override // android.widget.MediaController.MediaPlayerControl
            public void seekTo(int i) {
                b.this.a(i);
            }

            @Override // android.widget.MediaController.MediaPlayerControl
            public void start() throws Throwable {
                b.this.a(com.facebook.ads.internal.view.i.a.a.b);
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private b(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/d/b;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.f = d.a;
        this.g = d.a;
        this.h = d.a;
        this.i = false;
        this.k = 0;
        this.m = 0;
        this.n = 0;
        this.o = 1.0f;
        this.p = false;
        this.q = 3;
        this.r = false;
        this.s = false;
        this.u = 0;
        this.v = false;
        this.w = com.facebook.ads.internal.view.i.a.a.a;
        this.x = new MediaController.MediaPlayerControl() { // from class: com.facebook.ads.internal.view.i.d.b.1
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
                if (b.a(b.this) != null) {
                    return b.a(b.this).getAudioSessionId();
                }
                return 0;
            }

            @Override // android.widget.MediaController.MediaPlayerControl
            public int getBufferPercentage() {
                return 0;
            }

            @Override // android.widget.MediaController.MediaPlayerControl
            public int getCurrentPosition() {
                return b.this.getCurrentPosition();
            }

            @Override // android.widget.MediaController.MediaPlayerControl
            public int getDuration() {
                return b.this.getDuration();
            }

            @Override // android.widget.MediaController.MediaPlayerControl
            public boolean isPlaying() {
                return b.a(b.this) != null && b.a(b.this).isPlaying();
            }

            @Override // android.widget.MediaController.MediaPlayerControl
            public void pause() {
                b.this.a(true);
            }

            @Override // android.widget.MediaController.MediaPlayerControl
            public void seekTo(int i) {
                b.this.a(i);
            }

            @Override // android.widget.MediaController.MediaPlayerControl
            public void start() throws Throwable {
                b.this.a(com.facebook.ads.internal.view.i.a.a.b);
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private b(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/d/b;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.f = d.a;
        this.g = d.a;
        this.h = d.a;
        this.i = false;
        this.k = 0;
        this.m = 0;
        this.n = 0;
        this.o = 1.0f;
        this.p = false;
        this.q = 3;
        this.r = false;
        this.s = false;
        this.u = 0;
        this.v = false;
        this.w = com.facebook.ads.internal.view.i.a.a.a;
        this.x = new MediaController.MediaPlayerControl() { // from class: com.facebook.ads.internal.view.i.d.b.1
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
                if (b.a(b.this) != null) {
                    return b.a(b.this).getAudioSessionId();
                }
                return 0;
            }

            @Override // android.widget.MediaController.MediaPlayerControl
            public int getBufferPercentage() {
                return 0;
            }

            @Override // android.widget.MediaController.MediaPlayerControl
            public int getCurrentPosition() {
                return b.this.getCurrentPosition();
            }

            @Override // android.widget.MediaController.MediaPlayerControl
            public int getDuration() {
                return b.this.getDuration();
            }

            @Override // android.widget.MediaController.MediaPlayerControl
            public boolean isPlaying() {
                return b.a(b.this) != null && b.a(b.this).isPlaying();
            }

            @Override // android.widget.MediaController.MediaPlayerControl
            public void pause() {
                b.this.a(true);
            }

            @Override // android.widget.MediaController.MediaPlayerControl
            public void seekTo(int i) {
                b.this.a(i);
            }

            @Override // android.widget.MediaController.MediaPlayerControl
            public void start() throws Throwable {
                b.this.a(com.facebook.ads.internal.view.i.a.a.b);
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private b(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/d/b;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.f = d.a;
        this.g = d.a;
        this.h = d.a;
        this.i = false;
        this.k = 0;
        this.m = 0;
        this.n = 0;
        this.o = 1.0f;
        this.p = false;
        this.q = 3;
        this.r = false;
        this.s = false;
        this.u = 0;
        this.v = false;
        this.w = com.facebook.ads.internal.view.i.a.a.a;
        this.x = new MediaController.MediaPlayerControl() { // from class: com.facebook.ads.internal.view.i.d.b.1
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
                if (b.a(b.this) != null) {
                    return b.a(b.this).getAudioSessionId();
                }
                return 0;
            }

            @Override // android.widget.MediaController.MediaPlayerControl
            public int getBufferPercentage() {
                return 0;
            }

            @Override // android.widget.MediaController.MediaPlayerControl
            public int getCurrentPosition() {
                return b.this.getCurrentPosition();
            }

            @Override // android.widget.MediaController.MediaPlayerControl
            public int getDuration() {
                return b.this.getDuration();
            }

            @Override // android.widget.MediaController.MediaPlayerControl
            public boolean isPlaying() {
                return b.a(b.this) != null && b.a(b.this).isPlaying();
            }

            @Override // android.widget.MediaController.MediaPlayerControl
            public void pause() {
                b.this.a(true);
            }

            @Override // android.widget.MediaController.MediaPlayerControl
            public void seekTo(int i) {
                b.this.a(i);
            }

            @Override // android.widget.MediaController.MediaPlayerControl
            public void start() throws Throwable {
                b.this.a(com.facebook.ads.internal.view.i.a.a.b);
            }
        };
    }

    static /* synthetic */ MediaPlayer a(b bVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->a(Lcom/facebook/ads/internal/view/i/d/b;)Landroid/media/MediaPlayer;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (MediaPlayer) DexBridge.generateEmptyObject("Landroid/media/MediaPlayer;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->a(Lcom/facebook/ads/internal/view/i/d/b;)Landroid/media/MediaPlayer;");
        MediaPlayer mediaPlayerSafedk_b_a_f2a0344c622c25c0de894facb822a730 = safedk_b_a_f2a0344c622c25c0de894facb822a730(bVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->a(Lcom/facebook/ads/internal/view/i/d/b;)Landroid/media/MediaPlayer;");
        return mediaPlayerSafedk_b_a_f2a0344c622c25c0de894facb822a730;
    }

    private boolean a(@Nullable Surface surface) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->a(Landroid/view/Surface;)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->a(Landroid/view/Surface;)Z");
        boolean zSafedk_b_a_8175bc350bcda123ffa31e54e4edb933 = safedk_b_a_8175bc350bcda123ffa31e54e4edb933(surface);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->a(Landroid/view/Surface;)Z");
        return zSafedk_b_a_8175bc350bcda123ffa31e54e4edb933;
    }

    static /* synthetic */ boolean b(b bVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->b(Lcom/facebook/ads/internal/view/i/d/b;)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->b(Lcom/facebook/ads/internal/view/i/d/b;)Z");
        boolean zSafedk_b_b_16e654343ec8e229619e12e995b9dbbb = safedk_b_b_16e654343ec8e229619e12e995b9dbbb(bVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->b(Lcom/facebook/ads/internal/view/i/d/b;)Z");
        return zSafedk_b_b_16e654343ec8e229619e12e995b9dbbb;
    }

    static /* synthetic */ MediaController c(b bVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->c(Lcom/facebook/ads/internal/view/i/d/b;)Landroid/widget/MediaController;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return new MediaController(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->c(Lcom/facebook/ads/internal/view/i/d/b;)Landroid/widget/MediaController;");
        MediaController mediaControllerSafedk_b_c_f29b3eb69a6ecae0640d06b6d8d7e331 = safedk_b_c_f29b3eb69a6ecae0640d06b6d8d7e331(bVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->c(Lcom/facebook/ads/internal/view/i/d/b;)Landroid/widget/MediaController;");
        return mediaControllerSafedk_b_c_f29b3eb69a6ecae0640d06b6d8d7e331;
    }

    private boolean f() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->f()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->f()Z");
        boolean zSafedk_b_f_aeadccac63b236501b70a190c8b29852 = safedk_b_f_aeadccac63b236501b70a190c8b29852();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->f()Z");
        return zSafedk_b_f_aeadccac63b236501b70a190c8b29852;
    }

    private boolean g() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->g()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->g()Z");
        boolean zSafedk_b_g_7f2d7cfdf238c1763ce2e43337965f72 = safedk_b_g_7f2d7cfdf238c1763ce2e43337965f72();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->g()Z");
        return zSafedk_b_g_7f2d7cfdf238c1763ce2e43337965f72;
    }

    private boolean safedk_b_a_8175bc350bcda123ffa31e54e4edb933(Surface p0) {
        if (this.d == null) {
            return false;
        }
        try {
            this.d.setSurface(p0);
            return true;
        } catch (IllegalStateException e) {
            com.facebook.ads.internal.w.h.a.b(getContext(), "player", com.facebook.ads.internal.w.h.b.I, e);
            Log.d(t, "The MediaPlayer failed", e);
            return false;
        }
    }

    static MediaPlayer safedk_b_a_f2a0344c622c25c0de894facb822a730(b p0) {
        return p0.d;
    }

    static boolean safedk_b_b_16e654343ec8e229619e12e995b9dbbb(b p0) {
        return p0.v;
    }

    static MediaController safedk_b_c_f29b3eb69a6ecae0640d06b6d8d7e331(b p0) {
        return p0.e;
    }

    static void safedk_b_clinit_c8fb071875b92d6c521ce459e2a1ad53() {
        t = b.class.getSimpleName();
    }

    private boolean safedk_b_f_aeadccac63b236501b70a190c8b29852() {
        return this.f == d.c || this.f == d.d || this.f == d.e || this.f == d.g;
    }

    private boolean safedk_b_g_7f2d7cfdf238c1763ce2e43337965f72() {
        if (this.d == null) {
            return false;
        }
        try {
            this.d.reset();
            return true;
        } catch (IllegalStateException e) {
            com.facebook.ads.internal.w.h.a.b(getContext(), "player", com.facebook.ads.internal.w.h.b.J, e);
            Log.d(t, "The MediaPlayer failed", e);
            return false;
        }
    }

    private void safedk_b_setVideoState_41dde266fe3fa08ff05f67e8391fea1a(d p0) {
        if (p0 != this.f) {
            this.f = p0;
            if (this.b != null) {
                this.b.a(p0);
            }
        }
    }

    private void setVideoState(d dVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->setVideoState(Lcom/facebook/ads/internal/view/i/d/d;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->setVideoState(Lcom/facebook/ads/internal/view/i/d/d;)V");
            safedk_b_setVideoState_41dde266fe3fa08ff05f67e8391fea1a(dVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->setVideoState(Lcom/facebook/ads/internal/view/i/d/d;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public void a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->a()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->a()V");
            safedk_b_a_8ac3a7685738c615fd5caeb26fa7b939();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->a()V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public void a(int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->a(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->a(I)V");
            safedk_b_a_0117ac9bc0208f4de66777875dcc483b(i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->a(I)V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public void a(com.facebook.ads.internal.view.i.a.a aVar) throws Throwable {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->a(Lcom/facebook/ads/internal/view/i/a/a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->a(Lcom/facebook/ads/internal/view/i/a/a;)V");
            safedk_b_a_e4dae8e5d25840eaa59f57473611707c(aVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->a(Lcom/facebook/ads/internal/view/i/a/a;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public void a(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->a(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->a(Z)V");
            safedk_b_a_45fa803e2c1351cdcff61c7aa996d49e(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->a(Z)V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public void b() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->b()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->b()V");
            safedk_b_b_4febbaa6054015f288a0a9bd243036e7();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->b()V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public void c() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->c()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->c()V");
            safedk_b_c_50dead917c600b15cb9af0dfcee6d74d();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->c()V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    @SuppressLint({"NewApi"})
    public boolean d() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->d()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->d()Z");
        boolean zSafedk_b_d_76559a037677e0cd5ddb89decd89a517 = safedk_b_d_76559a037677e0cd5ddb89decd89a517();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->d()Z");
        return zSafedk_b_d_76559a037677e0cd5ddb89decd89a517;
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public void e() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->e()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->e()V");
            safedk_b_e_9015c437e89cc49084c2fe8a42126d40();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->e()V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public int getCurrentPosition() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->getCurrentPosition()I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->getCurrentPosition()I");
        int iSafedk_b_getCurrentPosition_399f82d20b43bcc9adcd4e23d28487d5 = safedk_b_getCurrentPosition_399f82d20b43bcc9adcd4e23d28487d5();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->getCurrentPosition()I");
        return iSafedk_b_getCurrentPosition_399f82d20b43bcc9adcd4e23d28487d5;
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public int getDuration() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->getDuration()I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->getDuration()I");
        int iSafedk_b_getDuration_bd88e13bd1e6535dba84e531bd471333 = safedk_b_getDuration_bd88e13bd1e6535dba84e531bd471333();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->getDuration()I");
        return iSafedk_b_getDuration_bd88e13bd1e6535dba84e531bd471333;
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public long getInitialBufferTime() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->getInitialBufferTime()J");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->getInitialBufferTime()J");
        long jSafedk_b_getInitialBufferTime_5005ad4a552629aa2b68b4010c6c5ce5 = safedk_b_getInitialBufferTime_5005ad4a552629aa2b68b4010c6c5ce5();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->getInitialBufferTime()J");
        return jSafedk_b_getInitialBufferTime_5005ad4a552629aa2b68b4010c6c5ce5;
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public com.facebook.ads.internal.view.i.a.a getStartReason() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->getStartReason()Lcom/facebook/ads/internal/view/i/a/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.i.a.a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/a/a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->getStartReason()Lcom/facebook/ads/internal/view/i/a/a;");
        com.facebook.ads.internal.view.i.a.a aVarSafedk_b_getStartReason_c5cf5e70299a819380edeedcec889b76 = safedk_b_getStartReason_c5cf5e70299a819380edeedcec889b76();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->getStartReason()Lcom/facebook/ads/internal/view/i/a/a;");
        return aVarSafedk_b_getStartReason_c5cf5e70299a819380edeedcec889b76;
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public d getState() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->getState()Lcom/facebook/ads/internal/view/i/d/d;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (d) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/d/d;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->getState()Lcom/facebook/ads/internal/view/i/d/d;");
        d dVarSafedk_b_getState_79c201f7303ff04ec24e45cf2bb457dc = safedk_b_getState_79c201f7303ff04ec24e45cf2bb457dc();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->getState()Lcom/facebook/ads/internal/view/i/d/d;");
        return dVarSafedk_b_getState_79c201f7303ff04ec24e45cf2bb457dc;
    }

    public d getTargetState() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->getTargetState()Lcom/facebook/ads/internal/view/i/d/d;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (d) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/d/d;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->getTargetState()Lcom/facebook/ads/internal/view/i/d/d;");
        d dVarSafedk_b_getTargetState_8f1ff9dbc1c6310b898b660a65416766 = safedk_b_getTargetState_8f1ff9dbc1c6310b898b660a65416766();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->getTargetState()Lcom/facebook/ads/internal/view/i/d/d;");
        return dVarSafedk_b_getTargetState_8f1ff9dbc1c6310b898b660a65416766;
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public int getVideoHeight() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->getVideoHeight()I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->getVideoHeight()I");
        int iSafedk_b_getVideoHeight_441050df37eaafb5268b4fa8b8070975 = safedk_b_getVideoHeight_441050df37eaafb5268b4fa8b8070975();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->getVideoHeight()I");
        return iSafedk_b_getVideoHeight_441050df37eaafb5268b4fa8b8070975;
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public int getVideoWidth() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->getVideoWidth()I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->getVideoWidth()I");
        int iSafedk_b_getVideoWidth_b729a39a13a40999984723722c20136e = safedk_b_getVideoWidth_b729a39a13a40999984723722c20136e();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->getVideoWidth()I");
        return iSafedk_b_getVideoWidth_b729a39a13a40999984723722c20136e;
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public View getView() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->getView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->getView()Landroid/view/View;");
        View viewSafedk_b_getView_aea04c3674ac81fab6397eed0a669530 = safedk_b_getView_aea04c3674ac81fab6397eed0a669530();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->getView()Landroid/view/View;");
        return viewSafedk_b_getView_aea04c3674ac81fab6397eed0a669530;
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public float getVolume() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->getVolume()F");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->getVolume()F");
        float fSafedk_b_getVolume_c692f39baaa916f57836410f07c46f5b = safedk_b_getVolume_c692f39baaa916f57836410f07c46f5b();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->getVolume()F");
        return fSafedk_b_getVolume_c692f39baaa916f57836410f07c46f5b;
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->onBufferingUpdate(Landroid/media/MediaPlayer;I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->onBufferingUpdate(Landroid/media/MediaPlayer;I)V");
            safedk_b_onBufferingUpdate_fa6a881d0e45dc9f7ea5ee93c5b44f96(mediaPlayer, i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->onBufferingUpdate(Landroid/media/MediaPlayer;I)V");
        }
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->onCompletion(Landroid/media/MediaPlayer;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->onCompletion(Landroid/media/MediaPlayer;)V");
            safedk_b_onCompletion_51b069620acd09f023387f05cc871b6a(mediaPlayer);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->onCompletion(Landroid/media/MediaPlayer;)V");
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) throws Throwable {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->onError(Landroid/media/MediaPlayer;II)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->onError(Landroid/media/MediaPlayer;II)Z");
        boolean zSafedk_b_onError_7eb91218a5218f44cb0e08b1c9335315 = safedk_b_onError_7eb91218a5218f44cb0e08b1c9335315(mediaPlayer, i, i2);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->onError(Landroid/media/MediaPlayer;II)Z");
        return zSafedk_b_onError_7eb91218a5218f44cb0e08b1c9335315;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->onInfo(Landroid/media/MediaPlayer;II)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->onInfo(Landroid/media/MediaPlayer;II)Z");
        boolean zSafedk_b_onInfo_1970e882ff4516a3f96fc694048ae499 = safedk_b_onInfo_1970e882ff4516a3f96fc694048ae499(mediaPlayer, i, i2);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->onInfo(Landroid/media/MediaPlayer;II)Z");
        return zSafedk_b_onInfo_1970e882ff4516a3f96fc694048ae499;
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) throws Throwable {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->onPrepared(Landroid/media/MediaPlayer;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->onPrepared(Landroid/media/MediaPlayer;)V");
            safedk_b_onPrepared_4409fbedaf8e24d51b5497c4e411a738(mediaPlayer);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->onPrepared(Landroid/media/MediaPlayer;)V");
        }
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(MediaPlayer mediaPlayer) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->onSeekComplete(Landroid/media/MediaPlayer;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->onSeekComplete(Landroid/media/MediaPlayer;)V");
            safedk_b_onSeekComplete_3a3723d1d9f1f4b0273219e5ead8bf6b(mediaPlayer);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->onSeekComplete(Landroid/media/MediaPlayer;)V");
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->onSurfaceTextureAvailable(Landroid/graphics/SurfaceTexture;II)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->onSurfaceTextureAvailable(Landroid/graphics/SurfaceTexture;II)V");
            safedk_b_onSurfaceTextureAvailable_19626b2f1af376cedf71448bea8ada31(surfaceTexture, i, i2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->onSurfaceTextureAvailable(Landroid/graphics/SurfaceTexture;II)V");
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->onSurfaceTextureDestroyed(Landroid/graphics/SurfaceTexture;)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->onSurfaceTextureDestroyed(Landroid/graphics/SurfaceTexture;)Z");
        boolean zSafedk_b_onSurfaceTextureDestroyed_3cd376af3a51bebc62bede1639a6b0b1 = safedk_b_onSurfaceTextureDestroyed_3cd376af3a51bebc62bede1639a6b0b1(surfaceTexture);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->onSurfaceTextureDestroyed(Landroid/graphics/SurfaceTexture;)Z");
        return zSafedk_b_onSurfaceTextureDestroyed_3cd376af3a51bebc62bede1639a6b0b1;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->onSurfaceTextureSizeChanged(Landroid/graphics/SurfaceTexture;II)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->onSurfaceTextureSizeChanged(Landroid/graphics/SurfaceTexture;II)V");
            safedk_b_onSurfaceTextureSizeChanged_76905572583041efea985d13292db819(surfaceTexture, i, i2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->onSurfaceTextureSizeChanged(Landroid/graphics/SurfaceTexture;II)V");
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->onSurfaceTextureUpdated(Landroid/graphics/SurfaceTexture;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->onSurfaceTextureUpdated(Landroid/graphics/SurfaceTexture;)V");
            safedk_b_onSurfaceTextureUpdated_5f1bb21b5f39634ab6da03d77247ddfa(surfaceTexture);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->onSurfaceTextureUpdated(Landroid/graphics/SurfaceTexture;)V");
        }
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->onVideoSizeChanged(Landroid/media/MediaPlayer;II)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->onVideoSizeChanged(Landroid/media/MediaPlayer;II)V");
            safedk_b_onVideoSizeChanged_2a09e63f9d553b6e3a109d9e63ae412f(mediaPlayer, i, i2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->onVideoSizeChanged(Landroid/media/MediaPlayer;II)V");
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) throws Throwable {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->onWindowFocusChanged(Z)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onWindowFocusChanged(z);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->onWindowFocusChanged(Z)V");
        safedk_b_onWindowFocusChanged_9d2c44d28823d15bd0a8ddf20bc8e5e7(z);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->onWindowFocusChanged(Z)V");
    }

    public void safedk_b_a_0117ac9bc0208f4de66777875dcc483b(int p0) {
        if (this.d == null || !f()) {
            this.k = p0;
        } else {
            if (p0 >= getDuration() || p0 <= 0) {
                return;
            }
            this.u = getCurrentPosition();
            this.k = p0;
            this.d.seekTo(p0);
        }
    }

    public void safedk_b_a_45fa803e2c1351cdcff61c7aa996d49e(boolean p0) {
        this.g = d.e;
        if (this.d == null) {
            setVideoState(d.a);
            return;
        }
        if ((this.f == d.b || this.f == d.c) ? false : true) {
            if (p0) {
                this.h = d.e;
                this.i = true;
            }
            this.d.pause();
            if (this.f != d.g) {
                setVideoState(d.e);
            }
        }
    }

    public void safedk_b_a_8ac3a7685738c615fd5caeb26fa7b939() {
        if (this.r) {
            return;
        }
        a(false);
    }

    public void safedk_b_a_e4dae8e5d25840eaa59f57473611707c(com.facebook.ads.internal.view.i.a.a p0) throws Throwable {
        this.g = d.d;
        this.w = p0;
        if (this.f == d.d || this.f == d.c || this.f == d.a || this.f == d.e || this.f == d.g) {
            if (this.d == null) {
                setup(this.a);
            } else {
                if (this.k > 0) {
                    this.d.seekTo(this.k);
                }
                this.d.start();
                if (this.f != d.c || this.s) {
                    setVideoState(d.d);
                }
            }
        }
        if (isAvailable()) {
            onSurfaceTextureAvailable(getSurfaceTexture(), 0, 0);
        }
    }

    public void safedk_b_b_4febbaa6054015f288a0a9bd243036e7() {
        setVideoState(d.g);
        c();
        this.k = 0;
    }

    public void safedk_b_c_50dead917c600b15cb9af0dfcee6d74d() {
        this.g = d.a;
        if (this.d != null) {
            int currentPosition = this.d.getCurrentPosition();
            if (currentPosition > 0) {
                this.k = currentPosition;
            }
            this.d.stop();
            g();
            this.d.release();
            this.d = null;
            if (this.e != null) {
                this.e.hide();
                this.e.setEnabled(false);
            }
        }
        setVideoState(d.a);
    }

    @SuppressLint({"NewApi"})
    public boolean safedk_b_d_76559a037677e0cd5ddb89decd89a517() {
        if (this.d == null || Build.VERSION.SDK_INT < 16) {
            return false;
        }
        try {
            for (MediaPlayer.TrackInfo trackInfo : this.d.getTrackInfo()) {
                if (trackInfo.getTrackType() == 2) {
                    return true;
                }
            }
            return false;
        } catch (RuntimeException e) {
            Log.e(t, "Couldn't retrieve video information", e);
            return true;
        }
    }

    public void safedk_b_e_9015c437e89cc49084c2fe8a42126d40() {
        if (this.d != null) {
            a((Surface) null);
            this.d.setOnBufferingUpdateListener(null);
            this.d.setOnCompletionListener(null);
            this.d.setOnErrorListener(null);
            this.d.setOnInfoListener(null);
            this.d.setOnPreparedListener(null);
            this.d.setOnVideoSizeChangedListener(null);
            this.d.setOnSeekCompleteListener(null);
            g();
            this.d = null;
            setVideoState(d.a);
        }
    }

    public int safedk_b_getCurrentPosition_399f82d20b43bcc9adcd4e23d28487d5() {
        if (this.d == null || !f()) {
            return 0;
        }
        return this.d.getCurrentPosition();
    }

    public int safedk_b_getDuration_bd88e13bd1e6535dba84e531bd471333() {
        if (this.d == null || !f()) {
            return 0;
        }
        return this.d.getDuration();
    }

    public long safedk_b_getInitialBufferTime_5005ad4a552629aa2b68b4010c6c5ce5() {
        return this.l;
    }

    public com.facebook.ads.internal.view.i.a.a safedk_b_getStartReason_c5cf5e70299a819380edeedcec889b76() {
        return this.w;
    }

    public d safedk_b_getState_79c201f7303ff04ec24e45cf2bb457dc() {
        return this.f;
    }

    public d safedk_b_getTargetState_8f1ff9dbc1c6310b898b660a65416766() {
        return this.g;
    }

    public int safedk_b_getVideoHeight_441050df37eaafb5268b4fa8b8070975() {
        return this.n;
    }

    public int safedk_b_getVideoWidth_b729a39a13a40999984723722c20136e() {
        return this.m;
    }

    public View safedk_b_getView_aea04c3674ac81fab6397eed0a669530() {
        return this;
    }

    public float safedk_b_getVolume_c692f39baaa916f57836410f07c46f5b() {
        return this.o;
    }

    public void safedk_b_onBufferingUpdate_fa6a881d0e45dc9f7ea5ee93c5b44f96(MediaPlayer p0, int p1) {
    }

    public void safedk_b_onCompletion_51b069620acd09f023387f05cc871b6a(MediaPlayer p0) {
        if (this.d != null) {
            this.d.pause();
        }
        setVideoState(d.g);
        a(0);
        this.k = 0;
    }

    public boolean safedk_b_onError_7eb91218a5218f44cb0e08b1c9335315(MediaPlayer p0, int p1, int p2) throws Throwable {
        if (this.q <= 0 || getState() != d.d) {
            setVideoState(d.h);
            c();
            return true;
        }
        this.q--;
        c();
        a(this.w);
        return true;
    }

    public boolean safedk_b_onInfo_1970e882ff4516a3f96fc694048ae499(MediaPlayer p0, int p1, int p2) {
        switch (p1) {
            case 3:
                this.s = true;
                if (this.g != d.d) {
                    return true;
                }
                setVideoState(d.d);
                return true;
            case 701:
                setVideoState(d.f);
                break;
            case 702:
                if ((this.f == d.b || this.f == d.c) ? false : true) {
                    setVideoState(d.d);
                }
                break;
        }
        return false;
    }

    public void safedk_b_onPrepared_4409fbedaf8e24d51b5497c4e411a738(MediaPlayer p0) throws Throwable {
        setVideoState(d.c);
        if (this.p && !this.v) {
            this.e = new MediaController(getContext());
            this.e.setAnchorView(this.j == null ? this : this.j);
            this.e.setMediaPlayer(this.x);
            this.e.setEnabled(true);
        }
        setRequestedVolume(this.o);
        this.m = p0.getVideoWidth();
        this.n = p0.getVideoHeight();
        if (this.k > 0) {
            if (this.k >= this.d.getDuration()) {
                this.k = 0;
            }
            this.d.seekTo(this.k);
            this.k = 0;
        }
        if (this.g == d.d) {
            a(this.w);
        }
    }

    public void safedk_b_onSeekComplete_3a3723d1d9f1f4b0273219e5ead8bf6b(MediaPlayer p0) {
        if (this.b == null) {
            return;
        }
        this.b.a(this.u, this.k);
        this.k = 0;
    }

    public void safedk_b_onSurfaceTextureAvailable_19626b2f1af376cedf71448bea8ada31(SurfaceTexture p0, int p1, int p2) {
        if (this.c == null) {
            this.c = new Surface(p0);
        }
        if (!a(this.c)) {
            setVideoState(d.h);
            e();
            return;
        }
        this.i = false;
        if (this.f != d.e || this.h == d.e) {
            return;
        }
        a(this.w);
    }

    public boolean safedk_b_onSurfaceTextureDestroyed_3cd376af3a51bebc62bede1639a6b0b1(SurfaceTexture p0) {
        a((Surface) null);
        if (this.c != null) {
            this.c.release();
            this.c = null;
        }
        if (!this.i) {
            this.h = this.p ? d.d : this.f;
            this.i = true;
        }
        if (this.f != d.e) {
            a(false);
        }
        return true;
    }

    public void safedk_b_onSurfaceTextureSizeChanged_76905572583041efea985d13292db819(SurfaceTexture p0, int p1, int p2) {
    }

    public void safedk_b_onSurfaceTextureUpdated_5f1bb21b5f39634ab6da03d77247ddfa(SurfaceTexture p0) {
    }

    public void safedk_b_onVideoSizeChanged_2a09e63f9d553b6e3a109d9e63ae412f(MediaPlayer p0, int p1, int p2) {
        this.m = p0.getVideoWidth();
        this.n = p0.getVideoHeight();
        if (this.m == 0 || this.n == 0) {
            return;
        }
        requestLayout();
    }

    public void safedk_b_onWindowFocusChanged_9d2c44d28823d15bd0a8ddf20bc8e5e7(boolean p0) throws Throwable {
        super.onWindowFocusChanged(p0);
        if (this.d == null) {
            return;
        }
        if (this.e == null || !this.e.isShowing()) {
            if (p0) {
                this.i = false;
                if (this.f != d.e || this.h == d.e) {
                    return;
                }
                a(this.w);
                return;
            }
            if (!this.i) {
                this.h = this.p ? d.d : this.f;
                this.i = true;
            }
            if (this.f != d.e) {
                a();
            }
        }
    }

    public void safedk_b_setBackgroundDrawable_b0718c74952de4870823d51266aebd89(Drawable p0) {
        if (Build.VERSION.SDK_INT < 24) {
            super.setBackgroundDrawable(p0);
        } else if (AdInternalSettings.isDebugBuild()) {
            Log.w(t, "Google always throw an exception with setBackgroundDrawable on Nougat above. so we silently ignore it.");
        }
    }

    public void safedk_b_setBackgroundPlaybackEnabled_1e1704bbd51f029456f736c8d60d487a(boolean p0) {
        this.r = p0;
    }

    public void safedk_b_setControlsAnchorView_5ff6bf52988b8a40464fd87f542f28a4(View p0) {
        this.j = p0;
        p0.setOnTouchListener(new View.OnTouchListener() { // from class: com.facebook.ads.internal.view.i.d.b.3
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (!b.b(b.this) && b.c(b.this) != null && motionEvent.getAction() == 1) {
                    if (b.c(b.this).isShowing()) {
                        b.c(b.this).hide();
                    } else {
                        b.c(b.this).show();
                    }
                }
                return true;
            }
        });
    }

    public void safedk_b_setForeground_246be0e1b898bb6f1e8024721b5c41f5(Drawable p0) {
        if (Build.VERSION.SDK_INT < 24) {
            super.setForeground(p0);
        } else if (AdInternalSettings.isDebugBuild()) {
            Log.w(t, "Google always throw an exception with setForeground on Nougat above. so we silently ignore it.");
        }
    }

    public void safedk_b_setFullScreen_3cb05051bf153f7f91c311b669f46b02(boolean p0) {
        this.p = p0;
        if (!this.p || this.v) {
            return;
        }
        setOnTouchListener(new View.OnTouchListener() { // from class: com.facebook.ads.internal.view.i.d.b.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (!b.b(b.this) && b.c(b.this) != null && motionEvent.getAction() == 1) {
                    if (b.c(b.this).isShowing()) {
                        b.c(b.this).hide();
                    } else {
                        b.c(b.this).show();
                    }
                }
                return true;
            }
        });
    }

    public void safedk_b_setRequestedVolume_2e753905686ead6698151fe13f7d1377(float p0) {
        this.o = p0;
        if (this.d == null || this.f == d.b || this.f == d.a) {
            return;
        }
        this.d.setVolume(p0, p0);
    }

    public void safedk_b_setVideoMPD_a94cb82b161fde7ae372bca9e56983b3(String p0) {
    }

    public void safedk_b_setVideoStateChangeListener_a5973e883bcab4e8e2ac5af1cc232c77(e p0) {
        this.b = p0;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.content.res.AssetFileDescriptor] */
    public void safedk_b_setup_69a0324eec742712b6f89d77d43129d9(Uri uri) throws Throwable {
        MediaPlayer mediaPlayer;
        ?? r2 = 0;
        r2 = 0;
        assetFileDescriptor = null;
        AssetFileDescriptor assetFileDescriptor = null;
        this.s = false;
        this.a = uri;
        if (this.d != null) {
            g();
            a((Surface) null);
            MediaPlayer mediaPlayer2 = this.d;
            setVideoState(d.a);
            mediaPlayer = mediaPlayer2;
        } else {
            mediaPlayer = new MediaPlayer();
        }
        try {
            try {
                if (uri.getScheme().equals("asset")) {
                    try {
                        AssetFileDescriptor assetFileDescriptorOpenFd = getContext().getAssets().openFd(uri.getPath().substring(1));
                        try {
                            long startOffset = assetFileDescriptorOpenFd.getStartOffset();
                            mediaPlayer.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), startOffset, assetFileDescriptorOpenFd.getLength());
                            r2 = startOffset;
                            if (assetFileDescriptorOpenFd != null) {
                                try {
                                    assetFileDescriptorOpenFd.close();
                                    r2 = startOffset;
                                } catch (IOException e) {
                                    String str = t;
                                    Log.w(str, "Unable to close" + e);
                                    r2 = str;
                                }
                            }
                        } catch (IOException e2) {
                            e = e2;
                            assetFileDescriptor = assetFileDescriptorOpenFd;
                            Log.w(t, "Failed to open assets " + e);
                            setVideoState(d.h);
                            r2 = assetFileDescriptor;
                            if (assetFileDescriptor != null) {
                                try {
                                    assetFileDescriptor.close();
                                    r2 = assetFileDescriptor;
                                } catch (IOException e3) {
                                    String str2 = t;
                                    Log.w(str2, "Unable to close" + e3);
                                    r2 = str2;
                                }
                            }
                        } catch (SecurityException e4) {
                            e = e4;
                            assetFileDescriptor = assetFileDescriptorOpenFd;
                            Log.w(t, "Failed to open assets " + e);
                            setVideoState(d.h);
                            r2 = assetFileDescriptor;
                            if (assetFileDescriptor != null) {
                                assetFileDescriptor.close();
                                r2 = assetFileDescriptor;
                            }
                        } catch (Throwable th) {
                            th = th;
                            r2 = assetFileDescriptorOpenFd;
                            if (r2 != 0) {
                                try {
                                    r2.close();
                                } catch (IOException e5) {
                                    Log.w(t, "Unable to close" + e5);
                                }
                            }
                            throw th;
                        }
                    } catch (IOException e6) {
                        e = e6;
                    } catch (SecurityException e7) {
                        e = e7;
                    }
                } else {
                    mediaPlayer.setDataSource(uri.toString());
                }
                mediaPlayer.setLooping(false);
                mediaPlayer.setOnBufferingUpdateListener(this);
                mediaPlayer.setOnCompletionListener(this);
                mediaPlayer.setOnErrorListener(this);
                mediaPlayer.setOnInfoListener(this);
                mediaPlayer.setOnPreparedListener(this);
                mediaPlayer.setOnVideoSizeChangedListener(this);
                mediaPlayer.setOnSeekCompleteListener(this);
                mediaPlayer.prepareAsync();
                this.d = mediaPlayer;
                setVideoState(d.b);
                setSurfaceTextureListener(this);
                if (isAvailable()) {
                    onSurfaceTextureAvailable(getSurfaceTexture(), 0, 0);
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e8) {
            setVideoState(d.h);
            mediaPlayer.release();
            Log.e(t, "Cannot prepare media player with SurfaceTexture: " + e8);
        }
    }

    @Override // android.view.TextureView, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V");
        safedk_b_setBackgroundDrawable_b0718c74952de4870823d51266aebd89(drawable);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V");
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public void setBackgroundPlaybackEnabled(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->setBackgroundPlaybackEnabled(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->setBackgroundPlaybackEnabled(Z)V");
            safedk_b_setBackgroundPlaybackEnabled_1e1704bbd51f029456f736c8d60d487a(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->setBackgroundPlaybackEnabled(Z)V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public void setControlsAnchorView(View view) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->setControlsAnchorView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->setControlsAnchorView(Landroid/view/View;)V");
            safedk_b_setControlsAnchorView_5ff6bf52988b8a40464fd87f542f28a4(view);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->setControlsAnchorView(Landroid/view/View;)V");
        }
    }

    @Override // android.view.TextureView, android.view.View
    public void setForeground(Drawable drawable) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->setForeground(Landroid/graphics/drawable/Drawable;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.setForeground(drawable);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->setForeground(Landroid/graphics/drawable/Drawable;)V");
        safedk_b_setForeground_246be0e1b898bb6f1e8024721b5c41f5(drawable);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->setForeground(Landroid/graphics/drawable/Drawable;)V");
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public void setFullScreen(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->setFullScreen(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->setFullScreen(Z)V");
            safedk_b_setFullScreen_3cb05051bf153f7f91c311b669f46b02(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->setFullScreen(Z)V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public void setRequestedVolume(float f) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->setRequestedVolume(F)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->setRequestedVolume(F)V");
            safedk_b_setRequestedVolume_2e753905686ead6698151fe13f7d1377(f);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->setRequestedVolume(F)V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public void setVideoMPD(@Nullable String str) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->setVideoMPD(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->setVideoMPD(Ljava/lang/String;)V");
            safedk_b_setVideoMPD_a94cb82b161fde7ae372bca9e56983b3(str);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->setVideoMPD(Ljava/lang/String;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public void setVideoStateChangeListener(e eVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->setVideoStateChangeListener(Lcom/facebook/ads/internal/view/i/d/e;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->setVideoStateChangeListener(Lcom/facebook/ads/internal/view/i/d/e;)V");
            safedk_b_setVideoStateChangeListener_a5973e883bcab4e8e2ac5af1cc232c77(eVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->setVideoStateChangeListener(Lcom/facebook/ads/internal/view/i/d/e;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.d.c
    public void setup(Uri uri) throws Throwable {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/b;->setup(Landroid/net/Uri;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/b;->setup(Landroid/net/Uri;)V");
            safedk_b_setup_69a0324eec742712b6f89d77d43129d9(uri);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/b;->setup(Landroid/net/Uri;)V");
        }
    }
}
