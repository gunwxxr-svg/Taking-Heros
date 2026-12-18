package com.google.android.bee7.repackaged.exoplayer.util;

import com.avocarrot.sdk.nativead.GridNativeAdView;
import com.google.android.bee7.repackaged.exoplayer.MediaFormat;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.outfit7.engine.sound.SuperstarSound;
import com.tonyodev.fetch.FetchService;
import java.util.Collections;

/* JADX INFO: loaded from: classes5.dex */
public final class Ac3Util {
    private static final int[] SAMPLE_RATES = {48000, SuperstarSound.DEFAULT_SAMPLE_RATE, 32000};
    private static final int[] CHANNEL_COUNTS = {2, 1, 2, 3, 3, 4, 4, 5};
    private static final int[] BITRATES = {32, 40, 48, 56, 64, 80, 96, 112, 128, GridNativeAdView.MIN_CELL_SIZE_IN_DP, PsExtractor.AUDIO_STREAM, 224, 256, FetchService.ACTION_LOGGING, 384, 448, 512, 576, 640};
    private static final int[] FRMSIZECOD_TO_FRAME_SIZE_44_1 = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, IronSourceConstants.BANNER_RELOADED_AD_READY, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    public static MediaFormat parseFrameAc3Format(ParsableBitArray data) {
        data.skipBits(32);
        int fscod = data.readBits(2);
        data.skipBits(14);
        int acmod = data.readBits(3);
        if ((acmod & 1) != 0 && acmod != 1) {
            data.skipBits(2);
        }
        if ((acmod & 4) != 0) {
            data.skipBits(2);
        }
        if (acmod == 2) {
            data.skipBits(2);
        }
        boolean lfeon = data.readBit();
        return MediaFormat.createAudioFormat("audio/ac3", -1, -1L, (lfeon ? 1 : 0) + CHANNEL_COUNTS[acmod], SAMPLE_RATES[fscod], Collections.emptyList());
    }

    public static int parseFrameSize(ParsableBitArray data) {
        data.skipBits(32);
        int fscod = data.readBits(2);
        int frmsizecod = data.readBits(6);
        int sampleRate = SAMPLE_RATES[fscod];
        int bitrate = BITRATES[frmsizecod / 2];
        if (sampleRate == 32000) {
            return bitrate * 6;
        }
        if (sampleRate == 44100) {
            return (FRMSIZECOD_TO_FRAME_SIZE_44_1[frmsizecod / 2] + (frmsizecod % 2)) * 2;
        }
        return bitrate * 4;
    }

    public static int getBitrate(int bufferSize, int sampleRate) {
        int unscaledBitrate = bufferSize * 8 * sampleRate;
        return (768000 + unscaledBitrate) / 1536000;
    }

    private Ac3Util() {
    }
}
