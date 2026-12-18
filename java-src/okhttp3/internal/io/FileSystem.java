package okhttp3.internal.io;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.OkHttpFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import okio.Okio;
import okio.Sink;
import okio.Source;

/* JADX INFO: loaded from: classes2.dex */
public interface FileSystem {
    public static final FileSystem SYSTEM = new FileSystem() { // from class: okhttp3.internal.io.FileSystem.1
        public static Sink safedk_Okio_appendingSink_a850466205612d9c68ecc7d61d41aaef(File p0) throws FileNotFoundException {
            Logger.d("Okio|SafeDK: Call> Lokio/Okio;->appendingSink(Ljava/io/File;)Lokio/Sink;");
            if (!DexBridge.isSDKEnabled("okio")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/Okio;->appendingSink(Ljava/io/File;)Lokio/Sink;");
            Sink sinkAppendingSink = Okio.appendingSink(p0);
            startTimeStats.stopMeasure("Lokio/Okio;->appendingSink(Ljava/io/File;)Lokio/Sink;");
            return sinkAppendingSink;
        }

        public static Sink safedk_Okio_sink_782fe9f9c59e72916a1d621b6c9e0d54(File p0) throws FileNotFoundException {
            Logger.d("Okio|SafeDK: Call> Lokio/Okio;->sink(Ljava/io/File;)Lokio/Sink;");
            if (!DexBridge.isSDKEnabled("okio")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/Okio;->sink(Ljava/io/File;)Lokio/Sink;");
            Sink sink = Okio.sink(p0);
            startTimeStats.stopMeasure("Lokio/Okio;->sink(Ljava/io/File;)Lokio/Sink;");
            return sink;
        }

        public static Source safedk_Okio_source_147051e35f92f4bdd786e4d71101df2d(File p0) throws FileNotFoundException {
            Logger.d("Okio|SafeDK: Call> Lokio/Okio;->source(Ljava/io/File;)Lokio/Source;");
            if (!DexBridge.isSDKEnabled("okio")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/Okio;->source(Ljava/io/File;)Lokio/Source;");
            Source source = Okio.source(p0);
            startTimeStats.stopMeasure("Lokio/Okio;->source(Ljava/io/File;)Lokio/Source;");
            return source;
        }

        @Override // okhttp3.internal.io.FileSystem
        public Source source(File file) throws FileNotFoundException {
            return safedk_Okio_source_147051e35f92f4bdd786e4d71101df2d(file);
        }

        @Override // okhttp3.internal.io.FileSystem
        public Sink sink(File file) throws FileNotFoundException {
            try {
                return safedk_Okio_sink_782fe9f9c59e72916a1d621b6c9e0d54(file);
            } catch (FileNotFoundException e) {
                OkHttpFilesBridge.fileMkdirs(file.getParentFile());
                return safedk_Okio_sink_782fe9f9c59e72916a1d621b6c9e0d54(file);
            }
        }

        @Override // okhttp3.internal.io.FileSystem
        public Sink appendingSink(File file) throws FileNotFoundException {
            try {
                return safedk_Okio_appendingSink_a850466205612d9c68ecc7d61d41aaef(file);
            } catch (FileNotFoundException e) {
                OkHttpFilesBridge.fileMkdirs(file.getParentFile());
                return safedk_Okio_appendingSink_a850466205612d9c68ecc7d61d41aaef(file);
            }
        }

        @Override // okhttp3.internal.io.FileSystem
        public void delete(File file) throws IOException {
            if (!OkHttpFilesBridge.fileDelete(file) && OkHttpFilesBridge.fileExists(file)) {
                throw new IOException("failed to delete " + file);
            }
        }

        @Override // okhttp3.internal.io.FileSystem
        public boolean exists(File file) {
            return OkHttpFilesBridge.fileExists(file);
        }

        @Override // okhttp3.internal.io.FileSystem
        public long size(File file) {
            return OkHttpFilesBridge.fileLength(file);
        }

        @Override // okhttp3.internal.io.FileSystem
        public void rename(File from, File to) throws IOException {
            delete(to);
            if (!OkHttpFilesBridge.fileRenameTo(from, to)) {
                throw new IOException("failed to rename " + from + " to " + to);
            }
        }

        @Override // okhttp3.internal.io.FileSystem
        public void deleteContents(File directory) throws IOException {
            File[] files = OkHttpFilesBridge.fileListFiles(directory);
            if (files == null) {
                throw new IOException("not a readable directory: " + directory);
            }
            for (File file : files) {
                if (file.isDirectory()) {
                    deleteContents(file);
                }
                if (!OkHttpFilesBridge.fileDelete(file)) {
                    throw new IOException("failed to delete " + file);
                }
            }
        }
    };

    Sink appendingSink(File file) throws FileNotFoundException;

    void delete(File file) throws IOException;

    void deleteContents(File file) throws IOException;

    boolean exists(File file);

    void rename(File file, File file2) throws IOException;

    Sink sink(File file) throws FileNotFoundException;

    long size(File file);

    Source source(File file) throws FileNotFoundException;
}
