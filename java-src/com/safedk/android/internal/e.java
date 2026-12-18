package com.safedk.android.internal;

import android.support.annotation.NonNull;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class e extends OutputStream {
    private static final String a = "SafeDKOutputStream";
    private String b;
    private OutputStream c;
    private String d;
    private String e = "";

    public e(String str, String str2, OutputStream outputStream) {
        this.b = str;
        this.d = str2;
        this.c = outputStream;
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        this.c.write(i);
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] b) throws IOException {
        this.c.write(b);
        a(b, -1);
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] b, int off, int len) throws IOException {
        this.c.write(b, off, len);
        a(b, len);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.c.close();
        Logger.d(a, this.e);
        CreativeInfoManager.b(this.b, this.d, this.e);
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.c.flush();
    }

    private void a(byte[] bArr, int i) {
        try {
            if (i > 0) {
                Logger.d(a, "wrote " + i + " bytes");
                this.e += new String(Arrays.copyOf(bArr, i));
            } else {
                Logger.d(a, "wrote " + bArr.length + " bytes");
                this.e += new String(bArr);
            }
        } catch (Throwable th) {
            try {
                Logger.e(a, th.getMessage());
            } catch (Throwable th2) {
            }
        }
    }
}
