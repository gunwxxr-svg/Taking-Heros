package com.outfit7.engine;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.media.AudioRecord;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.widget.Toast;
import com.outfit7.engine.animation.ActionThread;
import com.outfit7.engine.animation.AnimatingThread;
import com.outfit7.engine.animation.BitmapProxy;
import com.outfit7.engine.sound.ARConsumer;
import com.outfit7.engine.sound.Listener;
import com.outfit7.engine.sound.WavSounds;
import com.outfit7.engine.soundProcessing.SoundProcessing;
import com.outfit7.funnetworks.exceptions.NonFatalReporting;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.R;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingfriends.gui.ActivityWithBackground;
import com.outfit7.talkingfriends.gui.BackgroundImageView;
import com.outfit7.talkingfriends.gui.SplashView;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public class Engine implements SurfaceHolder.Callback {
    public static final int DONE = 3;
    public static final int ERROR = 15;
    public static final int FPS = 10;
    public static final int FRAME_DURATION = 100;
    public static final int INIT_MAX = 14;
    public static final int PROGRESS_UPDATE = 1;
    private static final int SILENCE_COUNT_MAX = 5;
    private static final int SILENCE_COUNT_MAX_LISTEN_LONGER = 30;
    private static final double SILENCE_NORM_FACTOR = 0.1d;
    private static final double SILENCE_NORM_FACTOR_LISTEN_LONGER = 0.6d;
    public static final int START_RECORDING = 21;
    private static Engine engine;
    private static int engineLoaded;
    public static int imageHeight;
    public static int imageWidth;
    public static ByteBuffer pixelBuffer;
    public AudioRecord ar;
    private boolean clearCanvas;
    public int currCanvasHeight;
    public int currCanvasWidth;
    private boolean dontDraw;
    private boolean drawSuspended;

    @Deprecated
    public Handler guiHandler;
    private boolean hideSplashOnNextDraw;
    private List<BitmapProxy> lastBmps;
    private int lastSurfaceChanged;
    public Listener listener;
    public MessageLooperThread msgLooper;
    private Runnable onNextDrawRunner;
    public MessageLooperThread playbackMsgLooper;
    public int postX;
    public int postY;
    public int preX;
    public int preY;
    public Recorder recorder;
    private boolean soundsLoaded;
    private Bitmap staticBmp;
    private int surfaceChanged;
    private SurfaceHolder surfaceHolder;
    private Set<String> syncLoadSounds;
    public WavSounds wavSounds;
    public static final String TAG = Engine.class.getName();
    protected static int idIndex = -1;
    protected static int idAnimation = -1;
    public Lock arLock = new ReentrantLock(true);
    public Condition startedCond = this.arLock.newCondition();
    public Map<String, List<String>> imageCache = new HashMap();
    private List<IdleAction> idleActions = new ArrayList();
    private Random rand = new Random();
    private Lock listenerLock = new ReentrantLock();
    private Condition listenerCond = this.listenerLock.newCondition();
    private boolean micAcquired = false;
    private boolean running = false;
    private Object surfaceMonitor = new Object();
    private Set<SurfaceHolder> holdersDecorated = new HashSet();
    final Object lock = new Object();

    private Engine() {
    }

    public static Engine getEngine() {
        if (engine != null) {
            return engine;
        }
        synchronized (Engine.class) {
            if (engine == null) {
                engine = new Engine();
            }
        }
        return engine;
    }

    public void runGUIOnUIThread(Handler handler) {
        this.guiHandler = handler;
    }

    public static void killEngine() {
        engine = null;
    }

    void addIdleAction(IdleAction idleAction) {
        this.idleActions.add(idleAction);
    }

    public void startDrawing() {
        synchronized (this.surfaceMonitor) {
            this.dontDraw = false;
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder holder) {
        synchronized (this.surfaceMonitor) {
            this.surfaceChanged++;
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
        synchronized (this.surfaceMonitor) {
            this.surfaceChanged++;
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder holder) {
        synchronized (this.surfaceMonitor) {
            this.surfaceChanged++;
        }
    }

    public void startDrawing(SurfaceView surface) {
        startDrawing();
        synchronized (this.surfaceMonitor) {
            this.surfaceHolder = surface.getHolder();
            if (Build.VERSION.SDK_INT >= 26 && GridManager.isNewPixelFormatEnabled(TalkingFriendsApplication.getMainActivity())) {
                this.surfaceHolder.setFormat(1);
            }
            if (!this.holdersDecorated.contains(this.surfaceHolder)) {
                Iterator<SurfaceHolder> i = this.holdersDecorated.iterator();
                while (i.hasNext()) {
                    SurfaceHolder h = i.next();
                    h.removeCallback(this);
                    i.remove();
                }
                this.holdersDecorated.add(this.surfaceHolder);
                this.surfaceHolder.addCallback(this);
            }
        }
    }

    public void stopDrawing() {
        synchronized (this.surfaceMonitor) {
            this.dontDraw = true;
        }
    }

    public void drawBitmap(BitmapProxy bm, ActionThread task) {
        List<BitmapProxy> bms = new ArrayList<>(1);
        bms.add(bm);
        drawBitmap(bms, task);
    }

    public List<BitmapProxy> getLastBmps() {
        return this.lastBmps;
    }

    public void drawBitmap(List<BitmapProxy> bms, ActionThread task) {
        drawBitmap(bms, task, -1);
    }

    public void pauseDraw() {
        synchronized (this.surfaceMonitor) {
            this.drawSuspended = true;
        }
    }

    public void resumeDraw() {
        synchronized (this.surfaceMonitor) {
            this.drawSuspended = false;
        }
    }

    private void postEmptyMsgAndWait() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            final Object canvasMonitor = new Object();
            synchronized (canvasMonitor) {
                this.guiHandler.post(new Runnable() { // from class: com.outfit7.engine.Engine.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Logger.debug("==1433==", "Fixing surfaceLock");
                        synchronized (canvasMonitor) {
                            canvasMonitor.notify();
                        }
                    }
                });
                try {
                    canvasMonitor.wait();
                } catch (InterruptedException e) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.outfit7.engine.Engine$1C, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    class C1C {
        boolean dontDraw;
        boolean drawSuspended;
        boolean surfaceChanged;
        SurfaceHolder surfaceHolder;

        C1C() {
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x033b A[Catch: all -> 0x015b, TryCatch #3 {all -> 0x015b, blocks: (B:31:0x00b7, B:35:0x00d5, B:36:0x0106, B:38:0x010c, B:40:0x0117, B:42:0x011b, B:44:0x0123, B:45:0x0139, B:47:0x0149, B:60:0x019a, B:62:0x01aa, B:63:0x01b3, B:65:0x01bb, B:67:0x01c1, B:68:0x01c5, B:69:0x01c8, B:71:0x01f8, B:72:0x0202, B:75:0x0224, B:77:0x0235, B:104:0x0367, B:103:0x0358, B:102:0x034c, B:100:0x033b, B:101:0x0341, B:99:0x0330, B:78:0x023c, B:83:0x024e, B:85:0x02d1, B:86:0x02eb, B:88:0x02f3, B:89:0x02fe, B:91:0x0304, B:92:0x030e, B:94:0x031f, B:96:0x0325, B:98:0x032b, B:106:0x037a, B:53:0x0169, B:55:0x0175, B:58:0x0185), top: B:128:0x00b7, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:101:0x0341 A[Catch: all -> 0x015b, TryCatch #3 {all -> 0x015b, blocks: (B:31:0x00b7, B:35:0x00d5, B:36:0x0106, B:38:0x010c, B:40:0x0117, B:42:0x011b, B:44:0x0123, B:45:0x0139, B:47:0x0149, B:60:0x019a, B:62:0x01aa, B:63:0x01b3, B:65:0x01bb, B:67:0x01c1, B:68:0x01c5, B:69:0x01c8, B:71:0x01f8, B:72:0x0202, B:75:0x0224, B:77:0x0235, B:104:0x0367, B:103:0x0358, B:102:0x034c, B:100:0x033b, B:101:0x0341, B:99:0x0330, B:78:0x023c, B:83:0x024e, B:85:0x02d1, B:86:0x02eb, B:88:0x02f3, B:89:0x02fe, B:91:0x0304, B:92:0x030e, B:94:0x031f, B:96:0x0325, B:98:0x032b, B:106:0x037a, B:53:0x0169, B:55:0x0175, B:58:0x0185), top: B:128:0x00b7, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x034c A[Catch: all -> 0x015b, TryCatch #3 {all -> 0x015b, blocks: (B:31:0x00b7, B:35:0x00d5, B:36:0x0106, B:38:0x010c, B:40:0x0117, B:42:0x011b, B:44:0x0123, B:45:0x0139, B:47:0x0149, B:60:0x019a, B:62:0x01aa, B:63:0x01b3, B:65:0x01bb, B:67:0x01c1, B:68:0x01c5, B:69:0x01c8, B:71:0x01f8, B:72:0x0202, B:75:0x0224, B:77:0x0235, B:104:0x0367, B:103:0x0358, B:102:0x034c, B:100:0x033b, B:101:0x0341, B:99:0x0330, B:78:0x023c, B:83:0x024e, B:85:0x02d1, B:86:0x02eb, B:88:0x02f3, B:89:0x02fe, B:91:0x0304, B:92:0x030e, B:94:0x031f, B:96:0x0325, B:98:0x032b, B:106:0x037a, B:53:0x0169, B:55:0x0175, B:58:0x0185), top: B:128:0x00b7, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x0358 A[Catch: all -> 0x015b, TryCatch #3 {all -> 0x015b, blocks: (B:31:0x00b7, B:35:0x00d5, B:36:0x0106, B:38:0x010c, B:40:0x0117, B:42:0x011b, B:44:0x0123, B:45:0x0139, B:47:0x0149, B:60:0x019a, B:62:0x01aa, B:63:0x01b3, B:65:0x01bb, B:67:0x01c1, B:68:0x01c5, B:69:0x01c8, B:71:0x01f8, B:72:0x0202, B:75:0x0224, B:77:0x0235, B:104:0x0367, B:103:0x0358, B:102:0x034c, B:100:0x033b, B:101:0x0341, B:99:0x0330, B:78:0x023c, B:83:0x024e, B:85:0x02d1, B:86:0x02eb, B:88:0x02f3, B:89:0x02fe, B:91:0x0304, B:92:0x030e, B:94:0x031f, B:96:0x0325, B:98:0x032b, B:106:0x037a, B:53:0x0169, B:55:0x0175, B:58:0x0185), top: B:128:0x00b7, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0367 A[Catch: all -> 0x015b, TryCatch #3 {all -> 0x015b, blocks: (B:31:0x00b7, B:35:0x00d5, B:36:0x0106, B:38:0x010c, B:40:0x0117, B:42:0x011b, B:44:0x0123, B:45:0x0139, B:47:0x0149, B:60:0x019a, B:62:0x01aa, B:63:0x01b3, B:65:0x01bb, B:67:0x01c1, B:68:0x01c5, B:69:0x01c8, B:71:0x01f8, B:72:0x0202, B:75:0x0224, B:77:0x0235, B:104:0x0367, B:103:0x0358, B:102:0x034c, B:100:0x033b, B:101:0x0341, B:99:0x0330, B:78:0x023c, B:83:0x024e, B:85:0x02d1, B:86:0x02eb, B:88:0x02f3, B:89:0x02fe, B:91:0x0304, B:92:0x030e, B:94:0x031f, B:96:0x0325, B:98:0x032b, B:106:0x037a, B:53:0x0169, B:55:0x0175, B:58:0x0185), top: B:128:0x00b7, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0376  */
    /* JADX WARN: Code duplicated, block: B:106:0x037a A[Catch: all -> 0x015b, TRY_LEAVE, TryCatch #3 {all -> 0x015b, blocks: (B:31:0x00b7, B:35:0x00d5, B:36:0x0106, B:38:0x010c, B:40:0x0117, B:42:0x011b, B:44:0x0123, B:45:0x0139, B:47:0x0149, B:60:0x019a, B:62:0x01aa, B:63:0x01b3, B:65:0x01bb, B:67:0x01c1, B:68:0x01c5, B:69:0x01c8, B:71:0x01f8, B:72:0x0202, B:75:0x0224, B:77:0x0235, B:104:0x0367, B:103:0x0358, B:102:0x034c, B:100:0x033b, B:101:0x0341, B:99:0x0330, B:78:0x023c, B:83:0x024e, B:85:0x02d1, B:86:0x02eb, B:88:0x02f3, B:89:0x02fe, B:91:0x0304, B:92:0x030e, B:94:0x031f, B:96:0x0325, B:98:0x032b, B:106:0x037a, B:53:0x0169, B:55:0x0175, B:58:0x0185), top: B:128:0x00b7, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0380  */
    /* JADX WARN: Code duplicated, block: B:131:0x0198 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x0149 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x019a A[Catch: all -> 0x015b, TryCatch #3 {all -> 0x015b, blocks: (B:31:0x00b7, B:35:0x00d5, B:36:0x0106, B:38:0x010c, B:40:0x0117, B:42:0x011b, B:44:0x0123, B:45:0x0139, B:47:0x0149, B:60:0x019a, B:62:0x01aa, B:63:0x01b3, B:65:0x01bb, B:67:0x01c1, B:68:0x01c5, B:69:0x01c8, B:71:0x01f8, B:72:0x0202, B:75:0x0224, B:77:0x0235, B:104:0x0367, B:103:0x0358, B:102:0x034c, B:100:0x033b, B:101:0x0341, B:99:0x0330, B:78:0x023c, B:83:0x024e, B:85:0x02d1, B:86:0x02eb, B:88:0x02f3, B:89:0x02fe, B:91:0x0304, B:92:0x030e, B:94:0x031f, B:96:0x0325, B:98:0x032b, B:106:0x037a, B:53:0x0169, B:55:0x0175, B:58:0x0185), top: B:128:0x00b7, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01aa A[Catch: all -> 0x015b, TryCatch #3 {all -> 0x015b, blocks: (B:31:0x00b7, B:35:0x00d5, B:36:0x0106, B:38:0x010c, B:40:0x0117, B:42:0x011b, B:44:0x0123, B:45:0x0139, B:47:0x0149, B:60:0x019a, B:62:0x01aa, B:63:0x01b3, B:65:0x01bb, B:67:0x01c1, B:68:0x01c5, B:69:0x01c8, B:71:0x01f8, B:72:0x0202, B:75:0x0224, B:77:0x0235, B:104:0x0367, B:103:0x0358, B:102:0x034c, B:100:0x033b, B:101:0x0341, B:99:0x0330, B:78:0x023c, B:83:0x024e, B:85:0x02d1, B:86:0x02eb, B:88:0x02f3, B:89:0x02fe, B:91:0x0304, B:92:0x030e, B:94:0x031f, B:96:0x0325, B:98:0x032b, B:106:0x037a, B:53:0x0169, B:55:0x0175, B:58:0x0185), top: B:128:0x00b7, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x01bb A[Catch: all -> 0x015b, TryCatch #3 {all -> 0x015b, blocks: (B:31:0x00b7, B:35:0x00d5, B:36:0x0106, B:38:0x010c, B:40:0x0117, B:42:0x011b, B:44:0x0123, B:45:0x0139, B:47:0x0149, B:60:0x019a, B:62:0x01aa, B:63:0x01b3, B:65:0x01bb, B:67:0x01c1, B:68:0x01c5, B:69:0x01c8, B:71:0x01f8, B:72:0x0202, B:75:0x0224, B:77:0x0235, B:104:0x0367, B:103:0x0358, B:102:0x034c, B:100:0x033b, B:101:0x0341, B:99:0x0330, B:78:0x023c, B:83:0x024e, B:85:0x02d1, B:86:0x02eb, B:88:0x02f3, B:89:0x02fe, B:91:0x0304, B:92:0x030e, B:94:0x031f, B:96:0x0325, B:98:0x032b, B:106:0x037a, B:53:0x0169, B:55:0x0175, B:58:0x0185), top: B:128:0x00b7, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x01c1 A[Catch: all -> 0x015b, TryCatch #3 {all -> 0x015b, blocks: (B:31:0x00b7, B:35:0x00d5, B:36:0x0106, B:38:0x010c, B:40:0x0117, B:42:0x011b, B:44:0x0123, B:45:0x0139, B:47:0x0149, B:60:0x019a, B:62:0x01aa, B:63:0x01b3, B:65:0x01bb, B:67:0x01c1, B:68:0x01c5, B:69:0x01c8, B:71:0x01f8, B:72:0x0202, B:75:0x0224, B:77:0x0235, B:104:0x0367, B:103:0x0358, B:102:0x034c, B:100:0x033b, B:101:0x0341, B:99:0x0330, B:78:0x023c, B:83:0x024e, B:85:0x02d1, B:86:0x02eb, B:88:0x02f3, B:89:0x02fe, B:91:0x0304, B:92:0x030e, B:94:0x031f, B:96:0x0325, B:98:0x032b, B:106:0x037a, B:53:0x0169, B:55:0x0175, B:58:0x0185), top: B:128:0x00b7, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01f8 A[Catch: all -> 0x015b, TryCatch #3 {all -> 0x015b, blocks: (B:31:0x00b7, B:35:0x00d5, B:36:0x0106, B:38:0x010c, B:40:0x0117, B:42:0x011b, B:44:0x0123, B:45:0x0139, B:47:0x0149, B:60:0x019a, B:62:0x01aa, B:63:0x01b3, B:65:0x01bb, B:67:0x01c1, B:68:0x01c5, B:69:0x01c8, B:71:0x01f8, B:72:0x0202, B:75:0x0224, B:77:0x0235, B:104:0x0367, B:103:0x0358, B:102:0x034c, B:100:0x033b, B:101:0x0341, B:99:0x0330, B:78:0x023c, B:83:0x024e, B:85:0x02d1, B:86:0x02eb, B:88:0x02f3, B:89:0x02fe, B:91:0x0304, B:92:0x030e, B:94:0x031f, B:96:0x0325, B:98:0x032b, B:106:0x037a, B:53:0x0169, B:55:0x0175, B:58:0x0185), top: B:128:0x00b7, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0222  */
    /* JADX WARN: Code duplicated, block: B:80:0x0244  */
    /* JADX WARN: Code duplicated, block: B:82:0x024c  */
    /* JADX WARN: Code duplicated, block: B:85:0x02d1 A[Catch: all -> 0x015b, TryCatch #3 {all -> 0x015b, blocks: (B:31:0x00b7, B:35:0x00d5, B:36:0x0106, B:38:0x010c, B:40:0x0117, B:42:0x011b, B:44:0x0123, B:45:0x0139, B:47:0x0149, B:60:0x019a, B:62:0x01aa, B:63:0x01b3, B:65:0x01bb, B:67:0x01c1, B:68:0x01c5, B:69:0x01c8, B:71:0x01f8, B:72:0x0202, B:75:0x0224, B:77:0x0235, B:104:0x0367, B:103:0x0358, B:102:0x034c, B:100:0x033b, B:101:0x0341, B:99:0x0330, B:78:0x023c, B:83:0x024e, B:85:0x02d1, B:86:0x02eb, B:88:0x02f3, B:89:0x02fe, B:91:0x0304, B:92:0x030e, B:94:0x031f, B:96:0x0325, B:98:0x032b, B:106:0x037a, B:53:0x0169, B:55:0x0175, B:58:0x0185), top: B:128:0x00b7, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x02f3 A[Catch: all -> 0x015b, TryCatch #3 {all -> 0x015b, blocks: (B:31:0x00b7, B:35:0x00d5, B:36:0x0106, B:38:0x010c, B:40:0x0117, B:42:0x011b, B:44:0x0123, B:45:0x0139, B:47:0x0149, B:60:0x019a, B:62:0x01aa, B:63:0x01b3, B:65:0x01bb, B:67:0x01c1, B:68:0x01c5, B:69:0x01c8, B:71:0x01f8, B:72:0x0202, B:75:0x0224, B:77:0x0235, B:104:0x0367, B:103:0x0358, B:102:0x034c, B:100:0x033b, B:101:0x0341, B:99:0x0330, B:78:0x023c, B:83:0x024e, B:85:0x02d1, B:86:0x02eb, B:88:0x02f3, B:89:0x02fe, B:91:0x0304, B:92:0x030e, B:94:0x031f, B:96:0x0325, B:98:0x032b, B:106:0x037a, B:53:0x0169, B:55:0x0175, B:58:0x0185), top: B:128:0x00b7, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0304 A[Catch: all -> 0x015b, TryCatch #3 {all -> 0x015b, blocks: (B:31:0x00b7, B:35:0x00d5, B:36:0x0106, B:38:0x010c, B:40:0x0117, B:42:0x011b, B:44:0x0123, B:45:0x0139, B:47:0x0149, B:60:0x019a, B:62:0x01aa, B:63:0x01b3, B:65:0x01bb, B:67:0x01c1, B:68:0x01c5, B:69:0x01c8, B:71:0x01f8, B:72:0x0202, B:75:0x0224, B:77:0x0235, B:104:0x0367, B:103:0x0358, B:102:0x034c, B:100:0x033b, B:101:0x0341, B:99:0x0330, B:78:0x023c, B:83:0x024e, B:85:0x02d1, B:86:0x02eb, B:88:0x02f3, B:89:0x02fe, B:91:0x0304, B:92:0x030e, B:94:0x031f, B:96:0x0325, B:98:0x032b, B:106:0x037a, B:53:0x0169, B:55:0x0175, B:58:0x0185), top: B:128:0x00b7, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0330 A[Catch: all -> 0x015b, TryCatch #3 {all -> 0x015b, blocks: (B:31:0x00b7, B:35:0x00d5, B:36:0x0106, B:38:0x010c, B:40:0x0117, B:42:0x011b, B:44:0x0123, B:45:0x0139, B:47:0x0149, B:60:0x019a, B:62:0x01aa, B:63:0x01b3, B:65:0x01bb, B:67:0x01c1, B:68:0x01c5, B:69:0x01c8, B:71:0x01f8, B:72:0x0202, B:75:0x0224, B:77:0x0235, B:104:0x0367, B:103:0x0358, B:102:0x034c, B:100:0x033b, B:101:0x0341, B:99:0x0330, B:78:0x023c, B:83:0x024e, B:85:0x02d1, B:86:0x02eb, B:88:0x02f3, B:89:0x02fe, B:91:0x0304, B:92:0x030e, B:94:0x031f, B:96:0x0325, B:98:0x032b, B:106:0x037a, B:53:0x0169, B:55:0x0175, B:58:0x0185), top: B:128:0x00b7, inners: #0, #1 }] */
    public void drawBitmap(List<BitmapProxy> bms, ActionThread task, int imgIdx) {
        Bitmap bmp;
        Matrix m;
        Matrix matrix;
        Paint paint;
        float w;
        float h;
        float sw;
        float sh;
        float imgRatio;
        float devRatio;
        float leftMarginDelta;
        float topMarginDelta;
        float r;
        float topMarginDelta2;
        float f;
        int height;
        final C1C local = new C1C();
        synchronized (this.surfaceMonitor) {
            local.dontDraw = this.dontDraw;
            local.drawSuspended = this.drawSuspended;
            local.surfaceHolder = this.surfaceHolder;
            local.surfaceChanged = this.lastSurfaceChanged != this.surfaceChanged;
            this.lastSurfaceChanged = this.surfaceChanged;
        }
        if (!local.dontDraw && !local.drawSuspended && local.surfaceHolder != null && bms.size() != 0 && task.taskMsgHandler.isCurrentTask(task) && local.surfaceHolder.getSurface().isValid()) {
            if (local.surfaceChanged) {
                postEmptyMsgAndWait();
            }
            Canvas c = local.surfaceHolder.lockCanvas();
            if (c != null) {
                try {
                    if (local.surfaceHolder == this.surfaceHolder) {
                        this.currCanvasWidth = c.getWidth();
                        this.currCanvasHeight = c.getHeight();
                        int _postY = this.postY;
                        int _postX = this.postX;
                        int _preY = this.preY;
                        int _preX = this.preX;
                        Matrix scalingMatrix = null;
                        Matrix addOnMatrix = null;
                        MainProxy main = TalkingFriendsApplication.getMainActivity();
                        int nBitmap = 0;
                        for (BitmapProxy bm : bms) {
                            nBitmap++;
                            if (scalingMatrix == null && pixelBuffer != null) {
                                if (this.staticBmp == null) {
                                    this.staticBmp = Bitmap.createBitmap(imageWidth, imageHeight, Bitmap.Config.RGB_565);
                                }
                                try {
                                    bmp = bm.loadBitmap(main, this.staticBmp);
                                    if (bmp == null) {
                                        Logger.warning(TAG, "Cannot load bitmap from %s", (Object) bm.getFilename());
                                    } else {
                                        if (scalingMatrix == null) {
                                            scalingMatrix = new Matrix();
                                            addOnMatrix = new Matrix();
                                            if (bm.w == 0) {
                                                w = bmp.getWidth();
                                            } else {
                                                w = bm.w;
                                            }
                                            if (main.heightOverride == 0) {
                                                if (bm.h == 0) {
                                                    height = bmp.getHeight();
                                                } else {
                                                    height = bm.h;
                                                }
                                                h = height;
                                            } else {
                                                h = main.heightOverride;
                                            }
                                            sw = main.metrics.widthPixels;
                                            sh = main.metrics.heightPixels;
                                            imgRatio = w / h;
                                            devRatio = sw / sh;
                                            leftMarginDelta = 0.0f;
                                            topMarginDelta = 0.0f;
                                            if (devRatio < imgRatio) {
                                                r = sh / h;
                                                leftMarginDelta = (sw - (r * w)) / 2.0f;
                                            } else {
                                                r = sw / w;
                                                topMarginDelta = (sh - (r * h)) / 2.0f;
                                            }
                                            topMarginDelta2 = main.overrideTopMarginDelta(topMarginDelta);
                                            scalingMatrix.preScale(r, r);
                                            addOnMatrix.preScale(r, r);
                                            if (main.heightOverride == 0) {
                                                f = topMarginDelta2;
                                            } else {
                                                f = main.heightOverrideDelta * r;
                                            }
                                            scalingMatrix.postTranslate(leftMarginDelta, f);
                                            if (main.heightOverride != 0) {
                                                topMarginDelta2 = main.heightOverrideAddOnDelta * r;
                                            }
                                            addOnMatrix.postTranslate(leftMarginDelta, topMarginDelta2);
                                        }
                                        if (bm.customMatrix == null) {
                                            matrix = bm.customMatrix;
                                        } else if (nBitmap == 1) {
                                            matrix = scalingMatrix;
                                        } else {
                                            matrix = addOnMatrix;
                                        }
                                        m = new Matrix(matrix);
                                        m.preTranslate(bm.xPre, bm.yPre);
                                        m.preTranslate(_preX, _preY);
                                        m.postTranslate(bm.x, bm.y);
                                        m.postTranslate(_postX, _postY);
                                        m.preScale(bm.rPre, bm.rPre);
                                        m.postScale(bm.rPost, bm.rPost);
                                        if (bm.actualHeight != 0) {
                                            float r2 = main.imgHeight / bm.actualHeight;
                                            m.preScale(r2, r2);
                                        }
                                        if (this.clearCanvas) {
                                            c.drawColor(0, PorterDuff.Mode.CLEAR);
                                        }
                                        if (bm.animation != null) {
                                            paint = bm.animation.paint;
                                        } else {
                                            paint = null;
                                        }
                                        c.drawBitmap(bmp, m, paint);
                                        if (bmp == this.staticBmp) {
                                        }
                                    }
                                } catch (IOException e) {
                                    Logger.warning(TAG, "Cannot load bitmap", (Throwable) e);
                                }
                            } else {
                                try {
                                    bmp = bm.loadBitmap((Context) TalkingFriendsApplication.getInstance(), false);
                                    if (bmp == null) {
                                        Logger.warning(TAG, "Cannot load bitmap from %s", (Object) bm.getFilename());
                                    } else {
                                        if (scalingMatrix == null) {
                                            scalingMatrix = new Matrix();
                                            addOnMatrix = new Matrix();
                                            if (bm.w == 0) {
                                                w = bmp.getWidth();
                                            } else {
                                                w = bm.w;
                                            }
                                            if (main.heightOverride == 0) {
                                                if (bm.h == 0) {
                                                    height = bmp.getHeight();
                                                } else {
                                                    height = bm.h;
                                                }
                                                h = height;
                                            } else {
                                                h = main.heightOverride;
                                            }
                                            sw = main.metrics.widthPixels;
                                            sh = main.metrics.heightPixels;
                                            imgRatio = w / h;
                                            devRatio = sw / sh;
                                            leftMarginDelta = 0.0f;
                                            topMarginDelta = 0.0f;
                                            if (devRatio < imgRatio) {
                                                r = sh / h;
                                                leftMarginDelta = (sw - (r * w)) / 2.0f;
                                            } else {
                                                r = sw / w;
                                                topMarginDelta = (sh - (r * h)) / 2.0f;
                                            }
                                            topMarginDelta2 = main.overrideTopMarginDelta(topMarginDelta);
                                            scalingMatrix.preScale(r, r);
                                            addOnMatrix.preScale(r, r);
                                            if (main.heightOverride == 0) {
                                                f = topMarginDelta2;
                                            } else {
                                                f = main.heightOverrideDelta * r;
                                            }
                                            scalingMatrix.postTranslate(leftMarginDelta, f);
                                            if (main.heightOverride != 0) {
                                                topMarginDelta2 = main.heightOverrideAddOnDelta * r;
                                            }
                                            addOnMatrix.postTranslate(leftMarginDelta, topMarginDelta2);
                                        }
                                        if (bm.customMatrix == null) {
                                            matrix = bm.customMatrix;
                                        } else if (nBitmap == 1) {
                                            matrix = scalingMatrix;
                                        } else {
                                            matrix = addOnMatrix;
                                        }
                                        m = new Matrix(matrix);
                                        m.preTranslate(bm.xPre, bm.yPre);
                                        m.preTranslate(_preX, _preY);
                                        m.postTranslate(bm.x, bm.y);
                                        m.postTranslate(_postX, _postY);
                                        m.preScale(bm.rPre, bm.rPre);
                                        m.postScale(bm.rPost, bm.rPost);
                                        if (bm.actualHeight != 0) {
                                            float r3 = main.imgHeight / bm.actualHeight;
                                            m.preScale(r3, r3);
                                        }
                                        if (this.clearCanvas) {
                                            c.drawColor(0, PorterDuff.Mode.CLEAR);
                                        }
                                        if (bm.animation != null) {
                                            paint = bm.animation.paint;
                                        } else {
                                            paint = null;
                                        }
                                        c.drawBitmap(bmp, m, paint);
                                        if (bmp == this.staticBmp && bm.canRecycle && !bm.canCache) {
                                            bmp.recycle();
                                        }
                                    }
                                } catch (IOException e2) {
                                    Logger.warning(TAG, "Cannot load bitmap from %s", bm.getFilename(), e2);
                                }
                            }
                        }
                        local.surfaceHolder.unlockCanvasAndPost(c);
                        this.lastBmps = bms;
                        final Activity activity = task.invokerActivity == null ? TalkingFriendsApplication.getMainActivity() : task.invokerActivity;
                        ActivityWithBackground awb = (ActivityWithBackground) activity;
                        if (awb.isBackgroundVisible()) {
                            activity.runOnUiThread(new Runnable() { // from class: com.outfit7.engine.Engine.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (!local.dontDraw) {
                                        BackgroundImageView background = (BackgroundImageView) activity.findViewById(R.id.background);
                                        background.setVisibility(8);
                                    }
                                }
                            });
                        }
                        if (this.hideSplashOnNextDraw) {
                            this.hideSplashOnNextDraw = false;
                            activity.runOnUiThread(new Runnable() { // from class: com.outfit7.engine.Engine.3
                                @Override // java.lang.Runnable
                                public void run() {
                                    SplashView splash = (SplashView) activity.findViewById(R.id.splashView);
                                    if (splash != null) {
                                        splash.hideNow();
                                    }
                                }
                            });
                        }
                        if (this.onNextDrawRunner != null) {
                            Runnable runner = this.onNextDrawRunner;
                            this.onNextDrawRunner = null;
                            this.guiHandler.post(runner);
                            return;
                        }
                        return;
                    }
                    local.surfaceHolder.unlockCanvasAndPost(c);
                } catch (Throwable th) {
                    local.surfaceHolder.unlockCanvasAndPost(c);
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.outfit7.engine.Engine$2C, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    class C2C {
        boolean surfaceChanged;
        SurfaceHolder surfaceHolder;

        C2C() {
        }
    }

    public void clearSurface() {
        C2C local = new C2C();
        synchronized (this.surfaceMonitor) {
            local.surfaceHolder = this.surfaceHolder;
            local.surfaceChanged = this.lastSurfaceChanged != this.surfaceChanged;
            this.lastSurfaceChanged = this.surfaceChanged;
        }
        if (local.surfaceHolder != null && local.surfaceHolder.getSurface().isValid()) {
            if (local.surfaceChanged) {
                postEmptyMsgAndWait();
            }
            Canvas c = local.surfaceHolder.lockCanvas();
            if (c != null) {
                try {
                    c.drawColor(-16777216);
                } finally {
                    try {
                        local.surfaceHolder.unlockCanvasAndPost(c);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.outfit7.engine.Engine$3C, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    class C3C {
        boolean surfaceChanged;
        SurfaceHolder surfaceHolder;

        C3C() {
        }
    }

    public void clearSurfaceTransparent() {
        C3C local = new C3C();
        synchronized (this.surfaceMonitor) {
            local.surfaceHolder = this.surfaceHolder;
            local.surfaceChanged = this.lastSurfaceChanged != this.surfaceChanged;
            this.lastSurfaceChanged = this.surfaceChanged;
        }
        if (local.surfaceHolder != null && local.surfaceHolder.getSurface().isValid()) {
            if (local.surfaceChanged) {
                postEmptyMsgAndWait();
            }
            Canvas c = local.surfaceHolder.lockCanvas();
            if (c != null) {
                try {
                    c.drawColor(0);
                } finally {
                    try {
                        local.surfaceHolder.unlockCanvasAndPost(c);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    public void setSilenceCountMax(int silenceCountMax) {
        if (this.listener == null) {
            Listener.silenceCountMax = silenceCountMax;
        } else {
            this.listener.setSilenceCountMax(silenceCountMax);
        }
    }

    public void setSilenceNormFactor(double silenceNormFactor) {
        if (this.listener == null) {
            Listener.silenceNormFactor = silenceNormFactor;
        } else {
            this.listener.setSilenceNormFactor(silenceNormFactor);
        }
    }

    public void setListenLonger(boolean listenLong) {
        if (listenLong) {
            getEngine().setSilenceCountMax(30);
            getEngine().setSilenceNormFactor(SILENCE_NORM_FACTOR_LISTEN_LONGER);
        } else {
            getEngine().setSilenceCountMax(5);
            getEngine().setSilenceNormFactor(SILENCE_NORM_FACTOR);
        }
    }

    public SoundProcessing getSoundProcessing() {
        this.listenerLock.lock();
        while (this.listener == null) {
            try {
                try {
                    this.listenerCond.await();
                } catch (InterruptedException e) {
                }
            } catch (Throwable th) {
                this.listenerLock.unlock();
                throw th;
            }
        }
        SoundProcessing soundProcessing = this.listener.getSoundProcessing();
        this.listenerLock.unlock();
        return soundProcessing;
    }

    public boolean acquireMicrophoneMaybe() {
        this.arLock.lock();
        try {
            if (this.micAcquired) {
                return false;
            }
            return acquireMicrophone();
        } finally {
            this.arLock.unlock();
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [com.outfit7.engine.Engine$4] */
    public boolean acquireMicrophone() {
        Util.ensureUiThread();
        this.arLock.lock();
        try {
            if (this.micAcquired) {
                this.arLock.unlock();
                return true;
            }
            TalkingFriendsApplication.getMainActivity().microphoneAcquireDelay();
            boolean isInitialised = false;
            for (int i = 0; i < 30; i++) {
                try {
                    this.ar = new AudioRecord(1, TalkingFriendsApplication.sRate, 2, 2, TalkingFriendsApplication.arBufferSize);
                    if (this.ar.getState() == 1) {
                        isInitialised = true;
                        break;
                    }
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e) {
                    }
                } catch (IllegalArgumentException e2) {
                    new Thread() { // from class: com.outfit7.engine.Engine.4
                        @Override // java.lang.Thread, java.lang.Runnable
                        public void run() {
                            Looper.prepare();
                            Toast.makeText(TalkingFriendsApplication.getMainActivity(), R.string.audio_reboot, 1).show();
                            Looper.loop();
                        }
                    }.start();
                }
            }
            if (!isInitialised) {
                ARConsumer.emergencyExit();
                this.arLock.unlock();
                return false;
            }
            this.micAcquired = true;
            this.startedCond.signal();
            this.arLock.unlock();
            return true;
        } catch (Throwable th) {
            this.arLock.unlock();
            throw th;
        }
    }

    public void releaseMicrophone() {
        Util.ensureUiThread();
        this.arLock.lock();
        try {
            if (this.micAcquired) {
                if (this.listener != null && this.listener.arConsumer != null) {
                    this.listener.arConsumer.recordLock.lock();
                }
                try {
                    if (this.ar != null) {
                        this.ar.release();
                        this.ar = null;
                        TalkingFriendsApplication.getMainActivity().microphoneReleaseDelay();
                    }
                    if (this.listener != null && this.listener.arConsumer != null) {
                        this.listener.arConsumer.recordLock.unlock();
                    }
                    this.micAcquired = false;
                    this.arLock.unlock();
                    return;
                } catch (Throwable th) {
                    if (this.listener != null && this.listener.arConsumer != null) {
                        this.listener.arConsumer.recordLock.unlock();
                    }
                    throw th;
                }
            }
            this.arLock.unlock();
        } catch (Throwable th2) {
            this.arLock.unlock();
            throw th2;
        }
    }

    public boolean isMicrophoneAcquired() {
        this.arLock.lock();
        try {
            return this.micAcquired;
        } finally {
            this.arLock.unlock();
        }
    }

    public void initListener() {
        if (this.listener != null) {
            this.listener.quit();
        }
        this.listener = new Listener(TalkingFriendsApplication.getMainActivity().getListenerLoop());
        this.listenerLock.lock();
        try {
            this.listenerCond.signal();
            this.listenerLock.unlock();
            synchronized (this.listener) {
                this.listener.start();
                try {
                    this.listener.wait();
                } catch (InterruptedException e) {
                }
            }
        } catch (Throwable th) {
            this.listenerLock.unlock();
            throw th;
        }
    }

    public void initSoundPlayer() {
    }

    public static void recycle(Bitmap bm) {
        if (!bm.isRecycled()) {
            bm.recycle();
        }
    }

    public Recorder getRecorder() {
        return this.recorder;
    }

    public void setSyncLoadSounds(Set<String> sounds) {
        this.syncLoadSounds = sounds;
    }

    public boolean begin() {
        Util.ensureUiThread();
        Logger.debug("Engine.begin - running: " + this.running);
        if (this.running) {
            return false;
        }
        if (this.wavSounds == null) {
            this.wavSounds = new WavSounds(this.syncLoadSounds);
        }
        if (this.msgLooper == null) {
            this.msgLooper = new MessageLooperThread("MessageLooper");
            synchronized (this.msgLooper) {
                this.msgLooper.start();
                try {
                    this.msgLooper.wait();
                } catch (InterruptedException e) {
                }
            }
            this.playbackMsgLooper = new MessageLooperThread("PlaybackMessageLooper");
            synchronized (this.playbackMsgLooper) {
                this.playbackMsgLooper.start();
                try {
                    this.playbackMsgLooper.wait();
                } catch (InterruptedException e2) {
                }
            }
            this.recorder = new Recorder(TalkingFriendsApplication.getMainActivity().getRecTime());
        } else if (this.listener != null) {
            this.listener.cont();
        }
        this.recorder.init();
        startDrawing(TalkingFriendsApplication.getSurface());
        this.running = true;
        return true;
    }

    public boolean stop() {
        Util.ensureUiThread();
        Logger.debug("Engine.stop - running: " + this.running);
        if (!this.running) {
            return false;
        }
        this.running = false;
        stopDrawing();
        if (this.msgLooper == null) {
            return true;
        }
        ActionThread stopThread = new ActionThread() { // from class: com.outfit7.engine.Engine.5
            @Override // com.outfit7.engine.animation.ActionThread
            public boolean dontStart() {
                return true;
            }

            @Override // com.outfit7.engine.animation.ActionThread
            public void execute() {
            }
        };
        stopThread.setActionPriority(Integer.MAX_VALUE);
        this.msgLooper.getMsgHandler().sendMessage(this.msgLooper.getMsgHandler().obtainMessage(0, stopThread));
        if (this.listener != null) {
            this.listener.pause();
        }
        this.recorder.stopRecording(false, false);
        return true;
    }

    public void cacheAndBegin() {
    }

    public int rand(int min, int max) {
        return this.rand.nextInt((max - min) + 1) + min;
    }

    public static int[] animSequence(int start, int end, boolean alsoReverse) {
        int[] iArr = new int[3];
        iArr[0] = start;
        iArr[1] = end;
        iArr[2] = alsoReverse ? 1 : 0;
        return iArr;
    }

    public void playAnimation(AnimatingThread animation) {
        if (!this.running) {
            animation.setIsEngineRunning(false);
        } else {
            MessageHandler h = this.msgLooper.getMsgHandler();
            h.playAnimation(animation);
        }
    }

    public void setAlowedAnimToRunAfter(ActionThread actionThread) {
        this.msgLooper.getMsgHandler().setAllowedTaskToRunAfter(actionThread);
    }

    public void playAuxAnimation(AnimatingThread animation) {
        if (this.running) {
            MessageHandler h = this.msgLooper.getMsgHandler();
            h.addAuxAnimation(animation);
        }
    }

    public void setOnNextDrawRunner(Runnable onNextDrawRunner) {
        this.onNextDrawRunner = onNextDrawRunner;
    }

    public void setHideSplashOnNextDraw(boolean hideSplashOnNextDraw) {
        this.hideSplashOnNextDraw = hideSplashOnNextDraw;
    }

    public boolean getHideSplashOnNextDraw() {
        return this.hideSplashOnNextDraw;
    }

    public void setClearCanvas(boolean clearCanvas) {
        this.clearCanvas = clearCanvas;
    }

    public SurfaceHolder getSurfaceHolder() {
        return this.surfaceHolder;
    }

    private static void loadEngine() {
        if ("armeabi-v7a".equals(Build.CPU_ABI)) {
            try {
                System.loadLibrary("engine001.armeabi-v7a");
                return;
            } catch (Throwable e) {
                reportLoadEngineException(e);
                System.loadLibrary("engine001");
                return;
            }
        }
        if ("x86".equals(Build.CPU_ABI)) {
            try {
                System.loadLibrary("engine001");
                return;
            } catch (Throwable e2) {
                reportLoadEngineException(e2);
                System.loadLibrary("engine001.armeabi-v7a");
                return;
            }
        }
        System.loadLibrary("engine001.armeabi");
    }

    private static void reportLoadEngineException(Throwable exception) {
        HashMap<String, String> extra = new HashMap<>();
        extra.put("cpu_abi", Build.CPU_ABI);
        if (Build.VERSION.SDK_INT >= 21) {
            extra.put("SUPPORTED_ABIS", Arrays.toString(Build.SUPPORTED_ABIS));
        }
        extra.put("lib_name", "engine001");
        NonFatalReporting.postNonFatalException(exception, extra);
    }

    public void setupVP8Decoder(int idIndex2, int idAnimation2) {
        BufferedReader br;
        String[] sa;
        idIndex = idIndex2;
        idAnimation = idAnimation2;
        if (engineLoaded <= 0 && idIndex2 != -1 && idAnimation2 != -1) {
            engineLoaded++;
            loadEngine();
            InputStream is = TalkingFriendsApplication.getMainActivity().getResources().openRawResource(idAnimation2);
            try {
                try {
                    byte[] data = new byte[1048576];
                    while (true) {
                        int read = is.read(data);
                        if (read != -1) {
                            if (read < 1048576 && read > 0) {
                                byte[] tmp = new byte[read];
                                System.arraycopy(data, 0, tmp, 0, read);
                                JEngine.setVP8Data(tmp);
                            } else {
                                JEngine.setVP8Data(data);
                            }
                        } else {
                            try {
                                break;
                            } catch (IOException e) {
                                Logger.error(TAG, "" + e, (Throwable) e);
                            }
                        }
                    }
                    is.close();
                    while (true) {
                        try {
                            try {
                                String line = br.readLine();
                                if (line != null) {
                                    if (line.length() == 0) {
                                        sa = new String[]{"", "0"};
                                    } else {
                                        sa = line.split(":");
                                    }
                                    if (sa.length != 2) {
                                        throw new IOException("Index parse error.");
                                    }
                                    JEngine.updateIndex(sa[0], Integer.parseInt(sa[1]));
                                } else {
                                    try {
                                        br.close();
                                        break;
                                    } catch (IOException e2) {
                                        Logger.error(TAG, "" + e2, (Throwable) e2);
                                    }
                                }
                            } catch (IOException e3) {
                                Logger.error(TAG, "" + e3, (Throwable) e3);
                                try {
                                    br.close();
                                } catch (IOException e4) {
                                    Logger.error(TAG, "" + e4, (Throwable) e4);
                                }
                            }
                        } catch (Throwable th) {
                            try {
                                br.close();
                            } catch (IOException e5) {
                                Logger.error(TAG, "" + e5, (Throwable) e5);
                            }
                            throw th;
                        }
                    }
                } catch (IOException e6) {
                    Logger.error(TAG, "" + e6, (Throwable) e6);
                    try {
                        is.close();
                    } catch (IOException e7) {
                        Logger.error(TAG, "" + e7, (Throwable) e7);
                    }
                }
                br = new BufferedReader(new InputStreamReader(TalkingFriendsApplication.getMainActivity().getResources().openRawResource(idIndex2)));
                JEngine.initDecoder();
                imageWidth = JEngine.getImageWidth();
                imageHeight = JEngine.getImageHeight();
                pixelBuffer = ByteBuffer.allocateDirect(imageWidth * imageHeight * 2);
                JEngine.setPixelBuffer(pixelBuffer);
                JEngine.setPixelBufferSize(imageWidth * imageHeight * 2);
                MainProxy main = TalkingFriendsApplication.getMainActivity();
                main.setupHeightOverrides();
            } catch (Throwable th2) {
                try {
                    is.close();
                } catch (IOException e8) {
                    Logger.error(TAG, "" + e8, (Throwable) e8);
                }
                throw th2;
            }
        }
    }
}
