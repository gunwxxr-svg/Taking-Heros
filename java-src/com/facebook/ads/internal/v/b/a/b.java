package com.facebook.ads.internal.v.b.a;

import com.facebook.ads.internal.v.b.l;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.safedk.android.internal.partials.FacebookAudienceNetworkFilesBridge;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class b implements com.facebook.ads.internal.v.b.a {
    public File a;
    private final a b;
    private RandomAccessFile c;

    public b(File file, a aVar) throws l {
        try {
            if (aVar == null) {
                throw new NullPointerException();
            }
            this.b = aVar;
            File parentFile = file.getParentFile();
            if (FacebookAudienceNetworkFilesBridge.fileExists(parentFile)) {
                if (!parentFile.isDirectory()) {
                    throw new IOException("File " + parentFile + " is not directory!");
                }
            } else if (!FacebookAudienceNetworkFilesBridge.fileMkdirs(parentFile)) {
                throw new IOException(String.format(Locale.US, "Directory %s can't be created", parentFile.getAbsolutePath()));
            }
            boolean zFileExists = FacebookAudienceNetworkFilesBridge.fileExists(file);
            this.a = zFileExists ? file : new File(file.getParentFile(), FacebookAudienceNetworkFilesBridge.fileGetName(file) + ".download");
            this.c = FacebookAudienceNetworkFilesBridge.randomAccessFileCtor(this.a, zFileExists ? CampaignEx.JSON_KEY_AD_R : "rw");
        } catch (IOException e) {
            throw new l("Error using file " + file + " as disc cache", e);
        }
    }

    @Override // com.facebook.ads.internal.v.b.a
    public synchronized int a() {
        try {
        } catch (IOException e) {
            throw new l("Error reading length of file " + this.a, e);
        }
        return (int) this.c.length();
    }

    @Override // com.facebook.ads.internal.v.b.a
    public synchronized int a(byte[] bArr, long j, int i) {
        try {
            this.c.seek(j);
        } catch (IOException e) {
            throw new l(String.format(Locale.US, "Error reading %d bytes with offset %d from file[%d bytes] to buffer[%d bytes]", Integer.valueOf(i), Long.valueOf(j), Integer.valueOf(a()), Integer.valueOf(bArr.length)), e);
        }
        return this.c.read(bArr, 0, i);
    }

    @Override // com.facebook.ads.internal.v.b.a
    public synchronized void a(byte[] bArr, int i) {
        try {
            if (d()) {
                throw new l("Error append cache: cache file " + this.a + " is completed!");
            }
            this.c.seek(a());
            this.c.write(bArr, 0, i);
        } catch (IOException e) {
            throw new l(String.format(Locale.US, "Error writing %d bytes to %s from buffer with size %d", Integer.valueOf(i), this.c, Integer.valueOf(bArr.length)), e);
        }
    }

    @Override // com.facebook.ads.internal.v.b.a
    public synchronized void b() {
        try {
            this.c.close();
            this.b.a(this.a);
        } catch (IOException e) {
            throw new l("Error closing file " + this.a, e);
        }
    }

    @Override // com.facebook.ads.internal.v.b.a
    public synchronized void c() {
        if (!d()) {
            b();
            File file = new File(this.a.getParentFile(), FacebookAudienceNetworkFilesBridge.fileGetName(this.a).substring(0, FacebookAudienceNetworkFilesBridge.fileGetName(this.a).length() - ".download".length()));
            if (!FacebookAudienceNetworkFilesBridge.fileRenameTo(this.a, file)) {
                throw new l("Error renaming file " + this.a + " to " + file + " for completion!");
            }
            this.a = file;
            try {
                this.c = FacebookAudienceNetworkFilesBridge.randomAccessFileCtor(this.a, CampaignEx.JSON_KEY_AD_R);
            } catch (IOException e) {
                throw new l("Error opening " + this.a + " as disc cache", e);
            }
        }
    }

    @Override // com.facebook.ads.internal.v.b.a
    public synchronized boolean d() {
        return !FacebookAudienceNetworkFilesBridge.fileGetName(this.a).endsWith(".download");
    }
}
