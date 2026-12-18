package com.mintegral.msdk.base.common.net;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import mf.org.apache.xml.serialize.LineSeparator;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.message.BasicHeader;

/* JADX INFO: compiled from: CommonHttpMultipartEntity.java */
/* JADX INFO: loaded from: classes2.dex */
final class e implements HttpEntity {
    private static final byte[] a = null;
    private static final byte[] b = null;
    private g h;
    private int i;
    private int j;
    private ByteArrayOutputStream f = new ByteArrayOutputStream();
    private List<a> g = new ArrayList();
    private String c = UUID.randomUUID().toString();
    private byte[] d = ("--" + this.c + LineSeparator.Windows).getBytes();
    private byte[] e = ("--" + this.c + "--\r\n").getBytes();

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/common/net/e;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/net/e;-><clinit>()V");
            safedk_e_clinit_9c1dfec8431a89c0856ee75a4d5b6005();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/net/e;-><clinit>()V");
        }
    }

    static void safedk_e_clinit_9c1dfec8431a89c0856ee75a4d5b6005() {
        a = LineSeparator.Windows.getBytes();
        b = "Content-Transfer-Encoding: 8bit\r\n".getBytes();
    }

    e(g gVar) {
        this.h = gVar;
    }

    final void a(String str, String str2) {
        try {
            this.f.write(this.d);
            this.f.write(("Content-Disposition: form-data; name=\"" + str + "\"\r\n").getBytes());
            this.f.write(b("text/plain; charset=UTF-8"));
            this.f.write(a);
            this.f.write(str2.getBytes());
            this.f.write(a);
        } catch (IOException e) {
            com.mintegral.msdk.base.utils.h.c("HttpMultipartEntity", "addParam to RequestParamBufferStream exception", e);
        }
    }

    final void a(String str, File file, String str2, String str3) {
        this.g.add(new a(str, file, str2, str3));
    }

    final void a(String str, String str2, InputStream inputStream, String str3) throws IOException {
        this.f.write(this.d);
        this.f.write(c(str, str2));
        this.f.write(b(str3));
        this.f.write(b);
        this.f.write(a);
        byte[] bArr = new byte[4096];
        while (true) {
            int i = inputStream.read(bArr);
            if (i != -1) {
                this.f.write(bArr, 0, i);
            } else {
                this.f.write(a);
                this.f.flush();
                try {
                    inputStream.close();
                    return;
                } catch (IOException e) {
                    com.mintegral.msdk.base.utils.h.c("HttpMultipartEntity", "Cannot close input stream", e);
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] b(String str) {
        return ("Content-Type: " + str + LineSeparator.Windows).getBytes();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] c(String str, String str2) {
        return ("Content-Disposition: form-data; name=\"" + str + "\"; filename=\"" + str2 + "\"\r\n").getBytes();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        this.i += i;
        if (this.h != null) {
            this.h.a(this.i, this.j);
        }
    }

    @Override // org.apache.http.HttpEntity
    public final long getContentLength() {
        long size = this.f.size();
        Iterator<a> it = this.g.iterator();
        while (true) {
            long j = size;
            if (it.hasNext()) {
                long jA = it.next().a();
                if (jA < 0) {
                    com.mintegral.msdk.base.utils.h.d("HttpMultipartEntity", "get FileParam length failed.");
                    return -1L;
                }
                size = jA + j;
            } else {
                return ((long) this.e.length) + j;
            }
        }
    }

    @Override // org.apache.http.HttpEntity
    public final Header getContentType() {
        return new BasicHeader("Content-Type", "multipart/form-data; boundary=" + this.c);
    }

    @Override // org.apache.http.HttpEntity
    public final void writeTo(OutputStream outputStream) throws Throwable {
        this.i = 0;
        this.j = (int) getContentLength();
        this.f.writeTo(outputStream);
        a(this.f.size());
        Iterator<a> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().a(outputStream);
        }
        outputStream.write(this.e);
        a(this.e.length);
    }

    @Override // org.apache.http.HttpEntity
    public final boolean isChunked() {
        return false;
    }

    @Override // org.apache.http.HttpEntity
    public final boolean isRepeatable() {
        return true;
    }

    @Override // org.apache.http.HttpEntity
    public final boolean isStreaming() {
        return false;
    }

    @Override // org.apache.http.HttpEntity
    public final Header getContentEncoding() {
        return null;
    }

    @Override // org.apache.http.HttpEntity
    public final void consumeContent() throws IOException {
    }

    @Override // org.apache.http.HttpEntity
    public final InputStream getContent() throws IOException {
        return new ByteArrayInputStream(toString().getBytes());
    }

    /* JADX INFO: compiled from: CommonHttpMultipartEntity.java */
    /* JADX INFO: loaded from: classes4.dex */
    private class a {
        private byte[] b;
        private File c;

        public a(String str, File file, String str2, String str3) {
            this.b = a(str, str2, str3);
            this.c = file;
        }

        private byte[] a(String str, String str2, String str3) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(e.this.d);
                byteArrayOutputStream.write(e.c(str, str2));
                byteArrayOutputStream.write(e.b(str3));
                byteArrayOutputStream.write(e.b);
                byteArrayOutputStream.write(e.a);
            } catch (IOException e) {
                com.mintegral.msdk.base.utils.h.c("HttpMultipartEntity", "FileParam createHeader to RequestParamBufferStream exception", e);
            }
            return byteArrayOutputStream.toByteArray();
        }

        public final long a() {
            return MintegralFilesBridge.fileLength(this.c) + ((long) e.a.length) + ((long) this.b.length);
        }

        /* JADX WARN: Code duplicated, block: B:33:0x0061 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v4, types: [java.io.FileInputStream] */
        public final void a(OutputStream outputStream) throws Throwable {
            FileInputStream fileInputStreamFileInputStreamCtor;
            outputStream.write(this.b);
            e eVar = e.this;
            ?? length = this.b.length;
            eVar.a((int) length);
            try {
                try {
                    fileInputStreamFileInputStreamCtor = MintegralFilesBridge.fileInputStreamCtor(this.c);
                    try {
                        byte[] bArr = new byte[4096];
                        while (true) {
                            int iFileInputStreamRead = MintegralFilesBridge.fileInputStreamRead(fileInputStreamFileInputStreamCtor, bArr);
                            if (iFileInputStreamRead == -1) {
                                outputStream.write(e.a);
                                e.this.a(e.a.length);
                                outputStream.flush();
                                try {
                                    fileInputStreamFileInputStreamCtor.close();
                                    return;
                                } catch (IOException e) {
                                    com.mintegral.msdk.base.utils.h.c("HttpMultipartEntity", "Cannot close input stream", e);
                                    return;
                                }
                            }
                            outputStream.write(bArr, 0, iFileInputStreamRead);
                            e.this.a(iFileInputStreamRead);
                        }
                    } catch (Throwable th) {
                        th = th;
                        th.printStackTrace();
                        if (fileInputStreamFileInputStreamCtor != null) {
                            try {
                                fileInputStreamFileInputStreamCtor.close();
                            } catch (IOException e2) {
                                com.mintegral.msdk.base.utils.h.c("HttpMultipartEntity", "Cannot close input stream", e2);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (length != 0) {
                        try {
                            length.close();
                        } catch (IOException e3) {
                            com.mintegral.msdk.base.utils.h.c("HttpMultipartEntity", "Cannot close input stream", e3);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                length = 0;
                if (length != 0) {
                    length.close();
                }
                throw th;
            }
        }
    }
}
