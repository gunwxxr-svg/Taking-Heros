package com.google.android.gms.internal.measurement;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
final class zzyo extends zzyl {
    zzyo() {
    }

    @Override // com.google.android.gms.internal.measurement.zzyl
    final int zzb(int i, byte[] bArr, int i2, int i3) {
        int i4;
        if ((i2 | i3 | (bArr.length - i3)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i2), Integer.valueOf(i3)));
        }
        long j = i2;
        int i5 = (int) (((long) i3) - j);
        if (i5 >= 16) {
            i4 = 0;
            long j2 = j;
            while (true) {
                if (i4 >= i5) {
                    i4 = i5;
                    break;
                }
                long j3 = 1 + j2;
                if (zzyh.zza(bArr, j2) < 0) {
                    break;
                }
                i4++;
                j2 = j3;
            }
        } else {
            i4 = 0;
        }
        long j4 = ((long) i4) + j;
        int i6 = i5 - i4;
        while (true) {
            byte bZza = 0;
            long j5 = j4;
            while (i6 > 0) {
                long j6 = 1 + j5;
                bZza = zzyh.zza(bArr, j5);
                if (bZza < 0) {
                    j5 = j6;
                    break;
                }
                i6--;
                j5 = j6;
            }
            if (i6 == 0) {
                return 0;
            }
            int i7 = i6 - 1;
            if (bZza < -32) {
                if (i7 == 0) {
                    return bZza;
                }
                i6 = i7 - 1;
                if (bZza >= -62) {
                    j4 = 1 + j5;
                    if (zzyh.zza(bArr, j5) > -65) {
                    }
                }
                return -1;
            }
            if (bZza >= -16) {
                if (i7 < 3) {
                    return zza(bArr, bZza, j5, i7);
                }
                i6 = i7 - 3;
                long j7 = 1 + j5;
                byte bZza2 = zzyh.zza(bArr, j5);
                if (bZza2 <= -65 && (((bZza << 28) + (bZza2 + 112)) >> 30) == 0) {
                    long j8 = 1 + j7;
                    if (zzyh.zza(bArr, j7) <= -65) {
                        j4 = 1 + j8;
                        if (zzyh.zza(bArr, j8) > -65) {
                        }
                    }
                }
                return -1;
            }
            if (i7 < 2) {
                return zza(bArr, bZza, j5, i7);
            }
            i6 = i7 - 2;
            long j9 = j5 + 1;
            byte bZza3 = zzyh.zza(bArr, j5);
            if (bZza3 <= -65 && ((bZza != -32 || bZza3 >= -96) && (bZza != -19 || bZza3 < -96))) {
                j4 = 1 + j9;
                if (zzyh.zza(bArr, j9) > -65) {
                }
            }
            return -1;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzyl
    final String zzh(byte[] bArr, int i, int i2) throws zzvt {
        int i3;
        if ((i | i2 | ((bArr.length - i) - i2)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
        }
        int i4 = i + i2;
        char[] cArr = new char[i2];
        int i5 = 0;
        int i6 = i;
        while (i6 < i4) {
            byte bZza = zzyh.zza(bArr, i6);
            if (!zzyk.zzd(bZza)) {
                break;
            }
            i6++;
            zzyk.zza(bZza, cArr, i5);
            i5++;
        }
        int i7 = i6;
        while (i7 < i4) {
            int i8 = i7 + 1;
            byte bZza2 = zzyh.zza(bArr, i7);
            if (zzyk.zzd(bZza2)) {
                zzyk.zza(bZza2, cArr, i5);
                i3 = i5 + 1;
                while (i8 < i4) {
                    byte bZza3 = zzyh.zza(bArr, i8);
                    if (!zzyk.zzd(bZza3)) {
                        break;
                    }
                    i8++;
                    zzyk.zza(bZza3, cArr, i3);
                    i3++;
                }
            } else if (!zzyk.zze(bZza2)) {
                if (zzyk.zzf(bZza2)) {
                    if (i8 >= i4 - 1) {
                        throw zzvt.zzwr();
                    }
                    int i9 = i8 + 1;
                    i7 = i9 + 1;
                    zzyk.zza(bZza2, zzyh.zza(bArr, i8), zzyh.zza(bArr, i9), cArr, i5);
                    i5++;
                } else {
                    if (i8 >= i4 - 2) {
                        throw zzvt.zzwr();
                    }
                    int i10 = i8 + 1;
                    int i11 = i10 + 1;
                    zzyk.zza(bZza2, zzyh.zza(bArr, i8), zzyh.zza(bArr, i10), zzyh.zza(bArr, i11), cArr, i5);
                    i3 = i5 + 1 + 1;
                    i8 = i11 + 1;
                }
            } else {
                if (i8 >= i4) {
                    throw zzvt.zzwr();
                }
                i7 = i8 + 1;
                zzyk.zza(bZza2, zzyh.zza(bArr, i8), cArr, i5);
                i5++;
            }
            i5 = i3;
            i7 = i8;
        }
        return new String(cArr, 0, i5);
    }

    @Override // com.google.android.gms.internal.measurement.zzyl
    final int zzb(CharSequence charSequence, byte[] bArr, int i, int i2) {
        long j;
        long j2 = i;
        long j3 = j2 + ((long) i2);
        int length = charSequence.length();
        if (length > i2 || bArr.length - i2 < i) {
            throw new ArrayIndexOutOfBoundsException(new StringBuilder(37).append("Failed writing ").append(charSequence.charAt(length - 1)).append(" at index ").append(i + i2).toString());
        }
        int i3 = 0;
        while (i3 < length) {
            char cCharAt = charSequence.charAt(i3);
            if (cCharAt >= 128) {
                break;
            }
            zzyh.zza(bArr, j2, (byte) cCharAt);
            i3++;
            j2 = 1 + j2;
        }
        if (i3 == length) {
            return (int) j2;
        }
        long j4 = j2;
        while (i3 < length) {
            char cCharAt2 = charSequence.charAt(i3);
            if (cCharAt2 < 128 && j4 < j3) {
                j = 1 + j4;
                zzyh.zza(bArr, j4, (byte) cCharAt2);
            } else if (cCharAt2 < 2048 && j4 <= j3 - 2) {
                long j5 = j4 + 1;
                zzyh.zza(bArr, j4, (byte) ((cCharAt2 >>> 6) | 960));
                j = 1 + j5;
                zzyh.zza(bArr, j5, (byte) ((cCharAt2 & '?') | 128));
            } else {
                if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || j4 > j3 - 3) {
                    if (j4 <= j3 - 4) {
                        if (i3 + 1 != length) {
                            i3++;
                            char cCharAt3 = charSequence.charAt(i3);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                long j6 = 1 + j4;
                                zzyh.zza(bArr, j4, (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                long j7 = 1 + j6;
                                zzyh.zza(bArr, j6, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j8 = j7 + 1;
                                zzyh.zza(bArr, j7, (byte) (((codePoint >>> 6) & 63) | 128));
                                j = 1 + j8;
                                zzyh.zza(bArr, j8, (byte) ((codePoint & 63) | 128));
                            }
                        }
                        throw new zzyn(i3 - 1, length);
                    }
                    if (55296 <= cCharAt2 && cCharAt2 <= 57343 && (i3 + 1 == length || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i3 + 1)))) {
                        throw new zzyn(i3, length);
                    }
                    throw new ArrayIndexOutOfBoundsException(new StringBuilder(46).append("Failed writing ").append(cCharAt2).append(" at index ").append(j4).toString());
                }
                long j9 = 1 + j4;
                zzyh.zza(bArr, j4, (byte) ((cCharAt2 >>> '\f') | 480));
                long j10 = 1 + j9;
                zzyh.zza(bArr, j9, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                j = 1 + j10;
                zzyh.zza(bArr, j10, (byte) ((cCharAt2 & '?') | 128));
            }
            i3++;
            j4 = j;
        }
        return (int) j4;
    }

    @Override // com.google.android.gms.internal.measurement.zzyl
    final void zzb(CharSequence charSequence, ByteBuffer byteBuffer) {
        long j;
        long jZzb = zzyh.zzb(byteBuffer);
        long jPosition = jZzb + ((long) byteBuffer.position());
        long jLimit = jZzb + ((long) byteBuffer.limit());
        int length = charSequence.length();
        if (length > jLimit - jPosition) {
            throw new ArrayIndexOutOfBoundsException(new StringBuilder(37).append("Failed writing ").append(charSequence.charAt(length - 1)).append(" at index ").append(byteBuffer.limit()).toString());
        }
        int i = 0;
        while (i < length) {
            char cCharAt = charSequence.charAt(i);
            if (cCharAt >= 128) {
                break;
            }
            zzyh.zza(jPosition, (byte) cCharAt);
            i++;
            jPosition = 1 + jPosition;
        }
        if (i == length) {
            byteBuffer.position((int) (jPosition - jZzb));
            return;
        }
        long j2 = jPosition;
        while (i < length) {
            char cCharAt2 = charSequence.charAt(i);
            if (cCharAt2 < 128 && j2 < jLimit) {
                j = 1 + j2;
                zzyh.zza(j2, (byte) cCharAt2);
            } else if (cCharAt2 < 2048 && j2 <= jLimit - 2) {
                long j3 = j2 + 1;
                zzyh.zza(j2, (byte) ((cCharAt2 >>> 6) | 960));
                j = 1 + j3;
                zzyh.zza(j3, (byte) ((cCharAt2 & '?') | 128));
            } else {
                if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || j2 > jLimit - 3) {
                    if (j2 <= jLimit - 4) {
                        if (i + 1 != length) {
                            i++;
                            char cCharAt3 = charSequence.charAt(i);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                long j4 = 1 + j2;
                                zzyh.zza(j2, (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                long j5 = 1 + j4;
                                zzyh.zza(j4, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j6 = j5 + 1;
                                zzyh.zza(j5, (byte) (((codePoint >>> 6) & 63) | 128));
                                j = 1 + j6;
                                zzyh.zza(j6, (byte) ((codePoint & 63) | 128));
                            }
                        }
                        throw new zzyn(i - 1, length);
                    }
                    if (55296 <= cCharAt2 && cCharAt2 <= 57343 && (i + 1 == length || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i + 1)))) {
                        throw new zzyn(i, length);
                    }
                    throw new ArrayIndexOutOfBoundsException(new StringBuilder(46).append("Failed writing ").append(cCharAt2).append(" at index ").append(j2).toString());
                }
                long j7 = 1 + j2;
                zzyh.zza(j2, (byte) ((cCharAt2 >>> '\f') | 480));
                long j8 = 1 + j7;
                zzyh.zza(j7, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                j = 1 + j8;
                zzyh.zza(j8, (byte) ((cCharAt2 & '?') | 128));
            }
            i++;
            j2 = j;
        }
        byteBuffer.position((int) (j2 - jZzb));
    }

    private static int zza(byte[] bArr, int i, long j, int i2) {
        switch (i2) {
            case 0:
                return zzyj.zzbw(i);
            case 1:
                return zzyj.zzq(i, zzyh.zza(bArr, j));
            case 2:
                return zzyj.zzc(i, zzyh.zza(bArr, j), zzyh.zza(bArr, 1 + j));
            default:
                throw new AssertionError();
        }
    }
}
