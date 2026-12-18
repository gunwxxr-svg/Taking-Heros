package com.tapjoy.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class hx {
    static final Logger a = null;

    static {
        com.safedk.android.utils.Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hx;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hx;-><clinit>()V");
            safedk_hx_clinit_3e29c53eb019c1448d87e10f961a967c();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/hx;-><clinit>()V");
        }
    }

    static void safedk_hx_clinit_3e29c53eb019c1448d87e10f961a967c() {
        a = Logger.getLogger(hx.class.getName());
    }

    private hx() {
    }

    public static hv a(ie ieVar) {
        if (ieVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        return new hz(ieVar);
    }

    public static hu a(id idVar) {
        if (idVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        return new hy(idVar);
    }

    public static id a(final OutputStream outputStream) {
        final Cif cif = new Cif();
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        return new id() { // from class: com.tapjoy.internal.hx.1
            @Override // com.tapjoy.internal.id
            public final void a(ht htVar, long j) throws IOException {
                ig.a(htVar.b, 0L, j);
                while (j > 0) {
                    cif.a();
                    ia iaVar = htVar.a;
                    int iMin = (int) Math.min(j, iaVar.c - iaVar.b);
                    outputStream.write(iaVar.a, iaVar.b, iMin);
                    iaVar.b += iMin;
                    j -= (long) iMin;
                    htVar.b -= (long) iMin;
                    if (iaVar.b == iaVar.c) {
                        htVar.a = iaVar.a();
                        ib.a(iaVar);
                    }
                }
            }

            @Override // com.tapjoy.internal.id, java.io.Flushable
            public final void flush() throws IOException {
                outputStream.flush();
            }

            @Override // com.tapjoy.internal.id, java.io.Closeable, java.lang.AutoCloseable, com.tapjoy.internal.ie
            public final void close() throws IOException {
                outputStream.close();
            }

            public final String toString() {
                return "sink(" + outputStream + ")";
            }
        };
    }

    public static ie a(final InputStream inputStream) {
        final Cif cif = new Cif();
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        return new ie() { // from class: com.tapjoy.internal.hx.2
            @Override // com.tapjoy.internal.ie
            public final long b(ht htVar, long j) throws IOException {
                if (j < 0) {
                    throw new IllegalArgumentException("byteCount < 0: " + j);
                }
                if (j == 0) {
                    return 0L;
                }
                try {
                    cif.a();
                    ia iaVarC = htVar.c(1);
                    int i = inputStream.read(iaVarC.a, iaVarC.c, (int) Math.min(j, 8192 - iaVarC.c));
                    if (i == -1) {
                        return -1L;
                    }
                    iaVarC.c += i;
                    htVar.b += (long) i;
                    return i;
                } catch (AssertionError e) {
                    if (hx.a(e)) {
                        throw new IOException(e);
                    }
                    throw e;
                }
            }

            @Override // com.tapjoy.internal.ie, java.lang.AutoCloseable
            public final void close() throws IOException {
                inputStream.close();
            }

            public final String toString() {
                return "source(" + inputStream + ")";
            }
        };
    }

    static boolean a(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }
}
