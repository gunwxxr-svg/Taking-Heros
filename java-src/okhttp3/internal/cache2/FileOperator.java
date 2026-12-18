package okhttp3.internal.cache2;

import android.support.v4.media.session.PlaybackStateCompat;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.OkHttpFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import okio.Buffer;

/* JADX INFO: loaded from: classes4.dex */
final class FileOperator {
    private static final int BUFFER_SIZE = 8192;
    private final byte[] byteArray = new byte[8192];
    private final ByteBuffer byteBuffer = ByteBuffer.wrap(this.byteArray);
    private final FileChannel fileChannel;

    public static int safedk_Buffer_read_8151ce0f66be56e1462f72146ac0a124(Buffer p0, byte[] p1, int p2, int p3) {
        Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->read([BII)I");
        if (!DexBridge.isSDKEnabled("okio")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;->read([BII)I");
        int i = p0.read(p1, p2, p3);
        startTimeStats.stopMeasure("Lokio/Buffer;->read([BII)I");
        return i;
    }

    public static long safedk_Buffer_size_e353619400440f33f43bc2d37a637cb9(Buffer p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->size()J");
        if (!DexBridge.isSDKEnabled("okio")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;->size()J");
        long size = p0.size();
        startTimeStats.stopMeasure("Lokio/Buffer;->size()J");
        return size;
    }

    public static Buffer safedk_Buffer_write_7e06394944327ebf430f52e8c467c7fc(Buffer p0, byte[] p1, int p2, int p3) {
        Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->write([BII)Lokio/Buffer;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;->write([BII)Lokio/Buffer;");
        Buffer bufferWrite = p0.write(p1, p2, p3);
        startTimeStats.stopMeasure("Lokio/Buffer;->write([BII)Lokio/Buffer;");
        return bufferWrite;
    }

    public FileOperator(FileChannel fileChannel) {
        this.fileChannel = fileChannel;
    }

    public void write(long pos, Buffer source, long byteCount) throws IOException {
        if (byteCount < 0 || byteCount > safedk_Buffer_size_e353619400440f33f43bc2d37a637cb9(source)) {
            throw new IndexOutOfBoundsException();
        }
        while (byteCount > 0) {
            try {
                int toWrite = (int) Math.min(PlaybackStateCompat.ACTION_PLAY_FROM_URI, byteCount);
                safedk_Buffer_read_8151ce0f66be56e1462f72146ac0a124(source, this.byteArray, 0, toWrite);
                this.byteBuffer.limit(toWrite);
                do {
                    int bytesWritten = OkHttpFilesBridge.fileChannelWrite(this.fileChannel, this.byteBuffer, pos);
                    pos += (long) bytesWritten;
                } while (this.byteBuffer.hasRemaining());
                byteCount -= (long) toWrite;
                this.byteBuffer.clear();
            } catch (Throwable th) {
                this.byteBuffer.clear();
                throw th;
            }
        }
    }

    public void read(long pos, Buffer sink, long byteCount) throws IOException {
        if (byteCount < 0) {
            throw new IndexOutOfBoundsException();
        }
        while (byteCount > 0) {
            try {
                this.byteBuffer.limit((int) Math.min(PlaybackStateCompat.ACTION_PLAY_FROM_URI, byteCount));
                if (OkHttpFilesBridge.fileChannelRead(this.fileChannel, this.byteBuffer, pos) == -1) {
                    throw new EOFException();
                }
                int bytesRead = this.byteBuffer.position();
                safedk_Buffer_write_7e06394944327ebf430f52e8c467c7fc(sink, this.byteArray, 0, bytesRead);
                pos += (long) bytesRead;
                byteCount -= (long) bytesRead;
                this.byteBuffer.clear();
            } catch (Throwable th) {
                this.byteBuffer.clear();
                throw th;
            }
        }
    }
}
