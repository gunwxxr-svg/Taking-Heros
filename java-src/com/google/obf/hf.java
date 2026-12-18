package com.google.obf;

import android.content.Context;
import android.media.MediaCodec;
import android.net.Uri;
import android.os.Handler;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public class hf implements hp {
    private final h a;
    private final SurfaceView b;
    private final com.google.obf.a c;
    private final FrameLayout d;
    private final ViewGroup e;
    private final Context f;
    private final Handler g;
    private final List<VideoAdPlayer.VideoAdPlayerCallback> h;
    private final b i;
    private final e j;
    private final c k;
    private final a l;
    private f m;
    private boolean n;
    private x o;

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    class a implements h.c {
        a() {
        }

        public static void safedk_VideoAdPlayer$VideoAdPlayerCallback_onEnded_41f6f6966ee0d63b440047a814769adc(VideoAdPlayer.VideoAdPlayerCallback p0) {
            Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;->onEnded()V");
            if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;->onEnded()V");
                p0.onEnded();
                startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;->onEnded()V");
            }
        }

        @Override // com.google.obf.h.c
        public void a(com.google.obf.g gVar) {
            hf.this.g();
            String strValueOf = String.valueOf(gVar);
            Log.e("IMA SDK", new StringBuilder(String.valueOf(strValueOf).length() + 13).append("Player Error:").append(strValueOf).toString());
        }

        @Override // com.google.obf.h.c
        public void a(boolean z, int i) {
            if (i != 5) {
                return;
            }
            Iterator it = hf.this.h.iterator();
            while (it.hasNext()) {
                safedk_VideoAdPlayer$VideoAdPlayerCallback_onEnded_41f6f6966ee0d63b440047a814769adc((VideoAdPlayer.VideoAdPlayerCallback) it.next());
            }
        }

        @Override // com.google.obf.h.c
        public void a() {
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    class b implements am.a {
        b() {
        }

        @Override // com.google.obf.am.a
        public void a(int i, IOException iOException) {
            hf.this.g();
            String strValueOf = String.valueOf(iOException);
            Log.e("IMA SDK", new StringBuilder(String.valueOf(strValueOf).length() + 41).append("Load Error from SampleSource:").append(i).append(":").append(strValueOf).toString());
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    class c extends d implements l.a {
        c(hf hfVar) {
            super();
        }

        @Override // com.google.obf.l.a
        public void a(aa.d dVar) {
        }

        @Override // com.google.obf.l.a
        public void a(int i, long j, long j2) {
        }

        @Override // com.google.obf.l.a
        public void a(aa.f fVar) {
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    class d implements n.b {
        d() {
        }

        @Override // com.google.obf.n.b
        public void a(n.a aVar) {
            hf.this.g();
        }

        @Override // com.google.obf.n.b
        public void a(MediaCodec.CryptoException cryptoException) {
            hf.this.g();
        }

        @Override // com.google.obf.n.b
        public void a(String str, long j, long j2) {
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    class e extends d implements p.a {
        e() {
            super();
        }

        @Override // com.google.obf.p.a
        public void a(Surface surface) {
        }

        @Override // com.google.obf.p.a
        public void a(int i, long j) {
        }

        @Override // com.google.obf.p.a
        public void a(int i, int i2, int i3, float f) {
            hf.this.c.a(i2 == 0 ? 1.0f : (i * f) / i2);
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    enum f {
        IDLE,
        LOADED,
        PLAYING,
        PAUSED
    }

    public hf(Context context, ViewGroup viewGroup) {
        this(context, viewGroup, h.b.a(2));
    }

    public static void safedk_VideoAdPlayer$VideoAdPlayerCallback_onError_1f88d3c63ab4617acc969bef455c470c(VideoAdPlayer.VideoAdPlayerCallback p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;->onError()V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;->onError()V");
            p0.onError();
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;->onError()V");
        }
    }

    public static void safedk_VideoAdPlayer$VideoAdPlayerCallback_onPause_a6ca6a7dd492208b9a837205a9e3c013(VideoAdPlayer.VideoAdPlayerCallback p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;->onPause()V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;->onPause()V");
            p0.onPause();
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;->onPause()V");
        }
    }

    public static void safedk_VideoAdPlayer$VideoAdPlayerCallback_onPlay_3abaa7472e9b80e5375f6c8788ba091b(VideoAdPlayer.VideoAdPlayerCallback p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;->onPlay()V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;->onPlay()V");
            p0.onPlay();
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;->onPlay()V");
        }
    }

    public static void safedk_VideoAdPlayer$VideoAdPlayerCallback_onResume_cddfaeb08c8552ee1eb7469e3940b8c4(VideoAdPlayer.VideoAdPlayerCallback p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;->onResume()V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;->onResume()V");
            p0.onResume();
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;->onResume()V");
        }
    }

    public static VideoProgressUpdate safedk_VideoProgressUpdate_init_a50a97a8d5b6f383bbc62bfb85afa0ff(long p0, long p1) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;-><init>(JJ)V");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;-><init>(JJ)V");
        VideoProgressUpdate videoProgressUpdate = new VideoProgressUpdate(p0, p1);
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;-><init>(JJ)V");
        return videoProgressUpdate;
    }

    public static VideoProgressUpdate safedk_getSField_VideoProgressUpdate_VIDEO_TIME_NOT_READY_60b9190afe561fcaf8ad8339132d4a68() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;->VIDEO_TIME_NOT_READY:Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;->VIDEO_TIME_NOT_READY:Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;");
        VideoProgressUpdate videoProgressUpdate = VideoProgressUpdate.VIDEO_TIME_NOT_READY;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;->VIDEO_TIME_NOT_READY:Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;");
        return videoProgressUpdate;
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    public enum g {
        TYPE_VIDEO(0),
        TYPE_AUDIO(1);

        private final int c;

        public int a() {
            return this.c;
        }

        g(int i) {
            this.c = i;
        }
    }

    hf(Context context, ViewGroup viewGroup, final h hVar) {
        this.f = context;
        this.e = viewGroup;
        this.a = hVar;
        this.i = new b();
        this.k = new c(this);
        this.j = new e();
        this.l = new a();
        hVar.a(this.l);
        this.g = new Handler();
        this.h = new ArrayList(1);
        this.d = new FrameLayout(context);
        this.d.setBackgroundColor(-16777216);
        this.c = new com.google.obf.a(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        this.c.setLayoutParams(layoutParams);
        this.m = f.IDLE;
        this.b = new SurfaceView(context);
        this.b.setZOrderMediaOverlay(true);
        this.b.getHolder().addCallback(new SurfaceHolder.Callback() { // from class: com.google.obf.hf.1
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder surfaceHolder) {
                hf.this.n = true;
                if (hf.this.m == f.PLAYING || hf.this.m == f.PAUSED) {
                    hf.this.a(surfaceHolder.getSurface(), false);
                }
                if (hf.this.m == f.PLAYING) {
                    hVar.a(true);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                hf.this.a((Surface) null, true);
                hVar.a(false);
                hf.this.n = false;
            }
        });
        com.google.obf.a aVar = this.c;
        SurfaceView surfaceView = this.b;
        if (surfaceView != null) {
            aVar.addView(surfaceView);
        }
        FrameLayout frameLayout = this.d;
        com.google.obf.a aVar2 = this.c;
        if (aVar2 != null) {
            frameLayout.addView(aVar2);
        }
        ViewGroup viewGroup2 = this.e;
        FrameLayout frameLayout2 = this.d;
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-1, -1);
        if (frameLayout2 != null) {
            viewGroup2.addView(frameLayout2, layoutParams2);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public void playAd() {
        switch (this.m) {
            case LOADED:
                Iterator<VideoAdPlayer.VideoAdPlayerCallback> it = this.h.iterator();
                while (it.hasNext()) {
                    safedk_VideoAdPlayer$VideoAdPlayerCallback_onPlay_3abaa7472e9b80e5375f6c8788ba091b(it.next());
                }
                a(this.b.getHolder().getSurface(), false);
                break;
            case PAUSED:
                Iterator<VideoAdPlayer.VideoAdPlayerCallback> it2 = this.h.iterator();
                while (it2.hasNext()) {
                    safedk_VideoAdPlayer$VideoAdPlayerCallback_onResume_cddfaeb08c8552ee1eb7469e3940b8c4(it2.next());
                }
                break;
            case PLAYING:
                return;
            default:
                String strValueOf = String.valueOf(this.m);
                Log.w("IMA SDK", new StringBuilder(String.valueOf(strValueOf).length() + 53).append("Ignoring call to playAd during invalid player state: ").append(strValueOf).toString());
                return;
        }
        this.m = f.PLAYING;
        if (this.n) {
            this.a.a(true);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public void loadAd(String str) {
        this.a.b();
        this.a.a(0L);
        x[] xVarArrA = new hv(this.f, ea.a(this.f, "IMA SDK ExoPlayer"), Uri.parse(str)).a(this, this.g);
        this.o = xVarArrA[g.TYPE_VIDEO.a()];
        this.a.a(xVarArrA);
        this.m = f.LOADED;
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public void stopAd() {
        this.m = f.IDLE;
        this.a.b();
        a((Surface) null, false);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public void pauseAd() {
        this.m = f.PAUSED;
        this.a.a(false);
        Iterator<VideoAdPlayer.VideoAdPlayerCallback> it = this.h.iterator();
        while (it.hasNext()) {
            safedk_VideoAdPlayer$VideoAdPlayerCallback_onPause_a6ca6a7dd492208b9a837205a9e3c013(it.next());
        }
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public void resumeAd() {
        playAd();
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public void addCallback(VideoAdPlayer.VideoAdPlayerCallback videoAdPlayerCallback) {
        this.h.add(videoAdPlayerCallback);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public void removeCallback(VideoAdPlayer.VideoAdPlayerCallback videoAdPlayerCallback) {
        this.h.remove(videoAdPlayerCallback);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.AdProgressProvider
    public VideoProgressUpdate getAdProgress() {
        return ((this.a.a() == 3 || this.a.a() == 4) && this.a.d() > 0) ? safedk_VideoProgressUpdate_init_a50a97a8d5b6f383bbc62bfb85afa0ff(this.a.e(), this.a.d()) : safedk_getSField_VideoProgressUpdate_VIDEO_TIME_NOT_READY_60b9190afe561fcaf8ad8339132d4a68();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Surface surface, boolean z) {
        if (this.a != null && this.o != null) {
            if (z) {
                this.a.b(this.o, 1, surface);
            } else {
                this.a.a(this.o, 1, surface);
            }
        }
    }

    @Override // com.google.obf.hp
    public void a() {
        this.d.setVisibility(0);
        this.b.setVisibility(0);
    }

    @Override // com.google.obf.hp
    public void b() {
        this.d.setVisibility(8);
        this.b.setVisibility(4);
    }

    @Override // com.google.obf.hp
    public void c() {
        this.a.b(this.l);
        this.a.c();
        this.e.removeView(this.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        Iterator<VideoAdPlayer.VideoAdPlayerCallback> it = this.h.iterator();
        while (it.hasNext()) {
            safedk_VideoAdPlayer$VideoAdPlayerCallback_onError_1f88d3c63ab4617acc969bef455c470c(it.next());
        }
    }

    public b d() {
        return this.i;
    }

    public e e() {
        return this.j;
    }

    public c f() {
        return this.k;
    }
}
