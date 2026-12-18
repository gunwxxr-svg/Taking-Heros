package okhttp3.hyprmx.internal.publicsuffix;

import com.outfit7.talkingfriends.InterstitialTransitionScene;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.net.IDN;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.hyprmx.internal.Util;
import okio.hyprmx.BufferedSource;
import okio.hyprmx.GzipSource;
import okio.hyprmx.Okio;
import okio.hyprmx.Source;

/* JADX INFO: loaded from: classes5.dex */
public final class PublicSuffixDatabase {
    public static final String PUBLIC_SUFFIX_RESOURCE = "publicsuffixes.gz";
    private static final byte[] a = null;
    private static final String[] b = null;
    private static final String[] c = null;
    private static final PublicSuffixDatabase d = null;
    private final AtomicBoolean e = new AtomicBoolean(false);
    private final CountDownLatch f = new CountDownLatch(1);
    private byte[] g;
    private byte[] h;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/internal/publicsuffix/PublicSuffixDatabase;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/internal/publicsuffix/PublicSuffixDatabase;-><clinit>()V");
            safedk_PublicSuffixDatabase_clinit_0d50573f3174678159579137f2ea5ec7();
            startTimeStats.stopMeasure("Lokhttp3/hyprmx/internal/publicsuffix/PublicSuffixDatabase;-><clinit>()V");
        }
    }

    public static void safedk_BufferedSource_readFully_7854f42f637d0d3e340e239a9dfc3fba(BufferedSource p0, byte[] p1) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->readFully([B)V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->readFully([B)V");
            p0.readFully(p1);
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->readFully([B)V");
        }
    }

    public static int safedk_BufferedSource_readInt_371f4b97d0edfb10d4fe694d035eae8a(BufferedSource p0) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->readInt()I");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->readInt()I");
        int i = p0.readInt();
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->readInt()I");
        return i;
    }

    public static GzipSource safedk_GzipSource_init_0772496558a77031fdce21fb2e4ad530(Source p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/GzipSource;-><init>(Lokio/hyprmx/Source;)V");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/GzipSource;-><init>(Lokio/hyprmx/Source;)V");
        GzipSource gzipSource = new GzipSource(p0);
        startTimeStats.stopMeasure("Lokio/hyprmx/GzipSource;-><init>(Lokio/hyprmx/Source;)V");
        return gzipSource;
    }

    public static BufferedSource safedk_Okio_buffer_449dd847d996df27084aaefef31ab389(Source p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Okio;->buffer(Lokio/hyprmx/Source;)Lokio/hyprmx/BufferedSource;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Okio;->buffer(Lokio/hyprmx/Source;)Lokio/hyprmx/BufferedSource;");
        BufferedSource bufferedSourceBuffer = Okio.buffer(p0);
        startTimeStats.stopMeasure("Lokio/hyprmx/Okio;->buffer(Lokio/hyprmx/Source;)Lokio/hyprmx/BufferedSource;");
        return bufferedSourceBuffer;
    }

    public static Source safedk_Okio_source_b298ade235c89544ef244dd9b735e15a(InputStream p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Okio;->source(Ljava/io/InputStream;)Lokio/hyprmx/Source;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Okio;->source(Ljava/io/InputStream;)Lokio/hyprmx/Source;");
        Source source = Okio.source(p0);
        startTimeStats.stopMeasure("Lokio/hyprmx/Okio;->source(Ljava/io/InputStream;)Lokio/hyprmx/Source;");
        return source;
    }

    static void safedk_PublicSuffixDatabase_clinit_0d50573f3174678159579137f2ea5ec7() {
        a = new byte[]{42};
        b = new String[0];
        c = new String[]{InterstitialTransitionScene.SCENE_WILDCARD};
        d = new PublicSuffixDatabase();
    }

    public static PublicSuffixDatabase get() {
        return d;
    }

    public final String getEffectiveTldPlusOne(String domain) {
        int length;
        if (domain == null) {
            throw new NullPointerException("domain == null");
        }
        String[] strArrSplit = IDN.toUnicode(domain).split("\\.");
        String[] strArrA = a(strArrSplit);
        if (strArrSplit.length == strArrA.length && strArrA[0].charAt(0) != '!') {
            return null;
        }
        if (strArrA[0].charAt(0) == '!') {
            length = strArrSplit.length - strArrA.length;
        } else {
            length = strArrSplit.length - (strArrA.length + 1);
        }
        StringBuilder sb = new StringBuilder();
        String[] strArrSplit2 = domain.split("\\.");
        while (length < strArrSplit2.length) {
            sb.append(strArrSplit2[length]).append('.');
            length++;
        }
        sb.deleteCharAt(sb.length() - 1);
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0014, code lost:
    
        r0 = okhttp3.hyprmx.internal.publicsuffix.PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String[] a(java.lang.String[] r9) {
        /*
            Method dump skipped, instruction units count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.hyprmx.internal.publicsuffix.PublicSuffixDatabase.a(java.lang.String[]):java.lang.String[]");
    }

    private static String a(byte[] bArr, byte[][] bArr2, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int length = bArr.length;
        int i6 = 0;
        while (i6 < length) {
            int i7 = (i6 + length) / 2;
            while (i7 >= 0 && bArr[i7] != 10) {
                i7--;
            }
            int i8 = i7 + 1;
            int i9 = 1;
            while (bArr[i8 + i9] != 10) {
                i9++;
            }
            int i10 = (i8 + i9) - i8;
            int i11 = 0;
            int i12 = 0;
            boolean z = false;
            int i13 = i;
            while (true) {
                if (z) {
                    i2 = 46;
                    z = false;
                } else {
                    i2 = bArr2[i13][i11] & 255;
                }
                i3 = i2 - (bArr[i8 + i12] & 255);
                if (i3 != 0) {
                    i4 = i12;
                    i5 = i11;
                    break;
                }
                i12++;
                i5 = i11 + 1;
                if (i12 != i10) {
                    if (bArr2[i13].length == i5) {
                        if (i13 != bArr2.length - 1) {
                            i13++;
                            i5 = -1;
                            z = true;
                        }
                    }
                    i11 = i5;
                }
                i4 = i12;
                break;
            }
            if (i3 < 0) {
                length = i8 - 1;
            } else if (i3 > 0) {
                i6 = i9 + i8 + 1;
            } else {
                int i14 = i10 - i4;
                int length2 = bArr2[i13].length - i5;
                for (int i15 = i13 + 1; i15 < bArr2.length; i15++) {
                    length2 += bArr2[i15].length;
                }
                if (length2 < i14) {
                    length = i8 - 1;
                } else if (length2 > i14) {
                    i6 = i9 + i8 + 1;
                } else {
                    return new String(bArr, i8, i10, Util.UTF_8);
                }
            }
        }
        return null;
    }
}
