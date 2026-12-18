package com.outfit7.talkingfriends.ad.video;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.my.target.m;
import com.my.target.v;
import com.outfit7.ads.R;
import com.outfit7.ads.barcode.AdBarcodePainter;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.clips.S2SClips;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import o7.org.nexage.sourcekit.util.HttpTools;
import o7.org.nexage.sourcekit.vast.model.TRACKING_EVENTS_TYPE;
import o7.org.nexage.sourcekit.vast.model.VASTModel;

/* JADX INFO: loaded from: classes2.dex */
public class O7VideoAdActivity extends Activity implements SurfaceHolder.Callback, Comm.O7VideoAdActivityInterface {
    private static final float BTN_RATIO = 12.0f;
    private static final int PLAY_STATE = 3;
    private boolean clickEnabled;
    private ImageButton closeButton;
    private CounterCircle counterCircle;
    private String hash;
    private int lastValidPos;
    private Handler mainHandler = new Handler(Looper.getMainLooper());
    private O7MediaPlayer mediaPlayer;
    private MuteButton muteButton;
    private int prevSurfaceHeight;
    private int prevSurfaceWidth;
    private ProgressBar progressBar;
    private ScheduledFuture progressBarTimer;
    private int quartile;
    private ImageButton replayButton;
    private int resumed;
    private RelativeLayout rootLayout;
    int startupOrientation;
    private SurfaceView surfaceView;
    private ScheduledThreadPoolExecutor timer;

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    public static void safedk_O7VideoAdActivity_startActivity_470074df66b6bf11d566462859a02231(O7VideoAdActivity p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/video/O7VideoAdActivity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        com.outfit7.funnetworks.util.Logger.debug("==1610==", "onCreate = %s", (Object) savedInstanceState);
        if (savedInstanceState != null) {
            finish();
            return;
        }
        this.startupOrientation = getResources().getConfiguration().orientation;
        setRequestedOrientation(this.startupOrientation == 1 ? 7 : 6);
        this.hash = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(getIntent(), "adInstance");
        com.outfit7.funnetworks.util.Logger.debug("==1610==", "hash = %s", (Object) this.hash);
        Comm.registerTarget(this.hash, this);
        createTimers();
        createRootLayout();
        createSurface();
        createCloseButton();
        createReplayButton();
        createMuteButton();
        createCounterCircle();
        createProgressBar();
        reportImpression();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.outfit7.funnetworks.util.Logger.debug("==1610==", "onDestroy");
        com.outfit7.funnetworks.util.Logger.debug("==1610==", "hash = %s", (Object) this.hash);
        if (this.hash != null) {
            destroyTimers();
            Comm.execJS(this.hash, "finish();");
            Comm.submitCallAsync(this.hash, new Comm.CommRunnable() { // from class: com.outfit7.talkingfriends.ad.video.O7VideoAdActivity.1
                @Override // com.outfit7.talkingfriends.ad.video.Comm.CommRunnable
                public void run(Comm.CommIF comm) {
                    ((S2SClips.LocalCommIF) comm).runDelayedClosingRoutine();
                }
            });
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        Util.enableImmersiveMode(this);
        resume();
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        pause();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (!hasFocus) {
            pause();
        } else {
            resume();
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.closeButton.isShown()) {
            reportClose();
            super.onBackPressed();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class O7MediaPlayer extends MediaPlayer implements MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener, MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnInfoListener {
        private boolean buffering;
        private boolean clearVideoTrackingPoints;
        boolean destroyed;
        private int duration;
        boolean isPrepared;
        private int seeking;

        O7MediaPlayer() {
            init();
        }

        void init() {
            setOnCompletionListener(this);
            setOnErrorListener(this);
            setOnPreparedListener(this);
            setOnVideoSizeChangedListener(this);
            setOnBufferingUpdateListener(this);
            setOnSeekCompleteListener(this);
            setOnInfoListener(this);
            setAudioStreamType(3);
            O7VideoAdActivity.this.setFingerprintBarcode();
        }

        void destroy() {
            setOnCompletionListener(null);
            setOnErrorListener(null);
            setOnPreparedListener(null);
            setOnVideoSizeChangedListener(null);
            setOnBufferingUpdateListener(null);
            setOnSeekCompleteListener(null);
            setOnInfoListener(null);
            release();
            this.destroyed = true;
        }

        boolean isPrepared() {
            return this.isPrepared;
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(final MediaPlayer mediaPlayer) {
            com.outfit7.funnetworks.util.Logger.debug("==1250==", "onCompletion");
            O7VideoAdActivity.this.mainHandler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.video.O7VideoAdActivity.O7MediaPlayer.1
                @Override // java.lang.Runnable
                public void run() {
                    int currentPos = ((O7MediaPlayer) mediaPlayer).o7GetDuration();
                    O7VideoAdActivity.this.lastValidPos = currentPos;
                    O7VideoAdActivity.this.checkQuartiles(mediaPlayer, currentPos);
                    O7VideoAdActivity.this.stop();
                    if (O7VideoAdActivity.this.closeUponCompletion()) {
                        O7VideoAdActivity.this.reportClose();
                        O7VideoAdActivity.this.finish();
                    }
                }
            });
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int what, int extra) {
            com.outfit7.funnetworks.util.Logger.debug("==1250==", v.aG);
            com.outfit7.funnetworks.util.Logger.debug("==1250==", "what = %s", (Object) Integer.valueOf(what));
            com.outfit7.funnetworks.util.Logger.debug("==1250==", "extra = %s", (Object) Integer.valueOf(extra));
            O7VideoAdActivity.this.reportError();
            O7VideoAdActivity.this.finish();
            return false;
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int width, int height) {
            com.outfit7.funnetworks.util.Logger.debug("==1250==", "onVideoSizeChanged");
            O7VideoAdActivity.this.setupSurfaceViewGeom();
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            com.outfit7.funnetworks.util.Logger.debug("==1250==", "onPrepared");
            this.isPrepared = true;
            O7VideoAdActivity.this.playVideo();
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(MediaPlayer mediaPlayer, int percent) {
            com.outfit7.funnetworks.util.Logger.debug("==1250==", "onBufferingUpdate = %s", (Object) Integer.valueOf(percent));
        }

        private void incSeekCnt() {
            this.seeking++;
        }

        private void decSeekCnt() {
            this.seeking--;
            this.clearVideoTrackingPoints = true;
        }

        private boolean isSeeking() {
            return this.seeking > 0;
        }

        private void setBuffering(boolean buffering) {
            this.buffering = buffering;
            if (!buffering) {
                this.clearVideoTrackingPoints = true;
            }
        }

        private boolean isBuffering() {
            return this.buffering;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean isBufferingOrSeeking() {
            return isSeeking() || isBuffering();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean clearVideoTrackingPoints() {
            boolean z = false;
            if (this.clearVideoTrackingPoints) {
                z = this.clearVideoTrackingPoints ? false : true;
                this.clearVideoTrackingPoints = z;
            }
            return z;
        }

        @Override // android.media.MediaPlayer
        public void seekTo(int pos) {
            com.outfit7.funnetworks.util.Logger.debug("==1250==", "seekTo = %s", (Object) Integer.valueOf(pos));
            if (pos != 0) {
                incSeekCnt();
                super.seekTo(pos);
            }
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) {
            com.outfit7.funnetworks.util.Logger.debug("==1250==", "onSeekComplete");
            decSeekCnt();
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int what, int extra) {
            com.outfit7.funnetworks.util.Logger.debug("==1250==", "onInfo");
            switch (what) {
                case 701:
                    com.outfit7.funnetworks.util.Logger.debug("==1250==", "+ buffering");
                    setBuffering(true);
                    return false;
                case 702:
                    com.outfit7.funnetworks.util.Logger.debug("==1250==", "- buffering");
                    setBuffering(false);
                    return false;
                default:
                    return false;
            }
        }

        public int o7GetDuration() {
            if (this.duration > 0) {
                return this.duration;
            }
            try {
                int duration = super.getDuration();
                this.duration = duration;
                return duration;
            } catch (IllegalStateException e) {
                com.outfit7.funnetworks.util.Logger.debug("==1250==", "", (Throwable) e);
                return 0;
            }
        }

        public boolean o7IsPlaying() {
            try {
                return super.isPlaying();
            } catch (IllegalStateException e) {
                com.outfit7.funnetworks.util.Logger.debug("==1250==", "", (Throwable) e);
                return false;
            }
        }

        public void o7Stop() {
            try {
                super.stop();
            } catch (IllegalStateException e) {
                com.outfit7.funnetworks.util.Logger.debug("==1250==", "", (Throwable) e);
            }
        }

        public int o7GetCurrentPosition() {
            try {
                return super.getCurrentPosition();
            } catch (IllegalStateException e) {
                com.outfit7.funnetworks.util.Logger.debug("==1250==", "", (Throwable) e);
                return 0;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupSurfaceViewGeom() {
        int videoWidth;
        int videoHeight;
        if (this.mediaPlayer != null && !this.mediaPlayer.destroyed && (videoWidth = this.mediaPlayer.getVideoWidth()) != 0 && (videoHeight = this.mediaPlayer.getVideoHeight()) != 0) {
            float videoAspect = (videoWidth * 1.0f) / videoHeight;
            int surfaceWidth = this.rootLayout.getWidth();
            int surfaceHeight = this.rootLayout.getHeight();
            float surfaceAspect = (surfaceWidth * 1.0f) / surfaceHeight;
            com.outfit7.funnetworks.util.Logger.debug("==1250==", "setupSurfaceViewGeom");
            com.outfit7.funnetworks.util.Logger.debug("==1250==", "vw = %s", (Object) Integer.valueOf(videoWidth));
            com.outfit7.funnetworks.util.Logger.debug("==1250==", "vh = %s", (Object) Integer.valueOf(videoHeight));
            com.outfit7.funnetworks.util.Logger.debug("==1250==", "sw = %s", (Object) Integer.valueOf(surfaceWidth));
            com.outfit7.funnetworks.util.Logger.debug("==1250==", "sh = %s", (Object) Integer.valueOf(surfaceHeight));
            if (videoAspect > surfaceAspect) {
                surfaceHeight = (int) (surfaceWidth / videoAspect);
            } else {
                surfaceWidth = (int) (surfaceHeight * videoAspect);
            }
            if (surfaceWidth == this.prevSurfaceWidth && surfaceHeight == this.prevSurfaceHeight) {
                com.outfit7.funnetworks.util.Logger.debug("==1250==", "No need to change surface geom");
                return;
            }
            if ((videoAspect - 1.0f) * (surfaceAspect - 1.0f) < 0.0f) {
                setRequestedOrientation(this.startupOrientation == 1 ? 6 : 7);
                com.outfit7.funnetworks.util.Logger.debug("==1250==", "Changing orientation to landscape");
                return;
            }
            this.prevSurfaceWidth = surfaceWidth;
            this.prevSurfaceHeight = surfaceHeight;
            if ((videoAspect - 1.0f) * (surfaceAspect - 1.0f) > 0.0f) {
                com.outfit7.funnetworks.util.Logger.debug("==1250==", "Video and screen both have the same orientation");
                reportEnterFullScreen();
            }
            RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) this.surfaceView.getLayoutParams();
            params.width = surfaceWidth;
            params.height = surfaceHeight;
            params.addRule(13);
            this.surfaceView.setLayoutParams(params);
            this.surfaceView.getHolder().setFixedSize(surfaceWidth, surfaceHeight);
            com.outfit7.funnetworks.util.Logger.debug("==1250==", "w = %s", (Object) Integer.valueOf(surfaceWidth));
            com.outfit7.funnetworks.util.Logger.debug("==1250==", "h = %s", (Object) Integer.valueOf(surfaceHeight));
        }
    }

    private void createRootLayout() {
        this.rootLayout = new RelativeLayout(this) { // from class: com.outfit7.talkingfriends.ad.video.O7VideoAdActivity.2
            @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
            protected void onLayout(boolean changed, int l, int t, int r, int b) {
                super.onLayout(changed, l, t, r, b);
                if (changed) {
                    com.outfit7.funnetworks.util.Logger.debug("==1250==", "onLayout");
                    O7VideoAdActivity.this.setupSurfaceViewGeom();
                }
            }
        };
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
        this.rootLayout.setLayoutParams(params);
        setContentView(this.rootLayout);
        this.rootLayout.setOnClickListener(new View.OnClickListener() { // from class: com.outfit7.talkingfriends.ad.video.O7VideoAdActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                com.outfit7.funnetworks.util.Logger.debug("==1250==", "onClick");
                if (O7VideoAdActivity.this.clickEnabled) {
                    O7VideoAdActivity.this.clicked();
                }
            }
        });
    }

    private void createSurface() {
        this.surfaceView = new SurfaceView(this);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(1, 1);
        this.surfaceView.setLayoutParams(params);
        SurfaceHolder surfaceHolder = this.surfaceView.getHolder();
        surfaceHolder.addCallback(this);
        surfaceHolder.setType(3);
        RelativeLayout relativeLayout = this.rootLayout;
        SurfaceView surfaceView = this.surfaceView;
        if (surfaceView != null) {
            relativeLayout.addView(surfaceView);
        }
    }

    private void createCloseButton() {
        this.closeButton = new ImageButton(this) { // from class: com.outfit7.talkingfriends.ad.video.O7VideoAdActivity.4
            private int size;

            {
                RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
                params.addRule(11);
                setLayoutParams(params);
                setScaleType(ImageView.ScaleType.FIT_XY);
                setPadding(0, 0, 0, 0);
            }

            @Override // android.widget.ImageView, android.view.View
            protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                if (this.size == 0) {
                    int parentWidth = View.MeasureSpec.getSize(widthMeasureSpec);
                    int parentHeight = View.MeasureSpec.getSize(heightMeasureSpec);
                    this.size = (int) (Math.min(parentWidth, parentHeight) / O7VideoAdActivity.BTN_RATIO);
                    com.outfit7.funnetworks.util.Logger.debug("==1250==", "parentWidth = %s", (Object) Integer.valueOf(parentWidth));
                    com.outfit7.funnetworks.util.Logger.debug("==1250==", "parentHeight = %s", (Object) Integer.valueOf(parentHeight));
                    com.outfit7.funnetworks.util.Logger.debug("==1250==", "size = %s", (Object) Integer.valueOf(this.size));
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.size, 1073741824), View.MeasureSpec.makeMeasureSpec(this.size, 1073741824));
            }
        };
        final PorterDuffColorFilter pressedColorFilter = new PorterDuffColorFilter(-7829368, PorterDuff.Mode.MULTIPLY);
        this.closeButton.setOnTouchListener(new View.OnTouchListener() { // from class: com.outfit7.talkingfriends.ad.video.O7VideoAdActivity.5
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                if (event.getPointerId(0) != 0) {
                    return true;
                }
                int action = event.getAction();
                int actionCode = action & 255;
                switch (actionCode) {
                    case 0:
                        ((ImageView) v).setColorFilter(pressedColorFilter);
                        return false;
                    case 1:
                        ((ImageView) v).setColorFilter((ColorFilter) null);
                        return false;
                    case 2:
                    case 4:
                    default:
                        return false;
                    case 3:
                    case 5:
                        ((ImageView) v).setColorFilter((ColorFilter) null);
                        return false;
                }
            }
        });
        Drawable d = getResources().getDrawable(R.drawable.o7clips_btn_close);
        this.closeButton.setImageDrawable(d);
        this.closeButton.setBackgroundColor(0);
        this.closeButton.setVisibility(0);
        this.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.outfit7.talkingfriends.ad.video.O7VideoAdActivity.6
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                O7VideoAdActivity.this.reportClose();
                O7VideoAdActivity.this.finish();
            }
        });
        disableCloseButton();
        RelativeLayout relativeLayout = this.rootLayout;
        ImageButton imageButton = this.closeButton;
        if (imageButton != null) {
            relativeLayout.addView(imageButton);
        }
    }

