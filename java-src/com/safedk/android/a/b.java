package com.safedk.android.a;

import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.InterruptedIOException;
import java.net.HttpRetryException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes.dex */
public class b implements Runnable {
    private static final String a = "ConfigDownload";
    private static final int b = 2;
    private static final int[] c = {60000, 300000};
    private d d;
    private final String e;
    private final String f;

    public b(d dVar, String str, String str2) {
        this.d = new d();
        this.d = dVar;
        this.e = str;
        this.f = str2;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00d8  */
    @Override // java.lang.Runnable
    public void run() throws Throwable {
        Throwable th;
        e eVar;
        e eVar2;
        Exception exc;
        StartTimeStats.getInstance().a(SafeDK.a);
        e eVar3 = null;
        String userId = SafeDK.getInstance().getUserId();
        int i = 0;
        while (i <= 2) {
            try {
                URL url = new URL(this.e);
                Logger.d(a, "Config url: " + url);
                eVar2 = new e(url.openConnection());
                try {
                    eVar2.a(false);
                    if (userId != null) {
                        eVar2.a("Cookie", "user_id=" + userId);
                    }
                    if (this.f != null) {
                        eVar2.a("If-None-Match", this.f);
                    }
                    eVar2.f();
                    a(eVar2);
                    if (eVar2 != null) {
                        eVar2.d();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    eVar = eVar2;
                    exc = e;
                    try {
                        Logger.e(a, "Failed to download configuration", exc);
                        this.d.b(exc.getMessage());
                        if (i >= 2 || !a(exc)) {
                            if (eVar != null) {
                                eVar.d();
                                return;
                            }
                            return;
                        }
                        int iA = a(i);
                        try {
                            Logger.d(a, "Next retry in " + iA + " ms");
                            Thread.sleep(iA);
                        } catch (InterruptedException e2) {
                            Logger.e(a, "Thread interrupted while sleeping: ", e2);
                            Thread.currentThread().interrupt();
                        }
                        if (eVar != null) {
                            eVar.d();
                        }
                        i++;
                        eVar3 = eVar;
                    } catch (Throwable th2) {
                        eVar2 = eVar;
                        th = th2;
                        if (eVar2 != null) {
                            eVar2.d();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (eVar2 != null) {
                        eVar2.d();
                    }
                    throw th;
                }
            } catch (Exception e3) {
                exc = e3;
                eVar = eVar3;
            } catch (Throwable th4) {
                th = th4;
                eVar = eVar3;
            }
        }
    }

    private String a(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(inputStream, "UTF-8");
            char[] cArr = new char[65536];
            while (true) {
                int i = inputStreamReader.read(cArr);
                if (i == -1) {
                    break;
                }
                sb.append(cArr, 0, i);
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            Logger.e(a, "Failed to read configuration from input stream", e);
        }
        return sb.toString();
    }

    private int a(e eVar) throws IOException {
        InputStream inputStreamE = null;
        int iB = eVar.b();
        Logger.d(a, "response code = " + iB);
        try {
            if (iB < 300) {
                inputStreamE = eVar.e();
                String strA = a(inputStreamE);
                Logger.d(a, "response = " + strA);
                this.d.a(strA, b(eVar));
            } else {
                if (iB != 304) {
                    InputStream inputStreamG = eVar.g();
                    String strA2 = a(inputStreamG);
                    this.d.a(strA2);
                    if (inputStreamG != null) {
                        inputStreamG.close();
                    }
                    throw new HttpRetryException(strA2, iB);
                }
                this.d.a(null, b(eVar));
            }
        } catch (IOException e) {
            Logger.e(a, "Failed to get response from server", e);
            this.d.a("Failed to read data from connection");
        } catch (Throwable th) {
            Logger.e(a, "Caught exception", th);
            new com.safedk.android.analytics.a.c().b(th);
        } finally {
            if (inputStreamE != null) {
                inputStreamE.close();
            }
        }
        return iB;
    }

    private int a(int i) {
        return c[i];
    }

    private boolean a(Exception exc) {
        return (exc.getClass().isInstance(InterruptedIOException.class) || exc.getClass().isInstance(UnknownHostException.class) || exc.getClass().isInstance(MalformedURLException.class)) ? false : true;
    }

    private String b(e eVar) {
        return eVar.b("ETag");
    }
}
