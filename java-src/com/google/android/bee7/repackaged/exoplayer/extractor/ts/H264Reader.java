package com.google.android.bee7.repackaged.exoplayer.extractor.ts;

import android.util.Log;
import com.google.android.bee7.repackaged.exoplayer.MediaFormat;
import com.google.android.bee7.repackaged.exoplayer.extractor.TrackOutput;
import com.google.android.bee7.repackaged.exoplayer.util.Assertions;
import com.google.android.bee7.repackaged.exoplayer.util.H264Util;
import com.google.android.bee7.repackaged.exoplayer.util.ParsableBitArray;
import com.google.android.bee7.repackaged.exoplayer.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
class H264Reader extends ElementaryStreamReader {
    private static final float[] ASPECT_RATIO_IDC_VALUES = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    private static final int EXTENDED_SAR = 255;
    private static final int NAL_UNIT_TYPE_AUD = 9;
    private static final int NAL_UNIT_TYPE_IDR = 5;
    private static final int NAL_UNIT_TYPE_PPS = 8;
    private static final int NAL_UNIT_TYPE_SEI = 6;
    private static final int NAL_UNIT_TYPE_SPS = 7;
    private static final String TAG = "H264Reader";
    private boolean hasOutputFormat;
    private boolean isKeyframe;
    private final NalUnitTargetBuffer pps;
    private final boolean[] prefixFlags;
    private long samplePosition;
    private long sampleTimeUs;
    private int[] scratchEscapePositions;
    private final NalUnitTargetBuffer sei;
    private final SeiReader seiReader;
    private final ParsableByteArray seiWrapper;
    private final NalUnitTargetBuffer sps;
    private long totalBytesWritten;
    private boolean writingSample;

