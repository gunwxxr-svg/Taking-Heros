package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneFilesBridge;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: FileHash.java */
/* JADX INFO: loaded from: classes4.dex */
public class me<Key, Value> {
    private static final Logger a = null;
    private final int b;
    private final File c;
    private final lt<byte[], Integer> d = new lq();
    private final mj<Key, Value> e;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/me;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/me;-><clinit>()V");
            safedk_me_clinit_49a0b835fd423c588ece25b9af01ebd5();
            startTimeStats.stopMeasure("Liqzone/me;-><clinit>()V");
        }
    }

    static void safedk_me_clinit_49a0b835fd423c588ece25b9af01ebd5() {
        a = LoggerFactory.getLogger(me.class);
    }

    public me(File file, mj<Key, Value> blobManager, int hashSize) {
        this.b = hashSize;
        if (file.isDirectory()) {
            throw new RuntimeException("hash file location must not be a directory");
        }
        this.e = blobManager;
        this.c = file;
        if (!IQzoneFilesBridge.fileExists(file)) {
            try {
                OutputStream output = IQzoneFilesBridge.fileOutputStreamCtor(file);
                try {
                    byte[] bytes = new byte[1024];
                    Arrays.fill(bytes, (byte) -1);
                    int max = hashSize * 4;
                    for (int i = 0; i < max; i += 1024) {
                        output.write(bytes);
                    }
                    output.flush();
                } finally {
                    output.close();
                }
            } catch (FileNotFoundException e) {
                a.error("Failed to establish file hash", (Throwable) e);
                throw new RuntimeException("failed to establish file hash", e);
            } catch (IOException e2) {
                a.error("Failed to establish file hash 2", (Throwable) e2);
                throw new RuntimeException("failed to establish file hash 2", e2);
            }
        }
    }

    public void a(Key key, Value blob) throws lm {
        Set<Map.Entry<Key, Value>> blobs;
        int limitedHash = Math.abs(key.hashCode()) % this.b;
        int hashedIndex = limitedHash * 4;
        try {
            RandomAccessFile random = IQzoneFilesBridge.randomAccessFileCtor(this.c, "rws");
            try {
                byte[] currentKeyIn = new byte[4];
                random.seek(hashedIndex);
                int read = random.read(currentKeyIn);
                if (read <= 0) {
                    throw new RuntimeException("hash was not initialized properly");
                }
                int blobIndex = this.d.b(currentKeyIn).intValue();
                Set<Map.Entry<Key, Value>> toWrite = new HashSet<>();
                if (blobIndex >= 0 && (blobs = this.e.a(blobIndex)) != null) {
                    toWrite.addAll(blobs);
                }
                Map.Entry<Key, Value> remove = null;
                for (Map.Entry<Key, Value> entry : toWrite) {
                    if (entry.getKey().equals(key)) {
                        remove = entry;
                    }
                }
                toWrite.remove(remove);
                toWrite.add(new li(key, blob));
                int blobIndexAfterSet = this.e.a(blobIndex, toWrite);
                if (blobIndexAfterSet != blobIndex) {
                    byte[] bytesIndex = this.d.a(Integer.valueOf(blobIndexAfterSet));
                    random.seek(hashedIndex);
                    random.write(bytesIndex);
                }
                random.close();
            } catch (Throwable th) {
                random.close();
                throw th;
            }
        } catch (lp e) {
            a.error("failed to convert in putHash", (Throwable) e);
            throw new RuntimeException("failed hash blob", e);
        } catch (FileNotFoundException e2) {
            a.error("file not found in fileHash putHash", (Throwable) e2);
            throw new RuntimeException("failed hash blob", e2);
        } catch (IOException e3) {
            a.error("io exception in fileHash putHash", (Throwable) e3);
            throw new RuntimeException("failed hash blob", e3);
        }
    }

    public Value a(Key key) throws lm {
        int limitedHash = Math.abs(key.hashCode()) % this.b;
        int hashedIndex = limitedHash * 4;
        try {
            RandomAccessFile random = IQzoneFilesBridge.randomAccessFileCtor(this.c, "rws");
            try {
                byte[] currentKeyIn = new byte[4];
                random.seek(hashedIndex);
                int read = random.read(currentKeyIn);
                if (read <= 0) {
                    throw new RuntimeException("hash was not initialized properly");
                }
                int blobIndex = this.d.b(currentKeyIn).intValue();
                Value returnVal = null;
                if (blobIndex >= 0) {
                    Set<Map.Entry<Key, Value>> blobs = this.e.a(blobIndex);
                    if (blobs == null) {
                        throw new ll("there should have been blobs at blobIndex");
                    }
                    for (Map.Entry<Key, Value> blob : blobs) {
                        if (blob.getKey().equals(key)) {
                            returnVal = blob.getValue();
                            break;
                        }
                    }
                }
                random.close();
                return returnVal;
            } catch (Throwable th) {
                random.close();
                throw th;
            }
        } catch (lp e) {
            a.error("failed to convert in putHash", (Throwable) e);
            throw new RuntimeException("failed hash blob", e);
        } catch (FileNotFoundException e2) {
            throw new ll("read value != written value");
        } catch (IOException e3) {
            a.error("io exception in fileHash putHash", (Throwable) e3);
            throw new RuntimeException("failed hash blob", e3);
        }
    }

    public void b(Key key) throws lm {
        int limitedHash = Math.abs(key.hashCode()) % this.b;
        int hashedIndex = limitedHash * 4;
        try {
            RandomAccessFile random = IQzoneFilesBridge.randomAccessFileCtor(this.c, "rws");
            try {
                byte[] currentKeyIn = new byte[4];
                random.seek(hashedIndex);
                int read = random.read(currentKeyIn);
                if (read <= 0) {
                    throw new RuntimeException("hash was not initialized properly");
                }
                int blobIndex = this.d.b(currentKeyIn).intValue();
                if (blobIndex >= 0) {
                    Map.Entry<Key, Value> removing = null;
                    Set<Map.Entry<Key, Value>> blobs = this.e.a(blobIndex);
                    if (blobs == null) {
                        byte[] bytesIndex = this.d.a(-1);
                        random.seek(hashedIndex);
                        random.write(bytesIndex);
                    } else {
                        for (Map.Entry<Key, Value> blob : blobs) {
                            if (blob.getKey().equals(key)) {
                                removing = blob;
                                break;
                            }
                        }
                    }
                    if (removing != null) {
                        blobs.remove(removing);
                        if (blobs.size() == 0) {
                            this.e.c(blobIndex);
                            byte[] bytesIndex2 = this.d.a(-1);
                            random.seek(hashedIndex);
                            random.write(bytesIndex2);
                        } else {
                            this.e.a(blobIndex, blobs);
                        }
                    }
                }
                random.close();
            } catch (Throwable th) {
                random.close();
                throw th;
            }
        } catch (lp e) {
            a.error("failed to convert in putHash", (Throwable) e);
            throw new RuntimeException("failed hash blob", e);
        } catch (FileNotFoundException e2) {
            a.error("file not found in fileHash putHash", (Throwable) e2);
            throw new RuntimeException("failed hash blob", e2);
        } catch (IOException e3) {
            a.error("io exception in fileHash putHash", (Throwable) e3);
            throw new RuntimeException("failed hash blob", e3);
        }
    }

    private void a(int hashedIndex) throws lm {
        try {
            RandomAccessFile random = IQzoneFilesBridge.randomAccessFileCtor(this.c, "rws");
            try {
                byte[] currentKeyIn = new byte[4];
                random.seek(hashedIndex);
                int read = random.read(currentKeyIn);
                if (read <= 0) {
                    throw new RuntimeException("hash was not initialized properly");
                }
                int blobIndex = this.d.b(currentKeyIn).intValue();
                if (blobIndex >= 0) {
                    this.e.c(blobIndex);
                    byte[] bytesIndex = this.d.a(-1);
                    random.seek(hashedIndex);
                    random.write(bytesIndex);
                }
                random.close();
            } catch (Throwable th) {
                random.close();
                throw th;
            }
        } catch (lp e) {
            a.error("failed to convert in putHash", (Throwable) e);
            throw new RuntimeException("failed hash blob", e);
        } catch (FileNotFoundException e2) {
            a.error("file not found in fileHash putHash", (Throwable) e2);
            throw new RuntimeException("failed hash blob", e2);
        } catch (IOException e3) {
            a.error("io exception in fileHash putHash", (Throwable) e3);
            throw new RuntimeException("failed hash blob", e3);
        }
    }

    public void a() throws lm {
        for (int i = 0; i < this.b; i++) {
            a(i * 4);
        }
        this.e.a();
    }
}
