package com.applovin.impl.sdk;

import android.content.Context;
import android.net.Uri;
import com.applovin.sdk.AppLovinLogger;
import com.applovin.sdk.AppLovinSdk;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.safedk.android.internal.partials.AppLovinFilesBridge;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class az {
    private final AppLovinSdkImpl b;
    private final AppLovinLogger c;
    private final String a = "FileManager";
    private final Object d = new Object();

    az(AppLovinSdk appLovinSdk) {
        this.b = (AppLovinSdkImpl) appLovinSdk;
        this.c = appLovinSdk.getLogger();
    }

    private long a(long j) {
        return j / 1048576;
    }

    private void a(long j, Context context) {
        long jC = c();
        if (jC == -1) {
            this.c.d("FileManager", "Cache has no maximum size set; skipping drop...");
        } else {
            if (a(j) <= jC) {
                this.c.d("FileManager", "Cache is present but under size limit; not dropping...");
                return;
            }
            this.c.d("FileManager", "Cache has exceeded maximum size; dropping...");
            g(context);
            this.b.a().a("cache_drop_count");
        }
    }

    private boolean a() {
        return ((Boolean) this.b.get(ee.aY)).booleanValue();
    }

    private long b() {
        long jLongValue = ((Long) this.b.get(ee.aZ)).longValue();
        if (jLongValue < 0 || !a()) {
            return -1L;
        }
        return jLongValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r2v9, types: [com.applovin.sdk.AppLovinLogger] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.io.ByteArrayOutputStream] */
    private boolean b(ByteArrayOutputStream byteArrayOutputStream, File file) {
        boolean z;
        ?? e = "FileManager";
        this.c.d("FileManager", "Writing resource to filesystem: " + AppLovinFilesBridge.fileGetName(file));
        ?? r2 = 0;
        r2 = 0;
        r2 = 0;
        r2 = 0;
        r2 = 0;
        synchronized (this.d) {
            try {
                try {
                    try {
                        try {
                            e = AppLovinFilesBridge.fileOutputStreamCtor(file);
                            try {
                                byteArrayOutputStream.writeTo(e);
                                z = true;
                                if (e != 0) {
                                    try {
                                        e.close();
                                    } catch (Exception e2) {
                                        e = e2;
                                    }
                                }
                            } catch (IOException e3) {
                                e = e3;
                                r2 = this.c;
                                r2.e("FileManager", "Unable to write data to file.", e);
                                if (e != 0) {
                                    try {
                                        e.close();
                                    } catch (Exception e4) {
                                        z = false;
                                    }
                                }
                                z = false;
                            } catch (Throwable th) {
                                th = th;
                                r2 = e;
                                this.c.e("FileManager", "Unknown failure to write file.", th);
                                if (r2 != 0) {
                                    try {
                                        r2.close();
                                    } catch (Exception e5) {
                                        z = false;
                                    }
                                }
                                z = false;
                                return z;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (r2 != 0) {
                            try {
                                r2.close();
                            } catch (Exception e6) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException e7) {
                    e = e7;
                    e = 0;
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                r2 = e;
            }
        }
        return z;
    }

    private boolean b(File file) {
        boolean zFileDelete;
        this.c.d("FileManager", "Removing file " + AppLovinFilesBridge.fileGetName(file) + " from filesystem...");
        synchronized (this.d) {
            try {
                zFileDelete = AppLovinFilesBridge.fileDelete(file);
            } catch (Exception e) {
                this.c.e("FileManager", "Failed to remove file " + AppLovinFilesBridge.fileGetName(file) + " from filesystem!", e);
                zFileDelete = false;
            }
        }
        return zFileDelete;
    }

    private int c() {
        int iIntValue = ((Integer) this.b.get(ee.ba)).intValue();
        if (iIntValue < 0 || !a()) {
            return -1;
        }
        return iIntValue;
    }

    private File e(Context context) {
        return a(context) ? new File(context.getExternalFilesDir(null), CampaignEx.JSON_KEY_AD_AL) : new File(context.getCacheDir(), CampaignEx.JSON_KEY_AD_AL);
    }

    private long f(Context context) {
        long jFileLength = 0;
        long jB = b();
        boolean z = jB != -1;
        long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
        synchronized (this.d) {
            for (File file : b(context)) {
                boolean z2 = false;
                if (z && seconds - TimeUnit.MILLISECONDS.toSeconds(file.lastModified()) > jB) {
                    this.c.d("FileManager", "File " + AppLovinFilesBridge.fileGetName(file) + " has expired, removing...");
                    b(file);
                    z2 = true;
                }
                if (z2) {
                    this.b.a().a("cached_files_expired");
                } else {
                    jFileLength += AppLovinFilesBridge.fileLength(file);
                }
            }
        }
        return jFileLength;
    }

    private void g(Context context) {
        synchronized (this.d) {
            Iterator<File> it = b(context).iterator();
            while (it.hasNext()) {
                b(it.next());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v2 */
    ByteArrayOutputStream a(File file) {
        Throwable th;
        ?? r2;
        FileInputStream fileInputStreamFileInputStreamCtor;
        if (file == null) {
            return null;
        }
        String str = "FileManager";
        this.c.d("FileManager", "Reading resource from filesystem: " + AppLovinFilesBridge.fileGetName(file));
        synchronized (this.d) {
            try {
                try {
                    fileInputStreamFileInputStreamCtor = AppLovinFilesBridge.fileInputStreamCtor(file);
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int iFileInputStreamRead = AppLovinFilesBridge.fileInputStreamRead(fileInputStreamFileInputStreamCtor, bArr, 0, bArr.length);
                            if (iFileInputStreamRead < 0) {
                                break;
                            }
                            try {
                                byteArrayOutputStream.write(bArr, 0, iFileInputStreamRead);
                            } catch (Exception e) {
                                try {
                                    byteArrayOutputStream.close();
                                } catch (Exception e2) {
                                }
                                if (fileInputStreamFileInputStreamCtor != null) {
                                    try {
                                        fileInputStreamFileInputStreamCtor.close();
                                    } catch (Exception e3) {
                                    }
                                }
                                return null;
                            }
                        }
                        if (fileInputStreamFileInputStreamCtor != null) {
                            try {
                                fileInputStreamFileInputStreamCtor.close();
                            } catch (Exception e4) {
                            }
                        }
                        return byteArrayOutputStream;
                    } catch (FileNotFoundException e5) {
                        e = e5;
                        this.c.i("FileManager", "File not found. " + e);
                        if (fileInputStreamFileInputStreamCtor != null) {
                            try {
                                fileInputStreamFileInputStreamCtor.close();
                            } catch (Exception e6) {
                            }
                        }
                        return null;
                    } catch (IOException e7) {
                        e = e7;
                        this.c.d("FileManager", "Failed to read file: " + AppLovinFilesBridge.fileGetName(file) + e);
                        if (fileInputStreamFileInputStreamCtor != null) {
                            try {
                                fileInputStreamFileInputStreamCtor.close();
                            } catch (Exception e8) {
                            }
                        }
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        this.c.e("FileManager", "Unknown failure to read file.", th);
                        if (fileInputStreamFileInputStreamCtor != null) {
                            try {
                                fileInputStreamFileInputStreamCtor.close();
                            } catch (Exception e9) {
                            }
                        }
                        return null;
                    }
                } catch (FileNotFoundException e10) {
                    e = e10;
                    fileInputStreamFileInputStreamCtor = null;
                } catch (IOException e11) {
                    e = e11;
                    fileInputStreamFileInputStreamCtor = null;
                } catch (Throwable th3) {
                    th = th3;
                    r2 = 0;
                    if (r2 != 0) {
                        try {
                            r2.close();
                        } catch (Exception e12) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                r2 = str;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:136:0x016c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x0167 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x0162 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:? A[SYNTHETIC] */
    ByteArrayOutputStream a(String str, List<String> list, boolean z) throws Throwable {
        Throwable th;
        HttpURLConnection httpURLConnection;
        InputStream inputStreamUrlConnectionGetInputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        IOException e;
        if (z && !gh.a(str, list)) {
            this.c.d("FileManager", "Domain is not whitelisted, skipping precache for url: " + str);
            return null;
        }
        if (((Boolean) this.b.get(ee.bS)).booleanValue() && !str.contains("https://")) {
            this.b.getLogger().w("FileManager", "Plaintext HTTP operation requested; upgrading to HTTPS due to universal SSL setting...");
            str = str.replace("http://", "https://");
        }
        this.c.d("FileManager", "Loading " + str + "...");
        InputStream inputStream = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) AppLovinNetworkBridge.urlOpenConnection(new URL(str));
                try {
                    httpURLConnection2.setConnectTimeout(((Integer) this.b.get(ee.w)).intValue());
                    httpURLConnection2.setReadTimeout(((Integer) this.b.get(ee.y)).intValue());
                    httpURLConnection2.setDefaultUseCaches(true);
                    httpURLConnection2.setUseCaches(true);
                    httpURLConnection2.setAllowUserInteraction(false);
                    httpURLConnection2.setInstanceFollowRedirects(true);
                    int iHttpUrlConnectionGetResponseCode = AppLovinNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection2);
                    if (iHttpUrlConnectionGetResponseCode < 200 || iHttpUrlConnectionGetResponseCode >= 300) {
                        if (0 != 0) {
                            try {
                                inputStream.close();
                            } catch (Exception e2) {
                            }
                        }
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Exception e3) {
                            }
                        }
                        if (httpURLConnection2 != null) {
                            try {
                                AppLovinNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection2);
                            } catch (Exception e4) {
                            }
                        }
                        return null;
                    }
                    inputStreamUrlConnectionGetInputStream = AppLovinNetworkBridge.urlConnectionGetInputStream(httpURLConnection2);
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i = inputStreamUrlConnectionGetInputStream.read(bArr, 0, bArr.length);
                            if (i < 0) {
                                break;
                            }
                            try {
                                byteArrayOutputStream.write(bArr, 0, i);
                            } catch (Exception e5) {
                                try {
                                    byteArrayOutputStream.close();
                                } catch (Exception e6) {
                                }
                                if (inputStreamUrlConnectionGetInputStream != null) {
                                    try {
                                        inputStreamUrlConnectionGetInputStream.close();
                                    } catch (Exception e7) {
                                    }
                                }
                                if (byteArrayOutputStream != null) {
                                    try {
                                        byteArrayOutputStream.close();
                                    } catch (Exception e8) {
                                    }
                                }
                                if (httpURLConnection2 != null) {
                                    try {
                                        AppLovinNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection2);
                                    } catch (Exception e9) {
                                    }
                                }
                                return null;
                            }
                        }
                        this.c.d("FileManager", "Loaded resource at " + str);
                        if (inputStreamUrlConnectionGetInputStream != null) {
                            try {
                                inputStreamUrlConnectionGetInputStream.close();
                            } catch (Exception e10) {
                            }
                        }
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Exception e11) {
                            }
                        }
                        if (httpURLConnection2 != null) {
                            try {
                                AppLovinNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection2);
                            } catch (Exception e12) {
                            }
                        }
                        return byteArrayOutputStream;
                    } catch (IOException e13) {
                        e = e13;
                        httpURLConnection = httpURLConnection2;
                    } catch (Throwable th2) {
                        th = th2;
                        httpURLConnection = httpURLConnection2;
                        if (inputStreamUrlConnectionGetInputStream != null) {
                            try {
                                inputStreamUrlConnectionGetInputStream.close();
                            } catch (Exception e14) {
                            }
                        }
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Exception e15) {
                            }
                        }
                        if (httpURLConnection != null) {
                            throw th;
                        }
                        try {
                            AppLovinNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                            throw th;
                        } catch (Exception e16) {
                            throw th;
                        }
                    }
                } catch (IOException e17) {
                    e = e17;
                    httpURLConnection = httpURLConnection2;
                    inputStreamUrlConnectionGetInputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    httpURLConnection = httpURLConnection2;
                    inputStreamUrlConnectionGetInputStream = null;
                }
            } catch (IOException e18) {
                e = e18;
                httpURLConnection = null;
                inputStreamUrlConnectionGetInputStream = null;
            } catch (Throwable th4) {
                th = th4;
                httpURLConnection = null;
                inputStreamUrlConnectionGetInputStream = null;
            }
        } catch (IOException e19) {
            e = e19;
            httpURLConnection = null;
            inputStreamUrlConnectionGetInputStream = null;
            byteArrayOutputStream = null;
        } catch (Throwable th5) {
            th = th5;
            httpURLConnection = null;
            inputStreamUrlConnectionGetInputStream = null;
            byteArrayOutputStream = null;
        }
        try {
            this.c.e("FileManager", "Error loading " + str, e);
            if (inputStreamUrlConnectionGetInputStream != null) {
                try {
                    inputStreamUrlConnectionGetInputStream.close();
                } catch (Exception e20) {
                }
            }
            if (byteArrayOutputStream != null) {
                try {
                    byteArrayOutputStream.close();
                } catch (Exception e21) {
                }
            }
            if (httpURLConnection != null) {
                try {
                    AppLovinNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                } catch (Exception e22) {
                }
            }
            return null;
        } catch (Throwable th6) {
            th = th6;
            if (inputStreamUrlConnectionGetInputStream != null) {
                inputStreamUrlConnectionGetInputStream.close();
            }
            if (byteArrayOutputStream != null) {
                byteArrayOutputStream.close();
            }
            if (httpURLConnection != null) {
                throw th;
            }
            AppLovinNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
            throw th;
        }
    }

    File a(String str, Context context, boolean z) {
        File file;
        File file2 = null;
        if (gh.isValidString(str)) {
            this.c.d("FileManager", "Looking up cached resource: " + str);
            if (a(context) || z) {
                if (str.contains("icon")) {
                    str = str.replace("/", "_").replace(".", "_");
                }
                synchronized (this.d) {
                    File fileE = e(context);
                    file = new File(fileE, str);
                    try {
                        AppLovinFilesBridge.fileMkdirs(fileE);
                    } catch (Exception e) {
                    }
                }
                file2 = file;
            }
        } else {
            this.b.getLogger().d("FileManager", "Nothing to look up, skipping...");
        }
        return file2;
    }

    String a(Context context, String str, String str2, List<String> list, boolean z, ac acVar) throws MalformedURLException {
        return a(context, str, str2, list, z, false, acVar);
    }

    String a(Context context, String str, String str2, List<String> list, boolean z, boolean z2, ac acVar) throws MalformedURLException {
        if (!gh.isValidString(str)) {
            this.b.getLogger().d("FileManager", "Nothing to cache, skipping...");
            return null;
        }
        String lastPathSegment = Uri.parse(str).getLastPathSegment();
        String str3 = (gh.isValidString(lastPathSegment) && gh.isValidString(str2)) ? str2 + lastPathSegment : lastPathSegment;
        File fileA = a(str3, context, false);
        if (!a(fileA, str, list, z, acVar)) {
            return null;
        }
        this.c.d("FileManager", "Caching succeeded for file " + str3);
        return z2 ? Uri.fromFile(fileA).toString() : str3;
    }

    protected boolean a(Context context) {
        if (ae.a("android.permission.WRITE_EXTERNAL_STORAGE", context)) {
            return true;
        }
        if (ae.f() && !((Boolean) this.b.get(ee.cc)).booleanValue()) {
            return true;
        }
        this.b.getLogger().w("FileManager", "Application lacks required WRITE_EXTERNAL_STORAGE manifest permission.");
        return false;
    }

    boolean a(ByteArrayOutputStream byteArrayOutputStream, File file) {
        if (file == null) {
            return false;
        }
        this.c.d("FileManager", "Caching " + file.getAbsolutePath() + "...");
        if (byteArrayOutputStream == null || byteArrayOutputStream.size() <= 0) {
            this.c.w("FileManager", "No data for " + file.getAbsolutePath());
            return false;
        }
        if (b(byteArrayOutputStream, file)) {
            this.c.d("FileManager", "Caching completed for " + file);
            return true;
        }
        this.c.e("FileManager", "Unable to cache " + file.getAbsolutePath());
        return false;
    }

    boolean a(File file, String str, List<String> list, ac acVar) {
        return a(file, str, list, true, acVar);
    }

    boolean a(File file, String str, List<String> list, boolean z, ac acVar) throws Throwable {
        if (file == null || !AppLovinFilesBridge.fileExists(file) || file.isDirectory()) {
            ByteArrayOutputStream byteArrayOutputStreamA = a(str, list, z);
            if (acVar != null) {
                acVar.a(byteArrayOutputStreamA.size());
            }
            return a(byteArrayOutputStreamA, file);
        }
        this.b.getLogger().d("FileManager", "File exists for " + str);
        if (acVar != null) {
            acVar.b(AppLovinFilesBridge.fileLength(file));
        }
        return true;
    }

    public boolean a(String str, Context context) {
        boolean zB;
        synchronized (this.d) {
            zB = b(str, context, false);
        }
        return zB;
    }

    public List<File> b(Context context) {
        List<File> listAsList;
        File fileE = e(context);
        if (!fileE.isDirectory()) {
            return new ArrayList(0);
        }
        synchronized (this.d) {
            listAsList = Arrays.asList(AppLovinFilesBridge.fileListFiles(fileE));
        }
        return listAsList;
    }

    boolean b(String str, Context context, boolean z) {
        boolean z2;
        synchronized (this.d) {
            File fileA = a(str, context, z);
            z2 = (fileA == null || !AppLovinFilesBridge.fileExists(fileA) || fileA.isDirectory()) ? false : true;
        }
        return z2;
    }

    boolean c(Context context) {
        if (((Boolean) this.b.get(ee.cd)).booleanValue()) {
            try {
                a(".nomedia", context, false);
                File file = new File(e(context), ".nomedia");
                if (file != null) {
                    if (AppLovinFilesBridge.fileExists(file)) {
                        return true;
                    }
                    this.b.getLogger().d("FileManager", "Dropping .nomedia file at " + file.getAbsolutePath());
                    return AppLovinFilesBridge.fileCreateNewFile(file);
                }
            } catch (Exception e) {
                this.b.getLogger().w("FileManager", "Failed to create nomedia file", e);
            }
        }
        return false;
    }

    void d(Context context) {
        try {
            if (a()) {
                if (!this.b.e()) {
                    this.c.e("FileManager", "Cannot empty file cache after SDK has completed initialization and ad loads are in progress!");
                    return;
                }
                this.c.d("FileManager", "Compacting cache...");
                synchronized (this.d) {
                    a(f(context), context);
                }
            }
        } catch (Exception e) {
            this.c.e("FileManager", "Caught exception while compacting cache!", e);
            this.b.getSettingsManager().a((eg<?>) ee.aY, (Object) false);
            this.b.getSettingsManager().a();
        }
    }
}
