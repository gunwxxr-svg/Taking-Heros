package com.google.android.bee7.repackaged.exoplayer.util;

/* JADX INFO: loaded from: classes2.dex */
public final class H264Util {
    public static int getNalUnitType(byte[] data, int offset) {
        return data[offset + 3] & 31;
    }

    public static int findNalUnit(byte[] data, int startOffset, int endOffset, boolean[] prefixFlags) {
        boolean z;
        boolean z2;
        int length = endOffset - startOffset;
        Assertions.checkState(length >= 0);
        if (length != 0) {
            if (prefixFlags != null) {
                if (prefixFlags[0]) {
                    clearPrefixFlags(prefixFlags);
                    return startOffset - 3;
                }
                if (length > 1 && prefixFlags[1] && data[startOffset] == 1) {
                    clearPrefixFlags(prefixFlags);
                    return startOffset - 2;
                }
                if (length > 2 && prefixFlags[2] && data[startOffset] == 0 && data[startOffset + 1] == 1) {
                    clearPrefixFlags(prefixFlags);
                    return startOffset - 1;
                }
            }
            int limit = endOffset - 1;
            int i = startOffset + 2;
            while (i < limit) {
                if ((data[i] & 254) == 0) {
                    if (data[i - 2] == 0 && data[i - 1] == 0 && data[i] == 1) {
                        if (prefixFlags != null) {
                            clearPrefixFlags(prefixFlags);
                        }
                        return i - 2;
                    }
                    i -= 2;
                }
                i += 3;
            }
            if (prefixFlags != null) {
                if (length > 2) {
                    z = data[endOffset + (-3)] == 0 && data[endOffset + (-2)] == 0 && data[endOffset + (-1)] == 1;
                } else if (length == 2) {
                    z = prefixFlags[2] && data[endOffset + (-2)] == 0 && data[endOffset + (-1)] == 1;
                } else {
                    z = prefixFlags[1] && data[endOffset + (-1)] == 1;
                }
                prefixFlags[0] = z;
                if (length > 1) {
                    z2 = data[endOffset + (-2)] == 0 && data[endOffset + (-1)] == 0;
                } else {
                    z2 = prefixFlags[2] && data[endOffset + (-1)] == 0;
                }
                prefixFlags[1] = z2;
                prefixFlags[2] = data[endOffset + (-1)] == 0;
                return endOffset;
            }
            return endOffset;
        }
        return endOffset;
    }

    public static void clearPrefixFlags(boolean[] prefixFlags) {
        prefixFlags[0] = false;
        prefixFlags[1] = false;
        prefixFlags[2] = false;
    }

    private H264Util() {
    }
}
