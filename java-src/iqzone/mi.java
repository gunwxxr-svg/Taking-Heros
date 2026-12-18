package iqzone;

import com.ironsource.mediationsdk.server.HttpFunctions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneFilesBridge;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: FilePersistedMaxSizeStreamCache.java */
/* JADX INFO: loaded from: classes4.dex */
public class mi implements mb<String, InputStream> {
    private static final Logger a = null;
    private final long b;
    private final mb<String, InputStream> c;
    private final mb<String, Serializable> d;
    private mz<Long> e = new na();
    private File f;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/mi;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/mi;-><clinit>()V");
            safedk_mi_clinit_4d20abd8e97bd6b1907d43a2016d3240();
            startTimeStats.stopMeasure("Liqzone/mi;-><clinit>()V");
        }
    }

    static void safedk_mi_clinit_4d20abd8e97bd6b1907d43a2016d3240() {
        a = LoggerFactory.getLogger(mh.class);
    }

    public mi(File rootFolder, mb<String, InputStream> internal, long maxSize) {
        this.b = maxSize;
        this.c = internal;
        File persistRoot = new File(rootFolder, "sizePersisted");
        IQzoneFilesBridge.fileMkdirs(persistRoot);
        if (!persistRoot.isDirectory()) {
            throw new IllegalArgumentException("persist root must be a folder");
        }
        File dataFolder = new File(persistRoot, "data");
        File tempFolder = new File(persistRoot, "temp");
        this.f = new File(persistRoot, "temp2");
        IQzoneFilesBridge.fileMkdirs(dataFolder);
        IQzoneFilesBridge.fileMkdirs(tempFolder);
        IQzoneFilesBridge.fileMkdirs(this.f);
        if (!dataFolder.isDirectory()) {
            throw new IllegalArgumentException("Data folder must be a folder");
        }
        if (!tempFolder.isDirectory()) {
            throw new IllegalArgumentException("Temp folder must be folder");
        }
        if (!this.f.isDirectory()) {
            throw new IllegalArgumentException("Temp folder must be folder");
        }
        mf diskCache = new mf(dataFolder, tempFolder);
        mb<String, Serializable> cache = new mp<>(new mp(diskCache, new lz(new lx())), new ma());
        this.d = cache;
        try {
            if (!this.d.b("currentSize")) {
                this.d.a("currentSize", 0);
            }
        } catch (lp e) {
            throw new RuntimeException("could not initialize");
        }
    }

    @Override // iqzone.mt
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean b(String key) throws lp {
        return this.c.b(key);
    }

    @Override // iqzone.mt
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InputStream a(String key) throws lp {
        return this.c.a(key);
    }

    @Override // iqzone.mb
    public void a() throws lp {
        this.d.a();
        this.c.a();
        this.d.a("currentSize", 0);
    }

    @Override // iqzone.mb
    public void c(String key) throws lp {
        InputStream removing = this.c.a(key);
        if (removing != null) {
            File tempFile = new File(this.f, "temp-" + this.e.b() + com.appnext.base.b.c.jh);
            try {
                int removingSize = a(removing, tempFile);
                IQzoneFilesBridge.fileDelete(tempFile);
                int currentSize = ((Integer) this.d.a("currentSize")).intValue();
                this.d.a("currentSize", Integer.valueOf(currentSize - removingSize));
                this.c.c(key);
            } catch (Throwable th) {
                IQzoneFilesBridge.fileDelete(tempFile);
                throw th;
            }
        }
    }

    @Override // iqzone.mb
    public void a(String key, InputStream value) throws lp {
        if (b(key)) {
            c(key);
        }
        if (value != null) {
            File tempFile = new File(this.f, "temp-" + this.e.b() + com.appnext.base.b.c.jh);
            try {
                try {
                    int sizeOfAdding = a(value, tempFile);
                    try {
                        value.close();
                        int currentSize = ((Integer) this.d.a("currentSize")).intValue();
                        this.d.a("currentSize", Integer.valueOf(currentSize + sizeOfAdding));
                        try {
                            this.c.a(key, IQzoneFilesBridge.fileInputStreamCtor(tempFile));
                            IQzoneFilesBridge.fileDelete(tempFile);
                            a topKey = (a) this.d.a("topKey");
                            if (topKey == null) {
                                a myLinkedData = new a(key, null, null);
                                this.d.a("bottomKey", myLinkedData);
                                this.d.a("topKey", myLinkedData);
                            } else {
                                a myLinkedData2 = new a(key, topKey.a(), null);
                                a keyAfterMine = new a(topKey.a(), topKey.b(), myLinkedData2.a());
                                this.d.a("linked:" + keyAfterMine.a(), keyAfterMine);
                                this.d.a("topKey", myLinkedData2);
                                a bottom = (a) this.d.a("bottomKey");
                                if (bottom.c() == null) {
                                    a newBottom = new a(bottom.a(), null, key);
                                    this.d.a("bottomKey", newBottom);
                                }
                            }
                            int currentSize2 = ((Integer) this.d.a("currentSize")).intValue();
                            while (currentSize2 > this.b) {
                                a bottom2 = (a) this.d.a("bottomKey");
                                if (bottom2 == null) {
                                    throw new RuntimeException("Size too big but there is nothing in it?");
                                }
                                a afterBottom = (a) this.d.a("linked:" + bottom2.c());
                                InputStream valueRemoving = this.c.a(bottom2.a());
                                if (valueRemoving != null) {
                                    File tempFile2 = new File(this.f, "temp-" + this.e.b() + com.appnext.base.b.c.jh);
                                    try {
                                        int size = a(valueRemoving, tempFile2);
                                        try {
                                            valueRemoving.close();
                                            IQzoneFilesBridge.fileDelete(tempFile2);
                                            currentSize2 -= size;
                                            if (currentSize2 < 0) {
                                                currentSize2 = 0;
                                            }
                                            this.d.a("currentSize", Integer.valueOf(currentSize2));
                                            this.c.c(bottom2.a());
                                        } catch (IOException e) {
                                            a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e);
                                            throw new lp("ERROR");
                                        }
                                    } catch (Throwable th) {
                                        try {
                                            valueRemoving.close();
                                            IQzoneFilesBridge.fileDelete(tempFile2);
                                            throw th;
                                        } catch (IOException e2) {
                                            a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e2);
                                            throw new lp("ERROR");
                                        }
                                    }
                                }
                                if (afterBottom != null) {
                                    a newBottom2 = new a(afterBottom.a(), null, afterBottom.c());
                                    this.d.c("linked:" + bottom2.c());
                                    this.d.a("bottomKey", newBottom2);
                                } else if (valueRemoving == null) {
                                    throw new RuntimeException("nothing to remove and nothing in the cache now.");
                                }
                            }
                        } catch (FileNotFoundException e3) {
                            throw new lp("FAILED TO WRITE TEMP");
                        }
                    } catch (IOException e4) {
                        throw new lp("Failed to close");
                    }
                } catch (Throwable th2) {
                    try {
                        value.close();
                        throw th2;
                    } catch (IOException e5) {
                        throw new lp("Failed to close");
                    }
                }
            } catch (Throwable th3) {
                IQzoneFilesBridge.fileDelete(tempFile);
                throw th3;
            }
        }
    }

    /* JADX INFO: compiled from: FilePersistedMaxSizeStreamCache.java */
    /* JADX INFO: loaded from: classes3.dex */
    static class a implements Serializable {
        private static final long serialVersionUID = 3976267230111713664L;
        private final String a;
        private final String b;
        private final String c;

        public a(String myKey, String keyBefore, String keyAfter) {
            this.c = myKey;
            this.a = keyBefore;
            this.b = keyAfter;
        }

        public String a() {
            return this.c;
        }

        public String b() {
            return this.a;
        }

        public String c() {
            return this.b;
        }
    }

    private int a(InputStream newVal, File tempFile) throws lp {
        if (IQzoneFilesBridge.fileExists(tempFile)) {
        }
        lg wrapped = new lg(newVal);
        try {
            FileOutputStream out = IQzoneFilesBridge.fileOutputStreamCtor(tempFile);
            try {
                try {
                    ng.a(wrapped, out);
                    try {
                        out.close();
                        return (int) wrapped.a();
                    } catch (IOException e) {
                        a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e);
                        throw new lp(HttpFunctions.ERROR_PREFIX, e);
                    }
                } catch (Throwable th) {
                    try {
                        out.close();
                        throw th;
                    } catch (IOException e2) {
                        a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e2);
                        throw new lp(HttpFunctions.ERROR_PREFIX, e2);
                    }
                }
            } catch (IOException e3) {
                a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e3);
                throw new lp(HttpFunctions.ERROR_PREFIX, e3);
            }
        } catch (FileNotFoundException e4) {
            a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e4);
            throw new lp(HttpFunctions.ERROR_PREFIX, e4);
        }
    }
}
