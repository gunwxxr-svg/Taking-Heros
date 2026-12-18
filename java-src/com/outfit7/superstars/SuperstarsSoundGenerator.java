package com.outfit7.superstars;

import android.media.AudioTrack;
import com.outfit7.engine.sound.SuperstarSound;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes3.dex */
public class SuperstarsSoundGenerator {
    public static int ALL_DOLLS_DOMINANT_BEEP_ID = 218;
    public static long ALL_DOLLS_DOMINANT_BEEP_TIMEOUT = 30000;
    private static SuperstarsSoundGenerator chatPetzSoundGenerator;
    private int bufferSizeInBytes;
    private SuperstarSound currSound;
    private SoundPlayerThread soundPlayer;
    private float PI = 3.1415927f;
    int[] chatPetsFreq = {17575, 17800, 17975, 18170, 18400};
    int[][] chatPetsMatrix = {new int[]{1, 2, 5, 2, 5, 2, 5, 2}, new int[]{1, 3, 4, 2, 5, 2, 5, 2}, new int[]{1, 4, 5, 2, 5, 2, 5, 2}, new int[]{1, 5, 3, 2, 5, 2, 5, 2}, new int[]{1, 2, 4, 3, 4, 2, 5, 2}, new int[]{1, 3, 5, 3, 4, 2, 5, 2}, new int[]{1, 4, 2, 3, 4, 2, 5, 2}, new int[]{1, 5, 4, 3, 4, 2, 5, 2}, new int[]{1, 2, 5, 4, 5, 2, 5, 2}, new int[]{1, 3, 2, 4, 5, 2, 5, 2}, new int[]{1, 4, 2, 4, 5, 2, 5, 2}, new int[]{1, 5, 3, 4, 5, 2, 5, 2}, new int[]{1, 2, 3, 5, 3, 2, 5, 2}, new int[]{1, 3, 4, 5, 3, 2, 5, 2}, new int[]{1, 4, 3, 5, 3, 2, 5, 2}, new int[]{1, 5, 2, 5, 3, 2, 5, 2}, new int[]{1, 2, 5, 2, 4, 3, 4, 2}, new int[]{1, 3, 4, 2, 4, 3, 4, 2}, new int[]{1, 4, 5, 2, 4, 3, 4, 2}, new int[]{1, 5, 3, 2, 4, 3, 4, 2}, new int[]{1, 2, 4, 3, 5, 3, 4, 2}, new int[]{1, 3, 5, 3, 5, 3, 4, 2}, new int[]{1, 4, 2, 3, 5, 3, 4, 2}, new int[]{1, 5, 4, 3, 5, 3, 4, 2}, new int[]{1, 2, 5, 4, 2, 3, 4, 2}, new int[]{1, 3, 2, 4, 2, 3, 4, 2}, new int[]{1, 4, 2, 4, 2, 3, 4, 2}, new int[]{1, 5, 3, 4, 2, 3, 4, 2}, new int[]{1, 2, 3, 5, 4, 3, 4, 2}, new int[]{1, 3, 4, 5, 4, 3, 4, 2}, new int[]{1, 4, 3, 5, 4, 3, 4, 2}, new int[]{1, 5, 2, 5, 4, 3, 4, 2}, new int[]{1, 2, 5, 2, 5, 4, 5, 2}, new int[]{1, 3, 4, 2, 5, 4, 5, 2}, new int[]{1, 4, 5, 2, 5, 4, 5, 2}, new int[]{1, 5, 3, 2, 5, 4, 5, 2}, new int[]{1, 2, 4, 3, 2, 4, 5, 2}, new int[]{1, 3, 5, 3, 2, 4, 5, 2}, new int[]{1, 4, 2, 3, 2, 4, 5, 2}, new int[]{1, 5, 4, 3, 2, 4, 5, 2}, new int[]{1, 2, 5, 4, 2, 4, 5, 2}, new int[]{1, 3, 2, 4, 2, 4, 5, 2}, new int[]{1, 4, 2, 4, 2, 4, 5, 2}, new int[]{1, 5, 3, 4, 2, 4, 5, 2}, new int[]{1, 2, 3, 5, 3, 4, 5, 2}, new int[]{1, 3, 4, 5, 3, 4, 5, 2}, new int[]{1, 4, 3, 5, 3, 4, 5, 2}, new int[]{1, 5, 2, 5, 3, 4, 5, 2}, new int[]{1, 2, 5, 2, 3, 5, 3, 2}, new int[]{1, 3, 4, 2, 3, 5, 3, 2}, new int[]{1, 4, 5, 2, 3, 5, 3, 2}, new int[]{1, 5, 3, 2, 3, 5, 3, 2}, new int[]{1, 2, 4, 3, 4, 5, 3, 2}, new int[]{1, 3, 5, 3, 4, 5, 3, 2}, new int[]{1, 4, 2, 3, 4, 5, 3, 2}, new int[]{1, 5, 4, 3, 4, 5, 3, 2}, new int[]{1, 2, 5, 4, 3, 5, 3, 2}, new int[]{1, 3, 2, 4, 3, 5, 3, 2}, new int[]{1, 4, 2, 4, 3, 5, 3, 2}, new int[]{1, 5, 3, 4, 3, 5, 3, 2}, new int[]{1, 2, 3, 5, 2, 5, 3, 2}, new int[]{1, 3, 4, 5, 2, 5, 3, 2}, new int[]{1, 4, 3, 5, 2, 5, 3, 2}, new int[]{1, 5, 2, 5, 2, 5, 3, 2}, new int[]{1, 2, 5, 2, 5, 2, 4, 3}, new int[]{1, 3, 4, 2, 5, 2, 4, 3}, new int[]{1, 4, 5, 2, 5, 2, 4, 3}, new int[]{1, 5, 3, 2, 5, 2, 4, 3}, new int[]{1, 2, 4, 3, 4, 2, 4, 3}, new int[]{1, 3, 5, 3, 4, 2, 4, 3}, new int[]{1, 4, 2, 3, 4, 2, 4, 3}, new int[]{1, 5, 4, 3, 4, 2, 4, 3}, new int[]{1, 2, 5, 4, 5, 2, 4, 3}, new int[]{1, 3, 2, 4, 5, 2, 4, 3}, new int[]{1, 4, 2, 4, 5, 2, 4, 3}, new int[]{1, 5, 3, 4, 5, 2, 4, 3}, new int[]{1, 2, 3, 5, 3, 2, 4, 3}, new int[]{1, 3, 4, 5, 3, 2, 4, 3}, new int[]{1, 4, 3, 5, 3, 2, 4, 3}, new int[]{1, 5, 2, 5, 3, 2, 4, 3}, new int[]{1, 2, 5, 2, 4, 3, 5, 3}, new int[]{1, 3, 4, 2, 4, 3, 5, 3}, new int[]{1, 4, 5, 2, 4, 3, 5, 3}, new int[]{1, 5, 3, 2, 4, 3, 5, 3}, new int[]{1, 2, 4, 3, 5, 3, 5, 3}, new int[]{1, 3, 5, 3, 5, 3, 5, 3}, new int[]{1, 4, 2, 3, 5, 3, 5, 3}, new int[]{1, 5, 4, 3, 5, 3, 5, 3}, new int[]{1, 2, 5, 4, 2, 3, 5, 3}, new int[]{1, 3, 2, 4, 2, 3, 5, 3}, new int[]{1, 4, 2, 4, 2, 3, 5, 3}, new int[]{1, 5, 3, 4, 2, 3, 5, 3}, new int[]{1, 2, 3, 5, 4, 3, 5, 3}, new int[]{1, 3, 4, 5, 4, 3, 5, 3}, new int[]{1, 4, 3, 5, 4, 3, 5, 3}, new int[]{1, 5, 2, 5, 4, 3, 5, 3}, new int[]{1, 2, 5, 2, 5, 4, 2, 3}, new int[]{1, 3, 4, 2, 5, 4, 2, 3}, new int[]{1, 4, 5, 2, 5, 4, 2, 3}, new int[]{1, 5, 3, 2, 5, 4, 2, 3}, new int[]{1, 2, 4, 3, 2, 4, 2, 3}, new int[]{1, 3, 5, 3, 2, 4, 2, 3}, new int[]{1, 4, 2, 3, 2, 4, 2, 3}, new int[]{1, 5, 4, 3, 2, 4, 2, 3}, new int[]{1, 2, 5, 4, 2, 4, 2, 3}, new int[]{1, 3, 2, 4, 2, 4, 2, 3}, new int[]{1, 4, 2, 4, 2, 4, 2, 3}, new int[]{1, 5, 3, 4, 2, 4, 2, 3}, new int[]{1, 2, 3, 5, 3, 4, 2, 3}, new int[]{1, 3, 4, 5, 3, 4, 2, 3}, new int[]{1, 4, 3, 5, 3, 4, 2, 3}, new int[]{1, 5, 2, 5, 3, 4, 2, 3}, new int[]{1, 2, 5, 2, 3, 5, 4, 3}, new int[]{1, 3, 4, 2, 3, 5, 4, 3}, new int[]{1, 4, 5, 2, 3, 5, 4, 3}, new int[]{1, 5, 3, 2, 3, 5, 4, 3}, new int[]{1, 2, 4, 3, 4, 5, 4, 3}, new int[]{1, 3, 5, 3, 4, 5, 4, 3}, new int[]{1, 4, 2, 3, 4, 5, 4, 3}, new int[]{1, 5, 4, 3, 4, 5, 4, 3}, new int[]{1, 2, 5, 4, 3, 5, 4, 3}, new int[]{1, 3, 2, 4, 3, 5, 4, 3}, new int[]{1, 4, 2, 4, 3, 5, 4, 3}, new int[]{1, 5, 3, 4, 3, 5, 4, 3}, new int[]{1, 2, 3, 5, 2, 5, 4, 3}, new int[]{1, 3, 4, 5, 2, 5, 4, 3}, new int[]{1, 4, 3, 5, 2, 5, 4, 3}, new int[]{1, 5, 2, 5, 2, 5, 4, 3}, new int[]{1, 2, 5, 2, 5, 2, 5, 4}, new int[]{1, 3, 4, 2, 5, 2, 5, 4}, new int[]{1, 4, 5, 2, 5, 2, 5, 4}, new int[]{1, 5, 3, 2, 5, 2, 5, 4}, new int[]{1, 2, 4, 3, 4, 2, 5, 4}, new int[]{1, 3, 5, 3, 4, 2, 5, 4}, new int[]{1, 4, 2, 3, 4, 2, 5, 4}, new int[]{1, 5, 4, 3, 4, 2, 5, 4}, new int[]{1, 2, 5, 4, 5, 2, 5, 4}, new int[]{1, 3, 2, 4, 5, 2, 5, 4}, new int[]{1, 4, 2, 4, 5, 2, 5, 4}, new int[]{1, 5, 3, 4, 5, 2, 5, 4}, new int[]{1, 2, 3, 5, 3, 2, 5, 4}, new int[]{1, 3, 4, 5, 3, 2, 5, 4}, new int[]{1, 4, 3, 5, 3, 2, 5, 4}, new int[]{1, 5, 2, 5, 3, 2, 5, 4}, new int[]{1, 2, 5, 2, 4, 3, 2, 4}, new int[]{1, 3, 4, 2, 4, 3, 2, 4}, new int[]{1, 4, 5, 2, 4, 3, 2, 4}, new int[]{1, 5, 3, 2, 4, 3, 2, 4}, new int[]{1, 2, 4, 3, 5, 3, 2, 4}, new int[]{1, 3, 5, 3, 5, 3, 2, 4}, new int[]{1, 4, 2, 3, 5, 3, 2, 4}, new int[]{1, 5, 4, 3, 5, 3, 2, 4}, new int[]{1, 2, 5, 4, 2, 3, 2, 4}, new int[]{1, 3, 2, 4, 2, 3, 2, 4}, new int[]{1, 4, 2, 4, 2, 3, 2, 4}, new int[]{1, 5, 3, 4, 2, 3, 2, 4}, new int[]{1, 2, 3, 5, 4, 3, 2, 4}, new int[]{1, 3, 4, 5, 4, 3, 2, 4}, new int[]{1, 4, 3, 5, 4, 3, 2, 4}, new int[]{1, 5, 2, 5, 4, 3, 2, 4}, new int[]{1, 2, 5, 2, 5, 4, 2, 4}, new int[]{1, 3, 4, 2, 5, 4, 2, 4}, new int[]{1, 4, 5, 2, 5, 4, 2, 4}, new int[]{1, 5, 3, 2, 5, 4, 2, 4}, new int[]{1, 2, 4, 3, 2, 4, 2, 4}, new int[]{1, 3, 5, 3, 2, 4, 2, 4}, new int[]{1, 4, 2, 3, 2, 4, 2, 4}, new int[]{1, 5, 4, 3, 2, 4, 2, 4}, new int[]{1, 2, 5, 4, 2, 4, 2, 4}, new int[]{1, 3, 2, 4, 2, 4, 2, 4}, new int[]{1, 4, 2, 4, 2, 4, 2, 4}, new int[]{1, 5, 3, 4, 2, 4, 2, 4}, new int[]{1, 2, 3, 5, 3, 4, 2, 4}, new int[]{1, 3, 4, 5, 3, 4, 2, 4}, new int[]{1, 4, 3, 5, 3, 4, 2, 4}, new int[]{1, 5, 2, 5, 3, 4, 2, 4}, new int[]{1, 2, 5, 2, 3, 5, 3, 4}, new int[]{1, 3, 4, 2, 3, 5, 3, 4}, new int[]{1, 4, 5, 2, 3, 5, 3, 4}, new int[]{1, 5, 3, 2, 3, 5, 3, 4}, new int[]{1, 2, 4, 3, 4, 5, 3, 4}, new int[]{1, 3, 5, 3, 4, 5, 3, 4}, new int[]{1, 4, 2, 3, 4, 5, 3, 4}, new int[]{1, 5, 4, 3, 4, 5, 3, 4}, new int[]{1, 2, 5, 4, 3, 5, 3, 4}, new int[]{1, 3, 2, 4, 3, 5, 3, 4}, new int[]{1, 4, 2, 4, 3, 5, 3, 4}, new int[]{1, 5, 3, 4, 3, 5, 3, 4}, new int[]{1, 2, 3, 5, 2, 5, 3, 4}, new int[]{1, 3, 4, 5, 2, 5, 3, 4}, new int[]{1, 4, 3, 5, 2, 5, 3, 4}, new int[]{1, 5, 2, 5, 2, 5, 3, 4}, new int[]{1, 2, 5, 2, 5, 2, 3, 5}, new int[]{1, 3, 4, 2, 5, 2, 3, 5}, new int[]{1, 4, 5, 2, 5, 2, 3, 5}, new int[]{1, 5, 3, 2, 5, 2, 3, 5}, new int[]{1, 2, 4, 3, 4, 2, 3, 5}, new int[]{1, 3, 5, 3, 4, 2, 3, 5}, new int[]{1, 4, 2, 3, 4, 2, 3, 5}, new int[]{1, 5, 4, 3, 4, 2, 3, 5}, new int[]{1, 2, 5, 4, 5, 2, 3, 5}, new int[]{1, 3, 2, 4, 5, 2, 3, 5}, new int[]{1, 4, 2, 4, 5, 2, 3, 5}, new int[]{1, 5, 3, 4, 5, 2, 3, 5}, new int[]{1, 2, 3, 5, 3, 2, 3, 5}, new int[]{1, 3, 4, 5, 3, 2, 3, 5}, new int[]{1, 4, 3, 5, 3, 2, 3, 5}, new int[]{1, 5, 2, 5, 3, 2, 3, 5}, new int[]{1, 2, 5, 2, 4, 3, 4, 5}, new int[]{1, 3, 4, 2, 4, 3, 4, 5}, new int[]{1, 4, 5, 2, 4, 3, 4, 5}, new int[]{1, 5, 3, 2, 4, 3, 4, 5}, new int[]{1, 2, 4, 3, 5, 3, 4, 5}, new int[]{1, 3, 5, 3, 5, 3, 4, 5}, new int[]{1, 4, 2, 3, 5, 3, 4, 5}, new int[]{1, 5, 4, 3, 5, 3, 4, 5}, new int[]{1, 2, 5, 4, 2, 3, 4, 5}, new int[]{1, 3, 2, 4, 2, 3, 4, 5}, new int[]{1, 4, 2, 4, 2, 3, 4, 5}, new int[]{1, 5, 3, 4, 2, 3, 4, 5}, new int[]{1, 2, 3, 5, 4, 3, 4, 5}, new int[]{1, 3, 4, 5, 4, 3, 4, 5}, new int[]{1, 4, 3, 5, 4, 3, 4, 5}, new int[]{1, 5, 2, 5, 4, 3, 4, 5}, new int[]{1, 2, 5, 2, 5, 4, 3, 5}, new int[]{1, 3, 4, 2, 5, 4, 3, 5}, new int[]{1, 4, 5, 2, 5, 4, 3, 5}, new int[]{1, 5, 3, 2, 5, 4, 3, 5}, new int[]{1, 2, 4, 3, 2, 4, 3, 5}, new int[]{1, 3, 5, 3, 2, 4, 3, 5}, new int[]{1, 4, 2, 3, 2, 4, 3, 5}, new int[]{1, 5, 4, 3, 2, 4, 3, 5}, new int[]{1, 2, 5, 4, 2, 4, 3, 5}, new int[]{1, 3, 2, 4, 2, 4, 3, 5}, new int[]{1, 4, 2, 4, 2, 4, 3, 5}, new int[]{1, 5, 3, 4, 2, 4, 3, 5}, new int[]{1, 2, 3, 5, 3, 4, 3, 5}, new int[]{1, 3, 4, 5, 3, 4, 3, 5}, new int[]{1, 4, 3, 5, 3, 4, 3, 5}, new int[]{1, 5, 2, 5, 3, 4, 3, 5}, new int[]{1, 2, 5, 2, 3, 5, 2, 5}, new int[]{1, 3, 4, 2, 3, 5, 2, 5}, new int[]{1, 4, 5, 2, 3, 5, 2, 5}, new int[]{1, 5, 3, 2, 3, 5, 2, 5}, new int[]{1, 2, 4, 3, 4, 5, 2, 5}, new int[]{1, 3, 5, 3, 4, 5, 2, 5}, new int[]{1, 4, 2, 3, 4, 5, 2, 5}, new int[]{1, 5, 4, 3, 4, 5, 2, 5}, new int[]{1, 2, 5, 4, 3, 5, 2, 5}, new int[]{1, 3, 2, 4, 3, 5, 2, 5}, new int[]{1, 4, 2, 4, 3, 5, 2, 5}, new int[]{1, 5, 3, 4, 3, 5, 2, 5}, new int[]{1, 2, 3, 5, 2, 5, 2, 5}, new int[]{1, 3, 4, 5, 2, 5, 2, 5}, new int[]{1, 4, 3, 5, 2, 5, 2, 5}, new int[]{1, 5, 2, 5, 2, 5, 2, 5}};
    private short[][] pregeneratedTones = new short[5][];
    private float MAX_AMPLITUDE = 16383.0f;
    private long lastRepeatingBeepTime = 0;
    private boolean usingPregeneratedTones = false;
    private boolean forceSSPing = TalkingFriendsApplication.getMainActivity().getForceSSPing();
    private int sampleRate = SuperstarSound.DEFAULT_SAMPLE_RATE;
    private final int sndLen = (int) (0.04f * this.sampleRate);
    private final int silenceLen = (int) (0.11f * this.sampleRate);
    private int startPos = (int) (0.005f * this.sampleRate);
    private int endPos = this.sndLen - this.startPos;

