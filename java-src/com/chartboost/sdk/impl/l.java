package com.chartboost.sdk.impl;

import com.chartboost.sdk.Libraries.CBLogging;
import com.chartboost.sdk.Libraries.CBUtility;
import com.chartboost.sdk.Model.CBError;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryCommonEventParams;
import com.safedk.android.internal.partials.ChartboostFilesBridge;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class l {
    private final Executor b;
    private final ah c;
    private final ai d;
    private final AtomicReference<com.chartboost.sdk.Model.e> e;
    private final com.chartboost.sdk.Libraries.i f;
    private final com.chartboost.sdk.Tracking.a g;
    private final com.chartboost.sdk.Libraries.f h;
    int a = 1;
    private k i = null;
    private final PriorityQueue<j> j = new PriorityQueue<>();

    public l(Executor executor, com.chartboost.sdk.Libraries.f fVar, ah ahVar, ai aiVar, AtomicReference<com.chartboost.sdk.Model.e> atomicReference, com.chartboost.sdk.Libraries.i iVar, com.chartboost.sdk.Tracking.a aVar) {
        this.b = executor;
        this.h = fVar;
        this.c = ahVar;
        this.d = aiVar;
        this.e = atomicReference;
        this.f = iVar;
        this.g = aVar;
    }

    public synchronized void a(int i, Map<String, com.chartboost.sdk.Model.b> map, AtomicInteger atomicInteger, h hVar) {
        long jB = this.f.b();
        AtomicInteger atomicInteger2 = new AtomicInteger();
        AtomicReference atomicReference = new AtomicReference(hVar);
        for (com.chartboost.sdk.Model.b bVar : map.values()) {
            this.j.add(new j(this.f, i, bVar.b, bVar.c, bVar.a, atomicInteger, atomicReference, jB, atomicInteger2));
        }
        if (this.a == 1 || this.a == 2) {
            d();
        }
    }

    public synchronized void a(AtomicInteger atomicInteger) {
        atomicInteger.set(-10000);
        switch (this.a) {
            case 2:
                if ((this.i.a.e == atomicInteger) && this.i.b()) {
                    this.i = null;
                    d();
                    break;
                }
            case 1:
            case 3:
            default:
                break;
        }
        throw th;
    }

    public synchronized void a() {
        switch (this.a) {
            case 1:
                CBLogging.a("Downloader", "Change state to PAUSED");
                this.a = 4;
                break;
            case 2:
                if (this.i.b()) {
                    this.j.add(this.i.a);
                    this.i = null;
                    CBLogging.a("Downloader", "Change state to PAUSED");
                    this.a = 4;
                } else {
                    CBLogging.a("Downloader", "Change state to PAUSING");
                    this.a = 3;
                }
                break;
        }
    }

    public synchronized void b() {
        switch (this.a) {
            case 3:
                CBLogging.a("Downloader", "Change state to DOWNLOADING");
                this.a = 2;
                break;
            case 4:
                CBLogging.a("Downloader", "Change state to IDLE");
                this.a = 1;
                d();
                break;
        }
    }

    synchronized void a(k kVar, CBError cBError, ag agVar) {
        switch (this.a) {
            case 2:
            case 3:
                if (kVar == this.i) {
                    j jVar = kVar.a;
                    this.i = null;
                    long millis = TimeUnit.NANOSECONDS.toMillis(kVar.g);
                    jVar.f.addAndGet((int) millis);
                    jVar.a(this.b, cBError == null);
                    long millis2 = TimeUnit.NANOSECONDS.toMillis(kVar.h);
                    long millis3 = TimeUnit.NANOSECONDS.toMillis(kVar.i);
                    if (cBError == null) {
                        this.g.a(jVar.c, millis, millis2, millis3);
                        CBLogging.a("Downloader", "Downloaded " + jVar.c);
                    } else {
                        String strB = cBError.b();
                        this.g.a(jVar.c, strB, millis, millis2, millis3);
                        CBLogging.a("Downloader", "Failed to download " + jVar.c + (agVar != null ? " Status code=" + agVar.a : "") + (strB != null ? " Error message=" + strB : ""));
                    }
                    if (this.a == 3) {
                        CBLogging.a("Downloader", "Change state to PAUSED");
                        this.a = 4;
                    } else {
                        d();
                    }
                }
                break;
        }
    }

    private void d() throws Throwable {
        j jVarPoll;
        j jVarPeek;
        if (this.i != null && (jVarPeek = this.j.peek()) != null && this.i.a.a > jVarPeek.a && this.i.b()) {
            this.j.add(this.i.a);
            this.i = null;
        }
        while (this.i == null && (jVarPoll = this.j.poll()) != null) {
            if (jVarPoll.e.get() > 0) {
                File file = new File(this.h.d().a, jVarPoll.d);
                if (!ChartboostFilesBridge.fileExists(file) && !ChartboostFilesBridge.fileMkdirs(file) && !file.isDirectory()) {
                    CBLogging.b("Downloader", "Unable to create directory " + ChartboostFilesBridge.fileGetPath(file));
                    jVarPoll.a(this.b, false);
                } else {
                    File file2 = new File(file, jVarPoll.b);
                    if (ChartboostFilesBridge.fileExists(file2)) {
                        this.h.c(file2);
                        jVarPoll.a(this.b, true);
                    } else {
                        this.i = new k(this, this.d, jVarPoll, file2);
                        this.c.a(this.i);
                        this.g.a(jVarPoll.c, jVarPoll.b);
                    }
                }
            }
        }
        if (this.i != null) {
            if (this.a != 2) {
                CBLogging.a("Downloader", "Change state to DOWNLOADING");
                this.a = 2;
                return;
            }
            return;
        }
        if (this.a != 1) {
            CBLogging.a("Downloader", "Change state to IDLE");
            this.a = 1;
        }
    }

    public synchronized void c() {
        if (this.a == 1) {
            try {
                CBLogging.a("Downloader", "########### Trimming the disk cache");
                File file = this.h.d().a;
                ArrayList arrayList = new ArrayList();
                String[] strArrFileList = ChartboostFilesBridge.fileList(file);
                if (strArrFileList != null && strArrFileList.length > 0) {
                    for (String str : strArrFileList) {
                        if (!str.equalsIgnoreCase("requests") && !str.equalsIgnoreCase("track") && !str.equalsIgnoreCase(BigQueryCommonEventParams.GroupId.Session) && !str.equalsIgnoreCase("videoCompletionEvents") && !str.contains(".")) {
                            arrayList.addAll(CBUtility.a(new File(file, str), true));
                        }
                    }
                }
                File[] fileArr = new File[arrayList.size()];
                arrayList.toArray(fileArr);
                if (fileArr.length > 1) {
                    Arrays.sort(fileArr, new Comparator<File>() { // from class: com.chartboost.sdk.impl.l.1
                        @Override // java.util.Comparator
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public int compare(File file2, File file3) {
                            return Long.valueOf(file2.lastModified()).compareTo(Long.valueOf(file3.lastModified()));
                        }
                    });
                }
                if (fileArr.length > 0) {
                    com.chartboost.sdk.Model.e eVar = this.e.get();
                    long j = eVar.u;
                    long jB = this.h.b(this.h.d().g);
                    long jA = this.f.a();
                    List<String> list = eVar.d;
                    CBLogging.a("Downloader", "Total local file count:" + fileArr.length);
                    CBLogging.a("Downloader", "Video Folder Size in bytes :" + jB);
                    CBLogging.a("Downloader", "Max Bytes allowed:" + j);
                    for (File file2 : fileArr) {
                        boolean z = TimeUnit.MILLISECONDS.toDays(jA - file2.lastModified()) >= ((long) eVar.w);
                        boolean zEndsWith = ChartboostFilesBridge.fileGetName(file2).endsWith(com.appnext.base.b.c.jh);
                        File parentFile = file2.getParentFile();
                        boolean zContains = parentFile.getAbsolutePath().contains("/videos");
                        if (ChartboostFilesBridge.fileLength(file2) == 0 || zEndsWith || z || list.contains(ChartboostFilesBridge.fileGetName(parentFile)) || ((jB > j ? 1 : (jB == j ? 0 : -1)) > 0 && zContains)) {
                            if (zContains) {
                                jB -= ChartboostFilesBridge.fileLength(file2);
                            }
                            CBLogging.a("Downloader", "Deleting file at path:" + ChartboostFilesBridge.fileGetPath(file2));
                            if (!ChartboostFilesBridge.fileDelete(file2)) {
                                CBLogging.b("Downloader", "Unable to delete " + ChartboostFilesBridge.fileGetPath(file2));
                            }
                        }
                    }
                }
                this.g.a(this.h.e());
            } catch (Exception e) {
                com.chartboost.sdk.Tracking.a.a(getClass(), "reduceCacheSize", e);
            }
        }
    }
}
