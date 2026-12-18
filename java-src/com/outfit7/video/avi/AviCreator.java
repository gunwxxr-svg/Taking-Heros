package com.outfit7.video.avi;

import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.os.Handler;
import android.os.Message;
import com.outfit7.engine.Engine;
import com.outfit7.engine.Recorder;
import com.outfit7.engine.animation.BitmapProxy;
import com.outfit7.engine.animation.Effect;
import com.outfit7.engine.sound.Sound;
import com.outfit7.ffmpeg.JFFMPEG;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.jpeg2avi.Avi;
import com.outfit7.jpeg2avi.AviAudio;
import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.util.Util;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes4.dex */
public class AviCreator {
    private static final long FFMPEG_WATCHER_TIMEOUT = 200;
    private static final int QUIT = 111;
    private static AviCreatorListener aviCreatorListener = null;
    private static final int frameRate = 10;
    public static Handler handler;
    public static ProgressDialog pd;
    protected static boolean quit;
    private static boolean useOnlyAuxAnims;
    private AviAudio audio;
    private Avi avi;
    public static final String TAG = AviCreator.class.getName();
    private static final Lock renderLock = new ReentrantLock();

    public AviCreator(String outputFilePath, int width, int height, int frameRate2, int audioChannels, int audioSampleSizeInBits, int audioSamplesPerSecond) throws Exception {
        this(new File(outputFilePath), width, height, frameRate2, audioChannels, audioSampleSizeInBits, audioSamplesPerSecond);
    }

    public AviCreator(File outputFile, int width, int height, int frameRate2, int audioChannels, int audioSampleSizeInBits, int audioSamplesPerSecond) throws Exception {
        outputFile.getParentFile().mkdirs();
        this.audio = new AviAudio(audioChannels, audioSampleSizeInBits, audioSamplesPerSecond);
        this.avi = new Avi(outputFile.getAbsolutePath(), width, height, "MJPG", frameRate2, this.audio);
    }

    public void addImage(byte[] imageBytes) throws IOException {
        this.avi.addFrame(imageBytes, imageBytes.length);
    }

    public void addImage(InputStream image) throws IOException {
        byte[] data = new byte[image.available()];
        image.read(data);
        addImage(data);
    }

    public void addSound(byte[] soundBytes) throws IOException {
        this.avi.addAudio(soundBytes, soundBytes.length);
    }

    public void addSound(byte[] soundBytes, int length) throws IOException {
        this.avi.addAudio(soundBytes, length);
    }

    public void close() throws IOException {
        this.avi.close();
    }

