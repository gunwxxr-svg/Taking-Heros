package com.google.android.bee7.repackaged.exoplayer;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import com.google.android.bee7.repackaged.exoplayer.util.MimeTypes;
import com.google.android.bee7.repackaged.exoplayer.util.Util;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class MediaFormat {
    private static final String KEY_PIXEL_WIDTH_HEIGHT_RATIO = "com.google.android.videos.pixelWidthHeightRatio";
    public static final int NO_VALUE = -1;
    public final int channelCount;
    public final long durationUs;
    private android.media.MediaFormat frameworkMediaFormat;
    private int hashCode;
    public final int height;
    public final List<byte[]> initializationData;
    private int maxHeight;
    public final int maxInputSize;
    private int maxWidth;
    public final String mimeType;
    public final float pixelWidthHeightRatio;
    public final int sampleRate;
    public final int width;

    public static MediaFormat createVideoFormat(String mimeType, int maxInputSize, long durationUs, int width, int height, float pixelWidthHeightRatio, List<byte[]> initializationData) {
        return new MediaFormat(mimeType, maxInputSize, durationUs, width, height, pixelWidthHeightRatio, -1, -1, initializationData);
    }

    public static MediaFormat createAudioFormat(String mimeType, int maxInputSize, int channelCount, int sampleRate, List<byte[]> initializationData) {
        return createAudioFormat(mimeType, maxInputSize, -1L, channelCount, sampleRate, initializationData);
    }

    public static MediaFormat createAudioFormat(String mimeType, int maxInputSize, long durationUs, int channelCount, int sampleRate, List<byte[]> initializationData) {
        return new MediaFormat(mimeType, maxInputSize, durationUs, -1, -1, -1.0f, channelCount, sampleRate, initializationData);
    }

    public static MediaFormat createId3Format() {
        return createFormatForMimeType("application/id3");
    }

    public static MediaFormat createEia608Format() {
        return createFormatForMimeType(MimeTypes.APPLICATION_EIA608);
    }

    public static MediaFormat createFormatForMimeType(String mimeType) {
        return new MediaFormat(mimeType, -1, -1L, -1, -1, -1.0f, -1, -1, null);
    }

    private MediaFormat(String mimeType, int maxInputSize, long durationUs, int width, int height, float pixelWidthHeightRatio, int channelCount, int sampleRate, List<byte[]> initializationData) {
        this.mimeType = mimeType;
        this.maxInputSize = maxInputSize;
        this.durationUs = durationUs;
        this.width = width;
        this.height = height;
        this.pixelWidthHeightRatio = pixelWidthHeightRatio;
        this.channelCount = channelCount;
        this.sampleRate = sampleRate;
        this.initializationData = initializationData == null ? Collections.emptyList() : initializationData;
        this.maxWidth = -1;
        this.maxHeight = -1;
    }

    public void setMaxVideoDimensions(int maxWidth, int maxHeight) {
        this.maxWidth = maxWidth;
        this.maxHeight = maxHeight;
        if (this.frameworkMediaFormat != null) {
            maybeSetMaxDimensionsV16(this.frameworkMediaFormat);
        }
    }

    public int hashCode() {
        if (this.hashCode == 0) {
            int result = (this.mimeType == null ? 0 : this.mimeType.hashCode()) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
            int result2 = (((((((((((((((((result * 31) + this.maxInputSize) * 31) + this.width) * 31) + this.height) * 31) + Float.floatToRawIntBits(this.pixelWidthHeightRatio)) * 31) + ((int) this.durationUs)) * 31) + this.maxWidth) * 31) + this.maxHeight) * 31) + this.channelCount) * 31) + this.sampleRate;
            for (int i = 0; i < this.initializationData.size(); i++) {
                result2 = (result2 * 31) + Arrays.hashCode(this.initializationData.get(i));
            }
            this.hashCode = result2;
        }
        return this.hashCode;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return equalsInternal((MediaFormat) obj, false);
    }

    public boolean equals(MediaFormat other, boolean ignoreMaxDimensions) {
        if (this == other) {
            return true;
        }
        if (other == null) {
            return false;
        }
        return equalsInternal(other, ignoreMaxDimensions);
    }

    private boolean equalsInternal(MediaFormat other, boolean ignoreMaxDimensions) {
        if (this.maxInputSize != other.maxInputSize || this.width != other.width || this.height != other.height || this.pixelWidthHeightRatio != other.pixelWidthHeightRatio || ((!ignoreMaxDimensions && (this.maxWidth != other.maxWidth || this.maxHeight != other.maxHeight)) || this.channelCount != other.channelCount || this.sampleRate != other.sampleRate || !Util.areEqual(this.mimeType, other.mimeType) || this.initializationData.size() != other.initializationData.size())) {
            return false;
        }
        for (int i = 0; i < this.initializationData.size(); i++) {
            if (!Arrays.equals(this.initializationData.get(i), other.initializationData.get(i))) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        return "MediaFormat(" + this.mimeType + ", " + this.maxInputSize + ", " + this.width + ", " + this.height + ", " + this.pixelWidthHeightRatio + ", " + this.channelCount + ", " + this.sampleRate + ", " + this.durationUs + ", " + this.maxWidth + ", " + this.maxHeight + ")";
    }

    @TargetApi(16)
    public final android.media.MediaFormat getFrameworkMediaFormatV16() {
        if (this.frameworkMediaFormat == null) {
            android.media.MediaFormat format = new android.media.MediaFormat();
            format.setString("mime", this.mimeType);
            maybeSetIntegerV16(format, "max-input-size", this.maxInputSize);
            maybeSetIntegerV16(format, "width", this.width);
            maybeSetIntegerV16(format, "height", this.height);
            maybeSetIntegerV16(format, "channel-count", this.channelCount);
            maybeSetIntegerV16(format, "sample-rate", this.sampleRate);
            maybeSetFloatV16(format, KEY_PIXEL_WIDTH_HEIGHT_RATIO, this.pixelWidthHeightRatio);
            for (int i = 0; i < this.initializationData.size(); i++) {
                format.setByteBuffer("csd-" + i, ByteBuffer.wrap(this.initializationData.get(i)));
            }
            if (this.durationUs != -1) {
                format.setLong("durationUs", this.durationUs);
            }
            maybeSetMaxDimensionsV16(format);
            this.frameworkMediaFormat = format;
        }
        return this.frameworkMediaFormat;
    }

    @SuppressLint({"InlinedApi"})
    @TargetApi(16)
    private final void maybeSetMaxDimensionsV16(android.media.MediaFormat format) {
        maybeSetIntegerV16(format, "max-width", this.maxWidth);
        maybeSetIntegerV16(format, "max-height", this.maxHeight);
    }

    @TargetApi(16)
    private static final void maybeSetIntegerV16(android.media.MediaFormat format, String key, int value) {
        if (value != -1) {
            format.setInteger(key, value);
        }
    }

    @TargetApi(16)
    private static final void maybeSetFloatV16(android.media.MediaFormat format, String key, float value) {
        if (value != -1.0f) {
            format.setFloat(key, value);
        }
    }
}