    private void createReplayButton() {
        this.replayButton = new ImageButton(this) { // from class: com.outfit7.talkingfriends.ad.video.O7VideoAdActivity.7
            private int size;

            {
                RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
                params.addRule(9);
                setLayoutParams(params);
                setScaleType(ImageView.ScaleType.FIT_XY);
                setPadding(0, 0, 0, 0);
            }

            @Override // android.widget.ImageView, android.view.View
            protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                if (this.size == 0) {
                    int parentWidth = View.MeasureSpec.getSize(widthMeasureSpec);
                    int parentHeight = View.MeasureSpec.getSize(heightMeasureSpec);
                    this.size = (int) (Math.min(parentWidth, parentHeight) / O7VideoAdActivity.BTN_RATIO);
                    com.outfit7.funnetworks.util.Logger.debug("==1250==", "parentWidth = %s", (Object) Integer.valueOf(parentWidth));
                    com.outfit7.funnetworks.util.Logger.debug("==1250==", "parentHeight = %s", (Object) Integer.valueOf(parentHeight));
                    com.outfit7.funnetworks.util.Logger.debug("==1250==", "size = %s", (Object) Integer.valueOf(this.size));
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.size, 1073741824), View.MeasureSpec.makeMeasureSpec(this.size, 1073741824));
            }
        };
        final PorterDuffColorFilter pressedColorFilter = new PorterDuffColorFilter(-7829368, PorterDuff.Mode.MULTIPLY);
        this.replayButton.setOnTouchListener(new View.OnTouchListener() { // from class: com.outfit7.talkingfriends.ad.video.O7VideoAdActivity.8
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                if (event.getPointerId(0) != 0) {
                    return true;
                }
                int action = event.getAction();
                int actionCode = action & 255;
                switch (actionCode) {
                    case 0:
                        ((ImageView) v).setColorFilter(pressedColorFilter);
                        return false;
                    case 1:
                        ((ImageView) v).setColorFilter((ColorFilter) null);
                        return false;
                    case 2:
                    case 4:
                    default:
                        return false;
                    case 3:
                    case 5:
                        ((ImageView) v).setColorFilter((ColorFilter) null);
                        return false;
                }
            }
        });
        Drawable d = getResources().getDrawable(R.drawable.o7clips_btn_reload);
        this.replayButton.setImageDrawable(d);
        this.replayButton.setBackgroundColor(0);
        this.replayButton.setVisibility(0);
        this.replayButton.setOnClickListener(new View.OnClickListener() { // from class: com.outfit7.talkingfriends.ad.video.O7VideoAdActivity.9
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                O7VideoAdActivity.this.replay();
            }
        });
        disableReplayButton();
        RelativeLayout relativeLayout = this.rootLayout;
        ImageButton imageButton = this.replayButton;
        if (imageButton != null) {
            relativeLayout.addView(imageButton);
        }
    }

    private class MuteButton extends ImageButton {
        private boolean mute;
        private int size;

        /* JADX INFO: Access modifiers changed from: private */
        public void drawButton() {
            Drawable d = getResources().getDrawable(this.mute ? R.drawable.o7clips_btn_sound_off : R.drawable.o7clips_btn_sound_on);
            setImageDrawable(d);
        }

        MuteButton() {
            super(O7VideoAdActivity.this);
            RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
            params.addRule(9);
            params.addRule(12);
            setLayoutParams(params);
            setScaleType(ImageView.ScaleType.FIT_XY);
            setPadding(0, 0, 0, 0);
            drawButton();
            setBackgroundColor(0);
            setVisibility(0);
            setOnClickListener(new View.OnClickListener() { // from class: com.outfit7.talkingfriends.ad.video.O7VideoAdActivity.MuteButton.1
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    MuteButton.this.mute = !MuteButton.this.mute;
                    MuteButton.this.setupMute();
                    MuteButton.this.drawButton();
                }
            });
            final PorterDuffColorFilter pressedColorFilter = new PorterDuffColorFilter(-7829368, PorterDuff.Mode.MULTIPLY);
            setOnTouchListener(new View.OnTouchListener() { // from class: com.outfit7.talkingfriends.ad.video.O7VideoAdActivity.MuteButton.2
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View v, MotionEvent event) {
                    if (event.getPointerId(0) != 0) {
                        return true;
                    }
                    int action = event.getAction();
                    int actionCode = action & 255;
                    switch (actionCode) {
                        case 0:
                            ((ImageView) v).setColorFilter(pressedColorFilter);
                            return false;
                        case 1:
                            ((ImageView) v).setColorFilter((ColorFilter) null);
                            return false;
                        case 2:
                        case 4:
                        default:
                            return false;
                        case 3:
                        case 5:
                            ((ImageView) v).setColorFilter((ColorFilter) null);
                            return false;
                    }
                }
            });
        }

        void setupMute() {
            if (this.mute) {
                O7VideoAdActivity.this.mediaPlayer.setVolume(0.0f, 0.0f);
            } else {
                O7VideoAdActivity.this.mediaPlayer.setVolume(1.0f, 1.0f);
            }
        }

        @Override // android.widget.ImageView, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            if (this.size == 0) {
                int parentWidth = View.MeasureSpec.getSize(widthMeasureSpec);
                int parentHeight = View.MeasureSpec.getSize(heightMeasureSpec);
                this.size = (int) (Math.min(parentWidth, parentHeight) / O7VideoAdActivity.BTN_RATIO);
                com.outfit7.funnetworks.util.Logger.debug("==1250==", "parentWidth = %s", (Object) Integer.valueOf(parentWidth));
                com.outfit7.funnetworks.util.Logger.debug("==1250==", "parentHeight = %s", (Object) Integer.valueOf(parentHeight));
                com.outfit7.funnetworks.util.Logger.debug("==1250==", "size = %s", (Object) Integer.valueOf(this.size));
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.size, 1073741824), View.MeasureSpec.makeMeasureSpec(this.size, 1073741824));
        }
    }

    private void createMuteButton() {
        this.muteButton = new MuteButton();
        RelativeLayout relativeLayout = this.rootLayout;
        MuteButton muteButton = this.muteButton;
        if (muteButton != null) {
            relativeLayout.addView(muteButton);
        }
    }

    @Override // com.outfit7.talkingfriends.ad.video.Comm.O7VideoAdActivityInterface
    public void enableMuteButton() {
        this.mainHandler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.video.O7VideoAdActivity.10
            @Override // java.lang.Runnable
            public void run() {
                O7VideoAdActivity.this.muteButton.setVisibility(0);
            }
        });
    }

    @Override // com.outfit7.talkingfriends.ad.video.Comm.O7VideoAdActivityInterface
    public void disableMuteButton() {
        this.mainHandler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.video.O7VideoAdActivity.11
            @Override // java.lang.Runnable
            public void run() {
                O7VideoAdActivity.this.muteButton.setVisibility(8);
            }
        });
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class CounterCircle extends RelativeLayout {
        private TextView remaining;
        private int size;

        private void setupBgnd() {
            ImageView iv = new ImageView(O7VideoAdActivity.this);
            RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
            iv.setLayoutParams(params);
            iv.setScaleType(ImageView.ScaleType.FIT_XY);
            Drawable d = getResources().getDrawable(R.drawable.o7clips_counter_circle);
            iv.setImageDrawable(d);
            if (iv != null) {
                addView(iv);
            }
        }

        private void setupCounter() {
            this.remaining = new TextView(O7VideoAdActivity.this);
            RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-2, -2);
            params.addRule(13);
            this.remaining.setLayoutParams(params);
            this.remaining.setTextColor(-1);
            this.remaining.setTypeface(Typeface.MONOSPACE);
            TextView textView = this.remaining;
            if (textView != null) {
                addView(textView);
            }
        }

        CounterCircle() {
            super(O7VideoAdActivity.this);
            RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
            params.addRule(11);
            params.addRule(12);
            setLayoutParams(params);
            setBackgroundColor(0);
            setVisibility(0);
            setupBgnd();
            setupCounter();
        }

        @Override // android.widget.RelativeLayout, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            if (this.size == 0) {
                int parentWidth = View.MeasureSpec.getSize(widthMeasureSpec);
                int parentHeight = View.MeasureSpec.getSize(heightMeasureSpec);
                this.size = (int) (Math.min(parentWidth, parentHeight) / O7VideoAdActivity.BTN_RATIO);
                com.outfit7.funnetworks.util.Logger.debug("==1250==", "parentWidth = %s", (Object) Integer.valueOf(parentWidth));
                com.outfit7.funnetworks.util.Logger.debug("==1250==", "parentHeight = %s", (Object) Integer.valueOf(parentHeight));
                com.outfit7.funnetworks.util.Logger.debug("==1250==", "size = %s", (Object) Integer.valueOf(this.size));
                setText("00");
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.size, 1073741824), View.MeasureSpec.makeMeasureSpec(this.size, 1073741824));
        }

        void setText(String text) {
            int len = text.length();
            this.remaining.setTextSize(0, this.size / ((((len - 2.0f) * 0.6666667f) + 2.0f) + 0.5f));
            this.remaining.setText(text);
        }
    }

    private void createCounterCircle() {
        this.counterCircle = new CounterCircle();
        RelativeLayout relativeLayout = this.rootLayout;
        CounterCircle counterCircle = this.counterCircle;
        if (counterCircle != null) {
            relativeLayout.addView(counterCircle);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stop() {
        com.outfit7.funnetworks.util.Logger.debug("==1250==", m.ax);
        Comm.execJS(this.hash, "playerStopped();");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replay() {
        com.outfit7.funnetworks.util.Logger.debug("==1250==", "reportPrepare");
        Comm.execJS(this.hash, "replay();");
        this.lastValidPos = 0;
        playVideo();
    }

    @Override // com.outfit7.talkingfriends.ad.video.Comm.O7VideoAdActivityInterface
    public void enableCloseButton() {
        this.mainHandler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.video.O7VideoAdActivity.12
            @Override // java.lang.Runnable
            public void run() {
                AlphaAnimation anim = new AlphaAnimation(0.0f, 1.0f);
                anim.setDuration(1000L);
                anim.setAnimationListener(new Animation.AnimationListener() { // from class: com.outfit7.talkingfriends.ad.video.O7VideoAdActivity.12.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                        O7VideoAdActivity.this.closeButton.setVisibility(0);
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }
                });
                O7VideoAdActivity.this.closeButton.startAnimation(anim);
            }
        });
    }

    public void disableCloseButton() {
        this.mainHandler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.video.O7VideoAdActivity.13
            @Override // java.lang.Runnable
            public void run() {
                O7VideoAdActivity.this.closeButton.setVisibility(8);
            }
        });
    }

    @Override // com.outfit7.talkingfriends.ad.video.Comm.O7VideoAdActivityInterface
    public void enableReplayButton() {
        this.mainHandler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.video.O7VideoAdActivity.14
            @Override // java.lang.Runnable
            public void run() {
                O7VideoAdActivity.this.replayButton.setVisibility(0);
            }
        });
    }

    @Override // com.outfit7.talkingfriends.ad.video.Comm.O7VideoAdActivityInterface
    public void disableReplayButton() {
        this.mainHandler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.video.O7VideoAdActivity.15
            @Override // java.lang.Runnable
            public void run() {
                O7VideoAdActivity.this.replayButton.setVisibility(8);
            }
        });
    }

    @Override // com.outfit7.talkingfriends.ad.video.Comm.O7VideoAdActivityInterface
    public void enableClick() {
        this.mainHandler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.video.O7VideoAdActivity.16
            @Override // java.lang.Runnable
            public void run() {
                O7VideoAdActivity.this.clickEnabled = true;
            }
        });
    }

    private void createTimers() {
        this.timer = new ScheduledThreadPoolExecutor(10);
    }

    private void destroyTimers() {
        this.timer.shutdown();
    }

    private void createProgressBar() {
        this.progressBar = new ProgressBar(this);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-2, -2);
        params.addRule(13);
        this.progressBar.setLayoutParams(params);
        RelativeLayout relativeLayout = this.rootLayout;
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null) {
            relativeLayout.addView(progressBar);
        }
    }

    /* JADX INFO: renamed from: com.outfit7.talkingfriends.ad.video.O7VideoAdActivity$17, reason: invalid class name */
    class AnonymousClass17 implements Runnable {
        private static final int MAX_VIDEO_TRACKING_POINTS = 20;
        O7MediaPlayer mp;
        private LinkedList<Integer> videoProgressTracker = new LinkedList<>();

        AnonymousClass17() {
            this.mp = O7VideoAdActivity.this.mediaPlayer;
        }

        @Override // java.lang.Runnable
        public void run() {
            O7VideoAdActivity.this.mainHandler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.video.O7VideoAdActivity.17.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (AnonymousClass17.this.mp != null) {
                            if (AnonymousClass17.this.mp.clearVideoTrackingPoints()) {
                                AnonymousClass17.this.videoProgressTracker.clear();
                            }
                            if (AnonymousClass17.this.mp.o7IsPlaying()) {
                                int currentPos = AnonymousClass17.this.mp.o7GetCurrentPosition();
                                com.outfit7.funnetworks.util.Logger.debug("==993==", "videoProgressTracker = %s", (Object) AnonymousClass17.this.videoProgressTracker);
                                if (AnonymousClass17.this.videoProgressTracker.size() == 20) {
                                    int firstPosition = ((Integer) AnonymousClass17.this.videoProgressTracker.removeFirst()).intValue();
                                    int lastPosition = ((Integer) AnonymousClass17.this.videoProgressTracker.getLast()).intValue();
                                    if (lastPosition == firstPosition) {
                                        O7VideoAdActivity.this.reportClose();
                                        O7VideoAdActivity.this.finish();
                                        return;
                                    }
                                }
                                boolean bufferingOrSeeking = AnonymousClass17.this.mp.isBufferingOrSeeking();
                                com.outfit7.funnetworks.util.Logger.debug("==993==", "isBufferingOrSeeking = %s", (Object) Boolean.valueOf(bufferingOrSeeking));
                                if (bufferingOrSeeking) {
                                    AnonymousClass17.this.videoProgressTracker.clear();
                                } else {
                                    AnonymousClass17.this.videoProgressTracker.addLast(Integer.valueOf(currentPos));
                                }
                                O7VideoAdActivity.this.setCounter(AnonymousClass17.this.mp.o7GetDuration() - currentPos);
                                if (O7VideoAdActivity.this.progressBar.isShown()) {
                                    O7VideoAdActivity.this.progressBar.setVisibility(8);
                                }
                                O7VideoAdActivity.this.checkQuartiles(AnonymousClass17.this.mp, currentPos);
                                O7VideoAdActivity.this.lastValidPos = currentPos;
                            }
                        }
                    } catch (IllegalStateException e) {
                        com.outfit7.funnetworks.util.Logger.debug("==950==", "", (Throwable) e);
                    }
                }
            });
        }
    }

    private void startProgressBarTimer() {
        stopProgressBarTimer();
        this.progressBarTimer = this.timer.scheduleAtFixedRate(new AnonymousClass17(), 0L, 250L, TimeUnit.MILLISECONDS);
    }

    private void reportStart() {
        com.outfit7.funnetworks.util.Logger.debug("==1250==", "reportStart");
        VASTModel vastModel = Comm.getVastModel(this.hash);
        List<String> urls = vastModel.getTrackingUrls().get(TRACKING_EVENTS_TYPE.creativeView);
        fireUrls(urls);
        List<String> urls2 = vastModel.getTrackingUrls().get(TRACKING_EVENTS_TYPE.start);
        fireUrls(urls2);
        Comm.execJS(this.hash, "start();");
    }

    private void reportFirstQuartile() {
        com.outfit7.funnetworks.util.Logger.debug("==1250==", "reportFirstQuartile");
        VASTModel vastModel = Comm.getVastModel(this.hash);
        List<String> urls = vastModel.getTrackingUrls().get(TRACKING_EVENTS_TYPE.firstQuartile);
        fireUrls(urls);
        Comm.execJS(this.hash, "firstQuartile();");
    }

    private void reportSecondQuartile() {
        com.outfit7.funnetworks.util.Logger.debug("==1250==", "reportSecondQuartile");
        VASTModel vastModel = Comm.getVastModel(this.hash);
        List<String> urls = vastModel.getTrackingUrls().get(TRACKING_EVENTS_TYPE.midpoint);
        fireUrls(urls);
        Comm.execJS(this.hash, "secondQuartile();");
    }

    private void reportThirdQuartile() {
        com.outfit7.funnetworks.util.Logger.debug("==1250==", "reportThirdQuartile");
        VASTModel vastModel = Comm.getVastModel(this.hash);
        List<String> urls = vastModel.getTrackingUrls().get(TRACKING_EVENTS_TYPE.thirdQuartile);
        fireUrls(urls);
        Comm.execJS(this.hash, "thirdQuartile();");
    }

    private void reportCompletion() {
        com.outfit7.funnetworks.util.Logger.debug("==1250==", "reportCompletion");
        VASTModel vastModel = Comm.getVastModel(this.hash);
        List<String> urls = vastModel.getTrackingUrls().get(TRACKING_EVENTS_TYPE.complete);
        fireUrls(urls);
        Comm.execJS(this.hash, "completed();");
    }

    private void reportPause() {
        com.outfit7.funnetworks.util.Logger.debug("==1250==", "reportPause");
        VASTModel vastModel = Comm.getVastModel(this.hash);
        List<String> urls = vastModel.getTrackingUrls().get(TRACKING_EVENTS_TYPE.pause);
        fireUrls(urls);
        Comm.execJS(this.hash, "pause();");
    }

    private void reportResume() {
        com.outfit7.funnetworks.util.Logger.debug("==1250==", "reportResume");
        VASTModel vastModel = Comm.getVastModel(this.hash);
        List<String> urls = vastModel.getTrackingUrls().get(TRACKING_EVENTS_TYPE.resume);
        fireUrls(urls);
        Comm.execJS(this.hash, "resume();");
    }

    private void reportEnterFullScreen() {
        com.outfit7.funnetworks.util.Logger.debug("==1250==", "reportEnterFullScreen");
        VASTModel vastModel = Comm.getVastModel(this.hash);
        List<String> urls = vastModel.getTrackingUrls().get(TRACKING_EVENTS_TYPE.fullscreen);
        fireUrls(urls);
        Comm.execJS(this.hash, "fullScreen();");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportClose() {
        com.outfit7.funnetworks.util.Logger.debug("==1250==", "reportClose");
        VASTModel vastModel = Comm.getVastModel(this.hash);
        List<String> urls = vastModel.getTrackingUrls().get(TRACKING_EVENTS_TYPE.close);
        fireUrls(urls);
        Comm.execJS(this.hash, "close();");
    }

    private void reportImpression() {
        com.outfit7.funnetworks.util.Logger.debug("==1250==", "reportImpression");
        VASTModel vastModel = Comm.getVastModel(this.hash);
        List<String> urls = vastModel.getImpressions();
        fireUrls(urls);
        Comm.execJS(this.hash, "impression();");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportError() {
        com.outfit7.funnetworks.util.Logger.debug("==1250==", "reportError");
        VASTModel vastModel = Comm.getVastModel(this.hash);
        List<String> urls = vastModel.getErrorUrl();
        fireUrls(urls);
        Comm.execJS(this.hash, "error();");
    }

    private void reportClick() {
        com.outfit7.funnetworks.util.Logger.debug("==1250==", "reportClick");
        VASTModel vastModel = Comm.getVastModel(this.hash);
        List<String> urls = vastModel.getVideoClicks().getClickTracking();
        fireUrls(urls);
        Comm.execJS(this.hash, "click();");
    }

    public static void fireUrls(List<String> urls) {
        if (urls != null) {
            for (String url : urls) {
                com.outfit7.funnetworks.util.Logger.debug("==1234==", "firing url = %s", (Object) url);
                HttpTools.httpGetURL(url);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkQuartiles(MediaPlayer mediaPlayer, int currentPos) {
        int duration = ((O7MediaPlayer) mediaPlayer).o7GetDuration();
        if (duration != 0) {
            int percentage = (currentPos * 100) / duration;
            if (percentage >= this.quartile * 25) {
                switch (this.quartile) {
                    case 0:
                        reportStart();
                        break;
                    case 1:
                        reportFirstQuartile();
                        break;
                    case 2:
                        reportSecondQuartile();
                        break;
                    case 3:
                        reportThirdQuartile();
                        break;
                    case 4:
                        reportCompletion();
                        break;
                }
                com.outfit7.funnetworks.util.Logger.debug("==990==", "quartile = %s", (Object) Integer.valueOf(this.quartile));
                this.quartile++;
            }
        }
    }

    private void stopProgressBarTimer() {
        if (this.progressBarTimer != null) {
            this.progressBarTimer.cancel(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCounter(int position) {
        if (position < 0) {
            position = 0;
        }
        this.counterCircle.setText("" + formatInterval(position));
    }

    private static String formatInterval(long l) {
        long hr = TimeUnit.MILLISECONDS.toHours(l);
        long min = TimeUnit.MILLISECONDS.toMinutes(l - TimeUnit.HOURS.toMillis(hr));
        long sec = TimeUnit.MILLISECONDS.toSeconds((l - TimeUnit.HOURS.toMillis(hr)) - TimeUnit.MINUTES.toMillis(min));
        if (hr > 0) {
            return String.format("%02d:%02d:%02d", Long.valueOf(hr), Long.valueOf(min), Long.valueOf(sec));
        }
        return min > 0 ? String.format("%02d:%02d", Long.valueOf(min), Long.valueOf(sec)) : String.format("%02d", Long.valueOf(sec));
    }

    private void createMediaPlayer() {
        this.mediaPlayer = new O7MediaPlayer();
    }

    private void resume() {
        int i = this.resumed + 1;
        this.resumed = i;
        if (i == 3) {
            this.progressBar.setVisibility(0);
            createMediaPlayer();
            this.mediaPlayer.setDisplay(this.surfaceView.getHolder());
            prepareVideo();
            this.muteButton.setupMute();
        }
    }

    private void pause() {
        int i = this.resumed;
        this.resumed = i - 1;
        if (i == 3) {
            destroyMediaPlayer();
            disableReplayButton();
        }
    }

    private void destroyMediaPlayer() {
        stopProgressBarTimer();
        if (this.mediaPlayer.o7IsPlaying()) {
            this.mediaPlayer.o7Stop();
        }
        this.mediaPlayer.destroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playVideo() {
        startProgressBarTimer();
        this.mediaPlayer.seekTo(this.lastValidPos);
        this.mediaPlayer.start();
        Comm.execJS(this.hash, "playerStarted();");
    }

    private void prepareVideo() {
        try {
            String url = Comm.getMediaUrl(this.hash);
            com.outfit7.funnetworks.util.Logger.debug("==1250==", "media url = %s", (Object) url);
            this.mediaPlayer.setDataSource(url);
            this.mediaPlayer.prepareAsync();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder holder) {
        com.outfit7.funnetworks.util.Logger.debug("==1250==", "surfaceCreated");
        resume();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int format, int width, int height) {
        com.outfit7.funnetworks.util.Logger.debug("==1250==", "surfaceChanged");
        com.outfit7.funnetworks.util.Logger.debug("==1250==", "w = %s", (Object) Integer.valueOf(width));
        com.outfit7.funnetworks.util.Logger.debug("==1250==", "h = %s", (Object) Integer.valueOf(height));
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        com.outfit7.funnetworks.util.Logger.debug("==1250==", "surfaceDestroyed");
        pause();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clicked() {
        VASTModel vastModel = Comm.getVastModel(this.hash);
        String clickThroughUrl = vastModel.getVideoClicks().getClickThrough();
        try {
            Uri uri = Uri.parse(clickThroughUrl);
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            ResolveInfo resolvable = getPackageManager().resolveActivity(intent, 32);
            if (resolvable != null) {
                reportClick();
                safedk_O7VideoAdActivity_startActivity_470074df66b6bf11d566462859a02231(this, intent);
                finish();
            }
        } catch (Exception e) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean closeUponCompletion() {
        return Comm.closeUponCompletion(this.hash);
    }

    private String getClickUrl() {
        return Comm.getClickUrl(this.hash);
    }

    @Override // com.outfit7.talkingfriends.ad.video.Comm.O7VideoAdActivityInterface
    public void close() {
        reportClose();
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:15:0x0068  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public void setFingerprintBarcode() {
        LinearLayout barCode;
        RelativeLayout relativeLayout;
        int fingerPrint = Comm.getFingerprint(this.hash);
        com.outfit7.funnetworks.util.Logger.debug("==fingerprint==", "fingerPrint = %s", (Object) Integer.valueOf(fingerPrint));
        if (fingerPrint != 0) {
            RelativeLayout barCodeContainer = new RelativeLayout(this);
            RelativeLayout.LayoutParams lp = new RelativeLayout.LayoutParams(-1, 2);
            lp.addRule(10);
            barCodeContainer.setLayoutParams(lp);
            barCodeContainer.setBackgroundColor(-16777216);
            boolean useExtendedBarcode = Comm.getUseExtendedBarcode(this.hash);
            com.outfit7.funnetworks.util.Logger.debug("==800==", "O7VideoADActivity useExtendedBarcode = %s", (Object) Boolean.valueOf(useExtendedBarcode));
            if (useExtendedBarcode) {
                barCode = AdBarcodePainter.setupExtendedBarCode(this, fingerPrint, Comm.isRewarded(this.hash) ? 3 : 2, Comm.getPayload(this.hash), Comm.getTimestamp(this.hash));
                if (barCode != null) {
                }
                relativeLayout = this.rootLayout;
                if (barCodeContainer != null) {
                    relativeLayout.addView(barCodeContainer);
                }
            }
            barCode = AdBarcodePainter.setupShortBarCode(this, fingerPrint);
            barCodeContainer.addView(barCode);
            relativeLayout = this.rootLayout;
            if (barCodeContainer != null) {
                relativeLayout.addView(barCodeContainer);
            }
        }
    }

    @Override // com.outfit7.talkingfriends.ad.video.Comm.O7VideoAdActivityInterface
    public Context getContext() {
        return this;
    }

    @Override // com.outfit7.talkingfriends.ad.video.Comm.O7VideoAdActivityInterface
    public void makeBlank() {
        this.mainHandler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.video.O7VideoAdActivity.18
            @Override // java.lang.Runnable
            public void run() {
                O7VideoAdActivity.this.rootLayout.setVisibility(8);
            }
        });
    }
}