    public static AviData render(boolean sdcard, TalkingFriendsApplication app, BitmapProxy[] imageFrames, List<Sound>[] soundFrames, final Handler handler2, List<Sound>[] stopSounds, List<BitmapProxy>[] auxAnimations, Effect[] effects, boolean is3gp, List<Sound>[] fadeOuts, boolean soundOnly) throws Exception {
        File aviFile;
        boolean zExists;
        int[] disabledMarkers = Engine.getEngine().getRecorder().getDisabledMarkers();
        if (imageFrames == null) {
            return null;
        }
        List<Recorder.VolumeData>[] volume = Engine.getEngine().getRecorder().getVolume();
        List<Sound>[] stopLoop = Engine.getEngine().getRecorder().getStopLoop();
        useOnlyAuxAnims = TalkingFriendsApplication.getMainActivity().useOnlyAuxAnims();
        if (sdcard) {
            aviFile = soundOnly ? TalkingFriendsApplication.getSdCardRingtoneFile() : TalkingFriendsApplication.getSdCardVideoFile(is3gp);
            if (aviFile.exists()) {
                return new AviData(aviFile.getAbsolutePath(), -1, -1L);
            }
            File otherFile = TalkingFriendsApplication.getCacheVideoFile(is3gp);
            if (otherFile.exists()) {
                aviFile.getParentFile().mkdirs();
                Util.copyFile(otherFile, aviFile);
                return new AviData(aviFile.getAbsolutePath(), -1, -1L);
            }
        } else {
            aviFile = TalkingFriendsApplication.getCacheVideoFile(is3gp);
            if (aviFile.exists()) {
                return new AviData(aviFile.getAbsolutePath(), -1, -1L);
            }
            File otherFile2 = TalkingFriendsApplication.getSdCardVideoFile(is3gp);
            if (otherFile2.exists()) {
                aviFile.getParentFile().mkdirs();
                Util.copyFile(otherFile2, aviFile);
                return new AviData(aviFile.getAbsolutePath(), -1, -1L);
            }
        }
        aviFile.getParentFile().mkdirs();
        int nImageFrames = imageFrames.length;
        handler2.sendMessage(handler2.obtainMessage(14, Integer.valueOf(nImageFrames * 2)));
        int paddingCount = nImageFrames % 10 != 0 ? 0 + (10 - (nImageFrames % 10)) : 0;
        if (paddingCount <= 6) {
            paddingCount += 10;
        }
        int paddingCount2 = paddingCount + 30;
        List<BitmapProxy> images = new ArrayList<>(Arrays.asList(imageFrames));
        for (int i = 0; i < paddingCount2; i++) {
            images.add(new BitmapProxy("animations/padding/padding.jpg"));
        }
        BitmapProxy[] imageFrames2 = (BitmapProxy[]) images.toArray(new BitmapProxy[0]);
        int nImageFrames2 = imageFrames2.length;
        File arDir = new File(TalkingFriendsApplication.getSdCardAssetsDir(), ".AR");
        if (!arDir.exists()) {
            arDir.mkdirs();
        } else if (arDir.isDirectory()) {
            for (File f : arDir.listFiles()) {
                f.delete();
            }
        }
        File arRawPCM = new File(arDir, "AR.raw");
        OutputStream os = new FileOutputStream(arRawPCM);
        Map<String, String> arCache = new HashMap<>();
        List<Sound> activeSounds = new LinkedList<>();
        C1Cnt cnt = new C1Cnt();
        try {
            System.currentTimeMillis();
            int nCores = com.outfit7.funnetworks.util.Util.getNumCores();
            if (nCores > 1) {
                nCores *= 2;
            }
            Thread[] convs = new Thread[nCores];
            for (int i2 = 0; i2 < nCores; i2++) {
                C1Converter conv = new C1Converter((i2 * nImageFrames2) / nCores, ((i2 + 1) * nImageFrames2) / nCores, soundOnly, effects, arDir, disabledMarkers, nImageFrames, auxAnimations, arCache, app, cnt, handler2);
                conv.nImageFrames = nImageFrames2;
                conv.effect = null;
                conv.imageFrames = imageFrames2;
                convs[i2] = new Thread(conv);
                convs[i2].start();
            }
            for (Thread t : convs) {
                t.join();
            }
            System.currentTimeMillis();
            for (int frameIndex = 0; frameIndex < nImageFrames2; frameIndex++) {
                if (quit) {
                }
                if (frameIndex >= soundFrames.length || frameIndex >= nImageFrames) {
                    byte[] ba = new byte[(TalkingFriendsApplication.sRate / 10) * 2];
                    Arrays.fill(ba, (byte) 0);
                    os.write(ba);
                } else {
                    List<Sound> snd = soundFrames[frameIndex];
                    if (snd != null) {
                        for (Sound sound : snd) {
                            if (sound != null) {
                                activeSounds.add(sound);
                                sound.resetSoundPosition();
                                sound.resetFadeOut();
                                sound.resetLooping();
                            }
                        }
                    }
                    List<Sound> snd2 = stopSounds[frameIndex];
                    if (snd2 != null) {
                        for (Sound sound2 : snd2) {
                            if (sound2 != null) {
                                Iterator<Sound> it = activeSounds.iterator();
                                while (it.hasNext()) {
                                    Sound activeSound = it.next();
                                    if (activeSound == sound2) {
                                        it.remove();
                                    }
                                }
                            }
                        }
                    }
                    if (stopLoop[frameIndex] != null) {
                        for (Sound sound3 : stopLoop[frameIndex]) {
                            if (activeSounds.contains(sound3)) {
                                sound3.stopLooping();
                            }
                        }
                    }
                    if (fadeOuts[frameIndex] != null) {
                        for (Sound sound4 : fadeOuts[frameIndex]) {
                            if (activeSounds.contains(sound4)) {
                                sound4.startFadeOut();
                            }
                        }
                    }
                    Iterator<Sound> it2 = activeSounds.iterator();
                    while (it2.hasNext()) {
                        it2.next().fadeOut();
                    }
                    if (volume[frameIndex] != null) {
                        for (Recorder.VolumeData vd : volume[frameIndex]) {
                            vd.setVolume();
                        }
                    }
                    short[] mixedSamples = new short[TalkingFriendsApplication.sRate / 10];
                    Arrays.fill(mixedSamples, (short) 0);
                    for (Sound sound5 : activeSounds) {
                        if (sound5 != null) {
                            short[] samples = sound5.getSound();
                            for (int i3 = 0; samples != null && i3 < samples.length; i3++) {
                                mixedSamples[i3] = (short) (mixedSamples[i3] + ((int) ((samples[i3] * (0.8f + ((activeSounds.size() * 2.0f) / 10.0f))) / activeSounds.size())));
                            }
                        }
                    }
                    byte[] ba2 = new byte[(TalkingFriendsApplication.sRate / 10) * 2];
                    for (int i4 = 0; i4 < mixedSamples.length; i4++) {
                        int i5 = (i4 * 2) + 1;
                        ba2[i5] = (byte) (ba2[i5] | ((byte) ((mixedSamples[i4] & 65280) >> 8)));
                        int i6 = i4 * 2;
                        ba2[i6] = (byte) (ba2[i6] | ((byte) (mixedSamples[i4] & 255)));
                    }
                    os.write(ba2);
                }
            }
            os.close();
            if (quit) {
            }
            String[] args = soundOnly ? new String[]{"ffmpeg", "-f", "s16le", "-ar", new Integer(TalkingFriendsApplication.sRate).toString(), "-ac", "1", "-i", arRawPCM.getAbsolutePath(), "-ar", "44100", "-acodec", "libmp3lame", "-y", aviFile.getAbsolutePath()} : !is3gp ? new String[]{"ffmpeg", "-f", "s16le", "-ar", new Integer(TalkingFriendsApplication.sRate).toString(), "-ac", "1", "-i", arRawPCM.getAbsolutePath(), "-f", "image2", "-r", "10", "-i", arDir.getAbsolutePath() + "/%04d.jpg", "-vcodec", "mpeg4", "-acodec", "aac", "-ab", "64k", "-r", "10", "-s", TalkingFriendsApplication.aviGeom, "-aspect", String.format(Locale.US, "%d:%d", Integer.valueOf(TalkingFriendsApplication.aviGeomX), Integer.valueOf(TalkingFriendsApplication.aviGeomY)), "-ar", "16000", "-strict", "experimental", "-y", aviFile.getAbsolutePath()} : new String[]{"ffmpeg", "-f", "s16le", "-ar", new Integer(TalkingFriendsApplication.sRate).toString(), "-ac", "1", "-i", arRawPCM.getAbsolutePath(), "-f", "image2", "-r", "10", "-i", arDir.getAbsolutePath() + "/%04d.jpg", "-acodec", "libopencore_amrnb", "-ab", "4.75k", "-b", "22k", "-vcodec", "h263", "-ac", "1", "-ar", "8000", "-r", "10", "-s", String.format(Locale.US, "%d:%d", Integer.valueOf(MainProxy.MMSParams.vw), Integer.valueOf(MainProxy.MMSParams.vh)), "-vf", String.format(Locale.US, "pad=%d:%d:%d:%d:black", Integer.valueOf(MainProxy.MMSParams.mmsw), Integer.valueOf(MainProxy.MMSParams.mmsh), Integer.valueOf(MainProxy.MMSParams.padLeft), Integer.valueOf(MainProxy.MMSParams.padTop)), "-y", aviFile.getAbsolutePath()};
            final C1C c = new C1C();
            c.numOfImageFrames = nImageFrames2;
            Thread ffmpegWatcher = new Thread() { // from class: com.outfit7.video.avi.AviCreator.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    int prevFrame = 0;
                    while (!c.quitLoop) {
                        try {
                            Thread.sleep(200L);
                        } catch (InterruptedException e) {
                        }
                        int currFrame = JFFMPEG.getFrameNumber();
                        if (currFrame >= prevFrame) {
                            prevFrame = currFrame;
                            double progress = ((((double) currFrame) * 50.0d) / ((double) c.numOfImageFrames)) + 50.0d;
                            handler2.sendMessage(handler2.obtainMessage(1, Double.valueOf(progress)));
                        }
                    }
                }
            };
            ffmpegWatcher.start();
            JFFMPEG.main_ffmpeg(args.length, args);
            c.quitLoop = true;
            if (!quit) {
                int lengthInSeconds = Math.round((1.0f * nImageFrames2) / 10.0f);
                return new AviData(aviFile.getAbsolutePath(), lengthInSeconds, aviFile.length());
            }
            if (aviFile.exists()) {
                aviFile.delete();
            }
        } finally {
            if (arDir.exists()) {
                if (arDir.isDirectory()) {
                    for (File f2 : arDir.listFiles()) {
                        f2.delete();
                    }
                }
                arDir.delete();
            }
        }
    }

    /* JADX INFO: renamed from: com.outfit7.video.avi.AviCreator$1Cnt, reason: invalid class name */
    class C1Cnt {
        int nDone;

        C1Cnt() {
        }
    }

    /* JADX INFO: renamed from: com.outfit7.video.avi.AviCreator$1Converter, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    class C1Converter implements Runnable {
        Bitmap bm;
        Effect effect;
        int end;
        BitmapProxy[] imageFrames;
        int nImageFrames;
        int start;
        final /* synthetic */ TalkingFriendsApplication val$app;
        final /* synthetic */ Map val$arCache;
        final /* synthetic */ File val$arDir;
        final /* synthetic */ List[] val$auxAnimations;
        final /* synthetic */ C1Cnt val$cnt;
        final /* synthetic */ int[] val$disabledMarkers;
        final /* synthetic */ Effect[] val$effects;
        final /* synthetic */ Handler val$handler;
        final /* synthetic */ int val$origNImageFrames;
        final /* synthetic */ boolean val$soundOnly;

        C1Converter(int start, int end, boolean z, Effect[] effectArr, File file, int[] iArr, int i, List[] listArr, Map map, TalkingFriendsApplication talkingFriendsApplication, C1Cnt c1Cnt, Handler handler) {
            this.val$soundOnly = z;
            this.val$effects = effectArr;
            this.val$arDir = file;
            this.val$disabledMarkers = iArr;
            this.val$origNImageFrames = i;
            this.val$auxAnimations = listArr;
            this.val$arCache = map;
            this.val$app = talkingFriendsApplication;
            this.val$cnt = c1Cnt;
            this.val$handler = handler;
            this.start = start;
            this.end = end;
            int w = (int) TalkingFriendsApplication.getMainActivity().imgWidth;
            int h = (int) TalkingFriendsApplication.getMainActivity().imgHeight;
            this.bm = Bitmap.createBitmap(w, h, Bitmap.Config.RGB_565);
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                int frameIndex = this.start;
                while (frameIndex < this.end) {
                    if (AviCreator.quit) {
                        this.bm.recycle();
                        return;
                    }
                    if (!this.val$soundOnly) {
                        if (this.effect == null && this.val$effects != null && frameIndex < this.val$effects.length) {
                            this.effect = this.val$effects[frameIndex];
                            if (this.effect != null) {
                                this.effect.reset();
                            }
                        }
                        if (this.effect != null) {
                            this.effect.nextEffectFrame();
                        }
                        File arFile = new File(this.val$arDir, String.format(Locale.US, "%04d.jpg", Integer.valueOf(frameIndex)));
                        if (frameIndex >= this.val$disabledMarkers.length || this.val$disabledMarkers[frameIndex] == 1 || this.val$disabledMarkers[frameIndex] == 2) {
                        }
                        boolean imgIsNull = true;
                        if (this.imageFrames[frameIndex] != null && (!AviCreator.useOnlyAuxAnims || frameIndex >= this.val$origNImageFrames)) {
                            imgIsNull = false;
                        }
                        if ((frameIndex >= this.val$auxAnimations.length || frameIndex >= this.val$origNImageFrames || this.val$auxAnimations[frameIndex] == null) && !imgIsNull && this.effect == null && this.imageFrames[frameIndex].canRecycle) {
                            try {
                                Util.copyFile(this.imageFrames[frameIndex].readBitmap(this.val$app), arFile);
                            } catch (IOException e) {
                                this.bm.recycle();
                                return;
                            }
                        } else {
                            try {
                                System.currentTimeMillis();
                                InputStream is = AviCreator.convertPngToJpg(this.val$app, this.imageFrames[frameIndex], (frameIndex >= this.val$auxAnimations.length || frameIndex >= this.val$origNImageFrames) ? null : this.val$auxAnimations[frameIndex], this.effect, this.bm);
                                System.currentTimeMillis();
                                try {
                                    Util.copyFile(is, arFile);
                                    is.close();
                                } catch (Throwable th) {
                                    is.close();
                                    throw th;
                                }
                            } catch (Exception e2) {
                                Logger.warning(AviCreator.TAG, e2.getMessage(), (Throwable) e2);
                            }
                        }
                    }
                    C1Cnt c1Cnt = this.val$cnt;
                    int i = c1Cnt.nDone + 1;
                    c1Cnt.nDone = i;
                    if (i % 10 == 0) {
                        double progress = (50.0d * ((double) this.val$cnt.nDone)) / ((double) this.nImageFrames);
                        this.val$handler.sendMessage(this.val$handler.obtainMessage(1, Double.valueOf(progress)));
                    }
                    frameIndex++;
                }
                this.bm.recycle();
            } catch (Throwable th2) {
                this.bm.recycle();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: com.outfit7.video.avi.AviCreator$1C, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    final class C1C {
        public int numOfImageFrames;
        public boolean quitLoop;

        C1C() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static InputStream convertPngToJpg(Context co, BitmapProxy bp, List<BitmapProxy> auxImages, Effect effect, Bitmap bm) throws IOException {
        if (useOnlyAuxAnims) {
            if (bm == null || bm.isRecycled()) {
                int w = (int) TalkingFriendsApplication.getMainActivity().imgWidth;
                int h = (int) TalkingFriendsApplication.getMainActivity().imgHeight;
                bm = Bitmap.createBitmap(w, h, Bitmap.Config.RGB_565);
            }
        } else {
            Bitmap robm = bp.loadBitmap(co);
            bm = Bitmap.createBitmap(robm, 0, 0, robm.getWidth(), robm.getHeight(), TalkingFriendsApplication.getMainActivity().origScalingMatrix, true).copy(Bitmap.Config.RGB_565, true);
            if (bp.canRecycle) {
                robm.recycle();
            }
        }
        Canvas c = new Canvas(bm);
        if (auxImages != null) {
            for (BitmapProxy bmProxy : auxImages) {
                Bitmap auxBM = bmProxy.loadBitmap(TalkingFriendsApplication.getInstance());
                Matrix m = new Matrix();
                m.preTranslate(bmProxy.xPre, bmProxy.yPre);
                m.postTranslate(bmProxy.x, bmProxy.y);
                c.drawBitmap(auxBM, m, null);
                if (bmProxy.canRecycle) {
                    Engine.recycle(auxBM);
                }
            }
        }
        if (effect != null) {
            effect.draw(c);
        }
        System.currentTimeMillis();
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        bm.compress(Bitmap.CompressFormat.JPEG, 50, baos);
        baos.close();
        System.currentTimeMillis();
        if (!useOnlyAuxAnims) {
            Engine.recycle(bm);
        }
        return new ByteArrayInputStream(baos.toByteArray());
    }

    public static void renderAvi(boolean sdcard, AviCreatorListener aviCreatorListener2) {
        renderAvi(sdcard, aviCreatorListener2, false);
    }

    public static void renderAvi(boolean sdcard, AviCreatorListener aviCreatorListener2, boolean is3gp) {
        renderAvi(sdcard, aviCreatorListener2, is3gp, false);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.outfit7.video.avi.AviCreator$3] */
    public static void renderAvi1(final boolean sdcard, final AviCreatorListener aviCreatorListener2, final boolean is3gp, final boolean soundOnly) {
        renderLock.lock();
        try {
            quit = false;
            handler = new Handler() { // from class: com.outfit7.video.avi.AviCreator.2
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    if (!AviCreator.quit) {
                        switch (message.what) {
                            case 1:
                                aviCreatorListener2.onProgressUpdate(((Double) message.obj).doubleValue());
                                break;
                            case 3:
                                aviCreatorListener2.onComplete((AviData) message.obj);
                                break;
                            case 14:
                                aviCreatorListener2.onProgressInit(((Integer) message.obj).intValue());
                                break;
                            case 15:
                                aviCreatorListener2.onError((Throwable) message.obj);
                                break;
                            case 111:
                                aviCreatorListener2.onQuit();
                                break;
                        }
                    }
                }
            };
            new Thread() { // from class: com.outfit7.video.avi.AviCreator.3
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    AviCreator.renderLock.lock();
                    try {
                        TalkingFriendsApplication appState = (TalkingFriendsApplication) TalkingFriendsApplication.getMainActivity().getApplicationContext();
                        AviData aviData = AviCreator.render(sdcard, appState, TalkingFriendsApplication.getFrames(), TalkingFriendsApplication.getSounds(), AviCreator.handler, TalkingFriendsApplication.getStopSounds(), TalkingFriendsApplication.getAuxAnimations(), TalkingFriendsApplication.getEffects(), is3gp, TalkingFriendsApplication.getFadeOuts(), soundOnly);
                        if (AviCreator.quit) {
                            AviCreator.handler.sendMessage(AviCreator.handler.obtainMessage(111));
                        } else {
                            AviCreator.handler.sendMessage(AviCreator.handler.obtainMessage(3, aviData));
                        }
                    } catch (Exception e) {
                        Logger.debug("==010==", "avi error", (Throwable) e);
                        AviCreator.handler.sendMessage(AviCreator.handler.obtainMessage(15, e));
                    } finally {
                        AviCreator.renderLock.unlock();
                    }
                }
            }.start();
        } finally {
            renderLock.unlock();
        }
    }

    private static class Progress extends Thread {
        Handler handler;
        int nFramesTotal;

        Progress(final AviCreatorListener aviCreatorListener) {
            AviCreatorListener unused = AviCreator.aviCreatorListener = aviCreatorListener;
            this.handler = new Handler() { // from class: com.outfit7.video.avi.AviCreator.Progress.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    switch (message.what) {
                        case 1:
                            aviCreatorListener.onProgressUpdate(((Double) message.obj).doubleValue());
                            break;
                        case 3:
                            aviCreatorListener.onComplete(Engine.getEngine().recorder.getAviData());
                            break;
                        case 14:
                            aviCreatorListener.onProgressInit(((Integer) message.obj).intValue());
                            break;
                        case 15:
                            aviCreatorListener.onError((Throwable) message.obj);
                            break;
                        case 111:
                            aviCreatorListener.onQuit();
                            break;
                    }
                }
            };
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            this.nFramesTotal = Engine.getEngine().getRecorder().getNFramesRecorded();
            this.handler.sendMessage(this.handler.obtainMessage(14, Integer.valueOf(this.nFramesTotal)));
            double lastPct = 0.0d;
            while (true) {
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException e) {
                }
                if (!Engine.getEngine().getRecorder().getIsConvRunning()) {
                    break;
                }
                this.nFramesTotal = Engine.getEngine().getRecorder().getNFramesRecorded();
                double pct = (((double) JFFMPEG.getFrameNumber()) * 100.0d) / ((double) this.nFramesTotal);
                if (pct >= 100.0d) {
                    pct = 100.0d;
                }
                if (pct > lastPct) {
                    lastPct = pct;
                    this.handler.sendMessage(this.handler.obtainMessage(1, Double.valueOf(pct)));
                }
            }
            if (AviCreator.quit) {
                this.handler.sendMessage(this.handler.obtainMessage(111, null));
            } else {
                this.handler.sendMessage(this.handler.obtainMessage(3, null));
            }
        }
    }

    public static void renderAvi(boolean sdcard, AviCreatorListener aviCreatorListener2, boolean is3gp, boolean soundOnly) {
        quit = false;
        new Progress(aviCreatorListener2).start();
    }

    public static void quitConverting() {
        if (!quit) {
            quit = true;
            if (aviCreatorListener != null) {
                aviCreatorListener.onQuit();
            }
        }
    }
}
