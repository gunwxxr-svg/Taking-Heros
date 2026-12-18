package com.vungle.warren.utility;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.Log;
import com.safedk.android.internal.partials.VungleFilesBridge;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class FileUtility {
    public static void printDirectoryTree(File folder) {
        if (!folder.isDirectory()) {
            throw new IllegalArgumentException("folder is not a Directory");
        }
        StringBuilder sb = new StringBuilder();
        printDirectoryTree(folder, 0, sb);
        Log.v("Vungle", sb.toString());
    }

    private static void printDirectoryTree(File folder, int indent, StringBuilder sb) {
        if (folder != null) {
            if (!folder.isDirectory()) {
                throw new IllegalArgumentException("folder is not a Directory");
            }
            sb.append(getIndentString(indent));
            sb.append("+--");
            sb.append(VungleFilesBridge.fileGetName(folder));
            sb.append("/");
            sb.append("\n");
            File[] files = VungleFilesBridge.fileListFiles(folder);
            if (files != null) {
                for (File file : VungleFilesBridge.fileListFiles(folder)) {
                    if (file.isDirectory()) {
                        printDirectoryTree(file, indent + 1, sb);
                    } else {
                        printFile(file, indent + 1, sb);
                    }
                }
            }
        }
    }

    private static void printFile(File file, int indent, StringBuilder sb) {
        sb.append(getIndentString(indent));
        sb.append("+--");
        sb.append(VungleFilesBridge.fileGetName(file));
        sb.append("\n");
    }

    private static String getIndentString(int indent) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < indent; i++) {
            sb.append("|  ");
        }
        return sb.toString();
    }

    public static void delete(File f) throws IOException {
        if (f != null && VungleFilesBridge.fileExists(f)) {
            if (f.isDirectory()) {
                for (File c : VungleFilesBridge.fileListFiles(f)) {
                    delete(c);
                }
            }
            if (!VungleFilesBridge.fileDelete(f)) {
                throw new FileNotFoundException("Failed to delete file: " + f);
            }
        }
    }

    public static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
            }
        }
    }

    @NonNull
    public static byte[] extractBytes(@Nullable File file) throws IOException {
        if (file == null) {
            return new byte[0];
        }
        int size = (int) VungleFilesBridge.fileLength(file);
        if (size > 0) {
            byte[] bytes = new byte[size];
            BufferedInputStream buffy = null;
            try {
                BufferedInputStream buffy2 = new BufferedInputStream(VungleFilesBridge.fileInputStreamCtor(file));
                try {
                    int readSize = buffy2.read(bytes);
                    if (readSize < size) {
                        throw new IOException("Failed to read all bytes in the file, object recreation will fail");
                    }
                    buffy2.close();
                    return bytes;
                } catch (FileNotFoundException e) {
                    ex = e;
                    buffy = buffy2;
                    ex.printStackTrace();
                    closeQuietly(buffy);
                    return new byte[0];
                }
            } catch (FileNotFoundException e2) {
                ex = e2;
            }
        }
        return new byte[0];
    }
}
