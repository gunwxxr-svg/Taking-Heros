package com.outfit7.engine;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Vibrator;
import com.google.android.exoplayer2.source.hls.DefaultHlsExtractorFactory;
import com.outfit7.engine.animation.ActionThread;
import com.outfit7.engine.animation.AnimatingThread;
import com.outfit7.engine.animation.AnimationElt;
import com.outfit7.engine.animation.BitmapProxy;
import com.outfit7.engine.animation.Effect;
import com.outfit7.engine.animation.FrameMarker;
import com.outfit7.engine.sound.Sound;
import com.outfit7.ffmpeg.JFFMPEG;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryCommonEventParams;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.gamelogic.StateManager;
import com.outfit7.talkingfriends.Analytics;
import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingfriends.activity.AnimationPlayer;
import com.outfit7.talkingfriends.animations.CompleteTalkAnimation;
import com.outfit7.talkingfriends.animations.TalkAnimation;
import com.outfit7.talkingfriends.animations.TalkAnimationFactory;
import com.outfit7.talkingfriends.event.EventBus;
import com.outfit7.talkingfriends.settings.BaseSettings;
import com.outfit7.util.SyncCmd;
import com.outfit7.util.Util;
import com.outfit7.video.avi.AviData;
import com.safedk.android.internal.c;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public class Recorder {
    public static final int N_TRAILING_LOGO_FRAMES = 30;
    private static Bitmap bg;
    private static byte[] imgData;
    public int MAX_REC_FRAMES;
    private int RECTIMEMILLIS;
    private boolean[] animationChanged;
    public List<BitmapProxy>[] auxBitmapLayers;
    private LinkedList<List<BitmapProxy>> auxBuffer;
    File aviFile;
    private ButtonUpdateThread buttonUpdateThread;
    private boolean canStartProcessing;
    private ComposeImageCallback composeImageCallback;
    private AnimatingThread currAnim;
    private BitmapProxy currBM;
    private List<BitmapProxy> currBMs;
    public int currRecPos;
    private boolean disableRecorder;
    private int[] disabledMarkers;
    private int effectBufferLength;
    private Effect[] effects;
    private List<Sound>[] fadeOuts;
    private Handler ffmpegHandler;
    private int firstRecPos;
    public BitmapProxy[] frameBitmaps;
    public List<Sound>[] frameSounds;
    private int[] frameVibration;
    public boolean haveReadRemaining;
    public boolean haveUsedPhone;
    private int highWaterMark;
    private boolean isAuxRecordingDisabled;
    private boolean isConvRunning;
    private boolean isSuspended;
    private int lastAuxRecPos;
    private int lastDisabledPos;
    private int lastFrameIndex;
    public int lastPos;
    private Set<Sound> lastSpeeches;
    private Set<VolumeData> lastVolume;
    public int markedRecPos;
    private int nStart;
    private int nStopRecording;
    private Runnable onStartCallback;
    private Runnable onStopCallback;
    private int overrideMaxPos;
    private List<Sound> pendingSounds;
    private List<Sound> pendingStopSounds;
    ActionThread playbackThread;
    public boolean recording;
    private Condition startProcessingCond;
    private Lock startProcessingLock;
    private List<Sound>[] stopLoop;
    private List<Sound>[] stopSounds;
    private Set<Long>[] timestamps;
    private long tmRecDisabled;
    private long tmRecDisabledStart;
    private long tmRecDisabledStop;
    public long tmRecStart;
    public long tmRecStopped;
    public VideoGenerator videoGenerator;
    private List<VolumeData>[] volume;
    public static final String TAG = Recorder.class.getName();
    public static boolean trailingLogoVP8 = true;
    private int REC_BUF_SIZE = c.a;
    private boolean useOnlyAuxAnims = TalkingFriendsApplication.getMainActivity().useOnlyAuxAnims();
    private Lock ffmpegHandlerLock = new ReentrantLock();
    private Condition ffmpegHandlerCond = this.ffmpegHandlerLock.newCondition();
    private HandlerThread ffmpegHandlerThread = new HandlerThread("ffmpeg handler") { // from class: com.outfit7.engine.Recorder.3
        @Override // android.os.HandlerThread
        protected void onLooperPrepared() {
            Recorder.this.ffmpegHandlerLock.lock();
            try {
                Recorder.this.ffmpegHandler = new Handler(Recorder.this.ffmpegHandlerThread.getLooper());
                Recorder.this.ffmpegHandlerCond.signal();
            } finally {
                Recorder.this.ffmpegHandlerLock.unlock();
            }
        }
    };

    /* JADX INFO: loaded from: classes2.dex */
    public static class CantRecordException extends IOException {
    }

    /* JADX INFO: loaded from: classes3.dex */
    public interface ComposeImageCallback {
        void onImageComposed(int i, Bitmap bitmap);
    }

    static /* synthetic */ int access$004(Recorder x0) {
        int i = x0.nStart + 1;
        x0.nStart = i;
        return i;
    }

    static /* synthetic */ int access$006(Recorder x0) {
        int i = x0.nStart - 1;
        x0.nStart = i;
        return i;
    }

    public BitmapProxy getCurrBM() {
        return this.currBM;
    }

    public synchronized List<BitmapProxy> getCurrBMs() {
        return this.currBMs;
    }

    public Recorder(int recTimeMillis) {
        this.ffmpegHandlerThread.setPriority(1);
        this.ffmpegHandlerThread.start();
        this.startProcessingLock = new ReentrantLock();
        this.startProcessingCond = this.startProcessingLock.newCondition();
        this.RECTIMEMILLIS = recTimeMillis;
        this.MAX_REC_FRAMES = this.RECTIMEMILLIS / 100;
        this.markedRecPos = this.MAX_REC_FRAMES;
        this.onStartCallback = new Runnable() { // from class: com.outfit7.engine.Recorder.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (Recorder.this) {
                    Recorder.access$004(Recorder.this);
                }
            }
        };
        this.onStopCallback = new Runnable() { // from class: com.outfit7.engine.Recorder.2
            @Override // java.lang.Runnable
            public void run() {
                synchronized (Recorder.this) {
                    Recorder.access$006(Recorder.this);
                    Recorder.this.playbackMaybe();
                }
            }
        };
        TalkingFriendsApplication.getMainActivity().addOnStartCallback(this.onStartCallback);
        TalkingFriendsApplication.getMainActivity().addOnStopCallback(this.onStopCallback);
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class VolumeData {
        public Sound sound;
        public float volume;

        private VolumeData(float volume, Sound sound) {
            this.volume = volume;
            this.sound = sound;
        }

        public void setVolume() {
            this.sound.setVolume(this.volume);
        }
    }

    public List<BitmapProxy>[] getAuxAnimations() {
        return this.auxBitmapLayers;
    }

    public Effect[] getEffects() {
        return this.effects;
    }

    public int getNFramesRecorded() {
        return this.currRecPos;
    }

    public BitmapProxy[] getFrames() {
        if (this.frameBitmaps == null || this.currRecPos == 0) {
            return null;
        }
        BitmapProxy[] bm = new BitmapProxy[this.currRecPos];
        System.arraycopy(this.frameBitmaps, 0, bm, 0, bm.length);
        return bm;
    }

    public int[] getDisabledMarkers() {
        return this.disabledMarkers;
    }

    public List<Sound>[] getSounds() {
        if (this.frameSounds == null || this.currRecPos == 0) {
            return null;
        }
        List<Sound>[] sounds = new List[this.currRecPos > this.MAX_REC_FRAMES ? this.MAX_REC_FRAMES : this.currRecPos];
        System.arraycopy(this.frameSounds, 0, sounds, 0, sounds.length);
        return sounds;
    }

    public List<Sound>[] getFadeOuts() {
        if (this.fadeOuts == null || this.currRecPos == 0) {
            return null;
        }
        List<Sound>[] sounds = new List[this.currRecPos > this.MAX_REC_FRAMES ? this.MAX_REC_FRAMES : this.currRecPos];
        System.arraycopy(this.fadeOuts, 0, sounds, 0, sounds.length);
        return sounds;
    }

    public List<Sound>[] getStopLoop() {
        if (this.stopLoop == null || this.currRecPos == 0) {
            return null;
        }
        List<Sound>[] sounds = new List[this.currRecPos > this.MAX_REC_FRAMES ? this.MAX_REC_FRAMES : this.currRecPos];
        System.arraycopy(this.stopLoop, 0, sounds, 0, sounds.length);
        return sounds;
    }

    public List<VolumeData>[] getVolume() {
        if (this.volume == null || this.currRecPos == 0) {
            return null;
        }
        List<VolumeData>[] sounds = new List[this.currRecPos > this.MAX_REC_FRAMES ? this.MAX_REC_FRAMES : this.currRecPos];
        System.arraycopy(this.volume, 0, sounds, 0, sounds.length);
        return sounds;
    }

    public List<Sound>[] getStopSounds() {
        if (this.stopSounds == null || this.currRecPos == 0) {
            return null;
        }
        List<Sound>[] sounds = new List[this.currRecPos > this.MAX_REC_FRAMES ? this.MAX_REC_FRAMES : this.currRecPos];
        System.arraycopy(this.stopSounds, 0, sounds, 0, sounds.length);
        return sounds;
    }

    public synchronized void recordEffect(Effect effect) {
        if (this.recording && this.currRecPos >= 0 && this.currRecPos < this.MAX_REC_FRAMES + this.effectBufferLength) {
            this.effects[this.currRecPos] = effect;
            this.effectBufferLength = this.REC_BUF_SIZE;
        }
    }

    public synchronized void updateCurrBitmap(List<BitmapProxy> bms, long tm, AnimatingThread anim) {
        int nAddOns;
        List<BitmapProxy> prevAuxAnimations;
        this.currAnim = anim;
        boolean isBaseRecordable = true;
        if (bms.get(0).isRecordable) {
            this.currBM = bms.get(0);
        } else {
            isBaseRecordable = false;
        }
        this.currBMs = new LinkedList();
        for (BitmapProxy bm : bms) {
            if (bm.isRecordable) {
                this.currBMs.add(bm);
            }
        }
        if (this.disableRecorder && !this.recording && bms.size() > 1) {
            int currBufSiz = this.auxBuffer.size();
            for (BitmapProxy bm2 : bms.subList(1, bms.size())) {
                if (!bm2.shouldSyncWithMain) {
                    if (this.auxBuffer.size() == currBufSiz) {
                        this.auxBuffer.add(new LinkedList());
                    }
                    this.auxBuffer.getLast().add(bm2);
                }
            }
        }
        if (this.recording) {
            if (this.tmRecStopped < Long.MAX_VALUE) {
                stopRecording(false, true);
                TalkingFriendsApplication.getMainActivity().getEventTracker().logEvent(BigQueryCommonEventParams.EventId.RecordingStop, BigQueryCommonEventParams.GroupId.VideoRecording, new String[0]);
            } else {
                this.currRecPos = (int) (((tm - this.tmRecStart) - this.tmRecDisabled) / 100);
                if (this.currRecPos >= 0 && this.currRecPos < this.MAX_REC_FRAMES + this.effectBufferLength) {
                    if (!this.disableRecorder && this.currBM.isRecordable) {
                        if (this.firstRecPos == -1) {
                            this.firstRecPos = this.currRecPos;
                        }
                        this.frameBitmaps[this.currRecPos] = this.currBM;
                    }
                    if (this.disableRecorder) {
                    }
                    if (bms.size() == 1 && !this.useOnlyAuxAnims) {
                        if (!this.disableRecorder) {
                            this.videoGenerator.update(this.currRecPos);
                        }
                    } else {
                        if (!TalkingFriendsApplication.getMainActivity().useOnlyAuxAnims() && !this.isAuxRecordingDisabled) {
                            List<BitmapProxy> bmps = null;
                            if (isBaseRecordable) {
                                if (this.currBMs.size() > 1) {
                                    bmps = this.currBMs.subList(1, this.currBMs.size());
                                }
                            } else {
                                bmps = this.currBMs;
                            }
                            if (bmps != null) {
                                if (isBaseRecordable) {
                                    List<BitmapProxy> syncAuxAnimations = this.auxBitmapLayers[this.currRecPos];
                                    if (syncAuxAnimations != null) {
                                        Iterator<BitmapProxy> i = syncAuxAnimations.iterator();
                                        while (i.hasNext()) {
                                            if (i.next().shouldSyncWithMain) {
                                                i.remove();
                                            }
                                        }
                                    }
                                    if (this.lastAuxRecPos + 1 < this.currRecPos && (prevAuxAnimations = this.auxBitmapLayers[this.lastAuxRecPos]) != null && !prevAuxAnimations.isEmpty()) {
                                        List<BitmapProxy> addOns = new ArrayList<>();
                                        for (BitmapProxy bmp : prevAuxAnimations) {
                                            if (bmp.shouldSyncWithMain) {
                                                addOns.add(bmp);
                                            }
                                        }
                                        if (!addOns.isEmpty()) {
                                            while (this.lastAuxRecPos + 1 < this.currRecPos) {
                                                List<BitmapProxy> auxAnimations = this.auxBitmapLayers[this.lastAuxRecPos + 1];
                                                if (auxAnimations == null) {
                                                    auxAnimations = new ArrayList<>();
                                                    this.auxBitmapLayers[this.lastAuxRecPos + 1] = auxAnimations;
                                                }
                                                auxAnimations.addAll(0, addOns);
                                                this.lastAuxRecPos++;
                                            }
                                        }
                                    }
                                    this.lastAuxRecPos = this.currRecPos;
                                }
                                int nAddOns2 = 0;
                                for (BitmapProxy bmp2 : bmps) {
                                    if (bmp2.animation.currRecPos == -1) {
                                        if (bmp2.animation.overrideRecordDisable && this.currRecPos <= this.overrideMaxPos) {
                                            bmp2.animation.isRecordable = false;
                                        } else {
                                            bmp2.animation.currRecPos = this.currRecPos;
                                        }
                                    } else if (bmp2.shouldSyncWithMain) {
                                        bmp2.animation.currRecPos = this.currRecPos;
                                    }
                                    if (bmp2.animation.isRecordable) {
                                        AnimatingThread animatingThread = bmp2.animation;
                                        int currAuxPos = animatingThread.currRecPos;
                                        animatingThread.currRecPos = currAuxPos + 1;
                                        if (bmp2.animation.overrideRecordDisable) {
                                            this.overrideMaxPos = currAuxPos;
                                        }
                                        List<BitmapProxy> auxAnimations2 = this.auxBitmapLayers[currAuxPos];
                                        if (auxAnimations2 == null) {
                                            List<BitmapProxy> auxAnimations3 = new ArrayList<>();
                                            this.auxBitmapLayers[currAuxPos] = auxAnimations3;
                                        }
                                        if (bmp2.shouldSyncWithMain) {
                                            nAddOns = nAddOns2 + 1;
                                            this.auxBitmapLayers[currAuxPos].add(nAddOns2, bmp2);
                                        } else {
                                            this.auxBitmapLayers[currAuxPos].add(bmp2);
                                            nAddOns = nAddOns2;
                                        }
                                    } else {
                                        nAddOns = nAddOns2;
                                    }
                                    nAddOns2 = nAddOns;
                                }
                            }
                        }
                        if (!this.disableRecorder) {
                            this.videoGenerator.update(this.currRecPos);
                        }
                    }
                }
            }
        }
    }

    public synchronized void addSound(Sound sound) {
        if (sound.isRecordable && !sound.recorded) {
            sound.recorded = true;
            if (this.recording && !this.disableRecorder) {
                this.pendingSounds.add(sound);
                sound.markTimeRecorded();
                addLastSpeech(null);
            }
        }
    }

    public synchronized void addFadeOut(Sound sound) {
        int currRecPos;
        if (this.recording && !this.disableRecorder && (currRecPos = this.currRecPos) >= 0 && currRecPos < this.frameSounds.length) {
            if (this.fadeOuts[currRecPos] == null) {
                this.fadeOuts[currRecPos] = new ArrayList();
            }
            this.fadeOuts[currRecPos].add(sound);
        }
    }

    public synchronized void addStopLoop(Sound sound) {
        int currRecPos;
        if (this.recording && !this.disableRecorder && (currRecPos = this.currRecPos) >= 0 && currRecPos < this.frameSounds.length) {
            if (this.stopLoop[currRecPos] == null) {
                this.stopLoop[currRecPos] = new ArrayList();
            }
            this.stopLoop[currRecPos].add(sound);
        }
    }

    public synchronized void setVolume(Sound sound) {
        int currRecPos;
        addLastVolume(sound);
        if (this.recording && !this.disableRecorder && (currRecPos = this.currRecPos) >= 0 && currRecPos < this.volume.length) {
            if (this.volume[currRecPos] == null) {
                this.volume[currRecPos] = new ArrayList();
            }
            this.volume[currRecPos].add(new VolumeData(sound.getVolume(), sound));
        }
    }

    public synchronized void addStopSound(Sound sound) {
        if (this.lastSpeeches.remove(sound)) {
        }
        if (this.recording && !this.disableRecorder) {
            this.pendingStopSounds.add(sound);
        }
    }

    public synchronized void addVibration(int duration) {
        if (this.recording && !this.disableRecorder && this.currRecPos >= 0 && this.currRecPos < this.frameSounds.length) {
            this.frameVibration[this.currRecPos] = duration;
        }
    }

    public synchronized void cancelVibration() {
        if (this.frameSounds != null && this.currRecPos >= 0 && this.currRecPos < this.frameSounds.length) {
            this.frameVibration[this.currRecPos] = -1;
        }
    }

    synchronized void suspend() {
        this.isSuspended = true;
    }

    synchronized void unsuspend() {
        this.isSuspended = false;
    }

    public synchronized void addLastSpeech(Sound speech) {
        if (speech != null) {
            if (speech.isRecordable) {
                this.lastSpeeches.add(speech);
            }
        }
    }

    public synchronized void addLastVolume(Sound speech) {
        if (speech != null) {
            this.lastVolume.add(new VolumeData(speech.getVolume(), speech));
        }
    }

    public synchronized void setLastFrameIndex(int index) {
        this.lastFrameIndex = index;
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class ButtonUpdateThread extends Thread {
        private boolean quit;

        private ButtonUpdateThread() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (this) {
                notify();
            }
            Engine.getEngine().guiHandler.sendMessage(Engine.getEngine().guiHandler.obtainMessage(21));
            int btnframe = 1;
            int btnToggleCnt = 0;
            while (true) {
                try {
                    FrameMarker fm = new FrameMarker();
                    if (this.quit) {
                        break;
                    }
                    if (!Recorder.this.isSuspended) {
                        btnToggleCnt++;
                        if (btnToggleCnt % 5 == 0) {
                            if (btnframe == 0) {
                                btnframe = 1;
                            } else {
                                btnframe = 0;
                            }
                        }
                        long tm = System.currentTimeMillis();
                        long tmElapsed = (tm - Recorder.this.tmRecStart) - Recorder.this.tmRecDisabled;
                        int nFramesLeft = Recorder.this.MAX_REC_FRAMES - (((int) tmElapsed) / 100);
                        EventBus.getInstance().postEvent(-100, Integer.toString(nFramesLeft / 10));
                        if (Recorder.this.currRecPos > Recorder.this.highWaterMark) {
                            Recorder.this.highWaterMark = Recorder.this.currRecPos;
                        }
                        if (nFramesLeft <= 0) {
                            Recorder.this.tmRecStopped = tm;
                            break;
                        }
                    }
                    fm.sleepEndFrame();
                } catch (Throwable th) {
                    EventBus.getInstance().postEvent(-100, null);
                    throw th;
                }
            }
            EventBus.getInstance().postEvent(-100, null);
        }

        void quit() {
            this.quit = true;
        }
    }

    public synchronized void init() {
        this.lastSpeeches = new HashSet();
        this.lastVolume = new HashSet();
    }

    public void setIsConvRunning(boolean isConvRunning) {
        this.isConvRunning = isConvRunning;
    }

    public boolean getIsConvRunning() {
        return this.isConvRunning;
    }

    public void setComposeImageCallback(ComposeImageCallback composeImageCallback) {
        this.composeImageCallback = composeImageCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean allRead() {
        return Engine.getEngine().listener == null || this.haveReadRemaining;
    }

    public void stopProcessing() {
        this.videoGenerator.stopProcessing();
    }

    protected void finalize() {
        this.ffmpegHandlerThread.quit();
        TalkingFriendsApplication.getMainActivity().removeOnStartCallback(this.onStartCallback);
        TalkingFriendsApplication.getMainActivity().removeOnStopCallback(this.onStopCallback);
    }

    public void startUpdateSounds() {
        if (this.videoGenerator == null) {
            return;
        }
        this.videoGenerator.startUpdateSounds();
    }

    public void stopUpdateSounds() {
        if (this.videoGenerator == null) {
            return;
        }
        this.videoGenerator.stopUpdateSounds();
    }

    public boolean useAlternateSoundRecordingMethod() {
        MainProxy main = TalkingFriendsApplication.getMainActivity();
        return main.useAlternateSoundRecordingMethod();
    }

    /* JADX INFO: loaded from: classes4.dex */
    public class VideoGenerator {
        List<Sound> activeSounds;
        LinkedBlockingQueue<Images> altq;
        CacheMgr cache;
        FFMPEGCtl ctl;
        Effect currEffect;
        public boolean dontFlush;
        private boolean dontUpdateSounds;
        ImgFetcher imgFetcher;
        public boolean is3gp;
        public boolean isMP3;
        public boolean isSDCard;
        List<BitmapProxy> lastAuxBMs;
        BitmapProxy lastMainBM;
        int lastUpdatePos;
        int nImagesDone;
        LinkedBlockingQueue<Images> q;
        private Images sentinel;
        int stopSoundGenPos;
        ExecutorService videoComposerPool;
        private int lastSoundPos = -1;
        private int sRate = TalkingFriendsApplication.getEffectiveSamplingRate();
        private Paint paint = new Paint(6);

        /* JADX INFO: loaded from: classes2.dex */
        class FFMPEGCtl {
            long tmzac;

            FFMPEGCtl() {
            }
        }

        class ImgFetcher extends Thread {
            int nCancelled;
            int nNormalShutdown;
            int nStopCalled;
            boolean quit;

            ImgFetcher() {
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                for (int i = 0; i <= VideoGenerator.this.lastSoundPos; i++) {
                    VideoGenerator.this.composeSound(i);
                }
                VideoGenerator.this.lastSoundPos = -1;
                try {
                    VideoGenerator.this.videoComposerPool.execute(new Thread() { // from class: com.outfit7.engine.Recorder.VideoGenerator.ImgFetcher.1
                        @Override // java.lang.Thread, java.lang.Runnable
                        public void run() {
                            setPriority(1);
                            Recorder.this.startProcessingLock.lock();
                            while (!Recorder.this.canStartProcessing) {
                                try {
                                    try {
                                        Recorder.this.startProcessingCond.await();
                                    } catch (InterruptedException e) {
                                        Recorder.this.startProcessingLock.unlock();
                                        return;
                                    }
                                } catch (Throwable th) {
                                    Recorder.this.startProcessingLock.unlock();
                                    throw th;
                                }
                            }
                            Recorder.this.startProcessingLock.unlock();
                            VideoGenerator.this.startFFMPEG();
                        }
                    });
                    while (!this.quit) {
                        try {
                            final Images images = VideoGenerator.this.q.take();
                            if (images.isSentinel) {
                                if (!Recorder.this.allRead()) {
                                    VideoGenerator.this.q.put(VideoGenerator.this.sentinel);
                                    VideoGenerator.this.altq.put(VideoGenerator.this.sentinel);
                                    try {
                                        Thread.sleep(100L);
                                    } catch (InterruptedException e) {
                                    }
                                } else {
                                    int i2 = this.nStopCalled;
                                    this.nStopCalled = i2 + 1;
                                    if (i2 == 0) {
                                        TalkingFriendsApplication.getMainActivity().recorderHasStopped(Recorder.this);
                                    } else {
                                        quit(false);
                                        return;
                                    }
                                }
                            } else {
                                VideoGenerator videoGenerator = VideoGenerator.this;
                                final int nImage = videoGenerator.nImagesDone;
                                videoGenerator.nImagesDone = nImage + 1;
                                try {
                                    VideoGenerator.this.videoComposerPool.execute(new Thread() { // from class: com.outfit7.engine.Recorder.VideoGenerator.ImgFetcher.2
                                        @Override // java.lang.Thread, java.lang.Runnable
                                        public void run() {
                                            if (Recorder.this.canStartProcessing) {
                                                setPriority(1);
                                                VideoGenerator.this.composeImage(images, nImage);
                                            }
                                        }
                                    });
                                } catch (RejectedExecutionException e2) {
                                    return;
                                }
                            }
                        } catch (InterruptedException e3) {
                            quit(false);
                        }
                    }
                } catch (RejectedExecutionException e4) {
                }
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [com.outfit7.engine.Recorder$VideoGenerator$ImgFetcher$3] */
            void quit(final boolean wasCancelled) {
                this.quit = true;
                new Thread() { // from class: com.outfit7.engine.Recorder.VideoGenerator.ImgFetcher.3
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        try {
                            if (wasCancelled) {
                                ImgFetcher.this.nCancelled++;
                                List<Runnable> pendingTasks = VideoGenerator.this.videoComposerPool.shutdownNow();
                                if (ImgFetcher.this.nNormalShutdown == 0 || (pendingTasks != null && pendingTasks.size() != 0)) {
                                    Recorder.this.aviFile.delete();
                                }
                            } else {
                                ImgFetcher.this.nNormalShutdown++;
                                VideoGenerator.this.videoComposerPool.shutdown();
                                synchronized (VideoGenerator.this.ctl) {
                                    if (VideoGenerator.this.ctl.tmzac == 0) {
                                        VideoGenerator.this.ctl.wait();
                                    }
                                    try {
                                        Thread.sleep(1000L);
                                    } catch (InterruptedException e) {
                                    }
                                    JFFMPEG.setIsRunning(2);
                                }
                                VideoGenerator.this.videoComposerPool.awaitTermination(Long.MAX_VALUE, TimeUnit.MILLISECONDS);
                                if (ImgFetcher.this.nCancelled > 0) {
                                    Recorder.this.aviFile.delete();
                                }
                            }
                            JFFMPEG.setIsRunning(0);
                            VideoGenerator.this.cache.closeSoundOut();
                            Logger.debug("==010==", "conversion done");
                        } catch (InterruptedException e2) {
                        }
                    }
                }.start();
            }
        }

        public void stopProcessing() {
            if (this.imgFetcher != null) {
                this.imgFetcher.quit(true);
            }
            JFFMPEG.quit();
        }

        class CacheMgr {
            File cacheDir;
            Map<String, byte[]> cachingInProgress;
            int nSoundsWritten;
            OutputStream soundOut;
            File soundOutFile;
            final /* synthetic */ VideoGenerator this$1;

            CacheMgr(VideoGenerator this$1) throws CantRecordException {
                File assetDir;
                this.this$1 = this$1;
                if (BaseSettings.checkSdCard()) {
                    assetDir = TalkingFriendsApplication.getSdCardAssetsDir(TalkingFriendsApplication.getMainActivity());
                } else {
                    assetDir = TalkingFriendsApplication.getMainActivity().getDir("", 0);
                }
                this.cacheDir = new File(assetDir, ".videoCache");
                if (!this.cacheDir.exists()) {
                    this.cacheDir.mkdirs();
                }
                File[] files = this.cacheDir.listFiles();
                if (files != null) {
                    for (File f : files) {
                        f.delete();
                    }
                }
                this.cachingInProgress = new HashMap();
                this.soundOutFile = new File(this.cacheDir, "sound.pcm");
                try {
                    this.soundOut = new FileOutputStream(this.soundOutFile);
                } catch (IOException e) {
                    throw new CantRecordException();
                }
            }

            void closeSoundOut() {
                try {
                    this.soundOut.close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }

            String getSoundOutFile() {
                return this.soundOutFile.getAbsolutePath();
            }

            void outputSound(byte[] sound) {
                try {
                    this.soundOut.write(sound);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }

            byte[] get(String filename) {
                byte[] ba;
                String cachedFileName = filename.replace('/', '.');
                File cachedFile = new File(this.cacheDir, cachedFileName);
                synchronized (this) {
                    ba = this.cachingInProgress.get(cachedFile.toString());
                    if (ba == null) {
                        if (cachedFile.exists()) {
                            ba = new byte[(int) cachedFile.length()];
                            try {
                                FileInputStream fis = new FileInputStream(cachedFile);
                                try {
                                    fis.read(ba);
                                } finally {
                                    fis.close();
                                }
                            } catch (IOException e) {
                                Logger.error(Recorder.TAG, "", (Throwable) e);
                            }
                        } else {
                            ba = null;
                        }
                    }
                }
                return ba;
            }

            /* JADX WARN: Type inference failed for: r2v2, types: [com.outfit7.engine.Recorder$VideoGenerator$CacheMgr$1] */
            void put(String filename, final byte[] data) {
                String cachedFileName = filename.replace('/', '.');
                final File cachedFile = new File(this.cacheDir, cachedFileName);
                new Thread() { // from class: com.outfit7.engine.Recorder.VideoGenerator.CacheMgr.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        synchronized (this) {
                            CacheMgr.this.cachingInProgress.put(cachedFile.toString(), data);
                        }
                        ByteArrayInputStream bais = new ByteArrayInputStream(data);
                        try {
                            try {
                                Util.copyFile(bais, cachedFile);
                                synchronized (this) {
                                    CacheMgr.this.cachingInProgress.remove(cachedFile.toString());
                                }
                            } catch (IOException e) {
                                Logger.error(Recorder.TAG, "", (Throwable) e);
                                synchronized (this) {
                                    CacheMgr.this.cachingInProgress.remove(cachedFile.toString());
                                }
                            }
                        } catch (Throwable th) {
                            synchronized (this) {
                                CacheMgr.this.cachingInProgress.remove(cachedFile.toString());
                                throw th;
                            }
                        }
                    }
                }.start();
            }
        }

        VideoGenerator() throws CantRecordException {
            TalkingFriendsApplication.getMainActivity().setSilenceCountMax();
            Recorder.this.canStartProcessing = false;
            com.outfit7.funnetworks.util.Util.getNumCores();
            this.cache = new CacheMgr(this);
            synchronized (this) {
                if (this.activeSounds == null) {
                    resetActiveSounds();
                }
            }
            this.sentinel = new Images().setIsSentinel();
            this.q = new LinkedBlockingQueue<>();
            this.altq = new LinkedBlockingQueue<>();
            if (Recorder.this.canUseParallelProcessing()) {
                Recorder.this.startProcessing();
            }
        }

        public boolean start() {
            this.ctl = new FFMPEGCtl();
            if (this.isMP3) {
                Recorder.this.aviFile = TalkingFriendsApplication.getSdCardRingtoneFile();
            } else if (this.isSDCard) {
                Recorder.this.aviFile = TalkingFriendsApplication.getSdCardVideoFile(this.is3gp);
            } else {
                Recorder.this.aviFile = TalkingFriendsApplication.getCacheVideoFile(this.is3gp);
            }
            if (Recorder.this.aviFile.exists()) {
                return false;
            }
            this.nImagesDone = 0;
            this.videoComposerPool = Executors.newFixedThreadPool(1);
            Recorder.this.setIsConvRunning(true);
            this.q = new LinkedBlockingQueue<>(this.altq);
            this.imgFetcher = new ImgFetcher();
            this.imgFetcher.start();
            return true;
        }

        String[] getMP4Args(File aviFile) {
            MainProxy main = TalkingFriendsApplication.getMainActivity();
            String[] args = {"ffmpeg", "-y", "-analyzeduration", "0", "-f", "image2", "-r", "10", "-vcodec", "rawvideo", "-pix_fmt", "rgb565", "-s", "" + ((int) main.fixedWidth) + "x" + ((int) main.fixedHeight), "-i", new File(this.cache.cacheDir, "img-%04d").getAbsolutePath(), "-analyzeduration", "0", "-f", "s16le", "-ar", new Integer(TalkingFriendsApplication.getEffectiveSamplingRate()).toString(), "-ac", "1", "-i", this.cache.getSoundOutFile(), "-vcodec", "mpeg4", "-g", "1000", "-b:a", "64k", "-b:v", TalkingFriendsApplication.getMainActivity().getMPEG4BitRate(), "-r", "10", "-s", TalkingFriendsApplication.aviGeom, "-aspect", String.format(Locale.US, "%d:%d", Integer.valueOf(TalkingFriendsApplication.aviGeomX), Integer.valueOf(TalkingFriendsApplication.aviGeomY)), "-ar", new Integer(TalkingFriendsApplication.getEffectiveSamplingRate()).toString(), "-strict", "experimental", "" + aviFile};
            return args;
        }

        String[] get3gpArgs(File aviFile) {
            MainProxy main = TalkingFriendsApplication.getMainActivity();
            String[] args = {"ffmpeg", "-y", "-analyzeduration", "0", "-f", "image2", "-r", "10", "-vcodec", "rawvideo", "-pix_fmt", "rgb565", "-s", "" + ((int) main.fixedWidth) + "x" + ((int) main.fixedHeight), "-i", new File(this.cache.cacheDir, "img-%04d").getAbsolutePath(), "-analyzeduration", "0", "-f", "s16le", "-ar", new Integer(TalkingFriendsApplication.getEffectiveSamplingRate()).toString(), "-ac", "1", "-i", this.cache.getSoundOutFile(), "-acodec", "libopencore_amrnb", "-ab", "4.75k", "-b", "22k", "-vcodec", "h263", "-ac", "1", "-ar", "8000", "-r", "10", "-s", String.format(Locale.US, "%d:%d", Integer.valueOf(MainProxy.MMSParams.vw), Integer.valueOf(MainProxy.MMSParams.vh)), "-vf", String.format(Locale.US, "pad=%d:%d:%d:%d:black", Integer.valueOf(MainProxy.MMSParams.mmsw), Integer.valueOf(MainProxy.MMSParams.mmsh), Integer.valueOf(MainProxy.MMSParams.padLeft), Integer.valueOf(MainProxy.MMSParams.padTop)), "" + aviFile};
            return args;
        }

        String[] getMP3Args(File aviFile) {
            String[] args = {"ffmpeg", "-y", "-analyzeduration", "0", "-f", "s16le", "-ar", new Integer(TalkingFriendsApplication.getEffectiveSamplingRate()).toString(), "-ac", "1", "-i", this.cache.getSoundOutFile(), "-ar", "44100", "-acodec", "libmp3lame", "" + aviFile};
            return args;
        }

        void startFFMPEG() {
            String[] _args;
            if (this.isMP3) {
                _args = getMP3Args(Recorder.this.aviFile);
            } else if (this.is3gp) {
                _args = get3gpArgs(Recorder.this.aviFile);
            } else {
                _args = getMP4Args(Recorder.this.aviFile);
            }
            final String[] args = _args;
            Recorder.this.ffmpegHandlerLock.lock();
            while (Recorder.this.ffmpegHandler == null) {
                try {
                    try {
                        Recorder.this.ffmpegHandlerCond.await();
                    } catch (InterruptedException e) {
                    }
                } catch (Throwable th) {
                    Recorder.this.ffmpegHandlerLock.unlock();
                    throw th;
                }
            }
            Recorder.this.ffmpegHandlerLock.unlock();
            SyncCmd.exec(Recorder.this.ffmpegHandler, new SyncCmd.SyncCmdRunnable() { // from class: com.outfit7.engine.Recorder.VideoGenerator.1
                @Override // java.lang.Runnable
                public void run() {
                    signal();
                    Logger.debug("==010==", "ffmpeg started");
                    Recorder.this.setIsConvRunning(true);
                    synchronized (VideoGenerator.this.ctl) {
                        VideoGenerator.this.ctl.tmzac = System.currentTimeMillis();
                        VideoGenerator.this.ctl.notify();
                    }
                    JFFMPEG.main_ffmpeg(args.length, args);
                    Recorder.this.setIsConvRunning(false);
                    Logger.debug("==010==", "ffmpeg done");
                }
            });
        }

        public void stop() {
            try {
                if (!this.dontFlush) {
                    flush();
                }
                this.q.put(this.sentinel);
                this.altq.put(this.sentinel);
            } catch (InterruptedException e) {
                Logger.error(Recorder.TAG, "", (Throwable) e);
            }
        }

        /* JADX INFO: loaded from: classes3.dex */
        class Images {
            List<BitmapProxy> bmAux;
            BitmapProxy bmMain;
            Effect effect;
            boolean isSentinel;

            Images() {
            }

            Images(int currRecPos) {
                if (Recorder.this.frameBitmaps[currRecPos] != null) {
                    if (VideoGenerator.this.lastMainBM != null && VideoGenerator.this.lastMainBM.canRecycle && !VideoGenerator.this.lastMainBM.canCache && VideoGenerator.this.lastMainBM.bm != null) {
                        VideoGenerator.this.lastMainBM.bm.recycle();
                    }
                    VideoGenerator.this.lastMainBM = Recorder.this.frameBitmaps[currRecPos];
                }
                if (currRecPos < Recorder.this.auxBitmapLayers.length && Recorder.this.auxBitmapLayers[currRecPos] != null) {
                    VideoGenerator.this.lastAuxBMs = Recorder.this.auxBitmapLayers[currRecPos];
                }
                if (VideoGenerator.this.lastAuxBMs == null) {
                    VideoGenerator.this.lastAuxBMs = new ArrayList();
                }
                Iterator<BitmapProxy> ibp = VideoGenerator.this.lastAuxBMs.iterator();
                while (ibp.hasNext()) {
                    BitmapProxy bp = ibp.next();
                    if (currRecPos < Recorder.this.timestamps.length && Recorder.this.timestamps[currRecPos] != null && Recorder.this.timestamps[currRecPos].contains(Long.valueOf(bp.timestamp))) {
                        if (bp.canRecycle && !bp.canCache && bp.bm != null) {
                            bp.bm.recycle();
                        }
                        ibp.remove();
                    }
                }
                this.bmMain = VideoGenerator.this.lastMainBM;
                this.bmAux = VideoGenerator.this.lastAuxBMs;
                this.effect = Recorder.this.effects[currRecPos];
            }

            Images setIsSentinel() {
                this.isSentinel = true;
                return this;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void startUpdateSounds() {
            this.dontUpdateSounds = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void stopUpdateSounds() {
            this.dontUpdateSounds = true;
        }

        public void update(int currRecPos) {
            if (Recorder.this.frameSounds[currRecPos] == null) {
                Recorder.this.frameSounds[currRecPos] = new ArrayList();
            }
            Recorder.this.frameSounds[currRecPos].addAll(Recorder.this.pendingSounds);
            Recorder.this.pendingSounds.clear();
            if (Recorder.this.stopSounds[currRecPos] == null) {
                Recorder.this.stopSounds[currRecPos] = new ArrayList();
            }
            Recorder.this.stopSounds[currRecPos].addAll(Recorder.this.pendingStopSounds);
            Recorder.this.pendingStopSounds.clear();
            if (!this.dontUpdateSounds) {
                while (this.lastUpdatePos < currRecPos) {
                    try {
                        if (Recorder.this.useAlternateSoundRecordingMethod()) {
                            this.lastSoundPos = this.lastUpdatePos;
                        } else {
                            composeSound(this.lastUpdatePos);
                        }
                        if (this.lastUpdatePos >= 5) {
                            Images img = new Images(this.lastUpdatePos - 5);
                            this.q.put(img);
                            this.altq.put(img);
                        }
                    } catch (InterruptedException e) {
                        Logger.error(Recorder.TAG, "", (Throwable) e);
                    }
                    this.lastUpdatePos++;
                }
            }
        }

        public void flush() {
            try {
                for (int i = this.lastUpdatePos + (-5) < 0 ? 0 : this.lastUpdatePos - 5; i < this.lastUpdatePos; i++) {
                    Images img = new Images(i);
                    this.q.put(img);
                    this.altq.put(img);
                }
            } catch (InterruptedException e) {
                Logger.error(Recorder.TAG, "", (Throwable) e);
            }
        }

        synchronized void resetActiveSounds() {
            if (this.activeSounds != null) {
                for (Sound sound : this.activeSounds) {
                    sound.decRefCnt();
                }
            }
            this.activeSounds = new LinkedList();
            this.stopSoundGenPos = Integer.MAX_VALUE;
        }

        synchronized void setStopSoundGenPos(int pos) {
            this.stopSoundGenPos = pos;
        }

        synchronized void composeSound(int nSound) {
            if (this.activeSounds == null) {
                resetActiveSounds();
            }
            if (nSound >= this.stopSoundGenPos) {
                this.cache.outputSound(new byte[(this.sRate / 10) * 2]);
            } else if (nSound < Recorder.this.frameSounds.length) {
                List<Sound> snd = Recorder.this.frameSounds[nSound];
                if (snd != null) {
                    for (Sound sound : snd) {
                        if (sound != null) {
                            this.activeSounds.add(sound);
                            sound.incRefCnt();
                            sound.resetSoundPosition();
                            sound.resetFadeOut();
                            sound.resetLooping();
                            sound.resetVolume();
                        }
                    }
                }
                List<Sound> snd2 = Recorder.this.stopSounds[nSound];
                if (snd2 != null) {
                    for (Sound sound2 : snd2) {
                        if (sound2 != null) {
                            Iterator<Sound> it = this.activeSounds.iterator();
                            while (it.hasNext()) {
                                Sound activeSound = it.next();
                                if (activeSound == sound2) {
                                    it.remove();
                                    sound2.decRefCnt();
                                }
                            }
                        }
                    }
                }
                if (Recorder.this.stopLoop[nSound] != null) {
                    for (Sound sound3 : Recorder.this.stopLoop[nSound]) {
                        if (this.activeSounds.contains(sound3)) {
                            sound3.stopRecLooping();
                        }
                    }
                }
                if (Recorder.this.fadeOuts[nSound] != null) {
                    for (Sound sound4 : Recorder.this.fadeOuts[nSound]) {
                        if (this.activeSounds.contains(sound4)) {
                            sound4.startFadeOut();
                        }
                    }
                }
                Iterator<Sound> it2 = this.activeSounds.iterator();
                while (it2.hasNext()) {
                    it2.next().fadeOut();
                }
                if (Recorder.this.volume[nSound] != null) {
                    for (VolumeData vd : Recorder.this.volume[nSound]) {
                        vd.setVolume();
                    }
                }
                short[] mixedSamples = new short[this.sRate / 10];
                Arrays.fill(mixedSamples, (short) 0);
                for (Sound sound5 : this.activeSounds) {
                    if (sound5 != null) {
                        short[] samples = sound5.getSound();
                        int actualSamplingRate = sound5.getSamplingRate();
                        if (actualSamplingRate != this.sRate) {
                            samples = convertSamples(samples, actualSamplingRate, this.sRate);
                        }
                        for (int i = 0; samples != null && i < samples.length; i++) {
                            mixedSamples[i] = (short) (mixedSamples[i] + ((int) ((samples[i] * (0.8f + ((this.activeSounds.size() * 2.0f) / 10.0f))) / this.activeSounds.size())));
                        }
                    }
                }
                byte[] ba = new byte[(this.sRate / 10) * 2];
                for (int i2 = 0; i2 < mixedSamples.length; i2++) {
                    int i3 = (i2 * 2) + 1;
                    ba[i3] = (byte) (ba[i3] | ((byte) ((mixedSamples[i2] & 65280) >> 8)));
                    int i4 = i2 * 2;
                    ba[i4] = (byte) (ba[i4] | ((byte) (mixedSamples[i2] & 255)));
                }
                this.cache.outputSound(ba);
            } else {
                byte[] ba2 = new byte[(this.sRate / 10) * 2];
                Arrays.fill(ba2, (byte) 0);
                this.cache.outputSound(ba2);
            }
        }

        private short[] convertSamples(short[] inSamples, int inRate, int outRate) {
            if (inSamples == null) {
                return null;
            }
            float ratio = outRate / inRate;
            int inLength = inSamples.length;
            int outLength = (int) (inLength * ratio);
            short[] outSamples = new short[outLength];
            for (int i = 0; i < outLength; i++) {
                int j = (int) (i / ratio);
                if (j < inLength) {
                    outSamples[i] = inSamples[j];
                } else {
                    return outSamples;
                }
            }
            return outSamples;
        }

        synchronized Matrix getMatrix(int w) {
            return getMatrix(w, 0);
        }

        synchronized Matrix getMatrix(int w, int h) {
            float rh;
            Matrix sm;
            MainProxy main = TalkingFriendsApplication.getMainActivity();
            float rw = main.fixedWidth / w;
            if (h == 0) {
                rh = rw;
            } else {
                rh = main.fixedHeight / (main.heightOverride == 0 ? h : main.heightOverride);
            }
            sm = new Matrix();
            sm.preScale(rw, rh);
            if (h == 0) {
                sm.preTranslate(0.0f, main.heightOverrideAddOnDelta - main.heightOverrideDelta);
            }
            return sm;
        }

        void composeImage(Images images, int nImage) {
            try {
                MainProxy main = TalkingFriendsApplication.getMainActivity();
                Bitmap robm = images.bmMain.bm;
                if (robm == null) {
                    robm = images.bmMain.loadBitmap(TalkingFriendsApplication.getInstance());
                }
                int w = images.bmMain.w == 0 ? robm.getWidth() : images.bmMain.w;
                int h = images.bmMain.h == 0 ? robm.getHeight() : images.bmMain.h;
                if (Recorder.bg == null) {
                    Bitmap unused = Recorder.bg = Bitmap.createBitmap((int) main.fixedWidth, (int) main.fixedHeight, Bitmap.Config.RGB_565);
                }
                Canvas c = new Canvas(Recorder.bg);
                c.drawBitmap(robm, getMatrix(w, h), this.paint);
                if (images.bmAux.size() != 0 && images.bmMain.canDisplayAuxAnims) {
                    for (BitmapProxy bmProxy : images.bmAux) {
                        Bitmap auxBM = bmProxy.bm;
                        if (auxBM == null) {
                            auxBM = bmProxy.loadBitmap(TalkingFriendsApplication.getInstance());
                        }
                        int auxw = bmProxy.w == 0 ? w : bmProxy.w;
                        Matrix m = getMatrix(auxw);
                        m.preTranslate(bmProxy.xPre, bmProxy.yPre);
                        m.postTranslate(bmProxy.x, bmProxy.y);
                        m.preScale(bmProxy.rPre, bmProxy.rPre);
                        m.postScale(bmProxy.rPost, bmProxy.rPost);
                        if (bmProxy.actualHeight != 0) {
                            float r = TalkingFriendsApplication.getMainActivity().imgHeight / bmProxy.actualHeight;
                            m.preScale(r, r);
                        }
                        c.drawBitmap(auxBM, m, this.paint);
                    }
                }
                if (images.effect != null) {
                    this.currEffect = images.effect;
                    this.currEffect.reset();
                }
                if (this.currEffect != null) {
                    this.currEffect.nextEffectFrame();
                    this.currEffect.draw(c);
                    if (this.currEffect.haveFinished()) {
                        this.currEffect = null;
                    }
                }
                if (Recorder.this.composeImageCallback != null) {
                    Recorder.this.composeImageCallback.onImageComposed(nImage, Recorder.bg);
                }
                byte[] ba = storeBitmap(Recorder.bg);
                JFFMPEG.addImage(nImage, ba);
            } catch (IOException e) {
                Logger.error(Recorder.TAG, "", (Throwable) e);
            }
        }

        byte[] storeBitmap(Bitmap bm) {
            if (Recorder.imgData == null) {
                int imgSize = bm.getWidth() * bm.getHeight() * 2;
                byte[] unused = Recorder.imgData = new byte[imgSize];
            }
            ByteBuffer bb = ByteBuffer.wrap(Recorder.imgData);
            bb.order(ByteOrder.nativeOrder());
            bm.copyPixelsToBuffer(bb);
            return Recorder.imgData;
        }
    }

    public void startRecording() throws CantRecordException {
        this.videoGenerator = new VideoGenerator();
        this.pendingSounds = new LinkedList();
        this.pendingStopSounds = new LinkedList();
        this.tmRecStart = System.currentTimeMillis();
        this.tmRecDisabled = 0L;
        this.tmRecStopped = Long.MAX_VALUE;
        this.frameBitmaps = new BitmapProxy[this.MAX_REC_FRAMES + this.REC_BUF_SIZE];
        this.auxBitmapLayers = new ArrayList[this.MAX_REC_FRAMES + this.REC_BUF_SIZE];
        this.frameSounds = new List[this.MAX_REC_FRAMES + this.REC_BUF_SIZE];
        this.fadeOuts = new List[this.MAX_REC_FRAMES + this.REC_BUF_SIZE];
        this.stopLoop = new List[this.MAX_REC_FRAMES + this.REC_BUF_SIZE];
        this.stopSounds = new List[this.MAX_REC_FRAMES + this.REC_BUF_SIZE];
        this.animationChanged = new boolean[this.MAX_REC_FRAMES + this.REC_BUF_SIZE];
        this.frameVibration = new int[this.MAX_REC_FRAMES + this.REC_BUF_SIZE];
        this.effects = new Effect[this.MAX_REC_FRAMES + this.REC_BUF_SIZE];
        this.disabledMarkers = new int[this.MAX_REC_FRAMES + this.REC_BUF_SIZE];
        this.effectBufferLength = 0;
        this.timestamps = new Set[this.MAX_REC_FRAMES + this.REC_BUF_SIZE];
        this.volume = new List[this.MAX_REC_FRAMES + this.REC_BUF_SIZE];
        this.buttonUpdateThread = new ButtonUpdateThread();
        synchronized (this.buttonUpdateThread) {
            this.buttonUpdateThread.start();
            try {
                this.buttonUpdateThread.wait();
            } catch (InterruptedException e) {
            }
        }
        synchronized (this) {
            this.firstRecPos = -1;
            this.frameBitmaps[0] = this.currBM;
            if (this.currBMs.size() > 1) {
                this.auxBitmapLayers[0] = new ArrayList(this.currBMs.subList(1, this.currBMs.size()));
            }
            for (Sound snd : this.lastSpeeches) {
                snd.adjustSamples();
            }
            this.frameSounds[0] = new ArrayList();
            this.frameSounds[0].addAll(this.lastSpeeches);
            this.volume[0] = new ArrayList();
            this.volume[0].addAll(this.lastVolume);
            this.lastFrameIndex = 0;
        }
        SharedPreferences prefs = TalkingFriendsApplication.getMainActivity().getSharedPreferences("prefs", 0);
        int mp4seq = prefs.getInt("mp4seq", 0) + 1;
        prefs.edit().putInt("mp4seq", mp4seq).apply();
        File aviFile = TalkingFriendsApplication.getSdCardVideoFile(mp4seq);
        deleteFilesWithTheSamePrefixAndExtension(aviFile);
        try {
            try {
                deleteFilesWithTheSamePrefixAndExtension(new File(aviFile.getAbsolutePath().replace(".mp4", DefaultHlsExtractorFactory.MP3_FILE_EXTENSION)));
            } catch (Exception e2) {
                e = e2;
                Logger.warning(TAG, "", (Throwable) e);
            }
        } catch (Exception e3) {
            e = e3;
        }
        deleteFilesWithTheSamePrefixAndExtension(TalkingFriendsApplication.getSdCardVideoFile(true));
        deleteFilesWithTheSamePrefixAndExtension(TalkingFriendsApplication.getCacheVideoFile());
        deleteFilesWithTheSamePrefixAndExtension(TalkingFriendsApplication.getCacheVideoFile(true));
        TalkingFriendsApplication.getMainActivity().onRecStart(this);
        this.recording = true;
        this.haveUsedPhone = false;
        this.haveReadRemaining = false;
        this.overrideMaxPos = 0;
        this.lastAuxRecPos = 0;
        this.currAnim = null;
    }

    private void deleteFilesWithTheSamePrefixAndExtension(File file) {
        String fileName = file.getAbsolutePath();
        int lParen = fileName.indexOf(40);
        int rDot = fileName.lastIndexOf(46);
        if (rDot >= 0 && rDot != fileName.length() - 1) {
            if (lParen < 0) {
                lParen = rDot;
            }
            final String prefix = fileName.substring(0, lParen);
            final String ext = fileName.substring(rDot + 1, fileName.length());
            File dir = file.getParentFile();
            if (dir.isDirectory()) {
                File[] files = dir.listFiles(new FileFilter() { // from class: com.outfit7.engine.Recorder.4
                    @Override // java.io.FileFilter
                    public boolean accept(File file2) {
                        if (file2.isDirectory()) {
                            return false;
                        }
                        String filename = file2.getAbsolutePath();
                        if (filename.startsWith(prefix)) {
                            return filename.endsWith(ext);
                        }
                        return false;
                    }
                });
                for (File f : files) {
                    f.delete();
                }
            }
        }
    }

    void stopRecording() {
        stopRecording(true, true);
    }

    public synchronized void disableAuxRecording() {
        this.isAuxRecordingDisabled = true;
    }

    public synchronized void enableAuxRecording() {
        this.isAuxRecordingDisabled = false;
    }

    public synchronized void disableRecorder() {
        if (!this.disableRecorder) {
            this.disableRecorder = true;
            int i = this.recording ? this.currRecPos : 0;
            this.lastDisabledPos = i;
            this.markedRecPos = i;
            this.tmRecDisabledStart = System.currentTimeMillis();
            this.auxBuffer = new LinkedList<>();
            if (!this.recording || this.currRecPos < 0) {
            }
        }
    }

    public synchronized void enableRecorder() {
        if (this.disableRecorder) {
            this.disableRecorder = false;
            this.tmRecDisabledStop = System.currentTimeMillis();
            if (this.tmRecDisabledStart < this.tmRecStart) {
                this.tmRecDisabledStart = this.tmRecStart;
            }
            this.tmRecDisabled += this.tmRecDisabledStop - this.tmRecDisabledStart;
            if (!this.recording || this.currRecPos < 0) {
            }
        }
    }

    public synchronized void resetPosToLastDisabled() {
    }

    private void addTrailingLogo() {
        int pos;
        String trailingImageDir = TalkingFriendsApplication.getMainActivity().getTrailingImageDir();
        int trailingImageIdx = TalkingFriendsApplication.getMainActivity().getTrailingImageIdx();
        if (trailingImageDir != null) {
            this.videoGenerator.setStopSoundGenPos(this.currRecPos);
            for (int i = 1; i < 31 && (pos = i + this.currRecPos) < this.frameBitmaps.length && pos >= 0; i++) {
                if (trailingLogoVP8) {
                    this.frameBitmaps[pos] = new BitmapProxy(trailingImageDir, trailingImageIdx);
                } else {
                    this.frameBitmaps[pos] = new BitmapProxy(TalkingFriendsApplication.getMainActivity().getTrailingImage());
                }
                this.auxBitmapLayers[pos] = new ArrayList();
                this.videoGenerator.update(pos);
            }
        }
    }

    public void flushRecordingBuffer() {
        flushRecordingBuffer(true);
    }

    public AviData getAviData() {
        return new AviData(this.aviFile.getAbsolutePath(), -1, -1L);
    }

    public synchronized void flushRecordingBuffer(boolean useSpeechAnimation) {
        TalkAnimation talkAnimation;
        BitmapProxy bm;
        if (Engine.getEngine().listener == null || (Engine.getEngine().listener.listenerLoop.shouldUseNormalRecording() && (Engine.getEngine().listener.shouldFlushRecordingBuffer || !useSpeechAnimation))) {
            if (this.currAnim != null && (this.currAnim instanceof TalkAnimation)) {
                talkAnimation = (TalkAnimation) this.currAnim;
            } else {
                TalkAnimationFactory factory = StateManager.getInstance().getCurrentState().getTalkAnimationFactory();
                talkAnimation = factory != null ? factory.newTalkAnimation() : null;
                if (talkAnimation != null) {
                    if (Engine.getEngine().listener != null) {
                        talkAnimation.setup();
                    }
                }
            }
            if (talkAnimation.getSpeech() != null) {
                List<AnimationElt> elts = ((AnimatingThread) talkAnimation).getAnimationElts();
                if (elts.size() != 0) {
                    if (talkAnimation instanceof CompleteTalkAnimation) {
                        ((CompleteTalkAnimation) talkAnimation).makeComplete();
                    }
                    long tm = System.currentTimeMillis();
                    this.currRecPos = (int) (((tm - this.tmRecStart) - this.tmRecDisabled) / 100);
                    if (this.firstRecPos == -1) {
                        this.firstRecPos = this.currRecPos;
                        Iterator<List<BitmapProxy>> ibmp = this.auxBuffer.iterator();
                        List<BitmapProxy> last = null;
                        for (int i = 0; i < elts.size(); i++) {
                            if (ibmp.hasNext()) {
                                List<BitmapProxy> last2 = ibmp.next();
                                last = last2;
                                this.auxBitmapLayers[this.currRecPos + i] = new ArrayList(last);
                            } else if (last != null) {
                                this.auxBitmapLayers[this.currRecPos + i] = new ArrayList(last);
                            } else {
                                this.auxBitmapLayers[this.currRecPos + i] = new ArrayList();
                            }
                        }
                    }
                    if (this.currAnim == null || !(this.currAnim instanceof TalkAnimation)) {
                        Sound speech = talkAnimation.getSpeech();
                        this.frameSounds[this.currRecPos] = new ArrayList();
                        this.frameSounds[this.currRecPos].add(speech);
                    }
                    int lastCycle = talkAnimation.getLastCycle();
                    for (int i2 = lastCycle + 1; i2 < elts.size() && this.currRecPos != this.MAX_REC_FRAMES && !this.animationChanged[this.currRecPos]; i2++) {
                        if (useSpeechAnimation && !TalkingFriendsApplication.getMainActivity().useOnlyAuxAnims()) {
                            if (Engine.pixelBuffer == null) {
                                bm = new BitmapProxy(elts.get(i2).image);
                            } else {
                                String[] sa = elts.get(i2).image.split(":");
                                bm = new BitmapProxy(sa[0], Integer.parseInt(sa[1]));
                            }
                            this.frameBitmaps[this.currRecPos] = bm;
                            List<BitmapProxy> addOnAnims = ((AnimatingThread) talkAnimation).layoutAddOns(i2);
                            if (addOnAnims != null) {
                                if (this.auxBitmapLayers[this.currRecPos] == null) {
                                    this.auxBitmapLayers[this.currRecPos] = new ArrayList(addOnAnims);
                                } else {
                                    List<BitmapProxy> bmps = new ArrayList<>(addOnAnims);
                                    bmps.addAll(this.auxBitmapLayers[this.currRecPos]);
                                    this.auxBitmapLayers[this.currRecPos] = bmps;
                                }
                            }
                        }
                        if (i2 != lastCycle + 1) {
                            this.frameSounds[this.currRecPos] = null;
                        }
                        this.videoGenerator.update(this.currRecPos);
                        this.currRecPos++;
                    }
                }
            }
        }
    }

    public synchronized boolean stopRecording(boolean wait, boolean showMenu) {
        boolean zDoStopRecording;
        if (this.nStopRecording != 0) {
            zDoStopRecording = false;
        } else {
            boolean recording = this.recording;
            this.nStopRecording++;
            zDoStopRecording = doStopRecording(wait, showMenu);
            this.nStopRecording--;
            if (recording) {
                TalkingFriendsApplication.getMainActivity().onRecStop(this);
            }
        }
        return zDoStopRecording;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startProcessing() {
        this.startProcessingLock.lock();
        try {
            this.canStartProcessing = true;
            this.startProcessingCond.signal();
        } finally {
            this.startProcessingLock.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean canUseParallelProcessing() {
        if (JFFMPEG.getCPUFamily() != 1) {
            return false;
        }
        return (JFFMPEG.getCPUFeatures() & 1) == 1;
    }

    private boolean doStopRecording(boolean wait, boolean showMenu) {
        if (!this.recording) {
            return false;
        }
        if (this.tmRecStopped == Long.MAX_VALUE) {
            this.tmRecStopped = System.currentTimeMillis();
        }
        if (!showMenu) {
            stopProcessing();
        }
        if (showMenu) {
            if (!canUseParallelProcessing()) {
                startProcessing();
            }
            Engine.getEngine().guiHandler.post(new Runnable() { // from class: com.outfit7.engine.Recorder.5
                @Override // java.lang.Runnable
                public void run() {
                    if (TalkingFriendsApplication.getMainActivity().getRecorderMenuView() != null) {
                        TalkingFriendsApplication.getMainActivity().getEventTracker().logEvent("screen-enter", "screen-share", new String[0]);
                        TalkingFriendsApplication.getMainActivity().getRecorderMenuView().showView();
                    } else {
                        StateManager.getInstance().fireAction(-15);
                    }
                }
            });
        }
        synchronized (this.buttonUpdateThread) {
            this.buttonUpdateThread.quit();
        }
        enableRecorder();
        this.recording = false;
        flushRecordingBuffer();
        this.videoGenerator.stop();
        fixup();
        Analytics.logEvent("VideoRecording", "duration", String.format(Locale.US, "%d-%d", Integer.valueOf((this.currRecPos / 50) * 5), Integer.valueOf(((this.currRecPos / 50) + 1) * 5)));
        return true;
    }

    public boolean toggleRecording() {
        if (this.recording) {
            stopRecording();
            TalkingFriendsApplication.getMainActivity().getEventTracker().logEvent(BigQueryCommonEventParams.EventId.RecordingStop, BigQueryCommonEventParams.GroupId.VideoRecording, new String[0]);
            return true;
        }
        try {
            startRecording();
            return false;
        } catch (CantRecordException e) {
            MainProxy main = TalkingFriendsApplication.getMainActivity();
            main.cantRecord();
            return false;
        }
    }

    public synchronized void playback(final AnimationPlayer activity) {
        if (allRead()) {
            this.playbackThread = new ActionThread() { // from class: com.outfit7.engine.Recorder.6
                /* JADX WARN: Type inference failed for: r14v43, types: [com.outfit7.engine.Recorder$6$1] */
                @Override // com.outfit7.engine.animation.ActionThread
                public void execute() {
                    this.invokerActivity = activity;
                    if (Engine.getEngine().listener != null) {
                        Engine.getEngine().listener.pause();
                    }
                    Vibrator vibrator = null;
                    Set<Sound> lastSounds = new HashSet<>();
                    try {
                        FrameMarker frameMarker = new FrameMarker();
                        for (int i = 0; i < Recorder.this.currRecPos && !this.quit; i++) {
                            if (Recorder.this.disabledMarkers[i] != 1 && Recorder.this.disabledMarkers[i] == 2) {
                            }
                            if (!frameMarker.skip() || Recorder.this.frameSounds[i] != null || Recorder.this.stopSounds[i] != null || Recorder.this.fadeOuts[i] != null || Recorder.this.stopLoop[i] != null) {
                                List<BitmapProxy> bm = new ArrayList<>();
                                if (Recorder.this.frameBitmaps[i] == null || !TalkingFriendsApplication.getMainActivity().useOnlyAuxAnims()) {
                                }
                                if (Recorder.this.frameBitmaps[i] != null) {
                                    bm.add(Recorder.this.frameBitmaps[i]);
                                }
                                List<BitmapProxy> auxBitmaps = Recorder.this.auxBitmapLayers[i];
                                if (auxBitmaps != null && !auxBitmaps.isEmpty() && (Recorder.this.frameBitmaps[i] == null || Recorder.this.frameBitmaps[i].canDisplayAuxAnims)) {
                                    bm.addAll(auxBitmaps);
                                }
                                Engine.getEngine().drawBitmap(bm, this);
                                if (Recorder.this.frameSounds[i] != null) {
                                    for (Sound sound : Recorder.this.frameSounds[i]) {
                                        if (sound != null) {
                                            long frameStartTime = ((long) (i * 100)) + Recorder.this.tmRecStart + Recorder.this.tmRecDisabled;
                                            sound.setSubFrameDelay(frameStartTime);
                                            sound.play();
                                            sound.resetFadeOut();
                                            lastSounds.add(sound);
                                        }
                                    }
                                }
                                if (Recorder.this.stopSounds[i] != null) {
                                    for (Sound sound2 : Recorder.this.stopSounds[i]) {
                                        if (sound2 != null) {
                                            sound2.stopPlaying();
                                            lastSounds.remove(sound2);
                                        }
                                    }
                                }
                                if (Recorder.this.fadeOuts[i] != null) {
                                    for (Sound sound3 : Recorder.this.fadeOuts[i]) {
                                        if (lastSounds.contains(sound3)) {
                                            sound3.startFadeOut();
                                        }
                                    }
                                }
                                if (Recorder.this.stopLoop[i] != null) {
                                    for (Sound sound4 : Recorder.this.stopLoop[i]) {
                                        if (lastSounds.contains(sound4)) {
                                            sound4.stopLooping();
                                        }
                                    }
                                }
                                if (Recorder.this.volume[i] != null) {
                                    for (VolumeData vd : Recorder.this.volume[i]) {
                                        vd.setVolume();
                                    }
                                }
                                for (Sound sound5 : lastSounds) {
                                    sound5.fadeOut();
                                }
                                final Effect effect = Recorder.this.effects[i];
                                if (effect != null) {
                                    new Thread() { // from class: com.outfit7.engine.Recorder.6.1
                                        @Override // java.lang.Thread, java.lang.Runnable
                                        public void run() {
                                            effect.activity(activity).executeRecording();
                                        }
                                    }.start();
                                }
                                frameMarker.sleep();
                            }
                        }
                        if (0 != 0) {
                            vibrator.cancel();
                        }
                        for (Sound sound6 : lastSounds) {
                            sound6.stopPlaying();
                        }
                        Recorder.this.stopPlayback(activity);
                    } catch (Throwable th) {
                        if (0 != 0) {
                            vibrator.cancel();
                        }
                        for (Sound sound7 : lastSounds) {
                            sound7.stopPlaying();
                        }
                        Recorder.this.stopPlayback(activity);
                        throw th;
                    }
                }
            };
            this.playbackThread.setActionPriority(90);
            this.playbackThread.type = "playback";
            playbackMaybe();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void playbackMaybe() {
        if (this.nStart <= 0 && this.playbackThread != null) {
            Engine.getEngine().playbackMsgLooper.getMsgHandler().sendMessage(Engine.getEngine().playbackMsgLooper.getMsgHandler().obtainMessage(0, this.playbackThread));
            this.playbackThread = null;
        }
    }

    public void stopPlayback(final AnimationPlayer activity) {
        synchronized (this) {
            this.playbackThread = null;
        }
        ActionThread playbackThread = new ActionThread() { // from class: com.outfit7.engine.Recorder.7
            @Override // com.outfit7.engine.animation.ActionThread
            public void execute() {
            }
        };
        playbackThread.setActionPriority(90);
        playbackThread.type = "playback";
        Engine.getEngine().playbackMsgLooper.getMsgHandler().sendMessage(Engine.getEngine().playbackMsgLooper.getMsgHandler().obtainMessage(0, playbackThread));
        activity.runOnUiThread(new Runnable() { // from class: com.outfit7.engine.Recorder.8
            @Override // java.lang.Runnable
            public void run() {
                activity.onPlaybackStop();
            }
        });
    }

    public List<BitmapProxy> getFirstFrameImages() {
        List<BitmapProxy> bmps = new LinkedList<>();
        bmps.add(this.frameBitmaps[0]);
        if (this.auxBitmapLayers[0] != null) {
            bmps.addAll(this.auxBitmapLayers[0]);
        }
        return bmps;
    }

    public List<BitmapProxy> getLastFrameImages() {
        List<BitmapProxy> bmps = new LinkedList<>();
        int i = this.currRecPos;
        if (i < 0) {
            i = 0;
        }
        while (i >= 0) {
            if (this.frameBitmaps[i] == null) {
                i--;
            } else {
                bmps.add(this.frameBitmaps[i]);
                if (this.auxBitmapLayers[i] == null) {
                    break;
                }
                bmps.addAll(this.auxBitmapLayers[i]);
                break;
            }
        }
        return bmps;
    }

    public boolean isRecording() {
        return this.recording;
    }

    public synchronized void playbackSound(final Activity activity) {
        ActionThread playbackThread = new ActionThread() { // from class: com.outfit7.engine.Recorder.9
            @Override // com.outfit7.engine.animation.ActionThread
            public void execute() {
                this.invokerActivity = activity;
                if (Engine.getEngine().listener != null) {
                    Engine.getEngine().listener.pause();
                }
                Set<Sound> lastSounds = new HashSet<>();
                try {
                    FrameMarker frameMarker = new FrameMarker();
                    for (int i = 0; i < Recorder.this.currRecPos && !this.quit; i++) {
                        if (!frameMarker.skip() || Recorder.this.frameSounds[i] != null || Recorder.this.stopSounds[i] != null || Recorder.this.fadeOuts[i] != null) {
                            if (Recorder.this.frameSounds[i] != null) {
                                for (Sound sound : Recorder.this.frameSounds[i]) {
                                    if (sound != null) {
                                        sound.play();
                                        sound.resetFadeOut();
                                        lastSounds.add(sound);
                                    }
                                }
                            }
                            if (Recorder.this.stopSounds[i] != null) {
                                for (Sound sound2 : Recorder.this.stopSounds[i]) {
                                    if (sound2 != null) {
                                        sound2.stopPlaying();
                                        lastSounds.remove(sound2);
                                    }
                                }
                            }
                            if (Recorder.this.fadeOuts[i] != null) {
                                for (Sound sound3 : Recorder.this.fadeOuts[i]) {
                                    if (lastSounds.contains(sound3)) {
                                        sound3.startFadeOut();
                                    }
                                }
                            }
                            for (Sound sound4 : lastSounds) {
                                sound4.fadeOut();
                            }
                            frameMarker.sleep();
                        }
                    }
                    for (Sound sound5 : lastSounds) {
                        sound5.stopPlaying();
                    }
                    Recorder.this.stopSoundPlayback();
                } catch (Throwable th) {
                    for (Sound sound6 : lastSounds) {
                        sound6.stopPlaying();
                    }
                    Recorder.this.stopSoundPlayback();
                    throw th;
                }
            }
        };
        playbackThread.setActionPriority(90);
        playbackThread.type = "soundPlayback";
        Engine.getEngine().playbackMsgLooper.getMsgHandler().sendMessage(Engine.getEngine().playbackMsgLooper.getMsgHandler().obtainMessage(0, playbackThread));
    }

    public void stopSoundPlayback() {
        ActionThread playbackThread = new ActionThread() { // from class: com.outfit7.engine.Recorder.10
            @Override // com.outfit7.engine.animation.ActionThread
            public void execute() {
            }
        };
        playbackThread.setActionPriority(90);
        playbackThread.type = "soundPlayback";
        Engine.getEngine().playbackMsgLooper.getMsgHandler().sendMessage(Engine.getEngine().playbackMsgLooper.getMsgHandler().obtainMessage(0, playbackThread));
    }

    public synchronized void animFinished(AnimatingThread anim) {
        if (this.recording) {
            int currRecPos = anim.currRecPos == -1 ? this.currRecPos : anim.currRecPos;
            if (currRecPos >= 0 && currRecPos < this.MAX_REC_FRAMES) {
                Set<Long> ts = this.timestamps[currRecPos];
                if (ts == null) {
                    ts = new HashSet<>();
                    this.timestamps[currRecPos] = ts;
                }
                ts.add(Long.valueOf(anim.timestamp));
            }
        }
    }

    private void fixup() {
        if (Engine.getEngine().listener != null && !Engine.getEngine().listener.listenerLoop.shouldUseNormalRecording()) {
            Set<Long> finishedAnims = new HashSet<>();
            if (this.currRecPos > this.frameBitmaps.length) {
                this.currRecPos = this.frameBitmaps.length;
            }
            for (int i = this.firstRecPos - 1; i >= 0; i--) {
                this.frameBitmaps[i] = this.frameBitmaps[this.firstRecPos];
                this.auxBitmapLayers[i] = this.auxBitmapLayers[this.firstRecPos];
            }
            for (int i2 = 1; i2 < this.currRecPos; i2++) {
                if (this.frameBitmaps[i2] == null) {
                    this.frameBitmaps[i2] = this.frameBitmaps[i2 - 1];
                }
                List<BitmapProxy> auxBitmaps = this.auxBitmapLayers[i2];
                List<BitmapProxy> prevAuxBitmaps = this.auxBitmapLayers[i2 - 1];
                if (auxBitmaps != null && prevAuxBitmaps != null) {
                    List<BitmapProxy> addOns = new LinkedList<>();
                    for (BitmapProxy bp : prevAuxBitmaps) {
                        if (bp.shouldSyncWithMain) {
                            addOns.add(bp);
                        }
                    }
                    if (addOns.size() != 0) {
                        int nAddOns = 0;
                        Iterator<BitmapProxy> it = auxBitmaps.iterator();
                        while (it.hasNext()) {
                            if (it.next().shouldSyncWithMain) {
                                nAddOns++;
                            }
                        }
                        if (nAddOns <= 0) {
                            List<BitmapProxy> fixedSlot = new ArrayList<>(addOns);
                            fixedSlot.addAll(auxBitmaps);
                            this.auxBitmapLayers[i2] = fixedSlot;
                        }
                    }
                } else {
                    List<BitmapProxy> auxBitmaps2 = new ArrayList<>();
                    this.auxBitmapLayers[i2] = auxBitmaps2;
                    if (prevAuxBitmaps == null && i2 == 1) {
                        this.auxBitmapLayers[i2 - 1] = new ArrayList<>();
                    } else {
                        for (BitmapProxy bp2 : prevAuxBitmaps) {
                            if (!finishedAnims.contains(Long.valueOf(bp2.timestamp))) {
                                auxBitmaps2.add(bp2);
                            }
                        }
                        if (this.timestamps[i2] != null) {
                            finishedAnims.addAll(this.timestamps[i2]);
                        }
                    }
                }
            }
        }
    }
}
