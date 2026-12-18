package com.vungle.warren.utility;

import com.safedk.android.internal.partials.VungleFilesBridge;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes.dex */
public class UnzipUtility {
    private static final int BUFFER_SIZE = 4096;

    public static void unzip(String zipFilePath, String destDirectory) throws Throwable {
        File destDir = new File(destDirectory);
        if (!VungleFilesBridge.fileExists(destDir)) {
            VungleFilesBridge.fileMkdir(destDir);
        }
        ZipInputStream zipIn = new ZipInputStream(VungleFilesBridge.fileInputStreamCtor(zipFilePath));
        for (ZipEntry entry = zipIn.getNextEntry(); entry != null; entry = zipIn.getNextEntry()) {
            String filePath = destDirectory + File.separator + entry.getName();
            if (entry.isDirectory()) {
                File dir = new File(filePath);
                if (!VungleFilesBridge.fileExists(dir)) {
                    VungleFilesBridge.fileMkdir(dir);
                }
            } else {
                extractFile(zipIn, filePath);
            }
            zipIn.closeEntry();
        }
        zipIn.close();
    }

    private static void extractFile(ZipInputStream zipIn, String filePath) throws Throwable {
        BufferedOutputStream bos = null;
        try {
            try {
                BufferedOutputStream bos2 = new BufferedOutputStream(VungleFilesBridge.fileOutputStreamCtor(filePath));
                try {
                    byte[] bytesIn = new byte[4096];
                    while (true) {
                        int read = zipIn.read(bytesIn);
                        if (read != -1) {
                            bos2.write(bytesIn, 0, read);
                        } else {
                            FileUtility.closeQuietly(bos2);
                            return;
                        }
                    }
                } catch (FileNotFoundException e) {
                    bos = bos2;
                    File dest = new File(filePath);
                    if (!VungleFilesBridge.fileExists(dest.getParentFile())) {
                        for (File folder = dest.getParentFile(); !VungleFilesBridge.fileMkdir(folder); folder = folder.getParentFile()) {
                        }
                        extractFile(zipIn, filePath);
                    }
                    FileUtility.closeQuietly(bos);
                } catch (Throwable th) {
                    th = th;
                    bos = bos2;
                    FileUtility.closeQuietly(bos);
                    throw th;
                }
            } catch (FileNotFoundException e2) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
