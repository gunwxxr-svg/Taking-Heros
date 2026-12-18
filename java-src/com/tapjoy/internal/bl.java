package com.tapjoy.internal;

import com.safedk.android.internal.partials.TapJoyFilesBridge;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
public final class bl {
    public static String a(File file, Charset charset) throws FileNotFoundException {
        FileInputStream fileInputStreamFileInputStreamCtor = TapJoyFilesBridge.fileInputStreamCtor(file);
        try {
            return db.a(new InputStreamReader(fileInputStreamFileInputStreamCtor, charset));
        } finally {
            dc.a(fileInputStreamFileInputStreamCtor);
        }
    }

    public static void a(File file, String str) throws FileNotFoundException {
        FileOutputStream fileOutputStreamFileOutputStreamCtor = TapJoyFilesBridge.fileOutputStreamCtor(file);
        try {
            a(fileOutputStreamFileOutputStreamCtor, str);
        } finally {
            dc.a(fileOutputStreamFileOutputStreamCtor);
        }
    }

    public static void a(OutputStream outputStream, String str) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream, ap.c);
        outputStreamWriter.write(str);
        outputStreamWriter.flush();
    }

    public static String a(File file) {
        try {
            return a(file, ap.c);
        } catch (IOException e) {
            return null;
        }
    }
}
