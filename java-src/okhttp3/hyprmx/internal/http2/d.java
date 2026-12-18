package okhttp3.hyprmx.internal.http2;

import android.support.v4.view.PointerIconCompat;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import okio.hyprmx.BufferedSink;
import okio.hyprmx.ByteString;

/* JADX INFO: loaded from: classes3.dex */
final class d {
    private static final int[] b = null;
    private static final byte[] c = null;
    private static final d d = null;
    final a a = new a();

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/internal/http2/d;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/internal/http2/d;-><clinit>()V");
            safedk_d_clinit_e42090d6b1ad16cab44809f17937edf2();
            startTimeStats.stopMeasure("Lokhttp3/hyprmx/internal/http2/d;-><clinit>()V");
        }
    }

    public static BufferedSink safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(BufferedSink p0, int p1) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->writeByte(I)Lokio/hyprmx/BufferedSink;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->writeByte(I)Lokio/hyprmx/BufferedSink;");
        BufferedSink bufferedSinkWriteByte = p0.writeByte(p1);
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->writeByte(I)Lokio/hyprmx/BufferedSink;");
        return bufferedSinkWriteByte;
    }

    public static byte safedk_ByteString_getByte_0d1b7538478f790ed72a7da96c5c81eb(ByteString p0, int p1) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->getByte(I)B");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (byte) 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->getByte(I)B");
        byte b2 = p0.getByte(p1);
        startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->getByte(I)B");
        return b2;
    }

    public static int safedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3(ByteString p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->size()I");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->size()I");
        int size = p0.size();
        startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->size()I");
        return size;
    }

    static void safedk_d_clinit_e42090d6b1ad16cab44809f17937edf2() {
        b = new int[]{8184, 8388568, 268435426, 268435427, 268435428, 268435429, 268435430, 268435431, 268435432, 16777194, 1073741820, 268435433, 268435434, 1073741821, 268435435, 268435436, 268435437, 268435438, 268435439, 268435440, 268435441, 268435442, 1073741822, 268435443, 268435444, 268435445, 268435446, 268435447, 268435448, 268435449, 268435450, 268435451, 20, PointerIconCompat.TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW, PointerIconCompat.TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW, 4090, 8185, 21, 248, 2042, PointerIconCompat.TYPE_ZOOM_IN, PointerIconCompat.TYPE_ZOOM_OUT, 249, 2043, 250, 22, 23, 24, 0, 1, 2, 25, 26, 27, 28, 29, 30, 31, 92, 251, 32764, 32, 4091, PointerIconCompat.TYPE_GRAB, 8186, 33, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 252, 115, 253, 8187, 524272, 8188, 16380, 34, 32765, 3, 35, 4, 36, 5, 37, 38, 39, 6, 116, 117, 40, 41, 42, 7, 43, 118, 44, 8, 9, 45, 119, 120, 121, 122, 123, 32766, 2044, 16381, 8189, 268435452, 1048550, 4194258, 1048551, 1048552, 4194259, 4194260, 4194261, 8388569, 4194262, 8388570, 8388571, 8388572, 8388573, 8388574, 16777195, 8388575, 16777196, 16777197, 4194263, 8388576, 16777198, 8388577, 8388578, 8388579, 8388580, 2097116, 4194264, 8388581, 4194265, 8388582, 8388583, 16777199, 4194266, 2097117, 1048553, 4194267, 4194268, 8388584, 8388585, 2097118, 8388586, 4194269, 4194270, 16777200, 2097119, 4194271, 8388587, 8388588, 2097120, 2097121, 4194272, 2097122, 8388589, 4194273, 8388590, 8388591, 1048554, 4194274, 4194275, 4194276, 8388592, 4194277, 4194278, 8388593, 67108832, 67108833, 1048555, 524273, 4194279, 8388594, 4194280, 33554412, 67108834, 67108835, 67108836, 134217694, 134217695, 67108837, 16777201, 33554413, 524274, 2097123, 67108838, 134217696, 134217697, 67108839, 134217698, 16777202, 2097124, 2097125, 67108840, 67108841, 268435453, 134217699, 134217700, 134217701, 1048556, 16777203, 1048557, 2097126, 4194281, 2097127, 2097128, 8388595, 4194282, 4194283, 33554414, 33554415, 16777204, 16777205, 67108842, 8388596, 67108843, 134217702, 67108844, 67108845, 134217703, 134217704, 134217705, 134217706, 134217707, 268435454, 134217708, 134217709, 134217710, 134217711, 134217712, 67108846};
        c = new byte[]{13, 23, 28, 28, 28, 28, 28, 28, 28, 24, 30, 28, 28, 30, 28, 28, 28, 28, 28, 28, 28, 28, 30, 28, 28, 28, 28, 28, 28, 28, 28, 28, 6, 10, 10, 12, 13, 6, 8, 11, 10, 10, 8, 11, 8, 6, 6, 6, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 8, 15, 6, 12, 10, 13, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 7, 8, 13, 19, 13, 14, 6, 15, 5, 6, 5, 6, 5, 6, 6, 6, 5, 7, 7, 6, 6, 6, 5, 6, 7, 6, 5, 5, 6, 7, 7, 7, 7, 7, 15, 11, 14, 13, 28, 20, 22, 20, 20, 22, 22, 22, 23, 22, 23, 23, 23, 23, 23, 24, 23, 24, 24, 22, 23, 24, 23, 23, 23, 23, 21, 22, 23, 22, 23, 23, 24, 22, 21, 20, 22, 22, 23, 23, 21, 23, 22, 22, 24, 21, 22, 23, 23, 21, 21, 22, 21, 23, 22, 23, 23, 20, 22, 22, 22, 23, 22, 22, 23, 26, 26, 20, 19, 22, 23, 22, 25, 26, 26, 26, 27, 27, 26, 24, 25, 19, 21, 26, 27, 27, 26, 27, 24, 21, 21, 26, 26, 28, 27, 27, 27, 20, 24, 20, 21, 22, 21, 21, 23, 22, 22, 25, 25, 24, 24, 26, 23, 26, 27, 26, 26, 27, 27, 27, 27, 27, 28, 27, 27, 27, 27, 27, 26};
        d = new d();
    }

    public static d a() {
        return d;
    }

    private d() {
        b();
    }

    static void a(ByteString byteString, BufferedSink bufferedSink) throws IOException {
        int i;
        int i2 = 0;
        long j = 0;
        int i3 = 0;
        while (true) {
            i = i2;
            if (i3 >= safedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3(byteString)) {
                break;
            }
            int iSafedk_ByteString_getByte_0d1b7538478f790ed72a7da96c5c81eb = safedk_ByteString_getByte_0d1b7538478f790ed72a7da96c5c81eb(byteString, i3) & 255;
            int i4 = b[iSafedk_ByteString_getByte_0d1b7538478f790ed72a7da96c5c81eb];
            byte b2 = c[iSafedk_ByteString_getByte_0d1b7538478f790ed72a7da96c5c81eb];
            j = (j << b2) | ((long) i4);
            i2 = b2 + i;
            while (i2 >= 8) {
                i2 -= 8;
                safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(bufferedSink, (int) (j >> i2));
            }
            i3++;
        }
        if (i > 0) {
            safedk_BufferedSink_writeByte_728ef06fb5f8ee27ad6a873dbba2af7a(bufferedSink, (int) ((j << (8 - i)) | ((long) (255 >>> i))));
        }
    }

    static int a(ByteString byteString) {
        long j = 0;
        for (int i = 0; i < safedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3(byteString); i++) {
            j += (long) c[safedk_ByteString_getByte_0d1b7538478f790ed72a7da96c5c81eb(byteString, i) & 255];
        }
        return (int) ((7 + j) >> 3);
    }

    private void b() {
        a aVar;
        for (int i = 0; i < c.length; i++) {
            int i2 = b[i];
            byte b2 = c[i];
            a aVar2 = new a(i, b2);
            a aVar3 = this.a;
            while (true) {
                aVar = aVar3;
                if (b2 > 8) {
                    b2 = (byte) (b2 - 8);
                    int i3 = (i2 >>> b2) & 255;
                    if (aVar.a == null) {
                        throw new IllegalStateException("invalid dictionary: prefix not unique");
                    }
                    if (aVar.a[i3] == null) {
                        aVar.a[i3] = new a();
                    }
                    aVar3 = aVar.a[i3];
                }
            }
            int i4 = 8 - b2;
            int i5 = (i2 << i4) & 255;
            int i6 = 1 << i4;
            for (int i7 = i5; i7 < i5 + i6; i7++) {
                aVar.a[i7] = aVar2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes.dex */
    static final class a {
        final a[] a;
        final int b;
        final int c;

        a() {
            this.a = new a[256];
            this.b = 0;
            this.c = 0;
        }

        a(int i, int i2) {
            this.a = null;
            this.b = i;
            int i3 = i2 & 7;
            this.c = i3 == 0 ? 8 : i3;
        }
    }
}
