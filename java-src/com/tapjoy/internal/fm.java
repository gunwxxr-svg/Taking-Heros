package com.tapjoy.internal;

import android.os.SystemClock;
import com.safedk.android.internal.partials.TapJoyNetworkBridge;
import java.net.DatagramPacket;
import java.net.DatagramSocket;

/* JADX INFO: loaded from: classes2.dex */
public final class fm {
    public long a;
    public long b;
    public long c;

    public final boolean a(String str, int i) throws Throwable {
        Throwable th;
        DatagramSocket datagramSocket;
        DatagramSocket datagramSocketDatagramSocketCtor;
        try {
            datagramSocketDatagramSocketCtor = TapJoyNetworkBridge.datagramSocketCtor();
            try {
                datagramSocketDatagramSocketCtor.setSoTimeout(i);
                byte[] bArr = new byte[48];
                DatagramPacket datagramPacket = new DatagramPacket(bArr, 48, TapJoyNetworkBridge.getByName(str), 123);
                bArr[0] = 27;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j = jCurrentTimeMillis / 1000;
                long j2 = jCurrentTimeMillis - (1000 * j);
                long j3 = j + 2208988800L;
                bArr[40] = (byte) (j3 >> 24);
                bArr[41] = (byte) (j3 >> 16);
                bArr[42] = (byte) (j3 >> 8);
                bArr[43] = (byte) (j3 >> 0);
                long j4 = (4294967296L * j2) / 1000;
                bArr[44] = (byte) (j4 >> 24);
                bArr[45] = (byte) (j4 >> 16);
                bArr[46] = (byte) (j4 >> 8);
                bArr[47] = (byte) (Math.random() * 255.0d);
                datagramSocketDatagramSocketCtor.send(datagramPacket);
                datagramSocketDatagramSocketCtor.receive(new DatagramPacket(bArr, 48));
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                long j5 = jCurrentTimeMillis + (jElapsedRealtime2 - jElapsedRealtime);
                long jB = b(bArr, 24);
                long jB2 = b(bArr, 32);
                long jB3 = b(bArr, 40);
                this.a = (((jB3 - j5) + (jB2 - jB)) / 2) + j5;
                this.b = jElapsedRealtime2;
                this.c = (jElapsedRealtime2 - jElapsedRealtime) - (jB3 - jB2);
                datagramSocketDatagramSocketCtor.close();
                return true;
            } catch (Exception e) {
                if (datagramSocketDatagramSocketCtor != null) {
                    datagramSocketDatagramSocketCtor.close();
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                datagramSocket = datagramSocketDatagramSocketCtor;
                if (datagramSocket == null) {
                    throw th;
                }
                datagramSocket.close();
                throw th;
            }
        } catch (Exception e2) {
            datagramSocketDatagramSocketCtor = null;
        } catch (Throwable th3) {
            th = th3;
            datagramSocket = null;
        }
    }

    private static long a(byte[] bArr, int i) {
        int i2 = bArr[i];
        int i3 = bArr[i + 1];
        int i4 = bArr[i + 2];
        int i5 = bArr[i + 3];
        if ((i2 & 128) == 128) {
            i2 = (i2 & 127) + 128;
        }
        if ((i3 & 128) == 128) {
            i3 = (i3 & 127) + 128;
        }
        if ((i4 & 128) == 128) {
            i4 = (i4 & 127) + 128;
        }
        if ((i5 & 128) == 128) {
            i5 = (i5 & 127) + 128;
        }
        return ((long) i5) + (((long) i3) << 16) + (((long) i2) << 24) + (((long) i4) << 8);
    }

    private static long b(byte[] bArr, int i) {
        return ((a(bArr, i) - 2208988800L) * 1000) + ((a(bArr, i + 4) * 1000) / 4294967296L);
    }
}
