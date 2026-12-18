package okio.hyprmx;

/* JADX INFO: loaded from: classes4.dex */
public final class Utf8 {
    private Utf8() {
    }

    public static long size(String string) {
        return size(string, 0, string.length());
    }

    public static long size(String string, int beginIndex, int endIndex) {
        if (string == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (beginIndex < 0) {
            throw new IllegalArgumentException("beginIndex < 0: " + beginIndex);
        }
        if (endIndex < beginIndex) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + endIndex + " < " + beginIndex);
        }
        if (endIndex > string.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + endIndex + " > " + string.length());
        }
        long j = 0;
        while (beginIndex < endIndex) {
            char cCharAt = string.charAt(beginIndex);
            if (cCharAt < 128) {
                beginIndex++;
                j++;
            } else if (cCharAt < 2048) {
                beginIndex++;
                j = 2 + j;
            } else if (cCharAt < 55296 || cCharAt > 57343) {
                beginIndex++;
                j = 3 + j;
            } else {
                char cCharAt2 = beginIndex + 1 < endIndex ? string.charAt(beginIndex + 1) : (char) 0;
                if (cCharAt > 56319 || cCharAt2 < 56320 || cCharAt2 > 57343) {
                    beginIndex++;
                    j++;
                } else {
                    beginIndex += 2;
                    j = 4 + j;
                }
            }
        }
        return j;
    }
}
