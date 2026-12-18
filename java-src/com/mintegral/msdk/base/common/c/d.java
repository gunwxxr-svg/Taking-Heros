package com.mintegral.msdk.base.common.c;

import android.text.TextUtils;
import com.ironsource.sdk.constants.Constants;
import com.mintegral.msdk.base.utils.h;
import com.safedk.android.internal.partials.MintegralFilesBridge;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.client.DefaultHttpRequestRetryHandler;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;

/* JADX INFO: compiled from: CommonImageTask.java */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends com.mintegral.msdk.base.common.e.a {
    private String a;
    private String b;
    private String c;
    private boolean d = false;
    private a e;

    /* JADX INFO: compiled from: CommonImageTask.java */
    /* JADX INFO: loaded from: classes.dex */
    public interface a {
        void a(String str, String str2);

        void b(String str, String str2);
    }

    public final void a(boolean z) {
        this.d = z;
    }

    public final void a(a aVar) {
        this.e = aVar;
    }

    public d(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    private void e() {
        if (f()) {
            g();
        }
    }

    private boolean f() throws Throwable {
        Throwable th;
        FileOutputStream fileOutputStream;
        InputStream content;
        DefaultHttpClient defaultHttpClient;
        OutOfMemoryError outOfMemoryError;
        Exception exc;
        FileOutputStream fileOutputStreamFileOutputStreamCtor;
        boolean z = true;
        try {
            try {
                File file = new File(this.c);
                if (!MintegralFilesBridge.fileExists(file)) {
                    MintegralFilesBridge.fileMkdirs(file);
                }
                if (MintegralFilesBridge.fileExists(file)) {
                    MintegralFilesBridge.fileDelete(file);
                }
                File file2 = new File(this.c + ".temp");
                if (MintegralFilesBridge.fileExists(file2)) {
                    MintegralFilesBridge.fileDelete(file2);
                }
                defaultHttpClient = new DefaultHttpClient();
                HttpParams params = defaultHttpClient.getParams();
                params.setParameter("http.protocol.expect-continue", false);
                defaultHttpClient.setHttpRequestRetryHandler(new DefaultHttpRequestRetryHandler(0, false));
                HttpConnectionParams.setConnectionTimeout(params, 30000);
                HttpConnectionParams.setSoTimeout(params, 30000);
                try {
                    HttpResponse httpResponseHttpClientExecute = MintegralNetworkBridge.httpClientExecute(defaultHttpClient, new HttpGet(this.b));
                    int statusCode = httpResponseHttpClientExecute.getStatusLine().getStatusCode();
                    if (statusCode == 200) {
                        content = httpResponseHttpClientExecute.getEntity().getContent();
                        try {
                            fileOutputStreamFileOutputStreamCtor = MintegralFilesBridge.fileOutputStreamCtor(file2, true);
                            try {
                                byte[] bArr = new byte[2048];
                                while (true) {
                                    int i = content.read(bArr);
                                    if (i == -1) {
                                        break;
                                    }
                                    MintegralFilesBridge.fileOutputStreamWrite(fileOutputStreamFileOutputStreamCtor, bArr, 0, i);
                                }
                                fileOutputStreamFileOutputStreamCtor.flush();
                                MintegralFilesBridge.fileRenameTo(file2, file);
                                h.a("ImageWorker", "download file from [" + this.b + "] save to [" + this.c + Constants.RequestParameters.RIGHT_BRACKETS);
                            } catch (Exception e) {
                                exc = e;
                                fileOutputStream = fileOutputStreamFileOutputStreamCtor;
                                a(this.b, exc.getMessage());
                                exc.printStackTrace();
                                if (defaultHttpClient != null) {
                                    defaultHttpClient.getConnectionManager().shutdown();
                                }
                                if (content != null) {
                                    try {
                                        content.close();
                                    } catch (IOException e2) {
                                        e2.printStackTrace();
                                    }
                                }
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (IOException e3) {
                                        e3.printStackTrace();
                                    }
                                }
                                return false;
                            } catch (OutOfMemoryError e4) {
                                outOfMemoryError = e4;
                                fileOutputStream = fileOutputStreamFileOutputStreamCtor;
                                a(this.b, outOfMemoryError.getMessage());
                                if (defaultHttpClient != null) {
                                    defaultHttpClient.getConnectionManager().shutdown();
                                }
                                if (content != null) {
                                    try {
                                        content.close();
                                    } catch (IOException e5) {
                                        e5.printStackTrace();
                                    }
                                }
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (IOException e6) {
                                        e6.printStackTrace();
                                    }
                                }
                                return false;
                            } catch (Throwable th2) {
                                th = th2;
                                fileOutputStream = fileOutputStreamFileOutputStreamCtor;
                                if (defaultHttpClient != null) {
                                    defaultHttpClient.getConnectionManager().shutdown();
                                }
                                if (content != null) {
                                    try {
                                        content.close();
                                    } catch (IOException e7) {
                                        e7.printStackTrace();
                                    }
                                }
                                if (fileOutputStream == null) {
                                    throw th;
                                }
                                try {
                                    fileOutputStream.close();
                                    throw th;
                                } catch (IOException e8) {
                                    e8.printStackTrace();
                                    throw th;
                                }
                            }
                        } catch (Exception e9) {
                            exc = e9;
                            fileOutputStream = null;
                        } catch (OutOfMemoryError e10) {
                            outOfMemoryError = e10;
                            fileOutputStream = null;
                        } catch (Throwable th3) {
                            th = th3;
                            fileOutputStream = null;
                        }
                    } else {
                        a(this.b, "load image from http faild because http return code: " + statusCode + ".image url is " + this.b);
                        fileOutputStreamFileOutputStreamCtor = null;
                        content = null;
                        z = false;
                    }
                    defaultHttpClient.getConnectionManager().shutdown();
                    if (content != null) {
                        try {
                            content.close();
                        } catch (IOException e11) {
                            e11.printStackTrace();
                        }
                    }
                    if (fileOutputStreamFileOutputStreamCtor != null) {
                        try {
                            fileOutputStreamFileOutputStreamCtor.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                            return z;
                        }
                    }
                    return z;
                } catch (Exception e13) {
                    exc = e13;
                    fileOutputStream = null;
                    content = null;
                } catch (OutOfMemoryError e14) {
                    outOfMemoryError = e14;
                    fileOutputStream = null;
                    content = null;
                } catch (Throwable th4) {
                    th = th4;
                    fileOutputStream = null;
                    content = null;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Exception e15) {
            exc = e15;
            fileOutputStream = null;
            content = null;
            defaultHttpClient = null;
        } catch (OutOfMemoryError e16) {
            outOfMemoryError = e16;
            fileOutputStream = null;
            content = null;
            defaultHttpClient = null;
        } catch (Throwable th6) {
            th = th6;
            fileOutputStream = null;
            content = null;
            defaultHttpClient = null;
        }
    }

    private void g() {
        if (MintegralFilesBridge.fileExists(new File(this.c))) {
            String str = this.b;
            String str2 = this.c;
            if (this.e == null) {
                return;
            }
            this.e.a(str, str2);
            return;
        }
        String str3 = "load image faild.because file[" + this.c + "] is not exist!";
        h.a("ImageWorker", str3);
        a(this.b, str3);
    }

    private void a(String str, String str2) {
        if (this.e != null) {
            this.e.b(str, str2);
        }
    }

    @Override // com.mintegral.msdk.base.common.e.a
    public final void a() {
        if (!this.d) {
            if (TextUtils.isEmpty(this.c)) {
                a(this.b, "save path is null.");
                return;
            }
            File file = new File(this.c);
            if (!MintegralFilesBridge.fileExists(file) || MintegralFilesBridge.fileLength(file) <= 0) {
                e();
                return;
            } else {
                g();
                return;
            }
        }
        e();
    }

    @Override // com.mintegral.msdk.base.common.e.a
    public final void b() {
    }
}
