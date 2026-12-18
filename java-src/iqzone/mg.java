package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneFilesBridge;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: FileHashDataManager.java */
/* JADX INFO: loaded from: classes4.dex */
public class mg<Key> implements mj<Key, InputStream> {
    private static final Logger a = null;
    private final File b;
    private final File c;
    private final lt<byte[], Integer> d = new lq();
    private final TreeMap<Integer, Set<Integer>> e = new TreeMap<>();
    private final mz<String> f = new mx<String>() { // from class: iqzone.mg.1
        private int b;
        private final int c = (int) (System.currentTimeMillis() % 1000);

        @Override // iqzone.mz
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public synchronized String b() throws lp {
            StringBuilder sbAppend;
            int i;
            sbAppend = new StringBuilder().append(String.valueOf(this.c));
            i = this.b;
            this.b = i + 1;
            return sbAppend.append(i).toString();
        }
    };
    private final lt<Key, byte[]> g;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/mg;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/mg;-><clinit>()V");
            safedk_mg_clinit_1a9bf18eacbb6fe8de3d16dc19d3da27();
            startTimeStats.stopMeasure("Liqzone/mg;-><clinit>()V");
        }
    }

    static void safedk_mg_clinit_1a9bf18eacbb6fe8de3d16dc19d3da27() {
        a = LoggerFactory.getLogger(mg.class);
    }

    public mg(File root, File tempFileDirectory, lt<Key, byte[]> keySerializer) {
        if (!IQzoneFilesBridge.fileExists(new File(root.getParent()))) {
            IQzoneFilesBridge.fileMkdirs(new File(root.getParent()));
        }
        if (root.isDirectory()) {
            throw new RuntimeException("file location must not be a directory " + root);
        }
        IQzoneFilesBridge.fileDelete(tempFileDirectory);
        if (!IQzoneFilesBridge.fileExists(tempFileDirectory)) {
            IQzoneFilesBridge.fileMkdirs(tempFileDirectory);
        }
        if (!tempFileDirectory.isDirectory()) {
            throw new RuntimeException("file location must be a directory " + tempFileDirectory);
        }
        this.b = root;
        this.c = tempFileDirectory;
        this.g = keySerializer;
    }

    @Override // iqzone.mj
    public Set<Map.Entry<Key, InputStream>> a(int blobIndex) throws lm {
        Set<Map.Entry<Key, InputStream>> returnVals;
        try {
            Set<Map.Entry<Key, File>> tempFiles = new HashSet<>();
            RandomAccessFile random = IQzoneFilesBridge.randomAccessFileCtor(this.b, "rws");
            try {
                try {
                    random.seek(blobIndex);
                    byte[] intIn = new byte[4];
                    int readSegCount = random.read(intIn);
                    int segLength = this.d.b(intIn).intValue();
                    if (segLength < -1 || segLength == 0 || segLength > random.length()) {
                        a.error("Invalid seg length " + segLength + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + (((long) segLength) > random.length()) + " for index " + blobIndex);
                        throw new lk();
                    }
                    if (segLength < 1000000) {
                        random.close();
                        returnVals = b(blobIndex);
                        random.close();
                    } else {
                        if (readSegCount != intIn.length) {
                            throw new ll("bytes read is different from intended");
                        }
                        int dataRead = 0;
                        while (dataRead + 4 < segLength) {
                            File tempFile = new File(this.c, this.f.b());
                            int readCount = random.read(intIn);
                            if (readCount != 4) {
                                throw new ll("bytes read is wrong length");
                            }
                            int dataRead2 = dataRead + 4;
                            int fill = this.d.b(intIn).intValue();
                            if (dataRead2 == 4 && fill < 0) {
                                returnVals = null;
                                random.close();
                            } else {
                                if (dataRead2 > 4 && fill < 0) {
                                    break;
                                }
                                if (fill > segLength) {
                                    throw new ll("<1> data is corrupt");
                                }
                                int currentIndex = segLength - dataRead2;
                                Key key = a(random, currentIndex, currentIndex + fill);
                                int dataRead3 = dataRead2 + fill;
                                int readDataLength = random.read(intIn);
                                if (readDataLength != intIn.length) {
                                    throw new ll("bytes read is wrong length");
                                }
                                int dataRead4 = dataRead3 + 4;
                                if (dataRead4 > segLength) {
                                    throw new ll("<3> data is corrupt");
                                }
                                int dataFill = this.d.b(intIn).intValue();
                                if (dataRead4 + dataFill > segLength) {
                                    throw new ll("<4> data is corrupt");
                                }
                                FileOutputStream out = IQzoneFilesBridge.fileOutputStreamCtor(tempFile);
                                int currentIndex2 = segLength - dataRead4;
                                try {
                                    a(random, currentIndex2, currentIndex2 + dataFill, out);
                                    dataRead = dataRead4 + dataFill;
                                    out.close();
                                    li<Key, File> entry = new li<>(key, tempFile);
                                    tempFiles.add(entry);
                                } catch (Throwable th) {
                                    out.close();
                                    throw th;
                                }
                            }
                        }
                        random.close();
                        returnVals = new HashSet<>();
                        for (final Map.Entry<Key, File> temp : tempFiles) {
                            returnVals.add(new li(temp.getKey(), new lh(IQzoneFilesBridge.fileInputStreamCtor(temp.getValue())) { // from class: iqzone.mg.2
                                @Override // iqzone.lh, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                                public void close() throws IOException {
                                    super.close();
                                    IQzoneFilesBridge.fileDelete((File) temp.getValue());
                                }
                            }));
                        }
                    }
                    return returnVals;
                } catch (Throwable th2) {
                    random.close();
                    throw th2;
                }
            } catch (lk e) {
                a.error("bad data", (Throwable) e);
                throw new ll("Data has been corrupted");
            }
        } catch (lp e2) {
            a.error("Failed to allocate new bucket3", (Throwable) e2);
            throw new ll("failed to allocate new bucket3");
        } catch (FileNotFoundException e3) {
            a.error("Failed to allocate new bucket", (Throwable) e3);
            throw new ll("failed to allocate new bucket");
        } catch (IOException e4) {
            a.error("Failed to allocate new bucket2", (Throwable) e4);
            throw new ll("failed to allocate new bucket2");
        }
    }

    private Key a(RandomAccessFile random, int start, int end) throws IOException, lp, ll {
        int amountToRead;
        int delta = end - start;
        byte[] buffer = new byte[2048];
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        int i = 0;
        while (i < delta) {
            try {
                if (buffer.length + i >= delta) {
                    amountToRead = delta - i;
                } else {
                    amountToRead = buffer.length;
                }
                if (amountToRead == 0) {
                    throw new RuntimeException("ERROR");
                }
                int read = random.read(buffer, 0, amountToRead);
                if (read == 0) {
                    throw new RuntimeException("ERROR");
                }
                if (read == -1) {
                    break;
                }
                out.write(buffer, 0, read);
                i += read;
            } catch (Throwable th) {
                out.close();
                throw th;
            }
        }
        out.flush();
        Key keyA = this.g.a(out.toByteArray());
        out.close();
        return keyA;
    }

    private void a(RandomAccessFile random, int start, int end, OutputStream out) throws IOException, lp, ll {
        int amountToRead;
        int delta = end - start;
        byte[] buffer = new byte[2048];
        int i = 0;
        while (i < delta) {
            try {
                if (buffer.length + i >= delta) {
                    amountToRead = delta - i;
                } else {
                    amountToRead = buffer.length;
                }
                if (amountToRead == 0) {
                    break;
                }
                int read = random.read(buffer, 0, amountToRead);
                if (read == 0) {
                    throw new RuntimeException("ERROR");
                }
                if (read == -1) {
                    a.debug("nothing left to read");
                    break;
                } else {
                    out.write(buffer, 0, read);
                    i += read;
                }
            } catch (Throwable th) {
                out.close();
                throw th;
            }
        }
        out.flush();
        out.close();
    }

    public Set<Map.Entry<Key, InputStream>> b(int blobIndex) throws lm {
        try {
            Set<Map.Entry<Key, InputStream>> returnBlobStreams = new HashSet<>();
            RandomAccessFile random = IQzoneFilesBridge.randomAccessFileCtor(this.b, "rws");
            try {
                try {
                    random.seek(blobIndex);
                    byte[] intIn = new byte[4];
                    int readSegCount = random.read(intIn);
                    int segLength = this.d.b(intIn).intValue();
                    if (segLength < -1 || segLength == 0 || segLength > random.length()) {
                        throw new lk();
                    }
                    if (readSegCount != intIn.length) {
                        throw new ll("bytes read is different from intended");
                    }
                    int dataRead = 0;
                    while (dataRead + 4 < segLength) {
                        int readCount = random.read(intIn);
                        if (readCount != 4) {
                            throw new ll("bytes read is wrong length");
                        }
                        int dataRead2 = dataRead + 4;
                        int fill = this.d.b(intIn).intValue();
                        if (dataRead2 == 4 && fill < 0) {
                            returnBlobStreams = null;
                            random.close();
                        } else {
                            if (dataRead2 > 4 && fill < 0) {
                                break;
                            }
                            if (fill > segLength) {
                                throw new ll("<1> data is corrupt");
                            }
                            int currentIndex = segLength - dataRead2;
                            Key key = a(random, currentIndex, currentIndex + fill);
                            int dataRead3 = dataRead2 + fill;
                            int readDataLength = random.read(intIn);
                            if (readDataLength != intIn.length) {
                                throw new ll("bytes read is wrong length");
                            }
                            int dataRead4 = dataRead3 + 4;
                            if (dataRead4 > segLength) {
                                throw new ll("<3> data is corrupt");
                            }
                            int dataFill = this.d.b(intIn).intValue();
                            if (dataRead4 + dataFill > segLength) {
                                throw new ll("<4> data is corrupt");
                            }
                            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                            int currentIndex2 = segLength - dataRead4;
                            a(random, currentIndex2, currentIndex2 + dataFill, outputStream);
                            ByteArrayInputStream inputStream = new ByteArrayInputStream(outputStream.toByteArray());
                            li<Key, InputStream> entry = new li<>(key, inputStream);
                            returnBlobStreams.add(entry);
                            dataRead = dataRead4 + dataFill;
                        }
                        return returnBlobStreams;
                    }
                    random.close();
                    return returnBlobStreams;
                } catch (lk e) {
                    a.error("bad data", (Throwable) e);
                    throw new ll("Data has been corrupted");
                }
            } catch (Throwable th) {
                random.close();
                throw th;
            }
        } catch (lp e2) {
            a.error("Failed to allocate new bucket3", (Throwable) e2);
            throw new ll("failed to allocate new bucket3");
        } catch (FileNotFoundException e3) {
            a.error("Failed to allocate new bucket", (Throwable) e3);
            throw new ll("failed to allocate new bucket");
        } catch (IOException e4) {
            a.error("Failed to allocate new bucket2", (Throwable) e4);
            throw new ll("failed to allocate new bucket2");
        }
    }

    @Override // iqzone.mj
    public void c(int blobIndex) throws lm {
        try {
            RandomAccessFile random = IQzoneFilesBridge.randomAccessFileCtor(this.b, "rws");
            try {
                random.seek(blobIndex);
                byte[] intIn = new byte[4];
                int readSegCount = random.read(intIn);
                int segLength = this.d.b(intIn).intValue();
                if (readSegCount != intIn.length) {
                    throw new ll("cannot erase, bytes read is incorrect");
                }
                byte[] fillToWrite = this.d.a(-1);
                random.write(fillToWrite);
                while (true) {
                    int nextBlobIndex = blobIndex + 8 + segLength;
                    if (nextBlobIndex + 8 >= random.length()) {
                        break;
                    }
                    random.seek(nextBlobIndex);
                    int nextReadSegCount = random.read(intIn);
                    int nextSegLength = this.d.b(intIn).intValue();
                    if (nextReadSegCount != intIn.length) {
                        throw new ll("cannot erase, bytes read is incorrect");
                    }
                    int nextReadSegFill = random.read(intIn);
                    int nextSegFill = this.d.b(intIn).intValue();
                    if (nextReadSegFill != intIn.length) {
                        throw new ll("cannot erase, bytes read is incorrect");
                    }
                    if (nextSegFill >= 0) {
                        break;
                    } else {
                        segLength = a(nextBlobIndex, nextSegLength, blobIndex, segLength, random);
                    }
                }
                if (blobIndex + 8 + segLength >= random.length()) {
                    random.setLength(blobIndex);
                } else {
                    Set<Integer> segs = this.e.get(Integer.valueOf(segLength));
                    if (segs == null) {
                        segs = new HashSet<>();
                        this.e.put(Integer.valueOf(segLength), segs);
                    }
                    segs.add(Integer.valueOf(blobIndex));
                }
                random.close();
            } catch (Throwable th) {
                random.close();
                throw th;
            }
        } catch (lp e) {
            a.error("Failed to allocate new bucket3", (Throwable) e);
            throw new ll("failed to allocate new bucket3");
        } catch (FileNotFoundException e2) {
            a.error("Failed to allocate new bucket", (Throwable) e2);
            throw new ll("failed to allocate new bucket");
        } catch (IOException e3) {
            a.error("Failed to allocate new bucket2", (Throwable) e3);
            throw new ll("failed to allocate new bucket2");
        }
    }

    @Override // iqzone.mj
    public int a(int blobIndex, Set<Map.Entry<Key, InputStream>> blobs) throws lm {
        int writingIndex;
        if (blobs.size() == 0 || blobs == null) {
            throw new lm("You must pass in data for set. Use erase instead");
        }
        Set<Map.Entry<Key, File>> tempFiles = new HashSet<>();
        Map<Key, byte[]> keyDatas = new HashMap<>();
        int totalSize = 0;
        for (Map.Entry<Key, InputStream> entry : blobs) {
            try {
                File tempFile = new File(this.c, this.f.b());
                tempFiles.add(new li<>(entry.getKey(), tempFile));
                try {
                    OutputStream output = IQzoneFilesBridge.fileOutputStreamCtor(tempFile);
                    try {
                        ng.a(entry.getValue(), output);
                        output.close();
                        if (!IQzoneFilesBridge.fileExists(tempFile)) {
                            throw new ll("Failed to allocate temp file");
                        }
                        byte[] keyData = this.g.b(entry.getKey());
                        totalSize = ((int) (((long) totalSize) + IQzoneFilesBridge.fileLength(tempFile))) + keyData.length + 8;
                        keyDatas.put(entry.getKey(), keyData);
                    } catch (Throwable th) {
                        output.close();
                        throw th;
                    }
                } catch (lp e) {
                    a.error("Failed to serialize when allocating temp file");
                    throw new ll("Failed to serialize when allocating temp file");
                } catch (IOException e2) {
                    a.error("Failed to allocate temp file");
                    throw new ll("Failed to allocate temp file");
                }
            } catch (lp e3) {
                throw new ll("failed to get temp file name");
            }
        }
        if (blobIndex >= 0) {
            try {
                RandomAccessFile random = IQzoneFilesBridge.randomAccessFileCtor(this.b, "rws");
                try {
                    long length = random.length();
                    if (blobIndex + 4 >= length) {
                        throw new ln("invalid index " + blobIndex + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + length);
                    }
                    byte[] currentKeyIn = new byte[4];
                    random.seek(blobIndex);
                    int readSegCount = random.read(currentKeyIn);
                    int segLength = this.d.b(currentKeyIn).intValue();
                    if (readSegCount != currentKeyIn.length) {
                        throw new ll("<1> set failed, bytes read is wrong");
                    }
                    if (segLength < totalSize) {
                        byte[] fill = this.d.a(-1);
                        random.write(fill);
                        Set<Integer> segs = this.e.get(Integer.valueOf(segLength));
                        if (segs == null) {
                            segs = new HashSet<>();
                            this.e.put(Integer.valueOf(segLength), segs);
                        }
                        segs.add(Integer.valueOf(blobIndex));
                        writingIndex = d(totalSize);
                    } else {
                        writingIndex = blobIndex;
                    }
                    random.close();
                } catch (Throwable th2) {
                    random.close();
                    throw th2;
                }
            } catch (lp e4) {
                a.error("Failed to allocate new bucket3", (Throwable) e4);
                throw new ll("failed to allocate new bucket3");
            } catch (FileNotFoundException e5) {
                a.error("Failed to allocate new bucket", (Throwable) e5);
                throw new ll("failed to allocate new bucket");
            } catch (IOException e6) {
                a.error("Failed to allocate new bucket2", (Throwable) e6);
                throw new ll("failed to allocate new bucket2");
            }
        } else {
            writingIndex = d(totalSize);
        }
        try {
            RandomAccessFile random2 = IQzoneFilesBridge.randomAccessFileCtor(this.b, "rws");
            try {
                long length2 = random2.length();
                if (writingIndex + 4 >= length2) {
                    throw new ln("invalid index " + (writingIndex + 4) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + length2 + IQzoneFilesBridge.fileLength(this.b));
                }
                byte[] currentKeyIn2 = new byte[4];
                random2.seek(writingIndex);
                int readSegCount2 = random2.read(currentKeyIn2);
                int segLength2 = this.d.b(currentKeyIn2).intValue();
                if (readSegCount2 != currentKeyIn2.length) {
                    throw new ll("<2> set failed, bytes read is wrong");
                }
                random2.seek(writingIndex + 8);
                int totalWritten = 0;
                byte[] firstKeyData = null;
                for (Map.Entry<Key, File> tempFile2 : tempFiles) {
                    byte[] keyData2 = keyDatas.get(tempFile2.getKey());
                    if (firstKeyData == null) {
                        firstKeyData = keyData2;
                    } else {
                        byte[] keyLengthBytes = this.d.a(Integer.valueOf(keyData2.length));
                        random2.write(keyLengthBytes);
                    }
                    totalWritten += keyData2.length + 8;
                    random2.write(keyData2);
                    int fileLength = (int) IQzoneFilesBridge.fileLength(tempFile2.getValue());
                    byte[] sizeBytes = this.d.a(Integer.valueOf(fileLength));
                    random2.write(sizeBytes);
                    if (!IQzoneFilesBridge.fileExists(tempFile2.getValue())) {
                        throw new ll("file doesn't exist " + tempFile2.getValue().getAbsolutePath());
                    }
                    FileInputStream input = IQzoneFilesBridge.fileInputStreamCtor(tempFile2.getValue());
                    try {
                        byte[] buffer = new byte[2048];
                        int totalRead = 0;
                        while (true) {
                            int read = IQzoneFilesBridge.fileInputStreamRead(input, buffer);
                            if (read > 0) {
                                totalRead += read;
                                if (totalRead > fileLength) {
                                    throw new ll("File system is lying");
                                }
                                totalWritten += read;
                                random2.write(buffer, 0, read);
                            }
                        }
                        input.close();
                        IQzoneFilesBridge.fileDelete(tempFile2.getValue());
                    } catch (Throwable th3) {
                        input.close();
                        IQzoneFilesBridge.fileDelete(tempFile2.getValue());
                        throw th3;
                    }
                }
                if (segLength2 >= totalWritten + 4) {
                    byte[] terminatorBytes = this.d.a(-1);
                    random2.write(terminatorBytes);
                }
                if (firstKeyData != null) {
                    random2.seek(writingIndex + 4);
                    byte[] keyLengthBytes2 = this.d.a(Integer.valueOf(firstKeyData.length));
                    random2.write(keyLengthBytes2);
                }
                random2.close();
                return writingIndex;
            } catch (Throwable th4) {
                random2.close();
                throw th4;
            }
        } catch (lp e7) {
            a.error("Failed to allocate new bucket3", (Throwable) e7);
            throw new ll("failed to allocate new bucket3");
        } catch (FileNotFoundException e8) {
            a.error("Failed to allocate new bucket", (Throwable) e8);
            throw new ll("failed to allocate new bucket");
        } catch (IOException e9) {
            a.error("Failed to allocate new bucket2", (Throwable) e9);
            throw new ll("failed to allocate new bucket2");
        }
    }

    /* JADX WARN: Not initialized variable reg: 21, insn: 0x0226: MOVE (r9 I:??[OBJECT, ARRAY]) = (r21 I:??[OBJECT, ARRAY] A[D('random' java.io.RandomAccessFile)]), block:B:67:0x0226 */
    /* JADX WARN: Not initialized variable reg: 21, insn: 0x0296: MOVE (r9 I:??[OBJECT, ARRAY]) = (r21 I:??[OBJECT, ARRAY] A[D('random' java.io.RandomAccessFile)]), block:B:80:0x0296 */
    /* JADX WARN: Not initialized variable reg: 21, insn: 0x029a: MOVE (r9 I:??[OBJECT, ARRAY]) = (r21 I:??[OBJECT, ARRAY] A[D('random' java.io.RandomAccessFile)]), block:B:82:0x029a */
    private int d(int totalSize) throws lm {
        SortedMap<Integer, Set<Integer>> tail = this.e.tailMap(Integer.valueOf(totalSize), true);
        int returnVal = -1;
        if (tail.size() == 0) {
            int blobIndex = 0;
            int previousFreeSegIndex = -1;
            while (true) {
                try {
                    RandomAccessFile random = IQzoneFilesBridge.randomAccessFileCtor(this.b, "rws");
                    try {
                        if (blobIndex + 4 >= random.length()) {
                            random.close();
                            break;
                        }
                        byte[] currentKeyIn = new byte[4];
                        random.seek(blobIndex);
                        random.read(currentKeyIn);
                        int segLength = this.d.b(currentKeyIn).intValue();
                        if (segLength < 0 || segLength + blobIndex > random.length()) {
                            throw new ll("seg is corrupt " + blobIndex + " seg " + segLength + " file length " + random.length());
                        }
                        random.read(currentKeyIn);
                        int fill = this.d.b(currentKeyIn).intValue();
                        if (fill != -1) {
                            previousFreeSegIndex = -1;
                        } else {
                            if (segLength >= totalSize) {
                                returnVal = blobIndex;
                                random.close();
                                break;
                            }
                            if (previousFreeSegIndex > 0) {
                                byte[] previousCurrentKeyIn = new byte[4];
                                random.seek(previousFreeSegIndex);
                                random.read(previousCurrentKeyIn);
                                int previousSegLength = this.d.b(previousCurrentKeyIn).intValue();
                                if (previousSegLength < 0 || previousSegLength + previousFreeSegIndex > random.length()) {
                                    throw new ll("previous seg is corrupt " + previousFreeSegIndex + " seg " + previousSegLength + " file length " + random.length());
                                }
                                int newSegLength = a(blobIndex, segLength, previousFreeSegIndex, previousSegLength, random);
                                blobIndex = previousFreeSegIndex;
                                previousFreeSegIndex = -1;
                                segLength = newSegLength;
                            } else {
                                previousFreeSegIndex = blobIndex;
                            }
                            Set<Integer> segs = this.e.get(Integer.valueOf(segLength));
                            if (segs == null) {
                                segs = new HashSet<>();
                                this.e.put(Integer.valueOf(segLength), segs);
                            }
                            segs.add(Integer.valueOf(blobIndex));
                        }
                        blobIndex += segLength + 8;
                        random.close();
                    } catch (Throwable th) {
                        random.close();
                        throw th;
                    }
                } catch (lp e) {
                    a.error("Failed to allocate new bucket3", (Throwable) e);
                    throw new ll("failed to allocate new bucket3");
                } catch (FileNotFoundException e2) {
                    a.error("Failed to allocate new bucket", (Throwable) e2);
                    throw new ll("failed to allocate new bucket");
                } catch (IOException e3) {
                    a.error("Failed to allocate new bucket2", (Throwable) e3);
                    throw new ll("failed to allocate new bucket2");
                }
            }
            if (returnVal < 0) {
                try {
                    try {
                        RandomAccessFile random2 = IQzoneFilesBridge.randomAccessFileCtor(this.b, "rws");
                        try {
                            long length = random2.length();
                            returnVal = (int) length;
                            byte[] lengthData = this.d.a(Integer.valueOf(totalSize));
                            random2.seek(length);
                            random2.write(lengthData);
                            byte[] fillData = this.d.a(-1);
                            random2.write(fillData);
                            random2.seek(((long) totalSize) + length + 4);
                            random2.write(fillData);
                            random2.close();
                        } catch (Throwable th2) {
                            random2.close();
                            throw th2;
                        }
                    } catch (lp e4) {
                        e = e4;
                        a.error("Failed to allocate new bucket3", (Throwable) e);
                        throw new ll("failed to allocate new bucket3");
                    } catch (FileNotFoundException e5) {
                        e = e5;
                        a.error("Failed to allocate new bucket", (Throwable) e);
                        throw new ll("failed to allocate new bucket");
                    } catch (IOException e6) {
                        e = e6;
                        a.error("Failed to allocate new bucket2", (Throwable) e);
                        throw new ll("failed to allocate new bucket2");
                    }
                } catch (lp e7) {
                    e = e7;
                    a.error("Failed to allocate new bucket3", (Throwable) e);
                    throw new ll("failed to allocate new bucket3");
                } catch (FileNotFoundException e8) {
                    e = e8;
                    a.error("Failed to allocate new bucket", (Throwable) e);
                    throw new ll("failed to allocate new bucket");
                } catch (IOException e9) {
                    e = e9;
                    a.error("Failed to allocate new bucket2", (Throwable) e);
                    throw new ll("failed to allocate new bucket2");
                }
            }
        } else {
            Set<Integer> list = tail.get(tail.firstKey());
            Iterator<Integer> iterator = list.iterator();
            returnVal = iterator.next().intValue();
            iterator.remove();
            if (list.size() == 0) {
                this.e.remove(tail.firstKey());
            }
        }
        a(totalSize, returnVal);
        return returnVal;
    }

    private int a(int blobIndex, int segLength, int previousFreeSegIndex, int previousSegLength, RandomAccessFile random) throws IOException, lp, ll {
        Set<Integer> oldFreeSegs = this.e.get(Integer.valueOf(segLength));
        if (oldFreeSegs != null) {
            oldFreeSegs.remove(Integer.valueOf(blobIndex));
            if (oldFreeSegs.size() == 0) {
                this.e.remove(Integer.valueOf(segLength));
            }
        }
        Set<Integer> oldFreeSegs2 = this.e.get(Integer.valueOf(previousSegLength));
        if (oldFreeSegs2 != null) {
            oldFreeSegs2.remove(Integer.valueOf(previousFreeSegIndex));
            if (oldFreeSegs2.size() == 0) {
                this.e.remove(Integer.valueOf(previousSegLength));
            }
        }
        byte[] lengthData = this.d.a(Integer.valueOf(segLength + previousSegLength + 8));
        random.seek(previousFreeSegIndex);
        random.write(lengthData);
        random.seek(previousFreeSegIndex + 4);
        random.write(this.d.a(-1));
        return segLength + previousSegLength + 8;
    }

    private void a(int totalSize, int blobIndex) throws ll {
        if (blobIndex >= 0) {
            try {
                RandomAccessFile random = IQzoneFilesBridge.randomAccessFileCtor(this.b, "rws");
                try {
                    byte[] currentKeyIn = new byte[4];
                    random.seek(blobIndex);
                    random.read(currentKeyIn);
                    int segLength = this.d.b(currentKeyIn).intValue();
                    if (segLength - totalSize > 8) {
                        byte[] lengthData = this.d.a(Integer.valueOf(totalSize));
                        random.seek(blobIndex);
                        random.write(lengthData);
                        random.seek(blobIndex + 4);
                        random.write(this.d.a(-1));
                        byte[] secondLengthData = this.d.a(Integer.valueOf((segLength - totalSize) - 8));
                        random.seek(blobIndex + totalSize + 8);
                        random.write(secondLengthData);
                        random.seek(blobIndex + totalSize + 12);
                        random.write(this.d.a(-1));
                    }
                } finally {
                    random.close();
                }
            } catch (lp e) {
                a.error("Failed to allocate new bucket3", (Throwable) e);
                throw new ll("failed to allocate new bucket3");
            } catch (FileNotFoundException e2) {
                a.error("Failed to allocate new bucket", (Throwable) e2);
                throw new ll("failed to allocate new bucket");
            } catch (IOException e3) {
                a.error("Failed to allocate new bucket2", (Throwable) e3);
                throw new ll("failed to allocate new bucket2");
            }
        }
    }

    @Override // iqzone.mj
    public void a() {
        IQzoneFilesBridge.fileDelete(this.b);
        this.e.clear();
    }
}