    private SuperstarsSoundGenerator() {
        int minAudioBufferSizeInBytes = AudioTrack.getMinBufferSize(this.sampleRate, 4, 2);
        if (minAudioBufferSizeInBytes > 0) {
            this.bufferSizeInBytes = (this.chatPetsMatrix[0].length * this.sndLen) + ((this.chatPetsMatrix[0].length - 1) * this.silenceLen);
            if (minAudioBufferSizeInBytes < this.bufferSizeInBytes) {
                int minAudioBufferSizeInBytes2 = this.bufferSizeInBytes;
            }
            pregenerateTones();
        }
    }

    private void pregenerateTones() {
        this.pregeneratedTones[0] = new short[this.sndLen];
        this.pregeneratedTones[1] = new short[this.sndLen];
        this.pregeneratedTones[2] = new short[this.sndLen];
        this.pregeneratedTones[3] = new short[this.sndLen];
        this.pregeneratedTones[4] = new short[this.sndLen];
        generateChatPetzTone(1, this.pregeneratedTones[0], 0, this.sampleRate);
        generateChatPetzTone(2, this.pregeneratedTones[1], 0, this.sampleRate);
        generateChatPetzTone(3, this.pregeneratedTones[2], 0, this.sampleRate);
        generateChatPetzTone(4, this.pregeneratedTones[3], 0, this.sampleRate);
        generateChatPetzTone(5, this.pregeneratedTones[4], 0, this.sampleRate);
        this.usingPregeneratedTones = true;
    }

