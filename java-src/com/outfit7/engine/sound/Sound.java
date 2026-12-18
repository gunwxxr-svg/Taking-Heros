package com.outfit7.engine.sound;

import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import com.outfit7.engine.Engine;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import java.util.Arrays;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Sound implements Cloneable {
    private static Handler handler;
    protected int adjustedSampleOffset;
    public AudioTrack audioTrack;
    public Condition cond;
    protected int currSample;
    private int dLoopFrames;
    private float duration;
    private boolean isLooping;
    private boolean isRecLooping;
    protected int lastFrameIndex;
    private Listener listener;
    public Lock lock;
    public int loopEndFrame;
    public int loopStartFrame;
    int nPlay;
    public int nSamples;
    private int nSamplesWritten;
    private int nStopLooping;
    protected Runnable posAction;
    public boolean recorded;
    protected int sRate;
    public short[] speech;
    private float step;
    private long subFrameDelay;
    private long timeRecorded;
    private static final String TAG = Sound.class.getName();
    private static HandlerThread handlerThread = new HandlerThread("SoundHandlerThread");
    public boolean isRecordable = true;
    private boolean killMic = true;
    private long stopDelayMillis = 0;
    private float volume = 1.0f;
    private float currVolume = 1.0f;

    static {
        handlerThread.start();
        handler = new Handler(handlerThread.getLooper());
    }

    public int getSamplingRate() {
        return this.sRate;
    }

    public Sound() {
        init();
    }

    public Sound adjustSamples() {
        return adjustSamples(this.lastFrameIndex);
    }

    public Sound adjustSamples(int skip) {
        int samplesSkipped = (this.sRate * skip) / 10;
        if (samplesSkipped >= this.nSamples) {
            return null;
        }
        this.nSamples -= samplesSkipped;
        short[] sa = new short[this.nSamples];
        System.arraycopy(this.speech, samplesSkipped, sa, 0, this.nSamples);
        this.speech = sa;
        return this;
    }

    private void init() {
        this.lock = new ReentrantLock();
        this.cond = this.lock.newCondition();
        this.audioTrack = null;
        this.currSample = 0;
        setSamplingRate();
    }

    protected void setSamplingRate() {
        this.sRate = TalkingFriendsApplication.sRate;
    }

    public void setPosAction(Runnable posAction) {
        this.posAction = posAction;
    }

    public void setKillMic(boolean killMic) {
        this.killMic = killMic;
    }

    private void setupEndOfTrackListener(AudioTrack at) {
        at.setNotificationMarkerPosition((this.nSamplesWritten - 1) + this.dLoopFrames);
        at.setPlaybackPositionUpdateListener(new AudioTrack.OnPlaybackPositionUpdateListener() { // from class: com.outfit7.engine.sound.Sound.1
            @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
            public void onMarkerReached(AudioTrack at2) {
                if (Sound.this.posAction != null) {
                    Sound.this.posAction.run();
                }
                Sound.this.stopPlaying();
            }

            @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
            public void onPeriodicNotification(AudioTrack at2) {
            }
        }, handler);
    }

    public synchronized void play() {
        if (this.speech != null && this.nSamples > 0) {
            this.nPlay++;
            if (this.nPlay != 0) {
                this.listener = Engine.getEngine().listener;
                if (this.listener != null && this.killMic) {
                    this.listener.disableListener();
                }
                short[] speech = this.speech;
                int nSamples = this.nSamples;
                if (this.subFrameDelay != 0) {
                    int paddingFrames = (int) ((((long) this.sRate) * this.subFrameDelay) / 1000);
                    Logger.debug("==300==", "paddingFrames = " + paddingFrames);
                    speech = new short[this.speech.length + paddingFrames];
                    System.arraycopy(this.speech, 0, speech, paddingFrames, this.speech.length);
                    nSamples += paddingFrames;
                }
                if (nSamples > speech.length) {
                    nSamples = speech.length;
                }
                AudioTrack at = new AudioTrack(3, this.sRate, 2, 2, nSamples * 4, 0);
                this.nSamplesWritten = at.write(speech, 0, nSamples);
                if (this.nSamplesWritten == -2) {
                    Logger.error(TAG, "AudioTrack parameters don't resolve to valid data and indexes. Skipping play");
                } else if (this.nSamplesWritten == -3) {
                    Logger.error(TAG, "AudioTrack wasn't properly initialized. Skipping play");
                } else {
                    if (this.loopEndFrame == Integer.MAX_VALUE) {
                        this.loopEndFrame = this.nSamplesWritten;
                    }
                    if (this.loopEndFrame > 0) {
                        at.setNotificationMarkerPosition(this.loopEndFrame);
                        at.setPlaybackPositionUpdateListener(new AudioTrack.OnPlaybackPositionUpdateListener() { // from class: com.outfit7.engine.sound.Sound.2
                            @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
                            public void onMarkerReached(AudioTrack at2) {
                                try {
                                    int pos = at2.getPlaybackHeadPosition();
                                    int n = (pos - Sound.this.loopStartFrame) / (Sound.this.loopEndFrame - Sound.this.loopStartFrame);
                                    if (Build.VERSION.SDK_INT >= 19) {
                                        n++;
                                    }
                                    Sound.this.dLoopFrames = (Sound.this.loopEndFrame - Sound.this.loopStartFrame) * n;
                                    try {
                                        at2.pause();
                                        at2.setPlaybackHeadPosition(Sound.this.loopStartFrame);
                                        at2.setNotificationMarkerPosition(Sound.this.loopStartFrame + Sound.this.dLoopFrames);
                                        at2.play();
                                    } catch (IllegalStateException e) {
                                    }
                                } catch (Exception e2) {
                                }
                            }

                            @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
                            public void onPeriodicNotification(AudioTrack at2) {
                            }
                        }, handler);
                    } else {
                        setupEndOfTrackListener(at);
                    }
                    at.setPlaybackHeadPosition(this.adjustedSampleOffset);
                    try {
                        at.play();
                        if (!this.recorded && Engine.getEngine() != null && Engine.getEngine().recorder != null) {
                            Engine.getEngine().recorder.addSound(this);
                        }
                        this.audioTrack = at;
                    } catch (IllegalStateException e) {
                        at.release();
                        throw new IllegalStateException("Uninitialised AudioTrack, sRate = " + this.sRate + ", atBufferSize = " + (nSamples * 2), e);
                    }
                }
            }
        }
    }

    public short[] getSound() {
        short[] speech = this.speech;
        int nSamples = this.nSamples;
        if (this.subFrameDelay != 0) {
            int paddingFrames = (int) ((((long) this.sRate) * this.subFrameDelay) / 1000);
            Logger.debug("==300==", "paddingFrames = " + paddingFrames);
            speech = new short[this.speech.length + paddingFrames];
            System.arraycopy(this.speech, 0, speech, paddingFrames, this.speech.length);
            nSamples += paddingFrames;
        }
        if (this.currSample >= nSamples && (this.loopEndFrame <= 0 || !this.isRecLooping)) {
            return null;
        }
        short[] sa = new short[this.sRate / 10];
        if (this.loopEndFrame > 0 && this.currSample + sa.length > this.loopStartFrame && this.step == 0.0f && this.isRecLooping) {
            if (this.currSample > this.loopEndFrame) {
                this.currSample = this.loopStartFrame;
                if (this.currSample + sa.length > speech.length) {
                    System.arraycopy(speech, this.currSample, sa, 0, speech.length - this.currSample);
                    Arrays.fill(sa, speech.length - this.currSample, sa.length, (short) 0);
                } else {
                    System.arraycopy(speech, this.currSample, sa, 0, sa.length);
                }
            } else if (this.currSample + sa.length > this.loopEndFrame) {
                System.arraycopy(speech, this.currSample, sa, 0, this.loopEndFrame - this.currSample);
                System.arraycopy(speech, this.loopStartFrame, sa, this.loopEndFrame - this.currSample, sa.length - (this.loopEndFrame - this.currSample));
            } else {
                System.arraycopy(speech, this.currSample, sa, 0, sa.length);
            }
        } else if (this.currSample + sa.length > speech.length) {
            System.arraycopy(speech, this.currSample, sa, 0, speech.length - this.currSample);
            Arrays.fill(sa, speech.length - this.currSample, sa.length, (short) 0);
        } else {
            System.arraycopy(speech, this.currSample, sa, 0, sa.length);
        }
        if (this.step != 0.0f) {
            this.volume -= this.step;
        }
        if (this.volume < 1.0f) {
            if (this.volume < 0.0f) {
                this.volume = 0.0f;
            }
            for (int i = 0; i < sa.length; i++) {
                sa[i] = (short) (sa[i] * this.volume);
            }
        }
        this.currSample += sa.length;
        return sa;
    }

    public void resetSoundPosition() {
        this.currSample = this.adjustedSampleOffset;
    }

    public Sound setStopDelay(long stopDelayMillis) {
        this.stopDelayMillis = stopDelayMillis;
        return this;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [com.outfit7.engine.sound.Sound$3] */
    public void stopPlaying() {
        synchronized (this) {
            if (this.nPlay != 0) {
                this.nPlay--;
                if (this.stopDelayMillis <= 0) {
                    stopTheAudioTrack();
                } else {
                    new Thread() { // from class: com.outfit7.engine.sound.Sound.3
                        @Override // java.lang.Thread, java.lang.Runnable
                        public void run() {
                            if (Sound.this.stopDelayMillis > 0) {
                                try {
                                    Thread.sleep(Sound.this.stopDelayMillis);
                                } catch (InterruptedException e) {
                                }
                            }
                            Sound.this.stopTheAudioTrack();
                        }
                    }.start();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopTheAudioTrack() {
        synchronized (Engine.getEngine()) {
            if (Engine.getEngine().recorder != null) {
                Engine.getEngine().recorder.addStopSound(this);
            }
            if (this.audioTrack != null) {
                if (this.audioTrack.getState() == 1) {
                    this.audioTrack.flush();
                    this.audioTrack.stop();
                    this.audioTrack.release();
                    this.audioTrack = null;
                    if (this.listener != null && this.killMic) {
                        this.listener.enableListener();
                    }
                }
            }
        }
    }

    public boolean equals(Object s) {
        return (s instanceof Sound) && ((Sound) s).speech == this.speech;
    }

    public void resetLooping() {
        if (this.loopEndFrame != 0) {
            this.isRecLooping = true;
        }
    }

    public void resetFadeOut() {
        this.step = 0.0f;
    }

    public void startFadeOut() {
        startFadeOut(this.duration);
    }

    public void startFadeOut(float duration) {
        this.duration = duration;
        this.step = 1.0f / (10.0f * duration);
        this.volume = this.currVolume;
        stopLooping();
        Engine.getEngine().recorder.addFadeOut(this);
    }

    public void resetVolume() {
        this.volume = this.currVolume;
    }

    public void fadeOut() {
        if (this.step != 0.0f) {
            this.volume -= this.step;
            if (this.volume < 0.0f) {
                this.volume = 0.0f;
            }
            if (this.audioTrack != null) {
                this.audioTrack.setStereoVolume(this.volume, this.volume);
            }
        }
    }

    public void setVolume(float volume) {
        if (volume > 1.0f) {
            volume = 1.0f;
        }
        this.currVolume = volume;
        this.volume = volume;
        if (volume < 0.0f) {
            volume = 0.0f;
        }
        if (this.audioTrack != null) {
            this.audioTrack.setStereoVolume(volume, volume);
        }
        Engine.getEngine().recorder.setVolume(this);
    }

    public float getVolume() {
        return this.volume;
    }

    public void stopLooping() {
        this.isLooping = false;
        if (this.audioTrack != null) {
            try {
                setupEndOfTrackListener(this.audioTrack);
            } catch (IllegalStateException e) {
            }
        }
        int i = this.nStopLooping;
        this.nStopLooping = i + 1;
        if (i <= 0) {
            Engine.getEngine().recorder.addStopLoop(this);
        }
    }

    public void stopRecLooping() {
        this.isRecLooping = false;
    }

    public void incLastFrameIndex() {
        this.lastFrameIndex++;
    }

    public void setLastFrameIndex(int lastFrameIndex) {
        this.lastFrameIndex = lastFrameIndex;
    }

    public void incRefCnt() {
    }

    public void decRefCnt() {
    }

    public Sound newInstance() {
        return this;
    }

    public short[] getSoundSamples() {
        return this.speech;
    }

    public void markTimeRecorded() {
        this.timeRecorded = System.currentTimeMillis();
    }

    public long getTimeRecorded() {
        return this.timeRecorded;
    }

    public void setSubFrameDelay(long frameStartTime) {
        if (this.timeRecorded != 0 && this.subFrameDelay == 0) {
            this.subFrameDelay = this.timeRecorded - frameStartTime;
            if (this.subFrameDelay < 0) {
                this.subFrameDelay = 0L;
            }
            if (this.subFrameDelay > 99) {
                this.subFrameDelay = 99L;
            }
        }
    }
}
