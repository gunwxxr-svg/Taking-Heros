package iqzone;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneThreadBridge;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: VideoPlayer.java */
/* JADX INFO: loaded from: classes3.dex */
public class fb {
    private static final Logger a = null;
    private final Executor b;
    private volatile boolean c;
    private volatile int d;
    private final int e;
    private final int f;
    private final Runnable g;
    private final ViewGroup h;
    private final ex i;
    private final Executor j;
    private final Handler k;
    private final Context l;
    private final nj m;
    private kw<Void, Void> n;
    private final int o;
    private final View p;
    private kw<Void, fb> q;
    private kw<Void, fb> r;
    private final ImageButton s;
    private kw<Void, Void> t;
    private final boolean u;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/fb;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/fb;-><clinit>()V");
            safedk_fb_clinit_07170d54c454c32051988c9f850bdfe4();
            startTimeStats.stopMeasure("Liqzone/fb;-><clinit>()V");
        }
    }

    static void safedk_fb_clinit_07170d54c454c32051988c9f850bdfe4() {
        a = LoggerFactory.getLogger(fb.class);
    }

    public fb(Context context, fj iqzoneContext, Uri uri, kw<Void, Void> onClose, ViewGroup holder, Handler handler, ExecutorService bulk, kw<Void, Void> onClick, int marginTop, boolean withButtons) {
        this(context, iqzoneContext, uri, onClose, holder, handler, bulk, onClick, null, null, new kw<Void, Void>() { // from class: iqzone.fb.11
            @Override // iqzone.kw
            public Void a(Void value) {
                return null;
            }
        }, marginTop, withButtons);
    }

    public fb(final Context context, fj iqzoneContext, Uri uri, kw<Void, Void> onClose, final ViewGroup holder, final Handler handler, ExecutorService bulk, final kw<Void, Void> onClickHandler, final kw<Void, fb> onPrepared, kw<Void, fb> onComplete, final kw<Void, Void> onErrorCallback, int marginTop, final boolean withButtons) {
        this.r = onComplete;
        this.n = onClickHandler;
        this.q = onPrepared;
        this.h = holder;
        this.k = handler;
        this.l = context;
        this.o = marginTop;
        this.u = withButtons;
        this.j = new lf(bulk);
        this.b = kz.a(bulk, bulk, 1);
        this.i = new ex(iqzoneContext);
        this.p = new fa(iqzoneContext, context, marginTop, bulk).a();
        this.m = (nj) this.p.findViewById(ey.d);
        this.m.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: iqzone.fb.12
            @Override // android.media.MediaPlayer.OnErrorListener
            public boolean onError(MediaPlayer mp, int what, int extra) {
                onErrorCallback.a(null);
                Toast.makeText(context, "ERROR WITH VIDEO", 1).show();
                return false;
            }
        });
        if (onPrepared != null) {
            this.m.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: iqzone.fb.13
                @Override // android.media.MediaPlayer.OnPreparedListener
                public void onPrepared(MediaPlayer arg0) {
                    onPrepared.a(fb.this);
                }
            });
        }
        ImageButton info = (ImageButton) this.p.findViewById(ey.f);
        final TextView progressTime = (TextView) this.p.findViewById(ey.m);
        final SeekBar progressBar = (SeekBar) this.p.findViewById(ey.h);
        final SeekBar volumeBar = (SeekBar) this.p.findViewById(ey.s);
        volumeBar.setMax(100);
        volumeBar.setVisibility(8);
        this.c = false;
        if (this.n == null) {
            info.setVisibility(8);
        } else {
            info.setOnClickListener(new View.OnClickListener() { // from class: iqzone.fb.14
                private long f;

                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    Runnable launch = new Runnable() { // from class: iqzone.fb.14.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (onClickHandler != null) {
                                onClickHandler.a(null);
                            }
                        }
                    };
                    long timeSince = System.currentTimeMillis() - this.f;
                    if (timeSince < DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) {
                        holder.removeAllViews();
                        ViewGroup viewGroup = holder;
                        View viewA = new ez(context).a();
                        if (viewA != null) {
                            viewGroup.addView(viewA);
                        }
                        handler.postDelayed(launch, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS - timeSince);
                        return;
                    }
                    launch.run();
                }
            });
        }
        final View buttonsBottom = this.p.findViewById(ey.g);
        a.debug("withButtons in vidplayer" + withButtons);
        if (withButtons) {
            buttonsBottom.setVisibility(0);
        } else {
            buttonsBottom.setVisibility(8);
        }
        final AudioManager mgr = (AudioManager) context.getSystemService("audio");
        if (((int) (((double) mgr.getStreamMaxVolume(3)) * 0.1d)) == 0) {
            this.f = 1;
        } else {
            this.f = (int) (((double) mgr.getStreamMaxVolume(3)) * 0.1d);
        }
        this.e = (int) (((double) mgr.getStreamMaxVolume(3)) * 0.5d);
        this.d = mgr.getStreamVolume(3);
        a.debug("original volume is " + this.d + ", minVolume=" + this.f + ", maxHalfVolume=" + this.e);
        this.g = new Runnable() { // from class: iqzone.fb.15
            @Override // java.lang.Runnable
            public void run() {
                try {
                    int currentVol = mgr.getStreamVolume(3);
                    int maxVolume = mgr.getStreamMaxVolume(3);
                    int volumeProgress = (int) ((currentVol / maxVolume) * 100.0f);
                    volumeBar.setProgress(volumeProgress);
                    long start = System.currentTimeMillis();
                    while (System.currentTimeMillis() < RecorderMenuView.RINGTONE_BUTTON_MIN_PRESSED_MS + start) {
                        int position = fb.this.m.getCurrentPosition();
                        int duration = fb.this.m.getDuration();
                        int positionSec = position / 1000;
                        final int mins = positionSec / 60;
                        final int secs = positionSec % 60;
                        final int progress = (int) ((position / duration) * 100.0f);
                        handler.post(new Runnable() { // from class: iqzone.fb.15.1
                            @Override // java.lang.Runnable
                            public void run() {
                                progressBar.setProgress(progress);
                                progressTime.setText(String.format("%d:%02d", Integer.valueOf(mins), Integer.valueOf(secs)));
                            }
                        });
                        Thread.sleep(50L);
                    }
                    handler.post(new Runnable() { // from class: iqzone.fb.15.2
                        @Override // java.lang.Runnable
                        public void run() {
                            buttonsBottom.setVisibility(8);
                            volumeBar.setVisibility(8);
                        }
                    });
                } catch (InterruptedException e) {
                    fb.a.warn("<VideoPlayer><2>, INTERRUPTED", (Throwable) e);
                }
            }
        };
        this.m.setVideoURI(uri);
        View view = this.p;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        if (view != null) {
            holder.addView(view, layoutParams);
        }
        this.m.setOnTouchListener(new View.OnTouchListener() { // from class: iqzone.fb.16
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View arg0, MotionEvent arg1) {
                if (withButtons) {
                    buttonsBottom.setVisibility(0);
                } else {
                    buttonsBottom.setVisibility(8);
                }
                fb.a.debug("postdelaycheck buttonsbottom.visible ");
                if (fb.this.c && withButtons) {
                    fb.a.debug("postdelaycheck volumebar.visible ");
                    volumeBar.setVisibility(0);
                }
                if (fb.this.g != null) {
                    fb.a.debug("postdelaycheck execute hider runnable");
                    IQzoneThreadBridge.executorExecute(fb.this.b, fb.this.g);
                }
                if (fb.this.t != null) {
                    fb.this.t.a(null);
                }
                return false;
            }
        });
        ImageButton muteButton = (ImageButton) this.p.findViewById(ey.e);
        muteButton.setOnClickListener(new AnonymousClass1(handler, muteButton, mgr, withButtons, buttonsBottom, volumeBar));
        ImageButton restartButton = (ImageButton) this.p.findViewById(ey.j);
        this.s = (ImageButton) this.p.findViewById(ey.k);
        ImageButton skipButton = (ImageButton) this.p.findViewById(ey.l);
        restartButton.setOnClickListener(new AnonymousClass2(handler));
        skipButton.setOnClickListener(new View.OnClickListener() { // from class: iqzone.fb.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (fb.this.g != null) {
                    IQzoneThreadBridge.executorExecute(fb.this.b, fb.this.g);
                }
                boolean wasPlaying = fb.this.m.isPlaying();
                fb.this.m.seekTo(fb.this.m.getCurrentPosition() + 5000);
                if (wasPlaying) {
                    fb.this.m.start();
                }
            }
        });
        this.m.setOnCompletionListener(new AnonymousClass4(progressBar, progressTime, withButtons, buttonsBottom, volumeBar, handler, uri));
        this.s.setOnClickListener(new AnonymousClass5(handler));
        volumeBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: iqzone.fb.6
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar arg0, int progress, boolean fromUser) {
                if (fromUser) {
                    mgr.setStreamVolume(3, (int) (mgr.getStreamMaxVolume(3) * (progress / 100.0f)), 0);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
                IQzoneThreadBridge.executorExecute(fb.this.b, new Runnable() { // from class: iqzone.fb.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                    }
                });
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                IQzoneThreadBridge.executorExecute(fb.this.b, fb.this.g);
            }
        });
        progressBar.setOnSeekBarChangeListener(new AnonymousClass7(handler, progressTime));
    }

    /* JADX INFO: renamed from: iqzone.fb$1, reason: invalid class name */
    /* JADX INFO: compiled from: VideoPlayer.java */
    /* JADX INFO: loaded from: classes2.dex */
    class AnonymousClass1 implements View.OnClickListener {
        final /* synthetic */ Handler a;
        final /* synthetic */ ImageButton b;
        final /* synthetic */ AudioManager c;
        final /* synthetic */ boolean d;
        final /* synthetic */ View e;
        final /* synthetic */ SeekBar f;

        AnonymousClass1(Handler handler, ImageButton imageButton, AudioManager audioManager, boolean z, View view, SeekBar seekBar) {
            this.a = handler;
            this.b = imageButton;
            this.c = audioManager;
            this.d = z;
            this.e = view;
            this.f = seekBar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View arg0) {
            fb.this.c = !fb.this.c;
            if (fb.this.c) {
                IQzoneThreadBridge.executorExecute(fb.this.j, new Runnable() { // from class: iqzone.fb.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            final Drawable closeIcon = ((ag) fb.this.i.g.b()).a();
                            AnonymousClass1.this.a.post(new Runnable() { // from class: iqzone.fb.1.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    AnonymousClass1.this.b.setImageDrawable(closeIcon);
                                }
                            });
                        } catch (lp e) {
                            fb.a.error("<VideoPlayer><3>, couldn't load close", (Throwable) e);
                        }
                    }
                });
                if (fb.this.d > fb.this.e || fb.this.d <= fb.this.f) {
                    this.c.setStreamVolume(3, fb.this.e, 0);
                } else {
                    this.c.setStreamVolume(3, fb.this.d, 0);
                }
            } else {
                IQzoneThreadBridge.executorExecute(fb.this.j, new Runnable() { // from class: iqzone.fb.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            final Drawable closeIcon = ((ag) fb.this.i.c.b()).a();
                            AnonymousClass1.this.a.post(new Runnable() { // from class: iqzone.fb.1.2.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    AnonymousClass1.this.b.setImageDrawable(closeIcon);
                                }
                            });
                        } catch (lp e) {
                            fb.a.error("<VideoPlayer><4>, couldn't load close", (Throwable) e);
                        }
                    }
                });
                fb.this.d = this.c.getStreamVolume(3);
                this.c.setStreamVolume(3, 0, 0);
            }
            if (this.d) {
                this.e.setVisibility(0);
            } else {
                this.e.setVisibility(8);
            }
            if (fb.this.c && this.d) {
                this.f.setVisibility(0);
            } else {
                this.f.setVisibility(8);
            }
            IQzoneThreadBridge.executorExecute(fb.this.b, fb.this.g);
        }
    }

    /* JADX INFO: renamed from: iqzone.fb$2, reason: invalid class name */
    /* JADX INFO: compiled from: VideoPlayer.java */
    /* JADX INFO: loaded from: classes2.dex */
    class AnonymousClass2 implements View.OnClickListener {
        final /* synthetic */ Handler a;

        AnonymousClass2(Handler handler) {
            this.a = handler;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View arg0) {
            if (fb.this.g != null) {
                IQzoneThreadBridge.executorExecute(fb.this.b, fb.this.g);
            }
            IQzoneThreadBridge.executorExecute(fb.this.j, new Runnable() { // from class: iqzone.fb.2.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        final Drawable closeIcon = ((ag) fb.this.i.e.b()).a();
                        AnonymousClass2.this.a.post(new Runnable() { // from class: iqzone.fb.2.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                fb.this.s.setImageDrawable(closeIcon);
                            }
                        });
                    } catch (lp e) {
                        fb.a.error("<VideoPlayer><5>, couldn't load close", (Throwable) e);
                    }
                }
            });
            fb.this.m.seekTo(0);
            fb.this.m.start();
        }
    }

    /* JADX INFO: renamed from: iqzone.fb$4, reason: invalid class name */
    /* JADX INFO: compiled from: VideoPlayer.java */
    /* JADX INFO: loaded from: classes2.dex */
    class AnonymousClass4 implements MediaPlayer.OnCompletionListener {
        final /* synthetic */ SeekBar a;
        final /* synthetic */ TextView b;
        final /* synthetic */ boolean c;
        final /* synthetic */ View d;
        final /* synthetic */ SeekBar e;
        final /* synthetic */ Handler f;
        final /* synthetic */ Uri g;

        AnonymousClass4(SeekBar seekBar, TextView textView, boolean z, View view, SeekBar seekBar2, Handler handler, Uri uri) {
            this.a = seekBar;
            this.b = textView;
            this.c = z;
            this.d = view;
            this.e = seekBar2;
            this.f = handler;
            this.g = uri;
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer arg0) {
            if (fb.this.r != null) {
                fb.this.r.a(fb.this);
            }
            fb.this.m.seekTo(0);
            this.a.setProgress(0);
            this.b.setText("0:00");
            if (this.c) {
                this.d.setVisibility(0);
            } else {
                this.d.setVisibility(8);
            }
            if (fb.this.c && this.c) {
                this.e.setVisibility(0);
            }
            IQzoneThreadBridge.executorExecute(fb.this.j, new Runnable() { // from class: iqzone.fb.4.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        final Drawable closeIcon = ((ag) fb.this.i.h.b()).a();
                        AnonymousClass4.this.f.post(new Runnable() { // from class: iqzone.fb.4.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                fb.this.s.setImageDrawable(closeIcon);
                            }
                        });
                    } catch (lp e) {
                        fb.a.error("<VideoPlayer><6>, couldn't load close", (Throwable) e);
                    }
                }
            });
            String phoneModel = Build.MODEL.toLowerCase();
            if (phoneModel.equalsIgnoreCase("droidx")) {
                fb.this.m.setVideoURI(this.g);
            }
            IQzoneThreadBridge.executorExecute(fb.this.b, new Runnable() { // from class: iqzone.fb.4.2
                @Override // java.lang.Runnable
                public void run() {
                }
            });
        }
    }

    /* JADX INFO: renamed from: iqzone.fb$5, reason: invalid class name */
    /* JADX INFO: compiled from: VideoPlayer.java */
    /* JADX INFO: loaded from: classes2.dex */
    class AnonymousClass5 implements View.OnClickListener {
        final /* synthetic */ Handler a;

        AnonymousClass5(Handler handler) {
            this.a = handler;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View arg0) {
            if (fb.this.m.isPlaying()) {
                IQzoneThreadBridge.executorExecute(fb.this.b, new Runnable() { // from class: iqzone.fb.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                    }
                });
                fb.this.m.pause();
                IQzoneThreadBridge.executorExecute(fb.this.j, new Runnable() { // from class: iqzone.fb.5.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            final Drawable closeIcon = ((ag) fb.this.i.h.b()).a();
                            AnonymousClass5.this.a.post(new Runnable() { // from class: iqzone.fb.5.2.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    fb.this.s.setImageDrawable(closeIcon);
                                }
                            });
                        } catch (lp e) {
                            fb.a.error("<VideoPlayer><7>, couldn't load close", (Throwable) e);
                        }
                    }
                });
            } else {
                if (fb.this.g != null) {
                    IQzoneThreadBridge.executorExecute(fb.this.b, fb.this.g);
                }
                IQzoneThreadBridge.executorExecute(fb.this.j, new Runnable() { // from class: iqzone.fb.5.3
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            final Drawable closeIcon = ((ag) fb.this.i.e.b()).a();
                            AnonymousClass5.this.a.post(new Runnable() { // from class: iqzone.fb.5.3.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    fb.this.s.setImageDrawable(closeIcon);
                                }
                            });
                        } catch (lp e) {
                            fb.a.error("<VideoPlayer><8>, couldn't load close", (Throwable) e);
                        }
                    }
                });
                fb.this.m.start();
            }
        }
    }

    /* JADX INFO: renamed from: iqzone.fb$7, reason: invalid class name */
    /* JADX INFO: compiled from: VideoPlayer.java */
    /* JADX INFO: loaded from: classes2.dex */
    class AnonymousClass7 implements SeekBar.OnSeekBarChangeListener {
        final /* synthetic */ Handler a;
        final /* synthetic */ TextView b;

        AnonymousClass7(Handler handler, TextView textView) {
            this.a = handler;
            this.b = textView;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar arg0, int progress, boolean fromUser) {
            if (fromUser) {
                int position = (int) (fb.this.m.getDuration() * (progress / 100.0f));
                fb.this.m.seekTo(position);
                int positionSec = position / 1000;
                final int mins = positionSec / 60;
                final int secs = positionSec % 60;
                this.a.post(new Runnable() { // from class: iqzone.fb.7.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass7.this.b.setText(String.format("%d:%02d", Integer.valueOf(mins), Integer.valueOf(secs)));
                    }
                });
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar arg0) {
            IQzoneThreadBridge.executorExecute(fb.this.b, new Runnable() { // from class: iqzone.fb.7.2
                @Override // java.lang.Runnable
                public void run() {
                }
            });
            fb.this.m.pause();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar arg0) {
            IQzoneThreadBridge.executorExecute(fb.this.j, new Runnable() { // from class: iqzone.fb.7.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        final Drawable closeIcon = ((ag) fb.this.i.e.b()).a();
                        AnonymousClass7.this.a.post(new Runnable() { // from class: iqzone.fb.7.3.1
                            @Override // java.lang.Runnable
                            public void run() {
                                fb.this.s.setImageDrawable(closeIcon);
                            }
                        });
                    } catch (lp e) {
                        fb.a.error("<VideoPlayer><9>, couldn't load close", (Throwable) e);
                    }
                }
            });
            fb.this.m.start();
            IQzoneThreadBridge.executorExecute(fb.this.b, fb.this.g);
        }
    }

    public void a() {
        this.k.post(new Runnable() { // from class: iqzone.fb.8
            @Override // java.lang.Runnable
            public void run() {
                fb.this.m.start();
                fb.this.c();
            }
        });
    }

    public void b() {
        AudioManager mgr = (AudioManager) this.l.getSystemService("audio");
        mgr.setStreamVolume(3, 0, 0);
    }

    public void c() {
        if (this.g != null) {
            this.k.post(new Runnable() { // from class: iqzone.fb.9
                @Override // java.lang.Runnable
                public void run() {
                    if (fb.this.g != null) {
                        IQzoneThreadBridge.executorExecute(fb.this.b, fb.this.g);
                    }
                }
            });
        }
    }

    public void d() {
        this.k.post(new Runnable() { // from class: iqzone.fb.10
            @Override // java.lang.Runnable
            public void run() {
                fb.this.m.pause();
            }
        });
    }

    public void a(boolean visible) {
        if (visible) {
            this.p.setVisibility(0);
        } else {
            this.p.setVisibility(8);
        }
    }

    public void a(kw<Void, Void> onVideoTouched) {
        this.t = onVideoTouched;
    }

    public nj e() {
        return this.m;
    }
}