    public static SuperstarsSoundGenerator getInstance() {
        if (chatPetzSoundGenerator != null) {
            return chatPetzSoundGenerator;
        }
        synchronized (SuperstarsSoundGenerator.class) {
            if (chatPetzSoundGenerator == null) {
                chatPetzSoundGenerator = new SuperstarsSoundGenerator();
            }
        }
        return chatPetzSoundGenerator;
    }

    public synchronized void playSound(int chatPetzSoundIndex) {
        if ((TalkingFriendsApplication.isSuperStarMode() || this.forceSSPing) && this.bufferSizeInBytes != 0) {
            if (this.soundPlayer == null || this.currSound == null || !this.currSound.isPlaying() || this.currSound.beepIndex == ALL_DOLLS_DOMINANT_BEEP_ID) {
                this.soundPlayer = new SoundPlayerThread(chatPetzSoundIndex);
                this.soundPlayer.start();
            } else if (chatPetzSoundIndex == ALL_DOLLS_DOMINANT_BEEP_ID) {
                this.currSound.appendBeep(ALL_DOLLS_DOMINANT_BEEP_ID);
            }
        }
    }

    public synchronized void playPingSound(SuperstarSound snd) {
        if (this.bufferSizeInBytes != 0 && (this.soundPlayer == null || this.currSound == null || !this.currSound.isPlaying())) {
            this.soundPlayer = new SoundPlayerThread(snd);
            this.soundPlayer.start();
        }
    }

