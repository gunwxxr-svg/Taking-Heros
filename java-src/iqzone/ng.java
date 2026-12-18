package iqzone;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: StreamUtil.java */
/* JADX INFO: loaded from: classes4.dex */
public class ng {
    public static void a(InputStream in, Set<OutputStream> outs, int bufferSize) throws IOException {
        if (in == null) {
            throw new NullPointerException("<StreamUtil><1>In cannot be null");
        }
        if (outs == null) {
            throw new NullPointerException("<StreamUtil><2>Out cannot be null");
        }
        if (outs.contains(null)) {
            throw new NullPointerException("<StreamUtil><3>outs cannot contain null");
        }
        byte[] buffer = new byte[bufferSize];
        while (true) {
            int read = in.read(buffer);
            if (read <= 0) {
                break;
            }
            for (OutputStream out : outs) {
                out.write(buffer, 0, read);
            }
        }
        for (OutputStream out2 : outs) {
            out2.flush();
        }
    }

    public static void a(InputStream in, OutputStream out, int bufferSize) throws IOException {
        Set<OutputStream> outs = new HashSet<>();
        outs.add(out);
        a(in, outs, bufferSize);
    }

    public static void a(InputStream is, OutputStream out) throws IOException {
        a(is, out, 10000);
    }
}
