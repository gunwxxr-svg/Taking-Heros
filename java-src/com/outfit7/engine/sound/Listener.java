package com.outfit7.engine.sound;

import com.outfit7.engine.Engine;
import com.outfit7.engine.animation.AnimatingThread;
import com.outfit7.engine.soundProcessing.SoundProcessing;
import com.outfit7.gamelogic.StateManager;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingfriends.animations.DefaultListenAnimation;
import com.outfit7.talkingfriends.animations.ListenAnimation;
import com.outfit7.talkingfriends.animations.ListenAnimationFactory;
import com.outfit7.talkingfriends.animations.SpeechAnimation;
import com.outfit7.talkingfriends.animations.TalkAnimation;
import com.outfit7.talkingfriends.animations.TalkAnimationFactory;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes3.dex */
public class Listener extends Thread {
    private static final String TAG = Listener.class.getName();
    public static int silenceCountMax = -1;
    public static double silenceNormFactor = -1.0d;
    public ARConsumer arConsumer;
    public int disableListener;
    public Condition listenCond;
    public Lock listenLock;
    public ListenerLoop listenerLoop;
    private int nDisabled;
    private int nSilenceRequests;
    private boolean quit;
    private Object quitMonitor;
    private boolean recording;
    private RemainingCallback remainingCallback;
    public boolean shouldFlushRecordingBuffer;
    public SoundProcessing soundProcessing;
    private SoundProcessor soundProcessor;

    public interface ListenerLoop {
        int getListenDurationSeconds();

        int getNormalisedMouthIndex(int i);

        void process(short[] sArr);

        void resetListenAnimation();

        boolean shouldUseNormalRecording();
    }

    public Listener(ListenerLoop listenerLoop) {
        super(Listener.class.getSimpleName());
        this.shouldFlushRecordingBuffer = true;
        this.listenLock = new ReentrantLock();
        this.listenCond = this.listenLock.newCondition();
        this.nSilenceRequests = 1;
        this.quit = false;
        this.quitMonitor = new Object();
        this.remainingCallback = new RemainingCallback();
        this.listenerLoop = listenerLoop;
        if (this.listenerLoop == null) {
            this.listenerLoop = new DefaultListenerLoop();
        }
        this.soundProcessing = new SoundProcessing(TalkingFriendsApplication.getSoundProcessingSettings(), TalkingFriendsApplication.sRate * this.listenerLoop.getListenDurationSeconds(), (TalkingFriendsApplication.sRate * 2) / 10, TalkingFriendsApplication.sRate);
        if (silenceCountMax != -1) {
            this.soundProcessing.setSilenceCountMax(silenceCountMax);
        }
        if (silenceNormFactor != -1.0d) {
            this.soundProcessing.setSilenceNormFactor(silenceNormFactor);
        }
    }

