package com.chartboost.sdk.Libraries;

import android.content.Context;
import com.chartboost.sdk.impl.bh;
import com.chartboost.sdk.impl.s;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryCommonEventParams;
import com.safedk.android.internal.partials.ChartboostFilesBridge;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class f {
    public final File a;
    public final File b;
    private final AtomicReference<com.chartboost.sdk.Model.e> c;
    private final g d;
    private final AtomicReference<g> e = new AtomicReference<>();
    private s f;

    public f(s sVar, Context context, AtomicReference<com.chartboost.sdk.Model.e> atomicReference) {
        File[] fileArrFileListFiles;
        this.f = sVar;
        this.d = new g(context.getCacheDir());
        this.c = atomicReference;
        try {
            File fileB = sVar.b();
            if (fileB != null) {
                this.e.set(new g(fileB));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.b = new File(this.d.a, "track");
        this.a = new File(this.d.a, BigQueryCommonEventParams.GroupId.Session);
        g[] gVarArr = {this.d, this.e.get()};
        int length = gVarArr.length;
        for (int i = 0; i < length; i++) {
            g gVar = gVarArr[i];
            try {
                boolean z = gVar == this.d;
                if (gVar != null && (z || a())) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - TimeUnit.DAYS.toMillis(atomicReference.get().w);
                    File file = new File(gVar.a, "templates");
                    if (ChartboostFilesBridge.fileExists(file) && (fileArrFileListFiles = ChartboostFilesBridge.fileListFiles(file)) != null) {
                        for (File file2 : fileArrFileListFiles) {
                            if (file2.isDirectory()) {
                                File[] fileArrFileListFiles2 = ChartboostFilesBridge.fileListFiles(file2);
                                if (fileArrFileListFiles2 != null) {
                                    for (File file3 : fileArrFileListFiles2) {
                                        if ((z || file3.lastModified() < jCurrentTimeMillis) && !ChartboostFilesBridge.fileDelete(file3)) {
                                            CBLogging.b("FileCache", "Unable to delete " + ChartboostFilesBridge.fileGetPath(file3));
                                        }
                                    }
                                }
                                File[] fileArrFileListFiles3 = ChartboostFilesBridge.fileListFiles(file2);
                                if (fileArrFileListFiles3 != null && fileArrFileListFiles3.length == 0 && !ChartboostFilesBridge.fileDelete(file2)) {
                                    CBLogging.b("FileCache", "Unable to delete " + ChartboostFilesBridge.fileGetPath(file2));
                                }
                            }
                        }
                    }
                    File file4 = new File(gVar.a, ".adId");
                    if (ChartboostFilesBridge.fileExists(file4) && ((z || file4.lastModified() < jCurrentTimeMillis) && !ChartboostFilesBridge.fileDelete(file4))) {
                        CBLogging.b("FileCache", "Unable to delete " + ChartboostFilesBridge.fileGetPath(file4));
                    }
                }
            } catch (Exception e2) {
                CBLogging.a("FileCache", "Exception while cleaning up templates directory at " + ChartboostFilesBridge.fileGetPath(gVar.f), e2);
                e2.printStackTrace();
            }
        }
    }

    public synchronized byte[] a(File file) {
        byte[] bArrB = null;
        synchronized (this) {
            if (file != null) {
                try {
                    bArrB = bh.b(file);
                } catch (Exception e) {
                    CBLogging.a("FileCache", "Error loading cache from disk", e);
                    com.chartboost.sdk.Tracking.a.a(getClass(), "readByteArrayFromDisk", e);
                }
            }
        }
        return bArrB;
    }

    public String a(String str) {
        File file = new File(d().g, str);
        if (ChartboostFilesBridge.fileExists(file)) {
            return ChartboostFilesBridge.fileGetPath(file);
        }
        return null;
    }

    public boolean a() {
        try {
            String strC = this.f.c();
            if (strC != null && strC.equals("mounted") && !com.chartboost.sdk.i.n) {
                return true;
            }
        } catch (Exception e) {
            com.chartboost.sdk.Tracking.a.a(getClass(), "isExternalStorageAvailable", e);
        }
        CBLogging.e("FileCache", "External Storage unavailable");
        return false;
    }

    public boolean b(String str) {
        if (d().d == null || str == null) {
            return false;
        }
        return ChartboostFilesBridge.fileExists(new File(d().d, str));
    }

    public JSONArray b() {
        JSONArray jSONArray = new JSONArray();
        String[] strArrFileList = ChartboostFilesBridge.fileList(d().g);
        if (strArrFileList != null) {
            for (String str : strArrFileList) {
                if (!str.equals(".nomedia") && !str.endsWith(com.appnext.base.b.c.jh)) {
                    jSONArray.put(str);
                }
            }
        }
        return jSONArray;
    }

    public JSONObject c() {
        String[] strArrFileList;
        JSONObject jSONObject = new JSONObject();
        try {
            File file = d().a;
            for (String str : this.c.get().x) {
                if (!str.equals("templates")) {
                    File file2 = new File(file, str);
                    JSONArray jSONArray = new JSONArray();
                    if (ChartboostFilesBridge.fileExists(file2) && (strArrFileList = ChartboostFilesBridge.fileList(file2)) != null) {
                        for (String str2 : strArrFileList) {
                            if (!str2.equals(".nomedia") && !str2.endsWith(com.appnext.base.b.c.jh)) {
                                jSONArray.put(str2);
                            }
                        }
                    }
                    e.a(jSONObject, str, jSONArray);
                }
            }
        } catch (Exception e) {
            com.chartboost.sdk.Tracking.a.a(getClass(), "getWebViewCacheAssets", e);
        }
        return jSONObject;
    }

    public g d() {
        if (a()) {
            g gVar = this.e.get();
            if (gVar == null) {
                try {
                    File fileB = this.f.b();
                    if (fileB != null) {
                        this.e.compareAndSet(null, new g(fileB));
                        gVar = this.e.get();
                    }
                } catch (Exception e) {
                    com.chartboost.sdk.Tracking.a.a(getClass(), "currentLocations", e);
                }
            }
            if (gVar != null) {
                return gVar;
            }
        }
        return this.d;
    }

    public long b(File file) {
        long jB = 0;
        if (file != null) {
            try {
                if (file.isDirectory()) {
                    File[] fileArrFileListFiles = ChartboostFilesBridge.fileListFiles(file);
                    if (fileArrFileListFiles == null) {
                        return 0L;
                    }
                    for (File file2 : fileArrFileListFiles) {
                        jB += b(file2);
                    }
                    return jB;
                }
            } catch (Exception e) {
                com.chartboost.sdk.Tracking.a.a(f.class, "getFolderSize", e);
                return 0L;
            }
        }
        if (file == null) {
            return 0L;
        }
        return ChartboostFilesBridge.fileLength(file);
    }

    public JSONObject e() {
        JSONObject jSONObject = new JSONObject();
        g gVar = this.e.get();
        if (gVar != null) {
            e.a(jSONObject, ".chartboost-external-folder-size", Long.valueOf(b(gVar.a)));
        }
        e.a(jSONObject, ".chartboost-internal-folder-size", Long.valueOf(b(this.d.a)));
        File file = d().a;
        String[] strArrFileList = ChartboostFilesBridge.fileList(file);
        if (strArrFileList != null && strArrFileList.length > 0) {
            for (String str : strArrFileList) {
                File file2 = new File(file, str);
                JSONObject jSONObject2 = new JSONObject();
                e.a(jSONObject2, ChartboostFilesBridge.fileGetName(file2) + "-size", Long.valueOf(b(file2)));
                String[] strArrFileList2 = ChartboostFilesBridge.fileList(file2);
                if (strArrFileList2 != null) {
                    e.a(jSONObject2, "count", Integer.valueOf(strArrFileList2.length));
                }
                e.a(jSONObject, ChartboostFilesBridge.fileGetName(file2), jSONObject2);
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0044 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public void c(File file) throws Throwable {
        RandomAccessFile randomAccessFileRandomAccessFileCtor;
        try {
            try {
                randomAccessFileRandomAccessFileCtor = ChartboostFilesBridge.randomAccessFileCtor(file, "rw");
                try {
                    randomAccessFileRandomAccessFileCtor.seek(0L);
                    int i = randomAccessFileRandomAccessFileCtor.read();
                    randomAccessFileRandomAccessFileCtor.seek(0L);
                    randomAccessFileRandomAccessFileCtor.write(i);
                    if (randomAccessFileRandomAccessFileCtor != null) {
                        try {
                            randomAccessFileRandomAccessFileCtor.close();
                        } catch (IOException e) {
                        }
                    }
                } catch (FileNotFoundException e2) {
                    e = e2;
                    CBLogging.a("FileCache", "File not found when attempting to touch", e);
                    if (randomAccessFileRandomAccessFileCtor != null) {
                        try {
                            randomAccessFileRandomAccessFileCtor.close();
                        } catch (IOException e3) {
                        }
                    }
                } catch (IOException e4) {
                    e = e4;
                    CBLogging.a("FileCache", "IOException when attempting to touch file", e);
                    if (randomAccessFileRandomAccessFileCtor != null) {
                        try {
                            randomAccessFileRandomAccessFileCtor.close();
                        } catch (IOException e5) {
                        }
                    }
                }
            } catch (Throwable th) {
                th = th;
                if (randomAccessFileRandomAccessFileCtor != null) {
                    try {
                        randomAccessFileRandomAccessFileCtor.close();
                    } catch (IOException e6) {
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException e7) {
            e = e7;
            randomAccessFileRandomAccessFileCtor = null;
        } catch (IOException e8) {
            e = e8;
            randomAccessFileRandomAccessFileCtor = null;
        } catch (Throwable th2) {
            th = th2;
            randomAccessFileRandomAccessFileCtor = null;
            if (randomAccessFileRandomAccessFileCtor != null) {
                randomAccessFileRandomAccessFileCtor.close();
            }
            throw th;
        }
    }
}
