package com.google.android.exoplayer2.extractor.mp4;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class Sniffer {
    private static final int[] COMPATIBLE_BRANDS = null;
    private static final int SEARCH_LENGTH = 4096;

    static {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/extractor/mp4/Sniffer;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/extractor/mp4/Sniffer;-><clinit>()V");
            safedk_Sniffer_clinit_432eac596715063c58e1d5a59e804461();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/extractor/mp4/Sniffer;-><clinit>()V");
        }
    }

    static void safedk_Sniffer_clinit_432eac596715063c58e1d5a59e804461() {
        COMPATIBLE_BRANDS = new int[]{Util.getIntegerCodeForString("isom"), Util.getIntegerCodeForString("iso2"), Util.getIntegerCodeForString("iso3"), Util.getIntegerCodeForString("iso4"), Util.getIntegerCodeForString("iso5"), Util.getIntegerCodeForString("iso6"), Util.getIntegerCodeForString("avc1"), Util.getIntegerCodeForString("hvc1"), Util.getIntegerCodeForString("hev1"), Util.getIntegerCodeForString("mp41"), Util.getIntegerCodeForString("mp42"), Util.getIntegerCodeForString("3g2a"), Util.getIntegerCodeForString("3g2b"), Util.getIntegerCodeForString("3gr6"), Util.getIntegerCodeForString("3gs6"), Util.getIntegerCodeForString("3ge6"), Util.getIntegerCodeForString("3gg6"), Util.getIntegerCodeForString("M4V "), Util.getIntegerCodeForString("M4A "), Util.getIntegerCodeForString("f4v "), Util.getIntegerCodeForString("kddi"), Util.getIntegerCodeForString("M4VP"), Util.getIntegerCodeForString("qt  "), Util.getIntegerCodeForString("MSNV")};
    }

    public static boolean sniffFragmented(ExtractorInput input) throws InterruptedException, IOException {
        return sniffInternal(input, true);
    }

    public static boolean sniffUnfragmented(ExtractorInput input) throws InterruptedException, IOException {
        return sniffInternal(input, false);
    }

    private static boolean sniffInternal(ExtractorInput input, boolean fragmented) throws InterruptedException, IOException {
        long inputLength = input.getLength();
        if (inputLength == -1 || inputLength > PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            inputLength = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        int bytesToSearch = (int) inputLength;
        ParsableByteArray buffer = new ParsableByteArray(64);
        int bytesSearched = 0;
        boolean foundGoodFileType = false;
        boolean isFragmented = false;
        while (bytesSearched < bytesToSearch) {
            int headerSize = 8;
            buffer.reset(8);
            input.peekFully(buffer.data, 0, 8);
            long atomSize = buffer.readUnsignedInt();
            int atomType = buffer.readInt();
            if (atomSize == 1) {
                headerSize = 16;
                input.peekFully(buffer.data, 8, 8);
                buffer.setLimit(16);
                atomSize = buffer.readUnsignedLongToLong();
            } else if (atomSize == 0) {
                long endPosition = input.getLength();
                if (endPosition != -1) {
                    atomSize = (endPosition - input.getPosition()) + ((long) 8);
                }
            }
            if (atomSize < headerSize) {
                return false;
            }
            bytesSearched += headerSize;
            if (atomType != Atom.TYPE_moov) {
                if (atomType == Atom.TYPE_moof || atomType == Atom.TYPE_mvex) {
                    isFragmented = true;
                    break;
                }
                if ((((long) bytesSearched) + atomSize) - ((long) headerSize) >= bytesToSearch) {
                    break;
                }
                int atomDataSize = (int) (atomSize - ((long) headerSize));
                bytesSearched += atomDataSize;
                if (atomType == Atom.TYPE_ftyp) {
                    if (atomDataSize < 8) {
                        return false;
                    }
                    buffer.reset(atomDataSize);
                    input.peekFully(buffer.data, 0, atomDataSize);
                    int brandsCount = atomDataSize / 4;
                    for (int i = 0; i < brandsCount; i++) {
                        if (i == 1) {
                            buffer.skipBytes(4);
                        } else if (isCompatibleBrand(buffer.readInt())) {
                            foundGoodFileType = true;
                            break;
                        }
                    }
                    if (!foundGoodFileType) {
                        return false;
                    }
                } else if (atomDataSize != 0) {
                    input.advancePeekPosition(atomDataSize);
                }
            }
        }
        return foundGoodFileType && fragmented == isFragmented;
    }

    private static boolean isCompatibleBrand(int brand) {
        if ((brand >>> 8) == Util.getIntegerCodeForString("3gp")) {
            return true;
        }
        for (int compatibleBrand : COMPATIBLE_BRANDS) {
            if (compatibleBrand == brand) {
                return true;
            }
        }
        return false;
    }

    private Sniffer() {
    }
}
