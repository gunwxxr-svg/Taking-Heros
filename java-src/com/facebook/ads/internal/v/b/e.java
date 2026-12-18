package com.facebook.ads.internal.v.b;

import android.text.TextUtils;
import com.safedk.android.internal.partials.FacebookAudienceNetworkNetworkBridge;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
class e extends k {
    private final h a;
    private final com.facebook.ads.internal.v.b.a.b b;
    private b c;

    public e(h hVar, com.facebook.ads.internal.v.b.a.b bVar) {
        super(hVar, bVar);
        this.b = bVar;
        this.a = hVar;
    }

    private void a(OutputStream outputStream, long j) throws IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int iA = a(bArr, j, bArr.length);
            if (iA == -1) {
                outputStream.flush();
                return;
            } else {
                outputStream.write(bArr, 0, iA);
                j += (long) iA;
            }
        }
    }

    private void b(OutputStream outputStream, long j) throws l {
        try {
            h hVar = new h(this.a);
            hVar.a((int) j);
            byte[] bArr = new byte[8192];
            while (true) {
                int iA = hVar.a(bArr);
                if (iA == -1) {
                    outputStream.flush();
                    return;
                } else {
                    outputStream.write(bArr, 0, iA);
                    j += (long) iA;
                }
            }
        } finally {
            this.a.b();
        }
    }

    @Override // com.facebook.ads.internal.v.b.k
    protected void a(int i) {
        if (this.c != null) {
            this.c.a(this.b.a, this.a.a, i);
        }
    }

    public void a(b bVar) {
        this.c = bVar;
    }

    public void a(d dVar, Socket socket) throws IOException, l {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(FacebookAudienceNetworkNetworkBridge.socketGetOutputStream(socket));
        String strC = this.a.c();
        boolean z = !TextUtils.isEmpty(strC);
        int iA = this.b.d() ? this.b.a() : this.a.a();
        boolean z2 = iA >= 0;
        bufferedOutputStream.write(((dVar.c ? "HTTP/1.1 206 PARTIAL CONTENT\n" : "HTTP/1.1 200 OK\n") + "Accept-Ranges: bytes\n" + (z2 ? String.format(Locale.US, "Content-Length: %d\n", Long.valueOf(dVar.c ? ((long) iA) - dVar.b : iA)) : "") + (z2 && dVar.c ? String.format(Locale.US, "Content-Range: bytes %d-%d/%d\n", Long.valueOf(dVar.b), Integer.valueOf(iA - 1), Integer.valueOf(iA)) : "") + (z ? String.format(Locale.US, "Content-Type: %s\n", strC) : "") + "\n").getBytes("UTF-8"));
        long j = dVar.b;
        int iA2 = this.a.a();
        if (((iA2 > 0) && dVar.c && ((float) dVar.b) > (((float) iA2) * 0.2f) + ((float) this.b.a())) ? false : true) {
            a(bufferedOutputStream, j);
        } else {
            b(bufferedOutputStream, j);
        }
    }
}
