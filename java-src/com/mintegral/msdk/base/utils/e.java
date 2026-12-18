package com.mintegral.msdk.base.utils;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.mintegral.msdk.MIntegralConstans;
import com.safedk.android.internal.partials.MintegralFilesBridge;
import com.safedk.android.internal.partials.MintegralThreadBridge;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: CommonFileUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class e {
    /* JADX WARN: Code duplicated, block: B:40:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private static long c(File file) throws Exception {
        FileInputStream fileInputStreamFileInputStreamCtor;
        long jFileInputStreamAvailable = 0;
        FileInputStream fileInputStream = null;
        try {
            if (MintegralFilesBridge.fileExists(file)) {
                fileInputStreamFileInputStreamCtor = MintegralFilesBridge.fileInputStreamCtor(file);
                try {
                    try {
                        jFileInputStreamAvailable = MintegralFilesBridge.fileInputStreamAvailable(fileInputStreamFileInputStreamCtor);
                    } catch (Exception e) {
                        e = e;
                        e.printStackTrace();
                        if (fileInputStreamFileInputStreamCtor != null) {
                            try {
                                fileInputStreamFileInputStreamCtor.close();
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStreamFileInputStreamCtor;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                    throw th;
                }
            } else {
                MintegralFilesBridge.fileCreateNewFile(file);
                h.d("获取文件大小", "文件不存在!");
                fileInputStreamFileInputStreamCtor = null;
            }
            if (fileInputStreamFileInputStreamCtor != null) {
                try {
                    fileInputStreamFileInputStreamCtor.close();
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
            }
        } catch (Exception e5) {
            e = e5;
            fileInputStreamFileInputStreamCtor = null;
        } catch (Throwable th2) {
            th = th2;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            throw th;
        }
        return jFileInputStreamAvailable;
    }

    private static long d(File file) throws Exception {
        long jC;
        long j = 0;
        File[] fileArrFileListFiles = MintegralFilesBridge.fileListFiles(file);
        if (fileArrFileListFiles != null) {
            for (int i = 0; i < fileArrFileListFiles.length; i++) {
                if (fileArrFileListFiles[i].isDirectory()) {
                    jC = d(fileArrFileListFiles[i]);
                } else {
                    jC = c(fileArrFileListFiles[i]);
                }
                j += jC;
            }
        }
        return j;
    }

    public static String a(File file) {
        Throwable th;
        StringBuffer stringBuffer;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            if (file == null) {
                return null;
            }
            try {
                bufferedReader = new BufferedReader(MintegralFilesBridge.fileReaderCtor(file));
                try {
                    stringBuffer = new StringBuffer();
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line != null) {
                                stringBuffer.append(line + "\n");
                            } else {
                                try {
                                    break;
                                } catch (IOException e) {
                                }
                            }
                        } catch (IOException e2) {
                            e = e2;
                            e.printStackTrace();
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e3) {
                                }
                            }
                        }
                    }
                    bufferedReader.close();
                } catch (IOException e4) {
                    e = e4;
                    stringBuffer = null;
                }
            } catch (IOException e5) {
                e = e5;
                stringBuffer = null;
                bufferedReader = null;
            } catch (Throwable th2) {
                th = th2;
                if (0 != 0) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException e6) {
                    }
                }
                throw th;
            }
            if (stringBuffer != null) {
                return stringBuffer.toString();
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static File[] b(String str) {
        try {
            File file = new File(str);
            if (!MintegralFilesBridge.fileExists(file)) {
                return null;
            }
            return MintegralFilesBridge.fileListFiles(file);
        } catch (Exception e) {
            return null;
        }
    }

    public static void a() {
        MintegralThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.mintegral.msdk.base.utils.e.1
            /* JADX WARN: Code duplicated, block: B:23:0x0047  */
            /* JADX WARN: Code duplicated, block: B:35:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (com.mintegral.msdk.base.controller.a.d().i() != null) {
                        String strB = com.mintegral.msdk.base.common.b.e.b(com.mintegral.msdk.base.common.b.c.c);
                        try {
                            File file = new File(strB);
                            if (MintegralFilesBridge.fileExists(file) && file.isDirectory()) {
                                File[] fileArrB = e.b(strB);
                                for (File file2 : fileArrB) {
                                    if (MintegralFilesBridge.fileExists(file2) && file2.isFile()) {
                                        MintegralFilesBridge.fileDelete(file2);
                                    }
                                }
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            e.printStackTrace();
                            return;
                        }
                        if (MIntegralConstans.DEBUG) {
                            e.printStackTrace();
                        }
                    }
                } catch (Exception e2) {
                    if (MIntegralConstans.DEBUG) {
                        e2.printStackTrace();
                    }
                }
            }
        }));
    }

    public static void c(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                File file = new File(str);
                if (MintegralFilesBridge.fileExists(file) && file.isDirectory()) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    File[] fileArrFileListFiles = MintegralFilesBridge.fileListFiles(file);
                    if (fileArrFileListFiles != null) {
                        for (File file2 : fileArrFileListFiles) {
                            if (file2.lastModified() + 259200000 < jCurrentTimeMillis) {
                                b(file2);
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
        }
    }

    public static void b() {
        MintegralThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.mintegral.msdk.base.utils.e.2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (com.mintegral.msdk.base.controller.a.d().i() != null) {
                        e.e(com.mintegral.msdk.base.common.b.e.b(com.mintegral.msdk.base.common.b.c.c));
                    }
                    com.mintegral.msdk.b.b.a();
                    com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
                    if (aVarB == null) {
                        com.mintegral.msdk.b.b.a();
                        aVarB = com.mintegral.msdk.b.b.b();
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis() - ((long) (aVarB.ai() * 1000));
                    try {
                        for (File file : MintegralFilesBridge.fileListFiles(new File(com.mintegral.msdk.base.common.b.e.b(com.mintegral.msdk.base.common.b.c.c)), new FileFilter() { // from class: com.mintegral.msdk.base.utils.e.5
                            @Override // java.io.FileFilter
                            public final boolean accept(File file2) {
                                return !file2.isHidden();
                            }
                        })) {
                            if (file.lastModified() < jCurrentTimeMillis && MintegralFilesBridge.fileExists(file) && file.isFile()) {
                                MintegralFilesBridge.fileDelete(file);
                            }
                        }
                    } catch (Throwable th) {
                        h.c("CommonFileUtil", th.getMessage(), th);
                    }
                } catch (Exception e) {
                    if (MIntegralConstans.DEBUG) {
                        e.printStackTrace();
                    }
                }
            }
        }));
    }

    public static void b(File file) {
        try {
            if (file.isFile()) {
                MintegralFilesBridge.fileDelete(file);
                return;
            }
            if (file.isDirectory()) {
                File[] fileArrFileListFiles = MintegralFilesBridge.fileListFiles(file);
                if (fileArrFileListFiles == null || fileArrFileListFiles.length == 0) {
                    MintegralFilesBridge.fileDelete(file);
                    return;
                }
                for (File file2 : fileArrFileListFiles) {
                    b(file2);
                }
                MintegralFilesBridge.fileDelete(file);
            }
        } catch (Exception e) {
        }
    }

    private static void f(String str) {
        try {
            File[] fileArrFileListFiles = MintegralFilesBridge.fileListFiles(new File(str), new FileFilter() { // from class: com.mintegral.msdk.base.utils.e.3
                @Override // java.io.FileFilter
                public final boolean accept(File file) {
                    return !file.isHidden();
                }
            });
            Arrays.sort(fileArrFileListFiles, new Comparator<File>() { // from class: com.mintegral.msdk.base.utils.e.4
                @Override // java.util.Comparator
                public final /* synthetic */ int compare(File file, File file2) {
                    long jLastModified = file.lastModified() - file2.lastModified();
                    if (jLastModified > 0) {
                        return 1;
                    }
                    if (jLastModified == 0) {
                        return 0;
                    }
                    return -1;
                }

                @Override // java.util.Comparator
                public final boolean equals(Object obj) {
                    return true;
                }
            });
            int length = (fileArrFileListFiles.length - 1) / 2;
            for (int i = 0; i < length; i++) {
                File file = fileArrFileListFiles[i];
                if (MintegralFilesBridge.fileExists(file) && file.isFile()) {
                    MintegralFilesBridge.fileDelete(file);
                }
            }
        } catch (Exception e) {
            h.d("CommonFileUtil", "del memory failed");
        }
    }

    public static boolean a(byte[] bArr, File file) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                if (file.getParentFile() != null && !MintegralFilesBridge.fileExists(file)) {
                    MintegralFilesBridge.fileMkdirs(file.getParentFile());
                }
                FileOutputStream fileOutputStreamFileOutputStreamCtor = MintegralFilesBridge.fileOutputStreamCtor(file);
                try {
                    MintegralFilesBridge.fileOutputStreamWrite(fileOutputStreamFileOutputStreamCtor, bArr);
                    try {
                        fileOutputStreamFileOutputStreamCtor.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    return true;
                } catch (Exception e2) {
                    e = e2;
                    fileOutputStream = fileOutputStreamFileOutputStreamCtor;
                    e.printStackTrace();
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStreamFileOutputStreamCtor;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e5) {
            e = e5;
        }
    }

    public static String d(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return CommonMD5.getMD5(str.trim());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public static boolean a(String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (str == null || str2 == null) {
            return false;
        }
        if (!str2.endsWith("/")) {
            str2 = str2 + "/";
        }
        File file = new File(str);
        ?? FileExists = MintegralFilesBridge.fileExists(file);
        try {
            if (FileExists == 0) {
                return false;
            }
            try {
                ZipFile zipFile = new ZipFile(file);
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                FileExists = 0;
                fileOutputStream2 = null;
                while (enumerationEntries.hasMoreElements()) {
                    try {
                        ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                        if (zipEntryNextElement == null) {
                            if (FileExists != 0) {
                                try {
                                    FileExists.close();
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                            }
                            if (fileOutputStream2 != null) {
                                try {
                                    fileOutputStream2.close();
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                }
                            }
                            return false;
                        }
                        File file2 = new File(str2 + zipEntryNextElement.getName());
                        if (zipEntryNextElement.isDirectory()) {
                            MintegralFilesBridge.fileMkdirs(file2);
                        } else {
                            if (!MintegralFilesBridge.fileExists(file2.getParentFile())) {
                                MintegralFilesBridge.fileMkdirs(file2.getParentFile());
                            }
                            FileOutputStream fileOutputStreamFileOutputStreamCtor = MintegralFilesBridge.fileOutputStreamCtor(file2);
                            try {
                                FileExists = zipFile.getInputStream(zipEntryNextElement);
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i = FileExists.read(bArr, 0, 1024);
                                    if (i <= 0) {
                                        break;
                                    }
                                    MintegralFilesBridge.fileOutputStreamWrite(fileOutputStreamFileOutputStreamCtor, bArr, 0, i);
                                }
                                fileOutputStream2 = fileOutputStreamFileOutputStreamCtor;
                            } catch (IOException e3) {
                                e = e3;
                                fileOutputStream2 = fileOutputStreamFileOutputStreamCtor;
                                if (MIntegralConstans.DEBUG) {
                                    e.printStackTrace();
                                }
                                if (FileExists != 0) {
                                    try {
                                        FileExists.close();
                                    } catch (IOException e4) {
                                        e4.printStackTrace();
                                    }
                                }
                                if (fileOutputStream2 != null) {
                                    try {
                                        fileOutputStream2.close();
                                    } catch (IOException e5) {
                                        e5.printStackTrace();
                                    }
                                }
                                return false;
                            } catch (Throwable th) {
                                th = th;
                                fileOutputStream = fileOutputStreamFileOutputStreamCtor;
                                if (FileExists != 0) {
                                    try {
                                        FileExists.close();
                                    } catch (IOException e6) {
                                        e6.printStackTrace();
                                    }
                                }
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (IOException e7) {
                                        e7.printStackTrace();
                                    }
                                }
                                throw th;
                            }
                        }
                    } catch (IOException e8) {
                        e = e8;
                    }
                }
                zipFile.close();
                if (FileExists != 0) {
                    try {
                        FileExists.close();
                    } catch (IOException e9) {
                        e9.printStackTrace();
                    }
                }
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e10) {
                        e10.printStackTrace();
                    }
                }
                return true;
            } catch (IOException e11) {
                e = e11;
                FileExists = 0;
                fileOutputStream2 = null;
            } catch (Throwable th2) {
                th = th2;
                FileExists = 0;
                fileOutputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private static boolean g(String str) {
        try {
            Class.forName("android.os.FileUtils").getMethod("setPermissions", String.class, Integer.TYPE, Integer.TYPE, Integer.TYPE).invoke(null, str, Integer.valueOf(IronSourceError.ERROR_CODE_KEY_NOT_SET), -1, -1);
            return true;
        } catch (ClassNotFoundException e) {
            h.a("CommonFileUtil", "error when set permissions:", e);
            return false;
        } catch (IllegalAccessException e2) {
            h.a("CommonFileUtil", "error when set permissions:", e2);
            return false;
        } catch (IllegalArgumentException e3) {
            h.a("CommonFileUtil", "error when set permissions:", e3);
            return false;
        } catch (NoSuchMethodException e4) {
            h.a("CommonFileUtil", "error when set permissions:", e4);
            return false;
        } catch (InvocationTargetException e5) {
            h.a("CommonFileUtil", "error when set permissions:", e5);
            return false;
        }
    }

    public static boolean a(String str) {
        if (str == null || str.trim().length() == 0) {
            return false;
        }
        File file = new File(str);
        return MintegralFilesBridge.fileExists(file) && file.isFile();
    }

    public static File a(String str, Context context, boolean[] zArr) throws IOException {
        if (Environment.getExternalStorageState().equals("mounted")) {
            File file = new File(com.mintegral.msdk.base.common.b.e.b(com.mintegral.msdk.base.common.b.c.h) + "/download/.mtg" + str);
            MintegralFilesBridge.fileMkdirs(file);
            if (MintegralFilesBridge.fileExists(file)) {
                zArr[0] = true;
                return file;
            }
        }
        String absolutePath = context.getCacheDir().getAbsolutePath();
        MintegralFilesBridge.fileMkdir(new File(absolutePath));
        g(absolutePath);
        String str2 = absolutePath + "/mtgdownload";
        MintegralFilesBridge.fileMkdir(new File(str2));
        g(str2);
        File file2 = new File(str2);
        zArr[0] = false;
        return file2;
    }

    static /* synthetic */ void e(String str) {
        try {
            if (d(new File(str)) > 52428800) {
                f(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } catch (Throwable th) {
            h.d("CommonFileUtil", "clean memory failed");
        }
    }
}
