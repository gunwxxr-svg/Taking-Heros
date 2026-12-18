package com.outfit7.engine.soundProcessing;

import com.outfit7.engine.Engine;
import com.outfit7.ffmpeg.JFFMPEG;
import com.outfit7.soundtouch.FloatArray;
import com.outfit7.soundtouch.JSoundTouch;
import com.outfit7.soundtouch.JSoundTouchConstants;
import com.outfit7.soundtouch.SWIGTYPE_p_nasalizer_t;
import com.outfit7.soundtouch.ShortArray;
import com.outfit7.soundtouch.SoundTouch;
import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SoundProcessing {
    private static final int ANIMATION_FPS = 10;
    private static final float AUDIO_16BIT_MUL = 32768.0f;
    private static final float MUL_16BIT_TO_FLOAT = 3.0517578E-5f;
    private static final int SOUND_NORMALIZATION_FACTOR = 25000;
    private static short[] staticAudioBuffer;
    private static short[] staticReceiveBuffer;
    private int AUDIO_CHUNK_FRAME_SIZE;
    private int addEchoFrames;
    private int addRepeatToEndingFrames;
    private FilterHook afterFilterHook;
    private boolean clearBufferOnNextFrame;
    private boolean didDetectSound;
    private int[] mAudioAmpChunks;
    private int mAudioAmpChunksLength;
    private int mAudioAmpChunksNextIndex;
    private short[] mAudioBuffer;
    private short mAudioBufferAvgSampleValue;
    private short mAudioBufferMaxSampleValue;
    private int mAudioBufferPrevFrameLength;
    private int mAudioBufferProcessedSilenceFrames;
    private int mAudioBufferSilenceFramesToCut;
    private int mChunkSize;
    private int mFramesAnalyzed;
    private int mNumberFrames;
    private short[] mReceiveBuffer;
    private int mSilenceCounter;
    public SoundTouch mSoundTouch;
    private SWIGTYPE_p_nasalizer_t nasaliser;
    private List<short[]> origSnd;
    public PitchCorrection pitchCorrection;
    private FilterHook preFilterHook;
    public int sampleRate;
    private boolean shouldStopRecording;
    private boolean shouldUseNasaliser;
    private SoundProcessingSettings soundProcessingSettings;
    private UpdateFramesCallback updateFramesCallback;
    public static final String TAG = SoundProcessing.class.getName();
    public static float sumNewMagn = 0.0f;
    public static float sumOrigMagn = 0.0f;
    private double SILENT_ENVIRON_REL_DELTA_START = 1.3d;
    private double SILENT_ENVIRON_REL_DELTA_END = 1.2d;
    private int SILENT_ENVIRON_ABS_DELTA_START = 2000;
    private int SILENT_ENVIRON_ABS_DELTA_END = 1000;
    private int AUDIO_CHUNK_AMP_BINS = 32;
    private int AUDIO_CHUNK_AMP_BIN_SIZE = 32768 / this.AUDIO_CHUNK_AMP_BINS;
    private int AVG_LAST_FRAMES_COUNT = 5;
    private int silenceCountMax = 5;
    private double silenceNormFactor = 0.2d;
    private int[] mAudioBufferLastFramesMax = new int[this.AVG_LAST_FRAMES_COUNT];
    private double tempoChange = 1.0d;
    private int mAudioBufferProcessedIndex = 0;

    /* JADX INFO: loaded from: classes4.dex */
    public interface FilterHook {
        void process(short[] sArr);

        void reset();
    }

    /* JADX INFO: loaded from: classes3.dex */
    public interface UpdateFramesCallback {
        void update(int i, int i2, short[] sArr, boolean z);
    }

    public SoundProcessing(SoundProcessingSettings soundProcessingSettings, int inNumberFrames, int chunkSize, int sRate) {
        this.mNumberFrames = inNumberFrames;
        this.sampleRate = sRate;
        this.mChunkSize = chunkSize;
        if (staticAudioBuffer == null) {
            staticAudioBuffer = new short[this.mNumberFrames];
            staticReceiveBuffer = new short[chunkSize];
        }
        this.mAudioBuffer = staticAudioBuffer;
        this.mReceiveBuffer = staticReceiveBuffer;
        this.AUDIO_CHUNK_FRAME_SIZE = sRate / 10;
        this.mSoundTouch = new SoundTouch(sRate);
        setSoundProcessingSettings(soundProcessingSettings);
        this.pitchCorrection = new PitchCorrection(this);
        this.mSoundTouch.setSampleRate(sRate);
        this.mSoundTouch.setSetting(JSoundTouchConstants.SETTING_USE_QUICKSEEK, 0);
        this.mSoundTouch.setSetting(JSoundTouchConstants.SETTING_USE_AA_FILTER, 0);
        this.mSoundTouch.setSetting(JSoundTouchConstants.SETTING_SEQUENCE_MS, 40);
        this.mSoundTouch.setSetting(JSoundTouchConstants.SETTING_SEEKWINDOW_MS, 15);
        this.mSoundTouch.setSetting(JSoundTouchConstants.SETTING_OVERLAP_MS, 8);
        this.mAudioAmpChunksLength = (inNumberFrames * 10) / sRate;
        this.mAudioAmpChunks = new int[this.mAudioAmpChunksLength];
        clearBuffer();
        for (int i = 0; i < this.AVG_LAST_FRAMES_COUNT; i++) {
            this.mAudioBufferLastFramesMax[i] = 0;
        }
        this.nasaliser = JSoundTouch.nasalizer_create(sRate);
        resetOrigSnd();
        TalkingFriendsApplication.getMainActivity().afterSoundProcessingInit(this);
    }

    public void setSoundProcessingSettings(SoundProcessingSettings soundProcessingSettings) {
        this.soundProcessingSettings = soundProcessingSettings;
        this.mSoundTouch.setPitchSemiTones(soundProcessingSettings.getSoundTouchPitchSemiTones());
        this.mSoundTouch.setRateChange(soundProcessingSettings.getSoundTouchRateChange());
        setTempoChange(soundProcessingSettings.getSoundTouchTempoChange());
    }

    public SoundProcessing setBuffers(short[] mAudioBuffer, short[] mReceiveBuffer) {
        this.mAudioBuffer = mAudioBuffer;
        this.mReceiveBuffer = mReceiveBuffer;
        return this;
    }

    public SoundProcessing shouldUseNasaliser(boolean shouldUseNasaliser) {
        if (this.nasaliser != null && JFFMPEG.getCPUFamily() == 1 && (JFFMPEG.getCPUFeatures() & 1) == 1) {
            this.shouldUseNasaliser = shouldUseNasaliser;
        }
        return this;
    }

    public void setPitchSemiTones(int pitchDelta) {
        this.mSoundTouch.setPitchSemiTones(pitchDelta);
    }

    public void setRateChange(float newRate) {
        this.mSoundTouch.setRateChange(newRate);
    }

    public void setTempoChange(float newTempoChangePercent) {
        this.mSoundTouch.setTempoChange(newTempoChangePercent);
        this.tempoChange = 1.0d + (0.01d * ((double) newTempoChangePercent));
    }

    public void clearBuffer() {
        resetOrigSnd();
        this.mAudioBufferMaxSampleValue = (short) 0;
        this.mAudioBufferProcessedSilenceFrames = 0;
        this.mAudioBufferSilenceFramesToCut = 0;
        this.mAudioBufferProcessedIndex = 0;
        this.didDetectSound = false;
        this.shouldStopRecording = false;
        this.mSilenceCounter = 0;
        this.mAudioBufferPrevFrameLength = 0;
        for (int i = 0; i < this.mAudioAmpChunksLength; i++) {
            this.mAudioAmpChunks[i] = -1;
        }
        this.mAudioAmpChunksNextIndex = 0;
        this.mAudioBufferAvgSampleValue = (short) 0;
        this.mFramesAnalyzed = 0;
        this.clearBufferOnNextFrame = false;
        this.pitchCorrection.reset();
        sumOrigMagn = 0.0f;
        sumNewMagn = 0.0f;
        this.mSoundTouch.clear();
        if (this.preFilterHook != null) {
            this.preFilterHook.reset();
        }
    }

    public synchronized void flushProcessingBuffer() {
        this.mSoundTouch.flush();
    }

    public boolean getShouldStopRecording() {
        return this.shouldStopRecording;
    }

    public boolean getDidDetectSound() {
        return this.didDetectSound;
    }

    public int getMAudioAmpChunks(int i) {
        if (i > this.mAudioAmpChunks.length - 1) {
            i = this.mAudioAmpChunks.length - 1;
        }
        return this.mAudioAmpChunks[i];
    }

    public int[] getAudioAmpChunks() {
        return (int[]) this.mAudioAmpChunks.clone();
    }

    private boolean isSilenceInBuffer(short[] dataBytes, int dataLength, short silenceAvg) {
        short maxLimit = (short) (((double) silenceAvg) * this.SILENT_ENVIRON_REL_DELTA_END);
        if (maxLimit < this.SILENT_ENVIRON_ABS_DELTA_END + silenceAvg) {
            maxLimit = (short) (this.SILENT_ENVIRON_ABS_DELTA_END + silenceAvg);
        }
        int count = 0;
        for (int i = 0; i < dataLength; i++) {
            int t = Math.abs((int) dataBytes[i]);
            if (t > maxLimit) {
                count++;
            }
        }
        return count < 20;
    }

    private boolean isSpeechStart(short[] dataBytes, int dataLength, short silenceAvg) {
        short maxLimit = (short) (((double) silenceAvg) * this.SILENT_ENVIRON_REL_DELTA_START);
        if (maxLimit < this.SILENT_ENVIRON_ABS_DELTA_START + silenceAvg) {
            maxLimit = (short) (this.SILENT_ENVIRON_ABS_DELTA_START + silenceAvg);
        }
        long sum = 0;
        short maxVal = 0;
        for (int i = 0; i < dataLength; i++) {
            int t = Math.abs((int) dataBytes[i]);
            sum += (long) t;
            if (t > maxLimit) {
                maxVal = (short) (maxVal + 1);
            }
        }
        long sumLimit = dataLength * 50;
        return sum >= sumLimit && maxVal > 20;
    }

    private int calcAverageMaxLimit(short[] dataBytes, int dataLength) {
        int maxVal = 0;
        for (int i = 0; i < dataLength; i++) {
            int t = Math.abs((int) dataBytes[i]);
            if (t > maxVal) {
                maxVal = t;
            }
        }
        return maxVal;
    }

    private void updateAnimationFrames(boolean shouldStopRecording) {
        if (this.mAudioAmpChunksNextIndex < this.mAudioAmpChunksLength) {
            int lastChunkIndex = this.mAudioBufferProcessedIndex / this.AUDIO_CHUNK_FRAME_SIZE;
            for (int chunkIndex = this.mAudioAmpChunksNextIndex; chunkIndex < lastChunkIndex; chunkIndex++) {
                int startIndex = chunkIndex * this.AUDIO_CHUNK_FRAME_SIZE;
                if (this.mAudioAmpChunks[chunkIndex] == -1) {
                    int[] bins = new int[this.AUDIO_CHUNK_AMP_BINS];
                    for (int i = 0; i < this.AUDIO_CHUNK_AMP_BINS; i++) {
                        bins[i] = 0;
                    }
                    int maxSample = 0;
                    for (int i2 = 0; i2 < this.AUDIO_CHUNK_FRAME_SIZE; i2++) {
                        int absval = Math.abs((int) this.mAudioBuffer[startIndex]);
                        float coef = 1.0f - (this.mAudioBufferAvgSampleValue * 3.5E-4f);
                        if (coef < 0.3f) {
                            coef = 0.3f;
                        }
                        int index = (int) ((absval * coef) / this.AUDIO_CHUNK_AMP_BIN_SIZE);
                        if (index >= this.AUDIO_CHUNK_AMP_BINS) {
                            index = this.AUDIO_CHUNK_AMP_BINS - 1;
                        }
                        bins[index] = bins[index] + 1;
                        startIndex++;
                    }
                    for (int i3 = 0; i3 < this.AUDIO_CHUNK_AMP_BINS; i3++) {
                        if (bins[i3] > this.AUDIO_CHUNK_FRAME_SIZE / 50) {
                            maxSample = i3;
                        }
                    }
                    this.mAudioAmpChunks[chunkIndex] = this.AUDIO_CHUNK_AMP_BIN_SIZE * maxSample;
                    if (this.updateFramesCallback != null) {
                        int first = chunkIndex * this.AUDIO_CHUNK_FRAME_SIZE;
                        int last = first + this.AUDIO_CHUNK_FRAME_SIZE;
                        int size = last - first;
                        short[] sa = new short[size];
                        System.arraycopy(this.mAudioBuffer, first, sa, 0, size);
                        this.updateFramesCallback.update(chunkIndex, this.mAudioAmpChunks[chunkIndex], sa, shouldStopRecording);
                    }
                    this.mAudioAmpChunksNextIndex = chunkIndex + 1;
                }
            }
        }
    }

    public void setUpdateFramesCallback(UpdateFramesCallback updateFramesCallback) {
        this.updateFramesCallback = updateFramesCallback;
    }

    private void updateSilenceAvg(short[] dataBytes, int dataLength) {
        addNewSilenceFrameMax(calcAverageMaxLimit(dataBytes, dataLength));
        calcNewSilenceAvg();
    }

    private void addNewSilenceFrameMax(int value) {
        for (int i = 1; i < this.AVG_LAST_FRAMES_COUNT; i++) {
            this.mAudioBufferLastFramesMax[i - 1] = this.mAudioBufferLastFramesMax[i];
        }
        this.mAudioBufferLastFramesMax[this.AVG_LAST_FRAMES_COUNT - 1] = value;
    }

    private void calcNewSilenceAvg() {
        int a = 0;
        for (int i = 0; i < this.AVG_LAST_FRAMES_COUNT; i++) {
            a += this.mAudioBufferLastFramesMax[i];
        }
        this.mAudioBufferAvgSampleValue = (short) (a / this.AVG_LAST_FRAMES_COUNT);
    }

    public void add16BitData(short[] dataBytes) {
        add16BitData(dataBytes, dataBytes.length, false);
    }

    public void add16BitData(short[] dataBytes, int dataLength) {
        add16BitData(dataBytes, dataLength, false);
    }

    public void add16BitData(short[] dataBytes, boolean isSpeech) {
        add16BitData(dataBytes, dataBytes.length, isSpeech);
    }

    public synchronized void add16BitData(short[] dataBytes, int dataLength, boolean isSpeech) {
        if (this.clearBufferOnNextFrame) {
            clearBuffer();
        }
        this.mFramesAnalyzed++;
        if (isSpeech) {
            this.didDetectSound = true;
        } else if (this.didDetectSound) {
            if (!this.shouldStopRecording) {
                if (isSilenceInBuffer(dataBytes, dataLength, this.mAudioBufferAvgSampleValue)) {
                    this.mSilenceCounter++;
                    this.mAudioBufferProcessedSilenceFrames += dataLength;
                    if (this.mSilenceCounter >= this.silenceCountMax) {
                        this.shouldStopRecording = true;
                        if (!isSpeech) {
                            this.mAudioBufferSilenceFramesToCut = (int) (((double) this.mAudioBufferProcessedSilenceFrames) * this.silenceNormFactor);
                        }
                    }
                    if (this.mSilenceCounter > 1) {
                        addNewSilenceFrameMax(calcAverageMaxLimit(dataBytes, dataLength));
                    }
                } else {
                    this.mSilenceCounter = 0;
                    this.mAudioBufferProcessedSilenceFrames = 0;
                }
            }
        } else if (this.mFramesAnalyzed <= 1) {
            updateSilenceAvg(dataBytes, dataLength);
        } else if (isSpeechStart(dataBytes, dataLength, this.mAudioBufferAvgSampleValue)) {
            this.didDetectSound = true;
        } else {
            System.arraycopy(dataBytes, 0, this.mAudioBuffer, 0, dataLength);
            this.mAudioBufferPrevFrameLength = dataLength;
            updateSilenceAvg(dataBytes, dataLength);
        }
        if (this.didDetectSound) {
            if (dataLength != 0 && !this.pitchCorrection.handlePitchCorrection(dataBytes, dataLength)) {
                updateOrigSnd(dataBytes, dataLength);
                ShortArray b = new ShortArray(dataLength);
                for (int i = 0; i < dataLength; i++) {
                    b.setitem(i, dataBytes[i]);
                }
                this.mSoundTouch.putSamples(b.cast(), dataLength);
                b.delete();
            }
            while (true) {
                if (this.mAudioBufferProcessedIndex + this.mChunkSize > this.mNumberFrames) {
                    this.shouldStopRecording = true;
                    break;
                }
                ShortArray b2 = new ShortArray(this.mChunkSize);
                int nSamplesProcessed = (int) this.mSoundTouch.receiveSamples(b2.cast(), this.mChunkSize);
                if (nSamplesProcessed > 0 && this.shouldUseNasaliser) {
                    FloatArray f = new FloatArray(nSamplesProcessed);
                    for (int i2 = 0; i2 < nSamplesProcessed; i2++) {
                        this.mReceiveBuffer[i2] = b2.getitem(i2);
                        f.setitem(i2, this.mReceiveBuffer[i2] / 32767.0f);
                    }
                    JSoundTouch.nasal_process(this.nasaliser, f.cast(), f.cast(), nSamplesProcessed);
                    for (int i3 = 0; i3 < nSamplesProcessed; i3++) {
                        long x = (long) (f.getitem(i3) * 32767.0f);
                        this.mReceiveBuffer[i3] = x < -32768 ? Short.MIN_VALUE : x > 32767 ? Short.MAX_VALUE : (short) x;
                        if (this.mReceiveBuffer[i3] > this.mAudioBufferMaxSampleValue) {
                            this.mAudioBufferMaxSampleValue = this.mReceiveBuffer[i3];
                        }
                    }
                    f.delete();
                } else {
                    for (int i4 = 0; i4 < nSamplesProcessed; i4++) {
                        this.mReceiveBuffer[i4] = b2.getitem(i4);
                        if (this.mReceiveBuffer[i4] > this.mAudioBufferMaxSampleValue) {
                            this.mAudioBufferMaxSampleValue = this.mReceiveBuffer[i4];
                        }
                    }
                }
                b2.delete();
                if (nSamplesProcessed == 0) {
                    break;
                }
                short[] preFilter = new short[nSamplesProcessed];
                System.arraycopy(this.mReceiveBuffer, 0, preFilter, 0, preFilter.length);
                short[] postFilter = FIRFilter.applyFilter(preFilter);
                if (this.afterFilterHook != null) {
                    this.afterFilterHook.process(preFilter);
                }
                System.arraycopy(postFilter, 0, this.mAudioBuffer, this.mAudioBufferProcessedIndex, nSamplesProcessed);
                this.mAudioBufferProcessedIndex += nSamplesProcessed;
            }
            updateAnimationFrames(this.shouldStopRecording);
        }
    }

    public void setPreFilterHook(FilterHook preFilterHook) {
        this.preFilterHook = preFilterHook;
    }

    public void setAfterFilterHook(FilterHook afterFilterHook) {
        this.afterFilterHook = afterFilterHook;
    }

    public void updateOrigSnd(short[] snd, int len) {
        if (snd.length != len) {
            short[] tmp = new short[len];
            System.arraycopy(snd, 0, tmp, 0, len);
            snd = tmp;
        }
        if (this.preFilterHook != null) {
            this.preFilterHook.process(snd);
        }
        this.origSnd.add(snd);
    }

    public void resetOrigSnd() {
        this.origSnd = new ArrayList(150);
    }

    public short[] getOrigSnd() {
        int len = 0;
        Iterator<short[]> it = this.origSnd.iterator();
        while (it.hasNext()) {
            len += it.next().length;
        }
        short[] totSnd = new short[len];
        int pos = 0;
        for (short[] snd : this.origSnd) {
            System.arraycopy(snd, 0, totSnd, pos, snd.length);
            pos += snd.length;
        }
        return totSnd;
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

    private int getNormalisedMouthIndex(int audioNum) {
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

    public int getNSamplesProcessed() {
        return this.mAudioBufferProcessedIndex;
    }

    public short[] read() {
        short[] samples = new short[getNSamplesProcessed()];
        int nSamplesProcessed = readFromBuffer(samples, 0, samples.length);
        if (nSamplesProcessed < samples.length) {
            short[] tmp = new short[nSamplesProcessed];
            System.arraycopy(samples, 0, tmp, 0, tmp.length);
            return tmp;
        }
        return samples;
    }

    public int readFromBuffer(short[] outBuffer, int frameIndex, int numFrames) {
        int lastVirtualFrameIndex;
        int lastFrameIndex = this.mAudioBufferProcessedIndex;
        MainProxy main = TalkingFriendsApplication.getMainActivity();
        double framesToCutAdjustFactor = main.getFramesToCutAdjustFactor();
        this.mAudioBufferSilenceFramesToCut = (int) (((double) this.mAudioBufferSilenceFramesToCut) / (this.tempoChange * framesToCutAdjustFactor));
        if ((this.mAudioBufferSilenceFramesToCut > 0 && (lastFrameIndex = lastFrameIndex - this.mAudioBufferSilenceFramesToCut) < 0) || frameIndex >= (lastVirtualFrameIndex = this.addRepeatToEndingFrames + lastFrameIndex + this.addEchoFrames)) {
            return 0;
        }
        int framesToRead = lastVirtualFrameIndex - frameIndex;
        if (framesToRead > numFrames) {
            framesToRead = numFrames;
        }
        float magnRatio = 1.0f;
        if (sumOrigMagn > 0.0f && sumNewMagn > 0.0f) {
            magnRatio = (sumOrigMagn / sumNewMagn) * 0.75f;
        }
        for (int i = 0; i < framesToRead; i++) {
            int aSample = getAudioSampleAtOffset(frameIndex, 0, lastFrameIndex);
            if (this.addRepeatToEndingFrames > 0 && lastFrameIndex < frameIndex) {
                aSample = getAudioSampleAtOffset(frameIndex, this.addRepeatToEndingFrames, lastFrameIndex);
            }
            if (this.addEchoFrames > 0) {
                int aSample2 = (int) (((double) getAudioSampleAtOffset(frameIndex, this.addEchoFrames, lastFrameIndex)) * 0.3d);
                aSample = mixAudioSamples(aSample, aSample2);
            }
            if (this.mAudioBufferMaxSampleValue != 0) {
                float normF = aSample / this.mAudioBufferMaxSampleValue;
                if (normF > 1.0f) {
                    normF = 1.0f;
                }
                if (normF < -1.0f) {
                    normF = -1.0f;
                }
                aSample = (int) (25000.0f * normF);
            }
            outBuffer[i] = (short) (aSample * magnRatio);
            frameIndex++;
        }
        return framesToRead;
    }

    private int getAudioSampleAtOffset(int offset, int delay, int realLastIndex) {
        int vIndex = offset - delay;
        if (vIndex < 0 || vIndex > realLastIndex) {
            return 0;
        }
        return this.mAudioBuffer[vIndex];
    }

    private static float mixAudioSamples(float s1, float s2) {
        float s3 = (s1 + s2) - (s1 * s2);
        if (s3 > 1.0f) {
            s3 = 1.0f;
        }
        if (s3 < -1.0f) {
            return -1.0f;
        }
        return s3;
    }

    private static int mixAudioSamples(int s1, int s2) {
        return (int) (mixAudioSamples(s1 * MUL_16BIT_TO_FLOAT, s2 * MUL_16BIT_TO_FLOAT) * AUDIO_16BIT_MUL);
    }

    public int getSilenceCountMax() {
        return this.silenceCountMax;
    }

    public void setSilenceCountMax(int silenceCountMax) {
        this.silenceCountMax = silenceCountMax;
    }

    public double getSilenceNormFactor() {
        return this.silenceNormFactor;
    }

    public void setSilenceNormFactor(double silenceNormFactor) {
        this.silenceNormFactor = silenceNormFactor;
    }

    public SoundProcessingSettings getSoundProcessingSettings() {
        return this.soundProcessingSettings;
    }
}