    public H264Reader(TrackOutput output, SeiReader seiReader) {
        super(output);
        this.seiReader = seiReader;
        this.prefixFlags = new boolean[3];
        this.sps = new NalUnitTargetBuffer(7, 128);
        this.pps = new NalUnitTargetBuffer(8, 128);
        this.sei = new NalUnitTargetBuffer(6, 128);
        this.seiWrapper = new ParsableByteArray();
        this.scratchEscapePositions = new int[10];
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.extractor.ts.ElementaryStreamReader
    public void seek() {
        this.seiReader.seek();
        H264Util.clearPrefixFlags(this.prefixFlags);
        this.sps.reset();
        this.pps.reset();
        this.sei.reset();
        this.writingSample = false;
        this.totalBytesWritten = 0L;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.extractor.ts.ElementaryStreamReader
    public void consume(ParsableByteArray data, long pesTimeUs, boolean startOfPacket) {
        while (data.bytesLeft() > 0) {
            int offset = data.getPosition();
            int limit = data.limit();
            byte[] dataArray = data.data;
            this.totalBytesWritten += (long) data.bytesLeft();
            this.output.sampleData(data, data.bytesLeft());
            while (offset < limit) {
                int nextNalUnitOffset = H264Util.findNalUnit(dataArray, offset, limit, this.prefixFlags);
                if (nextNalUnitOffset < limit) {
                    int lengthToNalUnit = nextNalUnitOffset - offset;
                    if (lengthToNalUnit > 0) {
                        feedNalUnitTargetBuffersData(dataArray, offset, nextNalUnitOffset);
                    }
                    int nalUnitType = H264Util.getNalUnitType(dataArray, nextNalUnitOffset);
                    int bytesWrittenPastNalUnit = limit - nextNalUnitOffset;
                    if (nalUnitType == 9) {
                        if (this.writingSample) {
                            if (this.isKeyframe && !this.hasOutputFormat && this.sps.isCompleted() && this.pps.isCompleted()) {
                                parseMediaFormat(this.sps, this.pps);
                            }
                            int flags = this.isKeyframe ? 1 : 0;
                            int size = ((int) (this.totalBytesWritten - this.samplePosition)) - bytesWrittenPastNalUnit;
                            this.output.sampleMetadata(this.sampleTimeUs, flags, size, bytesWrittenPastNalUnit, null);
                            this.writingSample = false;
                        }
                        this.writingSample = true;
                        this.isKeyframe = false;
                        this.sampleTimeUs = pesTimeUs;
                        this.samplePosition = this.totalBytesWritten - ((long) bytesWrittenPastNalUnit);
                    } else if (nalUnitType == 5) {
                        this.isKeyframe = true;
                    }
                    feedNalUnitTargetEnd(pesTimeUs, lengthToNalUnit < 0 ? -lengthToNalUnit : 0);
                    feedNalUnitTargetBuffersStart(nalUnitType);
                    offset = nextNalUnitOffset + 4;
                } else {
                    feedNalUnitTargetBuffersData(dataArray, offset, limit);
                    offset = limit;
                }
            }
        }
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.extractor.ts.ElementaryStreamReader
    public void packetFinished() {
    }

    private void feedNalUnitTargetBuffersStart(int nalUnitType) {
        if (!this.hasOutputFormat) {
            this.sps.startNalUnit(nalUnitType);
            this.pps.startNalUnit(nalUnitType);
        }
        this.sei.startNalUnit(nalUnitType);
    }

    private void feedNalUnitTargetBuffersData(byte[] dataArray, int offset, int limit) {
        if (!this.hasOutputFormat) {
            this.sps.appendToNalUnit(dataArray, offset, limit);
            this.pps.appendToNalUnit(dataArray, offset, limit);
        }
        this.sei.appendToNalUnit(dataArray, offset, limit);
    }

    private void feedNalUnitTargetEnd(long pesTimeUs, int discardPadding) {
        this.sps.endNalUnit(discardPadding);
        this.pps.endNalUnit(discardPadding);
        if (this.sei.endNalUnit(discardPadding)) {
            int unescapedLength = unescapeStream(this.sei.nalData, this.sei.nalLength);
            this.seiWrapper.reset(this.sei.nalData, unescapedLength);
            this.seiReader.consume(this.seiWrapper, pesTimeUs, true);
        }
    }

    private void parseMediaFormat(NalUnitTargetBuffer sps, NalUnitTargetBuffer pps) {
        int cropUnitX;
        int cropUnitY;
        byte[] spsData = new byte[sps.nalLength];
        byte[] ppsData = new byte[pps.nalLength];
        System.arraycopy(sps.nalData, 0, spsData, 0, sps.nalLength);
        System.arraycopy(pps.nalData, 0, ppsData, 0, pps.nalLength);
        List<byte[]> initializationData = new ArrayList<>();
        initializationData.add(spsData);
        initializationData.add(ppsData);
        unescapeStream(sps.nalData, sps.nalLength);
        ParsableBitArray bitArray = new ParsableBitArray(sps.nalData);
        bitArray.skipBits(32);
        int profileIdc = bitArray.readBits(8);
        bitArray.skipBits(16);
        bitArray.readUnsignedExpGolombCodedInt();
        int chromaFormatIdc = 1;
        if (profileIdc == 100 || profileIdc == 110 || profileIdc == 122 || profileIdc == 244 || profileIdc == 44 || profileIdc == 83 || profileIdc == 86 || profileIdc == 118 || profileIdc == 128 || profileIdc == 138) {
            chromaFormatIdc = bitArray.readUnsignedExpGolombCodedInt();
            if (chromaFormatIdc == 3) {
                bitArray.skipBits(1);
            }
            bitArray.readUnsignedExpGolombCodedInt();
            bitArray.readUnsignedExpGolombCodedInt();
            bitArray.skipBits(1);
            boolean seqScalingMatrixPresentFlag = bitArray.readBit();
            if (seqScalingMatrixPresentFlag) {
                int limit = chromaFormatIdc != 3 ? 8 : 12;
                int i = 0;
                while (i < limit) {
                    boolean seqScalingListPresentFlag = bitArray.readBit();
                    if (seqScalingListPresentFlag) {
                        skipScalingList(bitArray, i < 6 ? 16 : 64);
                    }
                    i++;
                }
            }
        }
        bitArray.readUnsignedExpGolombCodedInt();
        long picOrderCntType = bitArray.readUnsignedExpGolombCodedInt();
        if (picOrderCntType == 0) {
            bitArray.readUnsignedExpGolombCodedInt();
        } else if (picOrderCntType == 1) {
            bitArray.skipBits(1);
            bitArray.readSignedExpGolombCodedInt();
            bitArray.readSignedExpGolombCodedInt();
            long numRefFramesInPicOrderCntCycle = bitArray.readUnsignedExpGolombCodedInt();
            for (int i2 = 0; i2 < numRefFramesInPicOrderCntCycle; i2++) {
                bitArray.readUnsignedExpGolombCodedInt();
            }
        }
        bitArray.readUnsignedExpGolombCodedInt();
        bitArray.skipBits(1);
        int picWidthInMbs = bitArray.readUnsignedExpGolombCodedInt() + 1;
        int picHeightInMapUnits = bitArray.readUnsignedExpGolombCodedInt() + 1;
        boolean frameMbsOnlyFlag = bitArray.readBit();
        int frameHeightInMbs = (2 - (frameMbsOnlyFlag ? 1 : 0)) * picHeightInMapUnits;
        if (!frameMbsOnlyFlag) {
            bitArray.skipBits(1);
        }
        bitArray.skipBits(1);
        int frameWidth = picWidthInMbs * 16;
        int frameHeight = frameHeightInMbs * 16;
        boolean frameCroppingFlag = bitArray.readBit();
        if (frameCroppingFlag) {
            int frameCropLeftOffset = bitArray.readUnsignedExpGolombCodedInt();
            int frameCropRightOffset = bitArray.readUnsignedExpGolombCodedInt();
            int frameCropTopOffset = bitArray.readUnsignedExpGolombCodedInt();
            int frameCropBottomOffset = bitArray.readUnsignedExpGolombCodedInt();
            if (chromaFormatIdc == 0) {
                cropUnitX = 1;
                cropUnitY = 2 - (frameMbsOnlyFlag ? 1 : 0);
            } else {
                int subWidthC = chromaFormatIdc == 3 ? 1 : 2;
                int subHeightC = chromaFormatIdc == 1 ? 2 : 1;
                cropUnitX = subWidthC;
                cropUnitY = subHeightC * (2 - (frameMbsOnlyFlag ? 1 : 0));
            }
            frameWidth -= (frameCropLeftOffset + frameCropRightOffset) * cropUnitX;
            frameHeight -= (frameCropTopOffset + frameCropBottomOffset) * cropUnitY;
        }
        float pixelWidthHeightRatio = 1.0f;
        boolean vuiParametersPresentFlag = bitArray.readBit();
        if (vuiParametersPresentFlag) {
            boolean aspectRatioInfoPresentFlag = bitArray.readBit();
            if (aspectRatioInfoPresentFlag) {
                int aspectRatioIdc = bitArray.readBits(8);
                if (aspectRatioIdc == 255) {
                    int sarWidth = bitArray.readBits(16);
                    int sarHeight = bitArray.readBits(16);
                    if (sarWidth != 0 && sarHeight != 0) {
                        pixelWidthHeightRatio = sarWidth / sarHeight;
                    }
                } else if (aspectRatioIdc < ASPECT_RATIO_IDC_VALUES.length) {
                    pixelWidthHeightRatio = ASPECT_RATIO_IDC_VALUES[aspectRatioIdc];
                } else {
                    Log.w(TAG, "Unexpected aspect_ratio_idc value: " + aspectRatioIdc);
                }
            }
        }
        this.output.format(MediaFormat.createVideoFormat("video/avc", -1, -1L, frameWidth, frameHeight, pixelWidthHeightRatio, initializationData));
        this.hasOutputFormat = true;
    }

    private void skipScalingList(ParsableBitArray bitArray, int size) {
        int lastScale = 8;
        int nextScale = 8;
        for (int i = 0; i < size; i++) {
            if (nextScale != 0) {
                int deltaScale = bitArray.readSignedExpGolombCodedInt();
                nextScale = ((lastScale + deltaScale) + 256) % 256;
            }
            if (nextScale != 0) {
                lastScale = nextScale;
            }
        }
    }

    private int unescapeStream(byte[] data, int limit) {
        int position = 0;
        int scratchEscapeCount = 0;
        while (position < limit) {
            position = findNextUnescapeIndex(data, position, limit);
            if (position < limit) {
                if (this.scratchEscapePositions.length <= scratchEscapeCount) {
                    this.scratchEscapePositions = Arrays.copyOf(this.scratchEscapePositions, this.scratchEscapePositions.length * 2);
                }
                this.scratchEscapePositions[scratchEscapeCount] = position;
                position += 3;
                scratchEscapeCount++;
            }
        }
        int unescapedLength = limit - scratchEscapeCount;
        int escapedPosition = 0;
        int unescapedPosition = 0;
        for (int i = 0; i < scratchEscapeCount; i++) {
            int nextEscapePosition = this.scratchEscapePositions[i];
            int copyLength = nextEscapePosition - escapedPosition;
            System.arraycopy(data, escapedPosition, data, unescapedPosition, copyLength);
            escapedPosition += copyLength + 3;
            unescapedPosition += copyLength + 2;
        }
        int remainingLength = unescapedLength - unescapedPosition;
        System.arraycopy(data, escapedPosition, data, unescapedPosition, remainingLength);
        return unescapedLength;
    }

    private int findNextUnescapeIndex(byte[] bytes, int offset, int limit) {
        for (int i = offset; i < limit - 2; i++) {
            if (bytes[i] == 0 && bytes[i + 1] == 0 && bytes[i + 2] == 3) {
                return i;
            }
        }
        return limit;
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class NalUnitTargetBuffer {
        private boolean isCompleted;
        private boolean isFilling;
        public byte[] nalData;
        public int nalLength;
        private final int targetType;

        public NalUnitTargetBuffer(int targetType, int initialCapacity) {
            this.targetType = targetType;
            this.nalData = new byte[initialCapacity + 4];
            this.nalData[2] = 1;
            this.nalData[3] = (byte) targetType;
        }

        public void reset() {
            this.isFilling = false;
            this.isCompleted = false;
        }

        public boolean isCompleted() {
            return this.isCompleted;
        }

        public void startNalUnit(int type) {
            Assertions.checkState(!this.isFilling);
            this.isFilling = type == this.targetType;
            if (this.isFilling) {
                this.nalLength = 4;
                this.isCompleted = false;
            }
        }

        public void appendToNalUnit(byte[] data, int offset, int limit) {
            if (this.isFilling) {
                int readLength = limit - offset;
                if (this.nalData.length < this.nalLength + readLength) {
                    this.nalData = Arrays.copyOf(this.nalData, (this.nalLength + readLength) * 2);
                }
                System.arraycopy(data, offset, this.nalData, this.nalLength, readLength);
                this.nalLength += readLength;
            }
        }

        public boolean endNalUnit(int discardPadding) {
            if (!this.isFilling) {
                return false;
            }
            this.nalLength -= discardPadding;
            this.isFilling = false;
            this.isCompleted = true;
            return true;
        }
    }
}
