package com.adcolony.sdk;

import com.mintegral.msdk.base.entity.CampaignEx;
import com.safedk.android.internal.partials.AdColonyFilesBridge;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.zip.GZIPInputStream;
import mf.javax.xml.transform.OutputKeys;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class t {
    private LinkedList<Runnable> a = new LinkedList<>();
    private boolean b;

    t() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f(af afVar) {
        JSONObject jSONObjectC = afVar.c();
        String strB = y.b(jSONObjectC, "filepath");
        a.a().o().b();
        JSONObject jSONObjectA = y.a();
        try {
            int iC = y.c(jSONObjectC, "offset");
            int iC2 = y.c(jSONObjectC, "size");
            boolean zD = y.d(jSONObjectC, "gunzip");
            String strB2 = y.b(jSONObjectC, "output_filepath");
            InputStream asVar = new as(AdColonyFilesBridge.fileInputStreamCtor(strB), iC, iC2);
            if (zD) {
                asVar = new GZIPInputStream(asVar, 1024);
            }
            if (strB2.equals("")) {
                StringBuilder sb = new StringBuilder(asVar.available());
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = asVar.read(bArr, 0, 1024);
                    if (i < 0) {
                        break;
                    }
                    sb.append(new String(bArr, 0, i, "ISO-8859-1"));
                }
                y.b(jSONObjectA, "size", sb.length());
                y.a(jSONObjectA, "data", sb.toString());
            } else {
                FileOutputStream fileOutputStreamFileOutputStreamCtor = AdColonyFilesBridge.fileOutputStreamCtor(strB2);
                byte[] bArr2 = new byte[1024];
                int i2 = 0;
                while (true) {
                    int i3 = asVar.read(bArr2, 0, 1024);
                    if (i3 < 0) {
                        break;
                    }
                    AdColonyFilesBridge.fileOutputStreamWrite(fileOutputStreamFileOutputStreamCtor, bArr2, 0, i3);
                    i2 += i3;
                }
                fileOutputStreamFileOutputStreamCtor.close();
                y.b(jSONObjectA, "size", i2);
            }
            asVar.close();
            y.a(jSONObjectA, "success", true);
            afVar.a(jSONObjectA).b();
            return true;
        } catch (IOException e) {
            y.a(jSONObjectA, "success", false);
            afVar.a(jSONObjectA).b();
            return false;
        } catch (OutOfMemoryError e2) {
            new aa.a().a("Out of memory error - disabling AdColony.").a(aa.g);
            a.a().a(true);
            y.a(jSONObjectA, "success", false);
            afVar.a(jSONObjectA).b();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g(af afVar) {
        JSONObject jSONObjectC = afVar.c();
        String strB = y.b(jSONObjectC, "filepath");
        String strB2 = y.b(jSONObjectC, "bundle_path");
        JSONArray jSONArrayG = y.g(jSONObjectC, "bundle_filenames");
        a.a().o().b();
        JSONObject jSONObjectA = y.a();
        try {
            File file = new File(strB2);
            RandomAccessFile randomAccessFileRandomAccessFileCtor = AdColonyFilesBridge.randomAccessFileCtor(file, CampaignEx.JSON_KEY_AD_R);
            byte[] bArr = new byte[4];
            byte[] bArr2 = new byte[32];
            randomAccessFileRandomAccessFileCtor.readInt();
            int i = randomAccessFileRandomAccessFileCtor.readInt();
            JSONArray jSONArray = new JSONArray();
            byte[] bArr3 = new byte[1024];
            for (int i2 = 0; i2 < i; i2++) {
                randomAccessFileRandomAccessFileCtor.seek((i2 * 44) + 8);
                randomAccessFileRandomAccessFileCtor.read(bArr2);
                new String(bArr2);
                randomAccessFileRandomAccessFileCtor.readInt();
                int i3 = randomAccessFileRandomAccessFileCtor.readInt();
                int i4 = randomAccessFileRandomAccessFileCtor.readInt();
                jSONArray.put(i4);
                try {
                    String str = strB + jSONArrayG.get(i2);
                    randomAccessFileRandomAccessFileCtor.seek(i3);
                    FileOutputStream fileOutputStreamFileOutputStreamCtor = AdColonyFilesBridge.fileOutputStreamCtor(str);
                    int i5 = i4 / 1024;
                    int i6 = i4 % 1024;
                    for (int i7 = 0; i7 < i5; i7++) {
                        randomAccessFileRandomAccessFileCtor.read(bArr3, 0, 1024);
                        AdColonyFilesBridge.fileOutputStreamWrite(fileOutputStreamFileOutputStreamCtor, bArr3, 0, 1024);
                    }
                    randomAccessFileRandomAccessFileCtor.read(bArr3, 0, i6);
                    AdColonyFilesBridge.fileOutputStreamWrite(fileOutputStreamFileOutputStreamCtor, bArr3, 0, i6);
                    fileOutputStreamFileOutputStreamCtor.close();
                } catch (JSONException e) {
                    new aa.a().a("Could extract file name at index ").a(i2).a(" unpacking ad unit bundle at ").a(strB2).a(aa.g);
                    y.a(jSONObjectA, "success", false);
                    afVar.a(jSONObjectA).b();
                    return false;
                }
            }
            randomAccessFileRandomAccessFileCtor.close();
            AdColonyFilesBridge.fileDelete(file);
            y.a(jSONObjectA, "success", true);
            y.a(jSONObjectA, "file_sizes", jSONArray);
            afVar.a(jSONObjectA).b();
            return true;
        } catch (IOException e2) {
            new aa.a().a("Failed to find or open ad unit bundle at path: ").a(strB2).a(aa.h);
            y.a(jSONObjectA, "success", false);
            afVar.a(jSONObjectA).b();
            return false;
        } catch (OutOfMemoryError e3) {
            new aa.a().a("Out of memory error - disabling AdColony.").a(aa.g);
            a.a().a(true);
            y.a(jSONObjectA, "success", false);
            afVar.a(jSONObjectA).b();
            return false;
        }
    }

    void a() {
        a.a("FileSystem.save", new ah() { // from class: com.adcolony.sdk.t.1
            @Override // com.adcolony.sdk.ah
            public void a(final af afVar) {
                t.this.a(new Runnable() { // from class: com.adcolony.sdk.t.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        t.this.a(afVar);
                        t.this.b();
                    }
                });
            }
        });
        a.a("FileSystem.delete", new ah() { // from class: com.adcolony.sdk.t.2
            @Override // com.adcolony.sdk.ah
            public void a(final af afVar) {
                t.this.a(new Runnable() { // from class: com.adcolony.sdk.t.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        t.this.a(afVar, new File(y.b(afVar.c(), "filepath")));
                        t.this.b();
                    }
                });
            }
        });
        a.a("FileSystem.listing", new ah() { // from class: com.adcolony.sdk.t.3
            @Override // com.adcolony.sdk.ah
            public void a(final af afVar) {
                t.this.a(new Runnable() { // from class: com.adcolony.sdk.t.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        t.this.b(afVar);
                        t.this.b();
                    }
                });
            }
        });
        a.a("FileSystem.load", new ah() { // from class: com.adcolony.sdk.t.4
            @Override // com.adcolony.sdk.ah
            public void a(final af afVar) {
                t.this.a(new Runnable() { // from class: com.adcolony.sdk.t.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        t.this.c(afVar);
                        t.this.b();
                    }
                });
            }
        });
        a.a("FileSystem.rename", new ah() { // from class: com.adcolony.sdk.t.5
            @Override // com.adcolony.sdk.ah
            public void a(final af afVar) {
                t.this.a(new Runnable() { // from class: com.adcolony.sdk.t.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        t.this.d(afVar);
                        t.this.b();
                    }
                });
            }
        });
        a.a("FileSystem.exists", new ah() { // from class: com.adcolony.sdk.t.6
            @Override // com.adcolony.sdk.ah
            public void a(final af afVar) {
                t.this.a(new Runnable() { // from class: com.adcolony.sdk.t.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        t.this.e(afVar);
                        t.this.b();
                    }
                });
            }
        });
        a.a("FileSystem.extract", new ah() { // from class: com.adcolony.sdk.t.7
            @Override // com.adcolony.sdk.ah
            public void a(final af afVar) {
                t.this.a(new Runnable() { // from class: com.adcolony.sdk.t.7.1
                    @Override // java.lang.Runnable
                    public void run() {
                        t.this.f(afVar);
                        t.this.b();
                    }
                });
            }
        });
        a.a("FileSystem.unpack_bundle", new ah() { // from class: com.adcolony.sdk.t.8
            @Override // com.adcolony.sdk.ah
            public void a(final af afVar) {
                t.this.a(new Runnable() { // from class: com.adcolony.sdk.t.8.1
                    @Override // java.lang.Runnable
                    public void run() {
                        t.this.g(afVar);
                        t.this.b();
                    }
                });
            }
        });
        a.a("FileSystem.create_directory", new ah() { // from class: com.adcolony.sdk.t.9
            @Override // com.adcolony.sdk.ah
            public void a(final af afVar) {
                t.this.a(new Runnable() { // from class: com.adcolony.sdk.t.9.1
                    @Override // java.lang.Runnable
                    public void run() {
                        t.this.h(afVar);
                        t.this.b();
                    }
                });
            }
        });
    }

    boolean a(af afVar) {
        JSONObject jSONObjectC = afVar.c();
        String strB = y.b(jSONObjectC, "filepath");
        String strB2 = y.b(jSONObjectC, "data");
        String strB3 = y.b(jSONObjectC, OutputKeys.ENCODING);
        boolean z = strB3 != null && strB3.equals("utf8");
        a.a().o().b();
        JSONObject jSONObjectA = y.a();
        try {
            a(strB, strB2, z);
            y.a(jSONObjectA, "success", true);
            afVar.a(jSONObjectA).b();
            return true;
        } catch (IOException e) {
            y.a(jSONObjectA, "success", false);
            afVar.a(jSONObjectA).b();
            return false;
        }
    }

    void a(String str, String str2, boolean z) throws IOException {
        BufferedWriter bufferedWriter = z ? new BufferedWriter(new OutputStreamWriter(AdColonyFilesBridge.fileOutputStreamCtor(str), "UTF-8")) : new BufferedWriter(new OutputStreamWriter(AdColonyFilesBridge.fileOutputStreamCtor(str)));
        bufferedWriter.write(str2);
        bufferedWriter.flush();
        bufferedWriter.close();
    }

    boolean a(af afVar, File file) {
        a.a().o().b();
        JSONObject jSONObjectA = y.a();
        if (a(file)) {
            y.a(jSONObjectA, "success", true);
            afVar.a(jSONObjectA).b();
            return true;
        }
        y.a(jSONObjectA, "success", false);
        afVar.a(jSONObjectA).b();
        return false;
    }

    boolean a(File file) {
        boolean zFileDelete = false;
        try {
            if (!file.isDirectory() || AdColonyFilesBridge.fileList(file).length == 0) {
                zFileDelete = AdColonyFilesBridge.fileDelete(file);
            } else {
                String[] strArrFileList = AdColonyFilesBridge.fileList(file);
                if (0 < strArrFileList.length) {
                    zFileDelete = a(new File(file, strArrFileList[0]));
                } else if (AdColonyFilesBridge.fileList(file).length == 0) {
                    zFileDelete = AdColonyFilesBridge.fileDelete(file);
                }
            }
        } catch (Exception e) {
        }
        return zFileDelete;
    }

    boolean b(af afVar) {
        String strB = y.b(afVar.c(), "filepath");
        a.a().o().b();
        JSONObject jSONObjectA = y.a();
        String[] strArrFileList = AdColonyFilesBridge.fileList(new File(strB));
        if (strArrFileList != null) {
            JSONArray jSONArrayB = y.b();
            for (String str : strArrFileList) {
                JSONObject jSONObjectA2 = y.a();
                y.a(jSONObjectA2, "filename", str);
                if (new File(strB + str).isDirectory()) {
                    y.a(jSONObjectA2, "is_folder", true);
                } else {
                    y.a(jSONObjectA2, "is_folder", false);
                }
                y.a(jSONArrayB, jSONObjectA2);
            }
            y.a(jSONObjectA, "success", true);
            y.a(jSONObjectA, "entries", jSONArrayB);
            afVar.a(jSONObjectA).b();
            return true;
        }
        y.a(jSONObjectA, "success", false);
        afVar.a(jSONObjectA).b();
        return false;
    }

    String c(af afVar) {
        JSONObject jSONObjectC = afVar.c();
        String strB = y.b(jSONObjectC, "filepath");
        String strB2 = y.b(jSONObjectC, OutputKeys.ENCODING);
        boolean z = strB2 != null && strB2.equals("utf8");
        a.a().o().b();
        JSONObject jSONObjectA = y.a();
        try {
            StringBuilder sbA = a(strB, z);
            y.a(jSONObjectA, "success", true);
            y.a(jSONObjectA, "data", sbA.toString());
            afVar.a(jSONObjectA).b();
            return sbA.toString();
        } catch (IOException e) {
            y.a(jSONObjectA, "success", false);
            afVar.a(jSONObjectA).b();
            return "";
        }
    }

    StringBuilder a(String str, boolean z) throws IOException {
        File file = new File(str);
        StringBuilder sb = new StringBuilder((int) AdColonyFilesBridge.fileLength(file));
        BufferedReader bufferedReader = z ? new BufferedReader(new InputStreamReader(AdColonyFilesBridge.fileInputStreamCtor(file.getAbsolutePath()), "UTF-8")) : new BufferedReader(new InputStreamReader(AdColonyFilesBridge.fileInputStreamCtor(file.getAbsolutePath())));
        while (true) {
            String line = bufferedReader.readLine();
            if (line != null) {
                sb.append(line);
                sb.append("\n");
            } else {
                bufferedReader.close();
                return sb;
            }
        }
    }

    List<String> b(String str, boolean z) throws IOException {
        File file = new File(str);
        ArrayList arrayList = new ArrayList();
        BufferedReader bufferedReader = z ? new BufferedReader(new InputStreamReader(AdColonyFilesBridge.fileInputStreamCtor(file.getAbsolutePath()), "UTF-8")) : new BufferedReader(new InputStreamReader(AdColonyFilesBridge.fileInputStreamCtor(file.getAbsolutePath())));
        while (true) {
            String line = bufferedReader.readLine();
            if (line != null) {
                arrayList.add(line);
            } else {
                bufferedReader.close();
                return arrayList;
            }
        }
    }

    boolean d(af afVar) {
        boolean z = true;
        JSONObject jSONObjectC = afVar.c();
        String strB = y.b(jSONObjectC, "filepath");
        String strB2 = y.b(jSONObjectC, "new_filepath");
        a.a().o().b();
        JSONObject jSONObjectA = y.a();
        try {
            if (AdColonyFilesBridge.fileRenameTo(new File(strB), new File(strB2))) {
                y.a(jSONObjectA, "success", true);
                afVar.a(jSONObjectA).b();
            } else {
                y.a(jSONObjectA, "success", false);
                afVar.a(jSONObjectA).b();
                z = false;
            }
            return z;
        } catch (Exception e) {
            y.a(jSONObjectA, "success", false);
            afVar.a(jSONObjectA).b();
            return false;
        }
    }

    boolean e(af afVar) {
        String strB = y.b(afVar.c(), "filepath");
        a.a().o().b();
        JSONObject jSONObjectA = y.a();
        try {
            boolean zA = a(strB);
            y.a(jSONObjectA, "result", zA);
            y.a(jSONObjectA, "success", true);
            afVar.a(jSONObjectA).b();
            return zA;
        } catch (Exception e) {
            y.a(jSONObjectA, "result", false);
            y.a(jSONObjectA, "success", false);
            afVar.a(jSONObjectA).b();
            e.printStackTrace();
            return false;
        }
    }

    boolean a(String str) throws Exception {
        return AdColonyFilesBridge.fileExists(new File(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean h(af afVar) {
        boolean z = true;
        String strB = y.b(afVar.c(), "filepath");
        a.a().o().b();
        JSONObject jSONObjectA = y.a();
        try {
            if (AdColonyFilesBridge.fileMkdir(new File(strB))) {
                y.a(jSONObjectA, "success", true);
                afVar.a(jSONObjectA).b();
            } else {
                y.a(jSONObjectA, "success", false);
                z = false;
            }
            return z;
        } catch (Exception e) {
            y.a(jSONObjectA, "success", false);
            afVar.a(jSONObjectA).b();
            return false;
        }
    }

    void a(Runnable runnable) {
        if (this.a.isEmpty() && !this.b) {
            this.b = true;
            runnable.run();
        } else {
            this.a.push(runnable);
        }
    }

    void b() {
        this.b = false;
        if (!this.a.isEmpty()) {
            this.b = true;
            this.a.removeLast().run();
        }
    }
}
