package com.google.android.exoplayer2.util;

import android.support.annotation.NonNull;
import android.util.Log;
import com.safedk.android.internal.partials.ExoPlayerFilesBridge;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class AtomicFile {
    private static final String TAG = "AtomicFile";
    private final File backupName;
    private final File baseName;

    public AtomicFile(File baseName) {
        this.baseName = baseName;
        this.backupName = new File(ExoPlayerFilesBridge.fileGetPath(baseName) + ".bak");
    }

    public void delete() {
        ExoPlayerFilesBridge.fileDelete(this.baseName);
        ExoPlayerFilesBridge.fileDelete(this.backupName);
    }

    public OutputStream startWrite() throws IOException {
        if (ExoPlayerFilesBridge.fileExists(this.baseName)) {
            if (!ExoPlayerFilesBridge.fileExists(this.backupName)) {
                if (!ExoPlayerFilesBridge.fileRenameTo(this.baseName, this.backupName)) {
                    Log.w(TAG, "Couldn't rename file " + this.baseName + " to backup file " + this.backupName);
                }
            } else {
                ExoPlayerFilesBridge.fileDelete(this.baseName);
            }
        }
        try {
            OutputStream str = new AtomicFileOutputStream(this.baseName);
            return str;
        } catch (FileNotFoundException e) {
            File parent = this.baseName.getParentFile();
            if (!ExoPlayerFilesBridge.fileMkdirs(parent)) {
                throw new IOException("Couldn't create directory " + this.baseName, e);
            }
            try {
                OutputStream str2 = new AtomicFileOutputStream(this.baseName);
                return str2;
            } catch (FileNotFoundException e2) {
                throw new IOException("Couldn't create " + this.baseName, e2);
            }
        }
    }

    public void endWrite(OutputStream str) throws IOException {
        str.close();
        ExoPlayerFilesBridge.fileDelete(this.backupName);
    }

    public InputStream openRead() throws FileNotFoundException {
        restoreBackup();
        return ExoPlayerFilesBridge.fileInputStreamCtor(this.baseName);
    }

    private void restoreBackup() {
        if (ExoPlayerFilesBridge.fileExists(this.backupName)) {
            ExoPlayerFilesBridge.fileDelete(this.baseName);
            ExoPlayerFilesBridge.fileRenameTo(this.backupName, this.baseName);
        }
    }

    private static final class AtomicFileOutputStream extends OutputStream {
        private boolean closed = false;
        private final FileOutputStream fileOutputStream;

        public AtomicFileOutputStream(File file) throws FileNotFoundException {
            this.fileOutputStream = ExoPlayerFilesBridge.fileOutputStreamCtor(file);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.closed) {
                this.closed = true;
                flush();
                try {
                    this.fileOutputStream.getFD().sync();
                } catch (IOException e) {
                    Log.w(AtomicFile.TAG, "Failed to sync file descriptor:", e);
                }
                this.fileOutputStream.close();
            }
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.fileOutputStream.flush();
        }

        @Override // java.io.OutputStream
        public void write(int b) throws IOException {
            ExoPlayerFilesBridge.fileOutputStreamWrite(this.fileOutputStream, b);
        }

        @Override // java.io.OutputStream
        public void write(@NonNull byte[] b) throws IOException {
            ExoPlayerFilesBridge.fileOutputStreamWrite(this.fileOutputStream, b);
        }

        @Override // java.io.OutputStream
        public void write(@NonNull byte[] b, int off, int len) throws IOException {
            ExoPlayerFilesBridge.fileOutputStreamWrite(this.fileOutputStream, b, off, len);
        }
    }
}
