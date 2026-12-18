package com.facebook.ads.internal.v.b.a;

import android.util.Log;
import com.safedk.android.internal.partials.FacebookAudienceNetworkFilesBridge;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes2.dex */
abstract class e implements com.facebook.ads.internal.v.b.a.a {
    private final ExecutorService a = Executors.newSingleThreadExecutor();

    /* JADX INFO: loaded from: classes4.dex */
    private class a implements Callable<Void> {
        private final File b;

        public a(File file) {
            this.b = file;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws IOException {
            e.a(e.this, this.b);
            return null;
        }
    }

    e() {
    }

    static /* synthetic */ void a(e eVar, File file) throws IOException {
        if (FacebookAudienceNetworkFilesBridge.fileExists(file)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!FacebookAudienceNetworkFilesBridge.fileSetLastModified(file, jCurrentTimeMillis)) {
                long jFileLength = FacebookAudienceNetworkFilesBridge.fileLength(file);
                if (jFileLength != 0) {
                    RandomAccessFile randomAccessFileRandomAccessFileCtor = FacebookAudienceNetworkFilesBridge.randomAccessFileCtor(file, "rwd");
                    randomAccessFileRandomAccessFileCtor.seek(jFileLength - 1);
                    byte b = randomAccessFileRandomAccessFileCtor.readByte();
                    randomAccessFileRandomAccessFileCtor.seek(jFileLength - 1);
                    randomAccessFileRandomAccessFileCtor.write(b);
                    randomAccessFileRandomAccessFileCtor.close();
                } else if (!FacebookAudienceNetworkFilesBridge.fileDelete(file) || !FacebookAudienceNetworkFilesBridge.fileCreateNewFile(file)) {
                    throw new IOException("Error recreate zero-size file " + file);
                }
                if (file.lastModified() < jCurrentTimeMillis) {
                    throw new IOException("Error set last modified date to " + file);
                }
            }
        }
        File parentFile = file.getParentFile();
        List<File> linkedList = new LinkedList<>();
        File[] fileArrFileListFiles = FacebookAudienceNetworkFilesBridge.fileListFiles(parentFile);
        if (fileArrFileListFiles != null) {
            linkedList = Arrays.asList(fileArrFileListFiles);
            Collections.sort(linkedList, new d.a());
        }
        eVar.a(linkedList);
    }

    private void a(List<File> list) {
        long j;
        long jFileLength = 0;
        Iterator<File> it = list.iterator();
        while (true) {
            j = jFileLength;
            if (!it.hasNext()) {
                break;
            } else {
                jFileLength = FacebookAudienceNetworkFilesBridge.fileLength(it.next()) + j;
            }
        }
        int size = list.size();
        Iterator<File> it2 = list.iterator();
        while (true) {
            int i = size;
            if (!it2.hasNext()) {
                return;
            }
            File next = it2.next();
            if (!a(next, j, i)) {
                long jFileLength2 = FacebookAudienceNetworkFilesBridge.fileLength(next);
                if (FacebookAudienceNetworkFilesBridge.fileDelete(next)) {
                    i--;
                    j -= jFileLength2;
                    Log.i("ProxyCache", "Cache file " + next + " is deleted because it exceeds cache limit");
                } else {
                    Log.e("ProxyCache", "Error deleting file " + next + " for trimming cache");
                }
            }
            size = i;
        }
    }

    @Override // com.facebook.ads.internal.v.b.a.a
    public void a(File file) {
        this.a.submit(new a(file));
    }

    protected abstract boolean a(File file, long j, int i);
}
