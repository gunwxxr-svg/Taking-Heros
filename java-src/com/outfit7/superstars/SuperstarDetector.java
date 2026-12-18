package com.outfit7.superstars;

import android.media.AudioRecord;
import android.widget.Toast;
import com.ironsource.sdk.constants.Constants;
import com.outfit7.engine.sound.SuperstarSound;
import com.outfit7.fftw3.FloatArray;
import com.outfit7.fftw3.JFFTW;
import com.outfit7.fftw3.ShortArray;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes3.dex */
public class SuperstarDetector {
    private static final int F = 44100;
    private static final int FFTSIZE = 1024;
    private static final int MAX_TOYS = 3;
    private static final int NSEC = 3;
    private static final int ROLL_CALL_ID = 38;
    private static final int WINDOW_SIZE = 882;
    private static boolean fftwLoaded = false;
    private static int nCalled = 0;
    private static final int startOffset = 20;
    private static long tmPlaySound;
    private static long tmStartRec;

    private static synchronized boolean enter() {
        boolean z;
        if (nCalled > 0) {
            z = false;
        } else {
            nCalled++;
            z = true;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void exit() {
        if (nCalled > 0) {
            nCalled--;
        }
    }

    public static boolean pingSS() {
        if (!enter()) {
            return false;
        }
        if (!fftwLoaded) {
            try {
                System.loadLibrary(Util.hasVFPSupport() ? "fftw3001" : "fftw3001_soft");
                fftwLoaded = true;
            } catch (UnsatisfiedLinkError e) {
                exit();
                return false;
            }
        }
        AudioRecord ar = new AudioRecord(1, 44100, 2, 2, 264600);
        if (ar.getState() != 1) {
            ar.release();
            return false;
        }
        final CountDownLatch ssLatch = new CountDownLatch(1);
        SuperstarSound snd = SuperstarsSoundGenerator.getInstance().createSound(38);
        snd.setPosAction(new Runnable() { // from class: com.outfit7.superstars.SuperstarDetector.1
            @Override // java.lang.Runnable
            public void run() {
                long unused = SuperstarDetector.tmPlaySound = System.currentTimeMillis();
                ssLatch.countDown();
                Logger.debug("==010==", "tmPlaySound = " + SuperstarDetector.tmPlaySound);
            }
        });
        ar.startRecording();
        final short[] samples = new short[132300];
        short[] sa = new short[samples.length / 3];
        int pos = 0;
        do {
            if (pos == 0) {
                tmStartRec = System.currentTimeMillis();
                Logger.debug("==010==", "tmStartRec = " + tmStartRec);
                SuperstarsSoundGenerator.getInstance().stopCurrentSound();
                SuperstarsSoundGenerator.getInstance().playPingSound(snd);
            }
            int nRead = ar.read(sa, 0, sa.length);
            if (nRead <= 0) {
                break;
            }
            if (nRead + pos > samples.length) {
                nRead = samples.length - pos;
            }
            System.arraycopy(sa, 0, samples, pos, nRead);
            pos += nRead;
        } while (pos != samples.length);
        Logger.debug("==010==", "ar done");
        ar.release();
        Thread t = new Thread() { // from class: com.outfit7.superstars.SuperstarDetector.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    ssLatch.await();
                } catch (InterruptedException e2) {
                }
                int tmDelta = (int) (SuperstarDetector.tmPlaySound - SuperstarDetector.tmStartRec);
                Logger.debug("==010==", "tmDelta = " + tmDelta);
                short[] sArr = new short[1024];
                List<float[]> fftData = new ArrayList<>();
                long tmzac = System.currentTimeMillis();
                int NROWS = samples.length / 441;
                FloatArray results = new FloatArray(NROWS * 4);
                ShortArray fftBuckets = new ShortArray(4);
                fftBuckets.setitem(0, (short) 23);
                fftBuckets.setitem(1, (short) 93);
                fftBuckets.setitem(2, (short) 30);
                fftBuckets.setitem(3, (short) 86);
                ShortArray inSamples = new ShortArray(samples.length);
                for (int i = 0; i < samples.length; i++) {
                    inSamples.setitem(i, samples[i]);
                }
                JFFTW.fft(inSamples.cast(), samples.length, 1024, 441, fftBuckets.cast(), 4, results.cast());
                inSamples.delete();
                fftBuckets.delete();
                for (int i2 = 0; i2 < NROWS; i2++) {
                    fftData.add(new float[]{results.getitem((i2 * 4) + 0), results.getitem((i2 * 4) + 1), results.getitem((i2 * 4) + 2), results.getitem((i2 * 4) + 3)});
                    if (TalkingFriendsApplication.isInDebugMode()) {
                        Logger.debug("==999==", String.format("%3d %14.8f %14.8f %14.8f %14.8f", Integer.valueOf(i2), Float.valueOf(results.getitem((i2 * 4) + 0)), Float.valueOf(results.getitem((i2 * 4) + 1)), Float.valueOf(results.getitem((i2 * 4) + 2)), Float.valueOf(results.getitem((i2 * 4) + 3))));
                    }
                }
                results.delete();
                long tmend = System.currentTimeMillis();
                Logger.debug("==010==", "tm fft = " + (tmend - tmzac));
                SuperstarDetector.analyse(fftData, tmDelta);
                SuperstarDetector.exit();
            }
        };
        synchronized (t) {
            t.start();
        }
        return true;
    }

