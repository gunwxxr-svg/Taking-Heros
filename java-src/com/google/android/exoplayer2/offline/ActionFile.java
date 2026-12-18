package com.google.android.exoplayer2.offline;

import com.google.android.exoplayer2.util.AtomicFile;
import com.google.android.exoplayer2.util.Util;
import com.safedk.android.internal.partials.ExoPlayerFilesBridge;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class ActionFile {
    static final int VERSION = 0;
    private final File actionFile;
    private final AtomicFile atomicFile;

    public ActionFile(File actionFile) {
        this.actionFile = actionFile;
        this.atomicFile = new AtomicFile(actionFile);
    }

    public DownloadAction[] load(DownloadAction.Deserializer... deserializers) throws IOException {
        if (!ExoPlayerFilesBridge.fileExists(this.actionFile)) {
            return new DownloadAction[0];
        }
        try {
            InputStream inputStream = this.atomicFile.openRead();
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            int version = dataInputStream.readInt();
            if (version > 0) {
                throw new IOException("Unsupported action file version: " + version);
            }
            int actionCount = dataInputStream.readInt();
            DownloadAction[] actions = new DownloadAction[actionCount];
            for (int i = 0; i < actionCount; i++) {
                actions[i] = DownloadAction.deserializeFromStream(deserializers, dataInputStream);
            }
            Util.closeQuietly(inputStream);
            return actions;
        } catch (Throwable th) {
            Util.closeQuietly((Closeable) null);
            throw th;
        }
    }

    public void store(DownloadAction... downloadActions) throws Throwable {
        DataOutputStream output = null;
        try {
            DataOutputStream output2 = new DataOutputStream(this.atomicFile.startWrite());
            try {
                output2.writeInt(0);
                output2.writeInt(downloadActions.length);
                for (DownloadAction action : downloadActions) {
                    DownloadAction.serializeToStream(action, output2);
                }
                this.atomicFile.endWrite(output2);
                Util.closeQuietly((Closeable) null);
            } catch (Throwable th) {
                th = th;
                output = output2;
                Util.closeQuietly(output);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
