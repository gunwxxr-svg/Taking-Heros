package com.google.android.gms.internal.measurement;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzyl {
    zzyl() {
    }

    abstract int zzb(int i, byte[] bArr, int i2, int i3);

    abstract int zzb(CharSequence charSequence, byte[] bArr, int i, int i2);

    abstract void zzb(CharSequence charSequence, ByteBuffer byteBuffer);

    abstract String zzh(byte[] bArr, int i, int i2) throws zzvt;

    final boolean zzf(byte[] bArr, int i, int i2) {
        return zzb(0, bArr, i, i2) == 0;
    }

    static void zzc(CharSequence charSequence, ByteBuffer byteBuffer) {
        int length = charSequence.length();
        int iPosition = byteBuffer.position();
        int i = 0;
        while (i < length) {
            try {
                char cCharAt = charSequence.charAt(i);
                if (cCharAt >= 128) {
                    break;
                }
                byteBuffer.put(iPosition + i, (byte) cCharAt);
                i++;
            } catch (IndexOutOfBoundsException e) {
                throw new ArrayIndexOutOfBoundsException(new StringBuilder(37).append("Failed writing ").append(charSequence.charAt(i)).append(" at index ").append(Math.max(i, (iPosition - byteBuffer.position()) + 1) + byteBuffer.position()).toString());
            }
        }
        if (i == length) {
            byteBuffer.position(iPosition + i);
            return;
        }
        int i2 = iPosition + i;
        while (i < length) {
            char cCharAt2 = charSequence.charAt(i);
            if (cCharAt2 < 128) {
                byteBuffer.put(i2, (byte) cCharAt2);
            } else if (cCharAt2 < 2048) {
                int i3 = i2 + 1;
                try {
                    byteBuffer.put(i2, (byte) ((cCharAt2 >>> 6) | PsExtractor.AUDIO_STREAM));
                    byteBuffer.put(i3, (byte) ((cCharAt2 & '?') | 128));
                    i2 = i3;
                } catch (IndexOutOfBoundsException e2) {
                    iPosition = i3;
                    throw new ArrayIndexOutOfBoundsException(new StringBuilder(37).append("Failed writing ").append(charSequence.charAt(i)).append(" at index ").append(Math.max(i, (iPosition - byteBuffer.position()) + 1) + byteBuffer.position()).toString());
                }
            } else if (cCharAt2 < 55296 || 57343 < cCharAt2) {
                int i4 = i2 + 1;
                byteBuffer.put(i2, (byte) ((cCharAt2 >>> '\f') | 224));
                i2 = i4 + 1;
                byteBuffer.put(i4, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                byteBuffer.put(i2, (byte) ((cCharAt2 & '?') | 128));
            } else {
                if (i + 1 != length) {
                    i++;
                    char cCharAt3 = charSequence.charAt(i);
                    if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                        int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                        int i5 = i2 + 1;
                        try {
                            byteBuffer.put(i2, (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                            int i6 = i5 + 1;
                            byteBuffer.put(i5, (byte) (((codePoint >>> 12) & 63) | 128));
                            i2 = i6 + 1;
                            byteBuffer.put(i6, (byte) (((codePoint >>> 6) & 63) | 128));
                            byteBuffer.put(i2, (byte) ((codePoint & 63) | 128));
                        } catch (IndexOutOfBoundsException e3) {
                            iPosition = i5;
                            throw new ArrayIndexOutOfBoundsException(new StringBuilder(37).append("Failed writing ").append(charSequence.charAt(i)).append(" at index ").append(Math.max(i, (iPosition - byteBuffer.position()) + 1) + byteBuffer.position()).toString());
                        }
                    }
                }
                throw new zzyn(i, length);
            }
            i++;
            i2++;
        }
        byteBuffer.position(i2);
    }
}