    public synchronized void playSoundAfter(int prevSound, int beep) {
        if ((TalkingFriendsApplication.isSuperStarMode() || this.forceSSPing) && this.bufferSizeInBytes != 0) {
            if (this.soundPlayer != null && this.soundPlayer.chatPetzSoundIndex == prevSound && this.currSound.isPlaying()) {
                this.soundPlayer.addBeepToQue(beep);
                Preconditions.checkNotNull(null, "Failed to play beep after %s Functionality not implemented ", Integer.valueOf(prevSound));
            } else if (this.soundPlayer != null && (this.currSound == null || !this.currSound.isPlaying())) {
                this.soundPlayer = new SoundPlayerThread(beep);
                this.soundPlayer.start();
            }
        }
    }

    public void stopCurrentSound() {
        if (this.bufferSizeInBytes != 0) {
            if ((TalkingFriendsApplication.isSuperStarMode() || this.forceSSPing) && this.soundPlayer != null) {
                stopSoundPlayback();
            }
        }
    }

    public void playRepeatingSound(int dominantBeep) {
        if (this.bufferSizeInBytes != 0) {
            if (TalkingFriendsApplication.isSuperStarMode() || this.forceSSPing) {
                this.lastRepeatingBeepTime = System.currentTimeMillis();
                playSound(dominantBeep);
            }
        }
    }