    private static int findWindow(List<float[]> fftData, int idx, int start, int window, float required, int max) {
        int found = 0;
        loop0: for (int pos = start; pos < fftData.size() - window; pos++) {
            for (int i = 0; i < window; i++) {
                if (fftData.get(pos + i) == null || fftData.get(pos + i)[idx] < required) {
                }
            }
            found = pos;
        }
        if (found > start + max) {
            return 0;
        }
        return found;
    }

    private static float avg(int idx, List<float[]> fftData) {
        float avg = 0.0f;
        int cnt = 0;
        for (int i = 60; i < 120; i++) {
            float[] amps = fftData.get(i);
            if (amps != null) {
                float last = amps[idx];
                if (!Float.isInfinite(last)) {
                    avg += last;
                    cnt++;
                }
            }
        }
        if (cnt == 0) {
            return 0.0f;
        }
        return avg / cnt;
    }

    private static boolean present(int idx, int ping, float avg, List<float[]> fftData) {
        int idx2 = idx * 2;
        boolean found = false;
        int pup1 = findWindow(fftData, idx2, ping + 20, 10, -5.0f, 30);
        int pup2 = findWindow(fftData, idx2 + 1, ping + 20, 10, avg + 30.0f, 30);
        if (pup1 > 0 && pup2 > 0) {
            if (Math.abs(pup1 - pup2) < 10) {
                found = true;
            } else {
                if (pup1 > pup2) {
                    pup2 = findWindow(fftData, idx2 + 1, pup1, 10, avg + 30.0f, 30);
                } else {
                    pup1 = findWindow(fftData, idx2, pup2, 10, -5.0f, 30);
                }
                if (Math.abs(pup1 - pup2) < 10) {
                    found = true;
                }
            }
        }
        Logger.debug("==010==", "freq idx = " + idx2);
        Logger.debug("==010==", "pup1 = " + pup1);
        Logger.debug("==010==", "pup2 = " + pup2);
        return found;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void analyse(List<float[]> fftData, int tmDelta) {
        final StringBuilder sb = new StringBuilder("SS present: [");
        float[] avgs = {avg(1, fftData), avg(3, fftData)};
        int ping = (tmDelta / 10) + 10;
        Logger.debug("==010==", "ping = " + ping);
        List<Integer> present = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            int toyFreq = i % 2;
            if (present(toyFreq, (i * 20) + ping, avgs[toyFreq], fftData)) {
                sb.append(i + 1);
                present.add(Integer.valueOf(i));
            }
        }
        sb.append(Constants.RequestParameters.RIGHT_BRACKETS);
        Logger.debug("==010==", "" + ((Object) sb));
        if (TalkingFriendsApplication.isInDebugMode()) {
            TalkingFriendsApplication.getMainActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.superstars.SuperstarDetector.3
                @Override // java.lang.Runnable
                public void run() {
                    Toast toast = Toast.makeText(TalkingFriendsApplication.getMainActivity().getApplicationContext(), "" + ((Object) sb), 0);
                    toast.setGravity(17, 0, 0);
                    toast.show();
                }
            });
        }
        TalkingFriendsApplication.getMainActivity().notifySSPresent(present);
    }
}
