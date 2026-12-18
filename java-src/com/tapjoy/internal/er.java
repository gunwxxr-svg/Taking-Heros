package com.tapjoy.internal;

import android.util.Base64;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.UUID;
import java.util.zip.CRC32;

/* JADX INFO: loaded from: classes2.dex */
public final class er {
    public final a a;
    public final String b;
    public final String c;
    public final String d;
    private final String e;
    private final int f;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class a {
        public static final a RPC_ANALYTICS = null;
        public static final a SDK_ANDROID = null;
        private static final /* synthetic */ a[] b = null;
        public byte a;

        static {
            Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/er$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/er$a;-><clinit>()V");
            safedk_er$a_clinit_5929f6694af880735b58631a359b2c79();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/er$a;-><clinit>()V");
        }

        public static a valueOf(String name) {
            return (a) Enum.valueOf(a.class, name);
        }

        public static a[] values() {
            return (a[]) b.clone();
        }

        static void safedk_er$a_clinit_5929f6694af880735b58631a359b2c79() {
            SDK_ANDROID = new a("SDK_ANDROID", 0, (byte) 2);
            RPC_ANALYTICS = new a("RPC_ANALYTICS", 1, (byte) 49);
            b = new a[]{SDK_ANDROID, RPC_ANALYTICS};
        }

        private a(String str, int i, byte b2) {
            super(str, i);
            this.a = b2;
        }

        public static a a(byte b2) {
            for (a aVar : values()) {
                if (aVar.a == b2) {
                    return aVar;
                }
            }
            return null;
        }
    }

    public er(String str) {
        int length = str.length();
        if (!str.matches("[A-Za-z0-9\\-_]*") || length < 60 || (length & 3) != 0) {
            throw new IllegalArgumentException("The given API key was malformed.");
        }
        try {
            byte[] bArrDecode = Base64.decode(str, 8);
            int length2 = bArrDecode.length;
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrDecode);
            byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
            int length3 = bArrDecode.length - 4;
            int i = byteBufferWrap.getInt(length3);
            CRC32 crc32 = new CRC32();
            crc32.update(bArrDecode, 0, length3);
            if (i != ((int) crc32.getValue())) {
                throw new IllegalArgumentException("The given API key was invalid.");
            }
            this.e = str;
            this.b = new UUID(byteBufferWrap.getLong(0), byteBufferWrap.getLong(8)).toString();
            this.f = byteBufferWrap.get(16);
            this.a = a.a(byteBufferWrap.get(17));
            this.c = str.substring(24, 44);
            if (this.f == 1) {
                this.d = null;
                return;
            }
            if (this.f == 2 && this.a == a.SDK_ANDROID) {
                if (length2 < 57) {
                    throw new IllegalArgumentException("The given API key was invalid.");
                }
                byte[] bArr = new byte[12];
                System.arraycopy(bArrDecode, 33, bArr, 0, 12);
                this.d = new String(ih.a(bArr));
                return;
            }
            throw new IllegalArgumentException("The given API key was not supported.");
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("The given API key was malformed.", e);
        }
    }

    public final boolean equals(Object o) {
        if (o instanceof er) {
            return this.e.equals(((er) o).e);
        }
        return false;
    }

    public final String toString() {
        return this.e;
    }
}
