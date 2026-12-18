package com.safedk.android.a;

import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private static final String a = "MultipartUtility";
    private static final String c = "\r\n";
    private e d;
    private String e;
    private OutputStream f;
    private PrintWriter g;
    private int h = 0;
    private final String b = "BOUNDARY-BOUNDARY" + System.currentTimeMillis() + "BOUNDARY";

    public c(String str, String str2, String str3, int i, Map<String, String> map) throws IOException {
        this.e = str3;
        this.d = new e(new URL(str2).openConnection());
        this.d.a(str);
        this.d.a(false);
        this.d.b(true);
        this.d.d(true);
        this.d.a("Content-Type", "multipart/form-data; boundary=" + this.b);
        this.d.a(Values.USER_AGENT, "SafeDK-Client-BrandSafety");
        this.d.a("Accept-Encoding", "gzip,deflate");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            this.d.a(entry.getKey(), entry.getValue());
        }
        this.d.a(i);
        this.d.b(i);
        this.f = this.d.a();
        this.g = new PrintWriter((Writer) new OutputStreamWriter(this.f, str3), true);
    }

    public void a(String str, String str2) {
        this.g.append((CharSequence) ("--" + this.b)).append((CharSequence) "\r\n");
        this.g.append((CharSequence) ("Content-Disposition: form-data; name=\"" + str + "\"")).append((CharSequence) "\r\n");
        this.g.append((CharSequence) ("Content-Type: text/plain; charset=" + this.e)).append((CharSequence) "\r\n");
        this.g.append((CharSequence) "\r\n");
        this.g.append((CharSequence) str2).append((CharSequence) "\r\n");
        this.g.flush();
    }

    public void a(String str, File file) throws IOException {
        String name = file.getName();
        this.g.append((CharSequence) ("--" + this.b)).append((CharSequence) "\r\n");
        this.g.append((CharSequence) ("Content-Disposition: form-data; name=\"" + str + "\"; filename=\"" + name + "\"")).append((CharSequence) "\r\n");
        this.g.append((CharSequence) "Content-Type: application/octet-stream").append((CharSequence) "\r\n");
        this.g.append((CharSequence) "\r\n");
        this.g.flush();
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bArr = new byte[4096];
        while (true) {
            int i = fileInputStream.read(bArr);
            if (i != -1) {
                this.f.write(bArr, 0, i);
            } else {
                this.f.flush();
                fileInputStream.close();
                this.g.append((CharSequence) "\r\n");
                this.g.flush();
                return;
            }
        }
    }

    public void b(String str, String str2) {
        this.g.append((CharSequence) (str + ": " + str2)).append((CharSequence) "\r\n");
        this.g.flush();
    }

    public List<String> a() throws IOException {
        ArrayList arrayList = new ArrayList();
        this.g.append((CharSequence) "\r\n").flush();
        this.g.append((CharSequence) ("--" + this.b + "--")).append((CharSequence) "\r\n");
        this.g.close();
        this.h = this.d.b();
        Logger.d(a, "Response code = " + this.h);
        if (this.h < 200 || this.h >= 300) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.d.g()));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb.append(line);
                } else {
                    Logger.e(a, "Error message: " + ((Object) sb));
                    throw new IOException("Server returned non-OK status: " + this.h);
                }
            }
        } else {
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(this.d.e()));
            while (true) {
                String line2 = bufferedReader2.readLine();
                if (line2 != null) {
                    arrayList.add(line2);
                } else {
                    bufferedReader2.close();
                    this.d.d();
                    return arrayList;
                }
            }
        }
    }

    public int b() {
        return this.h;
    }
}