    public long getLastRepeatingBeepTime() {
        return this.lastRepeatingBeepTime;
    }

    /* JADX INFO: loaded from: classes4.dex */
    class SoundPlayerThread extends Thread {
        private Queue<Integer> beepQue;
        private int chatPetzSoundIndex;
        private SuperstarSound snd;

        public SoundPlayerThread(int chatPetzSoundIndex) {
            this.chatPetzSoundIndex = -1;
            this.beepQue = new LinkedList();
            this.chatPetzSoundIndex = chatPetzSoundIndex;
        }

        public SoundPlayerThread(SuperstarSound snd) {
            this.chatPetzSoundIndex = -1;
            this.beepQue = new LinkedList();
            this.snd = snd;
        }

        public void setChatPetzSoundIndex(int chatPetzSoundIndex2) {
            this.chatPetzSoundIndex = chatPetzSoundIndex2;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            SuperstarsSoundGenerator.this.generateChatPetzSound(this.chatPetzSoundIndex, this.snd);
        }

        public void addBeepToQue(int beep) {
            if (SuperstarsSoundGenerator.this.currSound.isPlaying()) {
                this.beepQue.add(Integer.valueOf(beep));
            }
        }
    }

    private void stopSoundPlayback() {
        if (this.currSound != null && this.currSound.isPlaying()) {
            this.currSound.stopPlaying();
        }
    }