    public short[] readSPData() {
        short[] sa = new short[this.soundProcessing.getNSamplesProcessed()];
        int nSamplesProcessed = this.soundProcessing.readFromBuffer(sa, 0, sa.length);
        if (nSamplesProcessed < sa.length) {
            short[] tmp = new short[nSamplesProcessed];
            System.arraycopy(sa, 0, tmp, 0, tmp.length);
            return tmp;
        }
        return sa;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void writeSPData(short[] arTempBuffer) {
        this.soundProcessing.add16BitData(arTempBuffer, arTempBuffer.length);
    }

    public void flushSPBuffer() {
        this.soundProcessing.flushProcessingBuffer();
    }

    public void clearSPBuffer() {
        this.soundProcessing.clearBuffer();
    }

    public synchronized void listenAnimRefused() {
        this.listenerLoop.resetListenAnimation();
    }

    /* JADX INFO: loaded from: classes4.dex */
    public class DefaultListenerLoop implements ListenerLoop {
        private ListenAnimation listenAnimation;

        public DefaultListenerLoop() {
        }

        @Override // com.outfit7.engine.sound.Listener.ListenerLoop
        public int getListenDurationSeconds() {
            return 15;
        }

        @Override // com.outfit7.engine.sound.Listener.ListenerLoop
        public boolean shouldUseNormalRecording() {
            return true;
        }

        @Override // com.outfit7.engine.sound.Listener.ListenerLoop
        public void resetListenAnimation() {
            synchronized (this) {
                if (this.listenAnimation != null) {
                    if (this.listenAnimation instanceof DefaultListenAnimation) {
                        ((DefaultListenAnimation) this.listenAnimation).scheduleIdleAnimation();
                    }
                    this.listenAnimation.stopListening();
                    Listener.this.clearSPBuffer();
                    this.listenAnimation = null;
                }
            }
        }

        private void customSoundProcess(short[] arTempBuffer) {
            if (Listener.this.soundProcessor != null) {
                Listener.this.soundProcessor.pocessSound(arTempBuffer);
            }
        }

        @Override // com.outfit7.engine.sound.Listener.ListenerLoop
        public void process(short[] arTempBuffer) {
            ListenAnimationFactory factory;
            Listener.this.writeSPData(arTempBuffer);
            boolean shouldPlayAnim = false;
            if (Listener.this.getDidDetectSound()) {
                customSoundProcess(arTempBuffer);
                synchronized (this) {
                    if (this.listenAnimation == null && (factory = StateManager.getInstance().getCurrentState().getListenAnimationFactory()) != null) {
                        this.listenAnimation = factory.newListenAnimation();
                        this.listenAnimation.setListener(Listener.this);
                        shouldPlayAnim = true;
                    }
                    if (shouldPlayAnim && this.listenAnimation != null) {
                        this.listenAnimation.playAnimation();
                    }
                }
                if (Listener.this.getShouldStopRecording()) {
                    Listener.this.flushSPBuffer();
                    synchronized (this) {
                        if (this.listenAnimation != null) {
                            this.listenAnimation.stopListening();
                            this.listenAnimation = null;
                        }
                    }
                    SpeechAnimation speechAnimation = StateManager.getInstance().getCurrentState().getSpeechAnimation();
                    if (speechAnimation != null) {
                        speechAnimation.speechStarted();
                    }
                    TalkAnimationFactory factory2 = StateManager.getInstance().getCurrentState().getTalkAnimationFactory();
                    if (factory2 != null) {
                        TalkAnimation talkAnimation = factory2.newTalkAnimation();
                        talkAnimation.playAnimation();
                        return;
                    } else {
                        AnimatingThread idleAnimation = StateManager.getInstance().getCurrentState().newIdleAnimation();
                        if (idleAnimation != null) {
                            idleAnimation.playAnimation();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            synchronized (this) {
                if (this.listenAnimation != null) {
                    this.listenAnimation.quit();
                    this.listenAnimation = null;
                }
            }
        }

        @Override // com.outfit7.engine.sound.Listener.ListenerLoop
        public int getNormalisedMouthIndex(int audioNum) {
            int audioNum2;
            if (audioNum < 4000) {
                audioNum2 = 0;
            } else if (audioNum < 10024) {
                audioNum2 = Math.abs(audioNum) / 1024;
            } else {
                audioNum2 = ((Math.abs(audioNum) - 10024) / 4400) + 10;
                if (audioNum2 > 15) {
                    audioNum2 = 15;
                }
            }
            if (audioNum2 < 3) {
                return Engine.getEngine().rand(1, 4);
            }
            return audioNum2;
        }
    }

    public void clear() {
        if (this.arConsumer != null) {
            this.arConsumer.clear();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        synchronized (this) {
            if (!this.quit) {
                this.arConsumer = new ARConsumer(this);
                this.nSilenceRequests = 1;
                synchronized (this) {
                    notify();
                }
                while (!this.quit) {
                    short[] arTempBuffer = this.arConsumer.read();
                    if (this.arConsumer.shouldQuit || this.quit) {
                        break;
                    }
                    if (!shouldntListen()) {
                        this.listenLock.lock();
                        try {
                            if (this.disableListener > 0) {
                                this.listenCond.await();
                                this.listenLock.unlock();
                            } else {
                                this.listenLock.unlock();
                                if (this.quit) {
                                    break;
                                } else if (!shouldntListen()) {
                                    this.listenerLoop.process(arTempBuffer);
                                }
                            }
                        } catch (InterruptedException e) {
                            this.listenLock.unlock();
                        } catch (Throwable th) {
                            this.listenLock.unlock();
                            throw th;
                        }
                    }
                }
                this.remainingCallback.setRemaining(this.arConsumer.nRemaining());
                while (true) {
                    short[] arTempBuffer2 = this.arConsumer.readRemaining();
                    if (arTempBuffer2 != null) {
                        this.listenerLoop.process(arTempBuffer2);
                        synchronized (this) {
                            this.remainingCallback.decRemaining();
                        }
                    } else {
                        synchronized (this) {
                            Engine.getEngine().recorder.haveReadRemaining = true;
                        }
                        this.remainingCallback.setRemaining(0);
                        synchronized (this.quitMonitor) {
                            this.quitMonitor.notify();
                        }
                        this.arConsumer.releaseAudioRecord();
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class RemainingCallback {
        protected int nRemaining;

        public void setRemaining(int nRemaining) {
            this.nRemaining = nRemaining;
        }

        public void decRemaining() {
            this.nRemaining--;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c A[Catch: all -> 0x0023, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:5:0x0008, B:8:0x0017, B:11:0x001c), top: B:16:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public synchronized void setRemainingCallback(RemainingCallback remainingCallback) {
        int iNRemaining;
        if (remainingCallback == null) {
            remainingCallback = new RemainingCallback();
            this.remainingCallback = remainingCallback;
            RemainingCallback remainingCallback2 = this.remainingCallback;
            if (Engine.getEngine().recorder.haveReadRemaining) {
                iNRemaining = 0;
            } else {
                iNRemaining = this.arConsumer.nRemaining();
            }
            remainingCallback2.setRemaining(iNRemaining);
        } else {
            this.remainingCallback = remainingCallback;
            RemainingCallback remainingCallback3 = this.remainingCallback;
            if (Engine.getEngine().recorder.haveReadRemaining) {
                iNRemaining = 0;
            } else {
                iNRemaining = this.arConsumer.nRemaining();
            }
            remainingCallback3.setRemaining(iNRemaining);
        }
        throw th;
    }

    public int getMouthIndex(int i, int[] ampChunks) {
        if (ampChunks == null) {
            return getMouthIndex(i);
        }
        if (i >= ampChunks.length) {
            i = ampChunks.length - 1;
        }
        return getNormalisedMouthIndex(ampChunks[i]);
    }

    public int getMouthIndex(int i) {
        return getNormalisedMouthIndex(getMAudioAmpChunks(i));
    }

    public int getNormalisedMouthIndex(int audioNum) {
        return this.listenerLoop.getNormalisedMouthIndex(audioNum);
    }

    public synchronized void listen() {
        this.nSilenceRequests--;
        if (this.nDisabled <= 0 && this.nSilenceRequests <= 0 && !this.recording) {
            this.recording = true;
            this.arConsumer.startRecording();
            notify();
        }
    }

    public synchronized void dontListen() {
        this.nSilenceRequests++;
        if (this.nDisabled <= 0 && this.nSilenceRequests >= 1 && this.recording) {
            this.recording = false;
            this.arConsumer.stopRecording();
            this.listenerLoop.resetListenAnimation();
        }
    }

    public synchronized void disableListener() {
        dontListen();
        this.nDisabled++;
    }

    public synchronized void enableListener() {
        this.nDisabled--;
        listen();
    }

    private synchronized boolean shouldntListen() {
        boolean z = true;
        synchronized (this) {
            if (StateManager.getInstance().getCurrentState() != null && StateManager.getInstance().getCurrentState().shouldListen() && this.nSilenceRequests <= 0) {
                z = false;
            }
        }
        return z;
    }

    public synchronized void pause() {
        quit();
        notify();
    }

    public synchronized void cont() {
        notify();
    }

    public synchronized boolean quit() {
        boolean prevQuit;
        if (this.arConsumer != null) {
            this.arConsumer.quit();
        }
        prevQuit = this.quit;
        this.quit = true;
        return prevQuit;
    }

    public boolean getDidDetectSound() {
        return this.soundProcessing.getDidDetectSound();
    }

    public boolean getShouldStopRecording() {
        return this.soundProcessing.getShouldStopRecording();
    }

    public int[] getAudioAmplitudeChunks() {
        return this.soundProcessing.getAudioAmpChunks();
    }

    private int getMAudioAmpChunks(int i) {
        return this.soundProcessing.getMAudioAmpChunks(i);
    }

    public SoundProcessing getSoundProcessing() {
        return this.soundProcessing;
    }

    public void setSilenceCountMax(int silenceCountMax2) {
        silenceCountMax = silenceCountMax2;
        this.soundProcessing.setSilenceCountMax(silenceCountMax2);
    }

    public void setSilenceNormFactor(double silenceNormFactor2) {
        silenceNormFactor = silenceNormFactor2;
        this.soundProcessing.setSilenceNormFactor(silenceNormFactor2);
    }

    public boolean isQuit() {
        return this.quit;
    }

    public void setQuit(boolean quit) {
        this.quit = quit;
    }

    public void setSoundProcessor(SoundProcessor soundProcessor) {
        this.soundProcessor = soundProcessor;
    }
}
