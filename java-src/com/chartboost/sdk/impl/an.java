package com.chartboost.sdk.impl;

import android.os.Handler;
import com.chartboost.sdk.Model.CBError;
import com.safedk.android.internal.partials.ChartboostFilesBridge;
import com.safedk.android.internal.partials.ChartboostNetworkBridge;
import com.safedk.android.internal.partials.ChartboostThreadBridge;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.BufferedInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class an<T> implements Comparable<an>, Runnable {
    public final ad<T> a;
    private final Executor b;
    private final ao c;
    private final ai d;
    private final com.chartboost.sdk.Libraries.i e;
    private final Handler f;
    private af<T> g;
    private ag h;

    an(Executor executor, ao aoVar, ai aiVar, com.chartboost.sdk.Libraries.i iVar, Handler handler, ad<T> adVar) {
        this.b = executor;
        this.c = aoVar;
        this.d = aiVar;
        this.e = iVar;
        this.f = handler;
        this.a = adVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.lang.Runnable
    public void run() {
        if (this.g != null) {
            try {
                if (this.g.b == null) {
                    this.a.a(this.g.a, this.h);
                } else {
                    this.a.a(this.g.b, this.h);
                }
                return;
            } catch (Exception e) {
                com.chartboost.sdk.Tracking.a.a(getClass(), "deliver result", e);
                return;
            }
        }
        if (this.a.e.compareAndSet(0, 1)) {
            long jB = this.e.b();
            try {
                if (this.d.b()) {
                    this.h = a(this.a);
                    int i = this.h.a;
                    if (i < 200 || i >= 300) {
                        this.g = af.a(new CBError(CBError.a.e, "Failure due to HTTP status code " + i));
                    } else {
                        this.g = this.a.a(this.h);
                    }
                } else {
                    this.g = af.a(new CBError(CBError.a.b, "Internet Unavailable"));
                }
                this.a.g = this.e.b() - jB;
                switch (this.a.j) {
                    case 0:
                        return;
                    case 1:
                        return;
                    default:
                        return;
                }
            } catch (Throwable th) {
                this.g = af.a(new CBError(CBError.a.e, th.toString()));
                this.a.g = this.e.b() - jB;
                switch (this.a.j) {
                    case 0:
                        return;
                    case 1:
                        return;
                    default:
                        return;
                }
            } finally {
                this.a.g = this.e.b() - jB;
                switch (this.a.j) {
                    case 0:
                        this.f.post(this);
                    case 1:
                        ChartboostThreadBridge.executorExecute(this.b, this);
                    default:
                }
            }
        }
    }

    private ag a(ad<T> adVar) throws IOException {
        int i = 10000;
        int i2 = 0;
        while (true) {
            try {
                return a(adVar, i);
            } catch (SocketTimeoutException e) {
                if (i2 < 1) {
                    i *= 2;
                    i2++;
                } else {
                    throw e;
                }
            }
        }
    }

    private ag a(ad<T> adVar, int i) throws IOException {
        byte[] bArrB;
        InputStream errorStream;
        FileOutputStream fileOutputStreamFileOutputStreamCtor;
        InputStream inputStreamUrlConnectionGetInputStream;
        DataOutputStream dataOutputStream;
        InputStream inputStream = null;
        ae aeVarA = adVar.a();
        Map<String, String> map = aeVarA.a;
        HttpURLConnection httpURLConnectionA = this.c.a(adVar);
        httpURLConnectionA.setConnectTimeout(i);
        httpURLConnectionA.setReadTimeout(i);
        httpURLConnectionA.setUseCaches(false);
        httpURLConnectionA.setDoInput(true);
        if (map != null) {
            try {
                for (String str : map.keySet()) {
                    httpURLConnectionA.addRequestProperty(str, map.get(str));
                }
            } catch (Throwable th) {
                ChartboostNetworkBridge.httpUrlConnectionDisconnect(httpURLConnectionA);
                throw th;
            }
        }
        httpURLConnectionA.setRequestMethod(adVar.b);
        if (adVar.b.equals(Values.POST) && aeVarA.b != null) {
            httpURLConnectionA.setDoOutput(true);
            httpURLConnectionA.setFixedLengthStreamingMode(aeVarA.b.length);
            if (aeVarA.c != null) {
                httpURLConnectionA.addRequestProperty("Content-Type", aeVarA.c);
            }
            try {
                dataOutputStream = new DataOutputStream(ChartboostNetworkBridge.urlConnectionGetOutputStream(httpURLConnectionA));
                try {
                    dataOutputStream.write(aeVarA.b);
                    if (dataOutputStream != null) {
                        try {
                            dataOutputStream.close();
                        } catch (IOException e) {
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (dataOutputStream != null) {
                        try {
                            dataOutputStream.close();
                        } catch (IOException e2) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                dataOutputStream = null;
            }
        }
        long jB = this.e.b();
        try {
            int iHttpUrlConnectionGetResponseCode = ChartboostNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnectionA);
            long jB2 = this.e.b();
            adVar.h = jB2 - jB;
            if (iHttpUrlConnectionGetResponseCode == -1) {
                throw new IOException("Could not retrieve response code from HttpUrlConnection.");
            }
            try {
                if (a(iHttpUrlConnectionGetResponseCode)) {
                    try {
                        if (adVar.f != null) {
                            File file = new File(adVar.f.getParentFile(), ChartboostFilesBridge.fileGetName(adVar.f) + com.appnext.base.b.c.jh);
                            bArrB = new byte[0];
                            try {
                                inputStreamUrlConnectionGetInputStream = ChartboostNetworkBridge.urlConnectionGetInputStream(httpURLConnectionA);
                                try {
                                    fileOutputStreamFileOutputStreamCtor = ChartboostFilesBridge.fileOutputStreamCtor(file);
                                    try {
                                        bi.a(inputStreamUrlConnectionGetInputStream, fileOutputStreamFileOutputStreamCtor);
                                        if (inputStreamUrlConnectionGetInputStream != null) {
                                            try {
                                                inputStreamUrlConnectionGetInputStream.close();
                                            } catch (IOException e3) {
                                            }
                                        }
                                        if (fileOutputStreamFileOutputStreamCtor != null) {
                                            try {
                                                fileOutputStreamFileOutputStreamCtor.close();
                                            } catch (IOException e4) {
                                            }
                                        }
                                        if (!ChartboostFilesBridge.fileRenameTo(file, adVar.f)) {
                                            if (!ChartboostFilesBridge.fileDelete(file)) {
                                                throw new IOException("Unable to delete " + file.getAbsolutePath() + " after failing to rename to " + adVar.f.getAbsolutePath());
                                            }
                                            throw new IOException("Unable to move " + file.getAbsolutePath() + " to " + adVar.f.getAbsolutePath());
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        if (inputStreamUrlConnectionGetInputStream != null) {
                                            try {
                                                inputStreamUrlConnectionGetInputStream.close();
                                            } catch (IOException e5) {
                                            }
                                        }
                                        if (fileOutputStreamFileOutputStreamCtor != null) {
                                            try {
                                                fileOutputStreamFileOutputStreamCtor.close();
                                                throw th;
                                            } catch (IOException e6) {
                                                throw th;
                                            }
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    fileOutputStreamFileOutputStreamCtor = null;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                fileOutputStreamFileOutputStreamCtor = null;
                                inputStreamUrlConnectionGetInputStream = null;
                            }
                        } else {
                            try {
                                errorStream = ChartboostNetworkBridge.urlConnectionGetInputStream(httpURLConnectionA);
                            } catch (IOException e7) {
                                errorStream = httpURLConnectionA.getErrorStream();
                            }
                            if (errorStream != null) {
                                bArrB = bi.b(new BufferedInputStream(errorStream));
                            } else {
                                bArrB = new byte[0];
                            }
                            if (errorStream != null) {
                                try {
                                    errorStream.close();
                                } catch (IOException e8) {
                                }
                            }
                        }
                    } catch (Throwable th7) {
                        if (0 != 0) {
                            try {
                                inputStream.close();
                            } catch (IOException e9) {
                            }
                        }
                        throw th7;
                    }
                } else {
                    bArrB = new byte[0];
                }
                adVar.i = this.e.b() - jB2;
                ag agVar = new ag(iHttpUrlConnectionGetResponseCode, bArrB);
                ChartboostNetworkBridge.httpUrlConnectionDisconnect(httpURLConnectionA);
                return agVar;
            } catch (Throwable th8) {
                adVar.i = this.e.b() - jB2;
                throw th8;
            }
        } catch (Throwable th9) {
            adVar.h = this.e.b() - jB;
            throw th9;
        }
    }

    private static boolean a(int i) {
        return ((100 <= i && i < 200) || i == 204 || i == 304) ? false : true;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(an anVar) {
        return this.a.d - anVar.a.d;
    }
}