    private int generateChatPetzTone(int toneNum, short[] audioData, int bufferStart, int sampleRate) {
        float freqHz = this.chatPetsFreq[toneNum - 1];
        float aConst = ((2.0f * this.PI) * freqHz) / sampleRate;
        int bufferIndex = bufferStart;
        int i = 0;
        while (i < this.sndLen) {
            float angle = aConst * i;
            float val = (float) Math.sin(angle);
            if (i < this.startPos) {
                val = (i * val) / this.startPos;
            } else if (i >= this.endPos) {
                val = ((this.sndLen - i) * val) / this.startPos;
            }
            long x = (long) (this.MAX_AMPLITUDE * val);
            int bufferIndex2 = bufferIndex + 1;
            if (x < -32768) {
                x = -32768;
            } else if (x > 32767) {
                x = 32767;
            }
            audioData[bufferIndex] = (short) x;
            i++;
            bufferIndex = bufferIndex2;
        }
        return this.sndLen;
    }

    public SuperstarSound createSound(int chatPetzBeepNumber) {
        return new SuperstarSound(setupSamples(chatPetzBeepNumber));
    }

    private short[] setupSamples(int chatPetzBeepNumber) {
        if (this.bufferSizeInBytes == 0) {
            return new short[0];
        }
        short[] audioData = new short[this.bufferSizeInBytes];
        int bufferPos = 0;
        if (!this.usingPregeneratedTones) {
            for (int i = 0; i < 8; i++) {
                int toneNum = this.chatPetsMatrix[chatPetzBeepNumber][i];
                generateChatPetzTone(toneNum, audioData, bufferPos, this.sampleRate);
                bufferPos += this.sndLen + this.silenceLen;
            }
            return audioData;
        }
        for (int i2 = 0; i2 < 8; i2++) {
            int toneIndex = this.chatPetsMatrix[chatPetzBeepNumber][i2] - 1;
            System.arraycopy(this.pregeneratedTones[toneIndex], 0, audioData, bufferPos, this.sndLen);
            bufferPos += this.sndLen + this.silenceLen;
        }
        return audioData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void generateChatPetzSound(int chatPetzBeepNumber, SuperstarSound snd) {
        if (snd == null) {
            Preconditions.checkArgument(chatPetzBeepNumber < 256 && chatPetzBeepNumber >= 0, "Wrong chat petz beep number entered: %s Valid numbers are 0-255", chatPetzBeepNumber);
        }
        if (this.sampleRate >= 40000) {
            stopSoundPlayback();
            if (snd == null) {
                this.currSound = createSound(chatPetzBeepNumber);
            } else {
                this.currSound = snd;
            }
            this.currSound.play(chatPetzBeepNumber);
        }
    }

    public void playSoundORArray(int[] beeps) {
        if (this.bufferSizeInBytes != 0) {
            Preconditions.checkState(beeps != null, "beeps is null");
            int i = (int) (((double) beeps.length) * Math.random());
            playSound(beeps[i]);
        }
    }

    public void playSoundOR(Integer... beeps) {
        if (this.bufferSizeInBytes != 0) {
            Preconditions.checkState(beeps != null, "beeps is null");
            int i = (int) (((double) beeps.length) * Math.random());
            playSound(beeps[i].intValue());
        }
    }

    public void playSoundAfterOR(int prevSound, Integer... beeps) {
        if (this.bufferSizeInBytes != 0) {
            Preconditions.checkState(beeps != null, "beeps is null");
            int i = (int) (((double) beeps.length) * Math.random());
            playSoundAfter(prevSound, beeps[i].intValue());
        }
    }

    public void playSoundAND(Integer... beeps) {
        if (this.bufferSizeInBytes != 0) {
            Preconditions.checkState(beeps != null, "beeps is null");
        }
    }
}
