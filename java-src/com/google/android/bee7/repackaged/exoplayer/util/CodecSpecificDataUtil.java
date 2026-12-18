package com.google.android.bee7.repackaged.exoplayer.util;

import android.util.Pair;
import com.outfit7.engine.sound.SuperstarSound;

/* JADX INFO: loaded from: classes4.dex */
public final class CodecSpecificDataUtil {
    private static final int SPS_NAL_UNIT_TYPE = 7;
    private static final byte[] NAL_START_CODE = {0, 0, 0, 1};
    private static final int[] AUDIO_SPECIFIC_CONFIG_SAMPLING_RATE_TABLE = {96000, 88200, 64000, 48000, SuperstarSound.DEFAULT_SAMPLE_RATE, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
    private static final int[] AUDIO_SPECIFIC_CONFIG_CHANNEL_COUNT_TABLE = {0, 1, 2, 3, 4, 5, 6, 8};

    private CodecSpecificDataUtil() {
    }

    public static Pair<Integer, Integer> parseAudioSpecificConfig(byte[] audioSpecificConfig) {
        int audioObjectType = (audioSpecificConfig[0] >> 3) & 31;
        int byteOffset = (audioObjectType == 5 || audioObjectType == 29) ? 1 : 0;
        int frequencyIndex = ((audioSpecificConfig[byteOffset] & 7) << 1) | ((audioSpecificConfig[byteOffset + 1] >> 7) & 1);
        Assertions.checkState(frequencyIndex < 13);
        int sampleRate = AUDIO_SPECIFIC_CONFIG_SAMPLING_RATE_TABLE[frequencyIndex];
        int channelCount = (audioSpecificConfig[byteOffset + 1] >> 3) & 15;
        return Pair.create(Integer.valueOf(sampleRate), Integer.valueOf(channelCount));
    }

    public static byte[] buildAudioSpecificConfig(int audioObjectType, int sampleRateIndex, int channelConfig) {
        byte[] audioSpecificConfig = {(byte) (((audioObjectType << 3) & 248) | ((sampleRateIndex >> 1) & 7)), (byte) (((sampleRateIndex << 7) & 128) | ((channelConfig << 3) & 120))};
        return audioSpecificConfig;
    }

    public static byte[] buildNalUnit(byte[] data, int offset, int length) {
        byte[] nalUnit = new byte[NAL_START_CODE.length + length];
        System.arraycopy(NAL_START_CODE, 0, nalUnit, 0, NAL_START_CODE.length);
        System.arraycopy(data, offset, nalUnit, NAL_START_CODE.length, length);
        return nalUnit;
    }
}
