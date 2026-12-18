package org.codehaus.jackson.util;

import com.google.android.gms.games.GamesStatusCodes;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class BufferRecycler {
    public static final int DEFAULT_WRITE_CONCAT_BUFFER_LEN = 2000;
    protected final byte[][] _byteBuffers = new byte[ByteBufferType.values().length][];
    protected final char[][] _charBuffers = new char[CharBufferType.values().length][];

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class ByteBufferType {
        private static final /* synthetic */ ByteBufferType[] $VALUES = null;
        public static final ByteBufferType READ_IO_BUFFER = null;
        public static final ByteBufferType WRITE_CONCAT_BUFFER = null;
        public static final ByteBufferType WRITE_ENCODING_BUFFER = null;
        private final int size;

        static {
            Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/util/BufferRecycler$ByteBufferType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/util/BufferRecycler$ByteBufferType;-><clinit>()V");
            safedk_BufferRecycler$ByteBufferType_clinit_8f768fb6f092e20515e1369c72738bbc();
            startTimeStats.stopMeasure("Lorg/codehaus/jackson/util/BufferRecycler$ByteBufferType;-><clinit>()V");
        }

        public static ByteBufferType valueOf(String name) {
            return (ByteBufferType) Enum.valueOf(ByteBufferType.class, name);
        }

        public static ByteBufferType[] values() {
            return (ByteBufferType[]) $VALUES.clone();
        }

        static void safedk_BufferRecycler$ByteBufferType_clinit_8f768fb6f092e20515e1369c72738bbc() {
            READ_IO_BUFFER = new ByteBufferType("READ_IO_BUFFER", 0, GamesStatusCodes.STATUS_SNAPSHOT_NOT_FOUND);
            WRITE_ENCODING_BUFFER = new ByteBufferType("WRITE_ENCODING_BUFFER", 1, GamesStatusCodes.STATUS_SNAPSHOT_NOT_FOUND);
            WRITE_CONCAT_BUFFER = new ByteBufferType("WRITE_CONCAT_BUFFER", 2, 2000);
            $VALUES = new ByteBufferType[]{READ_IO_BUFFER, WRITE_ENCODING_BUFFER, WRITE_CONCAT_BUFFER};
        }

        private ByteBufferType(String str, int i, int size) {
            super(str, i);
            this.size = size;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class CharBufferType {
        private static final /* synthetic */ CharBufferType[] $VALUES = null;
        public static final CharBufferType CONCAT_BUFFER = null;
        public static final CharBufferType NAME_COPY_BUFFER = null;
        public static final CharBufferType TEXT_BUFFER = null;
        public static final CharBufferType TOKEN_BUFFER = null;
        private final int size;

        static {
            Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/util/BufferRecycler$CharBufferType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/util/BufferRecycler$CharBufferType;-><clinit>()V");
            safedk_BufferRecycler$CharBufferType_clinit_32d2c9157c2b2d00d9ca52245c6a4de0();
            startTimeStats.stopMeasure("Lorg/codehaus/jackson/util/BufferRecycler$CharBufferType;-><clinit>()V");
        }

        public static CharBufferType valueOf(String name) {
            return (CharBufferType) Enum.valueOf(CharBufferType.class, name);
        }

        public static CharBufferType[] values() {
            return (CharBufferType[]) $VALUES.clone();
        }

        static void safedk_BufferRecycler$CharBufferType_clinit_32d2c9157c2b2d00d9ca52245c6a4de0() {
            TOKEN_BUFFER = new CharBufferType("TOKEN_BUFFER", 0, 2000);
            CONCAT_BUFFER = new CharBufferType("CONCAT_BUFFER", 1, 2000);
            TEXT_BUFFER = new CharBufferType("TEXT_BUFFER", 2, 200);
            NAME_COPY_BUFFER = new CharBufferType("NAME_COPY_BUFFER", 3, 200);
            $VALUES = new CharBufferType[]{TOKEN_BUFFER, CONCAT_BUFFER, TEXT_BUFFER, NAME_COPY_BUFFER};
        }

        private CharBufferType(String str, int i, int size) {
            super(str, i);
            this.size = size;
        }
    }

    public final byte[] allocByteBuffer(ByteBufferType type) {
        int ix = type.ordinal();
        byte[] buffer = this._byteBuffers[ix];
        if (buffer == null) {
            return balloc(type.size);
        }
        this._byteBuffers[ix] = null;
        return buffer;
    }

    public final void releaseByteBuffer(ByteBufferType type, byte[] buffer) {
        this._byteBuffers[type.ordinal()] = buffer;
    }

    public final char[] allocCharBuffer(CharBufferType type) {
        return allocCharBuffer(type, 0);
    }

    public final char[] allocCharBuffer(CharBufferType type, int minSize) {
        if (type.size > minSize) {
            minSize = type.size;
        }
        int ix = type.ordinal();
        char[] buffer = this._charBuffers[ix];
        if (buffer == null || buffer.length < minSize) {
            return calloc(minSize);
        }
        this._charBuffers[ix] = null;
        return buffer;
    }

    public final void releaseCharBuffer(CharBufferType type, char[] buffer) {
        this._charBuffers[type.ordinal()] = buffer;
    }

    private final byte[] balloc(int size) {
        return new byte[size];
    }

    private final char[] calloc(int size) {
        return new char[size];
    }
}
